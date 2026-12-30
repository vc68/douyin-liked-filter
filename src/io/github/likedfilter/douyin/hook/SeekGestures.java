package io.github.likedfilter.douyin.hook;

import android.app.Activity;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/**
 * 快进 / 快退手势（抖音 33.5.0）：
 *
 * 1) 双击屏幕左/右侧：快退/快进 5 秒。
 *    不自己拦截触摸流，而是 Hook 抖音双击点赞的统一入口
 *    {@code com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel.handleDoubleClick(MotionEvent)}：
 *    拿到双击坐标后，落在左侧 1/3 → 快退 5 秒，落在右侧 1/3 → 快进 5 秒，
 *    并吞掉这次原生“双击点赞”；中间 1/3 保持原生点赞。
 *    （事件坐标/区域都相对“视频可见区域”计算，视频在屏幕中间时也能用。）
 *
 * 2) 在视频上水平拖动：快速定位进度。
 *    在 {@code Activity.dispatchTouchEvent} 里识别横向拖动：超过 touchSlop 且横向占优时接管事件流
 *    （先给下层 View 发 ACTION_CANCEL 复位），按拖动距离占视频宽度的比例映射到整段时长，
 *    拖动过程中节流地实时 seek 并显示目标时间，松手时最终定位。
 *    纵向滑动（切视频）、单击、长按、双指等一律不碰，交还原生。
 *
 * seek 统一走 {@link SeekController#seekPercent(float)}（IPlayerManager.seek，参数 0..100）。
 */
public final class SeekGestures {

    /** 双击一次快进/快退的步长 */
    private static final long STEP_MS = 5000L;
    /** 左右两侧触发区各占视频宽度的 1/3，中间 1/3 保留原生双击点赞 */
    private static final float SIDE_ZONE = 1f / 3f;
    /** 拖动过程中实时 seek 的最小间隔（毫秒） */
    private static final long LIVE_SEEK_INTERVAL_MS = 180L;
    /** 定位时在结尾前留一点余量，避免直接触发播完/重播 */
    private static final long TAIL_GUARD_MS = 150L;
    private static final long DOUBLE_TAP_HIDE_MS = 900L;
    private static final long DRAG_HIDE_MS = 700L;

    private static final Object NO_METHOD = new Object();
    private static final ConcurrentHashMap<String, Object> METHOD_CACHE = new ConcurrentHashMap<>();

    // 触摸状态（全部只在主线程访问）
    private static boolean sTracking;
    private static boolean sDragging;
    private static float sDownX;
    private static float sDownY;
    private static float sDragStartX;
    private static float sSlop;
    private static long sBasePosMs;
    private static long sDurMs;
    private static long sTargetMs;
    private static long sLastLiveSeekAt;
    private static Rect sVideoRect;
    private static WeakReference<View> sDecorRef;
    private static WeakReference<Activity> sActRef;
    private static long sLastErrorLogAt;

    private SeekGestures() {
    }

    @SuppressWarnings("unused")
    private static void noop() {
    }

    /** 在 HookEntry 里调用：安装双击 + 拖动两个 Hook */
    public static void install(final ClassLoader hostCl) {
        SeekController.init(hostCl);

        // 1) 双击：BaseListFragmentPanel.handleDoubleClick(MotionEvent)（3 参重载内部也会调它）
        try {
            Class<?> panelCls = hostCl.loadClass("com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel");
            XposedBridge.hookAllMethods(panelCls, "handleDoubleClick", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        if (param.args == null || param.args.length != 1) return;
                        Object ev = param.args[0];
                        if (!(ev instanceof MotionEvent)) return;
                        if (onDoubleTap(param.thisObject, (MotionEvent) ev)) {
                            // 吞掉原生双击点赞，改成 seek
                            param.setResult(null);
                        }
                    } catch (Throwable t) {
                        logError("handleDoubleClick", t);
                    }
                }
            });
            HookLog.log("hooked BaseListFragmentPanel.handleDoubleClick");
        } catch (Throwable t) {
            HookLog.log("hook BaseListFragmentPanel.handleDoubleClick failed: " + t);
        }

        // 2) 拖动：Activity.dispatchTouchEvent(MotionEvent)
        try {
            XposedBridge.hookAllMethods(Activity.class, "dispatchTouchEvent", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        if (param.args == null || param.args.length != 1) return;
                        Object ev = param.args[0];
                        if (!(ev instanceof MotionEvent)) return;
                        if (!(param.thisObject instanceof Activity)) return;
                        if (onTouch((Activity) param.thisObject, (MotionEvent) ev)) {
                            param.setResult(Boolean.TRUE);
                        }
                    } catch (Throwable t) {
                        logError("dispatchTouchEvent", t);
                    }
                }
            });
            HookLog.log("hooked Activity.dispatchTouchEvent");
        } catch (Throwable t) {
            HookLog.log("hook Activity.dispatchTouchEvent failed: " + t);
        }
    }

    // =====================================================================================
    // 双击：左侧快退 5 秒 / 右侧快进 5 秒
    // =====================================================================================

    private static boolean onDoubleTap(Object panel, MotionEvent ev) {
        if (!HookConfig.seekDoubleEnabled()) return false;
        if (panel == null) return false;
        if (!isVideoAweme(panel)) return false;
        Activity act = activityOf(panel);
        if (act == null) return false;
        Window win = act.getWindow();
        if (win == null) return false;
        View decor = win.getDecorView();
        if (decor == null || decor.getWidth() <= 0 || decor.getHeight() <= 0) return false;

        float[] xy = eventWindowXY(decor, ev);
        Rect vr = findVideoRect(decor);
        if (vr == null) vr = new Rect(0, 0, decor.getWidth(), decor.getHeight());
        int w = vr.width();
        if (w <= 0) return false;
        boolean left = xy[0] < vr.left + w * SIDE_ZONE;
        boolean right = xy[0] > vr.right - w * SIDE_ZONE;
        if (!left && !right) return false; // 中间 1/3：保持原生双击点赞

        long dur = SeekController.validDuration();
        long pos = SeekController.position();
        if (dur <= 0L || pos < 0L || pos > dur + 500L) return false;
        if (pos > dur) pos = dur;

        long target = clamp(pos + (right ? STEP_MS : -STEP_MS), 0L, Math.max(0L, dur - TAIL_GUARD_MS));
        float pct = target * 100f / (float) dur;
        if (!SeekController.seekPercent(pct)) {
            HookLog.log("double-tap seek failed: pos=" + pos + " dur=" + dur + " target=" + target);
            return false; // seek 失败时不吞事件，交回原生点赞
        }
        long delta = target - pos;
        SeekOverlay.show(act, SeekOverlay.deltaText(delta) + "    " + SeekOverlay.fmt(target)
                + " / " + SeekOverlay.fmt(dur), true, DOUBLE_TAP_HIDE_MS);
        HookLog.log("double-tap seek: " + (right ? "forward" : "rewind") + " pos=" + pos
                + " target=" + target + " dur=" + dur + " x=" + (int) xy[0] + " videoW=" + w);
        return true;
    }

    /** 当前作品是不是视频（图文/直播等没有视频时返回 false，避免把双击点赞吞掉） */
    private static boolean isVideoAweme(Object panel) {
        try {
            Method m = cachedMethod(panel.getClass(), "getCurrentAweme");
            if (m == null) return true;
            Object aweme = m.invoke(panel);
            if (aweme == null) return true; // 拿不到就按视频处理
            Method gv = cachedMethod(aweme.getClass(), "getVideo");
            if (gv == null) return true;
            return gv.invoke(aweme) != null;
        } catch (Throwable t) {
            return true;
        }
    }

    private static Activity activityOf(Object panel) {
        try {
            Method m = cachedMethod(panel.getClass(), "getActivity");
            if (m == null) return null;
            Object v = m.invoke(panel);
            return v instanceof Activity ? (Activity) v : null;
        } catch (Throwable t) {
            return null;
        }
    }

    /** 双击事件坐标 -> 窗口坐标（事件可能是原始触摸事件，也可能是宿主用 obtain() 造出来的） */
    private static float[] eventWindowXY(View decor, MotionEvent ev) {
        int[] loc = new int[2];
        decor.getLocationOnScreen(loc);
        float x = ev.getRawX() - loc[0];
        float y = ev.getRawY() - loc[1];
        int w = decor.getWidth();
        int h = decor.getHeight();
        if (x < -w * 0.2f || x > w * 1.2f || y < -h * 0.2f || y > h * 1.2f) {
            x = ev.getX();
            y = ev.getY();
        }
        return new float[]{x, y};
    }

    // =====================================================================================
    // 拖动：视频上水平拖动快速定位
    // =====================================================================================

    /** @return true 表示这个事件由我们消费掉（不再传给下层 View） */
    private static boolean onTouch(Activity act, MotionEvent ev) {
        int action = ev.getActionMasked();

        if (action == MotionEvent.ACTION_DOWN) {
            resetState();
            if (!HookConfig.seekDragEnabled()) return false;
            Window win = act.getWindow();
            if (win == null) return false;
            View decor = win.getDecorView();
            if (decor == null || decor.getWidth() <= 0 || decor.getHeight() <= 0) return false;
            long dur = SeekController.validDuration();
            long pos = SeekController.position();
            if (dur <= 0L || pos < 0L || pos > dur + 500L) return false;
            if (pos > dur) pos = dur;
            Rect vr = findVideoRect(decor);
            if (vr == null) return false;
            // 视频区域太小（例如列表里的小窗预览）不接管
            long area = (long) vr.width() * (long) vr.height();
            long winArea = (long) decor.getWidth() * (long) decor.getHeight();
            if (area * 12L < winArea) return false;
            float x = ev.getX();
            float y = ev.getY();
            if (x < vr.left || x > vr.right || y < vr.top || y > vr.bottom) return false;

            sTracking = true;
            sDragging = false;
            sDownX = x;
            sDownY = y;
            sDragStartX = x;
            sBasePosMs = pos;
            sDurMs = dur;
            sTargetMs = pos;
            sLastLiveSeekAt = 0L;
            sVideoRect = vr;
            sDecorRef = new WeakReference<View>(decor);
            sActRef = new WeakReference<Activity>(act);
            float slop = ViewConfiguration.get(act).getScaledTouchSlop();
            sSlop = slop < 8f ? 8f : slop;
            return false; // DOWN 照常下发，保证单击/长按/纵向滑动不受影响
        }

        if (action == MotionEvent.ACTION_POINTER_DOWN) {
            // 双指（缩放等）：放弃接管
            if (sTracking) {
                if (sDragging) finishDrag(true);
                resetState();
            }
            return false;
        }

        if (!sTracking) return false;

        if (action == MotionEvent.ACTION_MOVE) {
            float x = ev.getX();
            float y = ev.getY();
            float dx = x - sDownX;
            float dy = y - sDownY;
            if (!sDragging) {
                float adx = Math.abs(dx);
                float ady = Math.abs(dy);
                if (adx > sSlop && adx > ady * 1.5f) {
                    // 横向拖动开始：先给下层发 CANCEL 复位按下态/滚动，再接管
                    sDragging = true;
                    sDragStartX = x;
                    long p = SeekController.position();
                    if (p >= 0L && p <= sDurMs) sBasePosMs = p;
                    sTargetMs = sBasePosMs;
                    sLastLiveSeekAt = 0L;
                    View decor = sDecorRef != null ? sDecorRef.get() : null;
                    if (decor != null) sendCancel(decor, ev);
                    HookLog.log("drag seek start: pos=" + sBasePosMs + " dur=" + sDurMs
                            + " video=" + sVideoRect.left + "," + sVideoRect.top + "," + sVideoRect.width()
                            + "x" + sVideoRect.height());
                } else if (ady > sSlop) {
                    // 纵向滑动（切视频/滚动）：交还原生
                    resetState();
                    return false;
                } else {
                    return false;
                }
            }
            // 拖动中：视频宽度 = 整段时长，横向位移按比例映射
            float ratio = (x - sDragStartX) / (float) sVideoRect.width();
            if (ratio > 1f) ratio = 1f;
            else if (ratio < -1f) ratio = -1f;
            long target = sBasePosMs + (long) (ratio * (float) sDurMs);
            target = clamp(target, 0L, Math.max(0L, sDurMs - TAIL_GUARD_MS));
            sTargetMs = target;
            Activity a = sActRef != null ? sActRef.get() : null;
            if (a != null) {
                SeekOverlay.show(a, dragText(target, sDurMs, sBasePosMs), false, 0L);
            }
            long now = SystemClock.uptimeMillis();
            if (now - sLastLiveSeekAt >= LIVE_SEEK_INTERVAL_MS) {
                sLastLiveSeekAt = now;
                SeekController.seekPercent(target * 100f / (float) sDurMs);
            }
            return true;
        }

        if (action == MotionEvent.ACTION_UP) {
            if (sDragging) {
                finishDrag(false);
                return true;
            }
            resetState();
            return false;
        }

        if (action == MotionEvent.ACTION_CANCEL) {
            if (sDragging) SeekOverlay.hide();
            resetState();
            return false;
        }
        return false;
    }

    private static void finishDrag(boolean cancelled) {
        Activity a = sActRef != null ? sActRef.get() : null;
        if (!cancelled && sDurMs > 0L) {
            long target = sTargetMs;
            SeekController.seekPercent(target * 100f / (float) sDurMs);
            if (a != null) {
                SeekOverlay.show(a, dragText(target, sDurMs, sBasePosMs), true, DRAG_HIDE_MS);
            }
            HookLog.log("drag seek end: base=" + sBasePosMs + " target=" + target + " dur=" + sDurMs);
        } else {
            SeekOverlay.hide();
        }
        resetState();
    }

    private static void resetState() {
        sTracking = false;
        sDragging = false;
        sVideoRect = null;
        sDecorRef = null;
        sActRef = null;
    }

    private static String dragText(long target, long dur, long base) {
        return SeekOverlay.deltaText(target - base) + "    " + SeekOverlay.fmt(target)
                + " / " + SeekOverlay.fmt(dur);
    }

    /** 给下层 View 补发 ACTION_CANCEL，复位它们的按下态 / 滚动状态 */
    private static void sendCancel(View decor, MotionEvent ev) {
        try {
            MotionEvent cancel = MotionEvent.obtain(ev);
            cancel.setAction(MotionEvent.ACTION_CANCEL);
            decor.dispatchTouchEvent(cancel);
            cancel.recycle();
        } catch (Throwable t) {
            logError("sendCancel", t);
        }
    }

    // =====================================================================================
    // 视频可见区域查找
    // =====================================================================================

    /**
     * 在当前窗口里找可见的 TextureView / SurfaceView（抖音用 KeepSurfaceTextureView 渲染视频），
     * 取可见面积最大的一个的窗口坐标矩形；找不到返回 null。
     * 若视频画面明显比 View 窄（例如横屏平板上居中播放的竖屏视频），按视频宽高比换算成画面实际显示区域，
     * 这样“屏幕左/右侧”判定的是视频画面的左/右两侧。
     */
    private static Rect findVideoRect(View decor) {
        int dw = decor.getWidth();
        int dh = decor.getHeight();
        if (dw <= 0 || dh <= 0) return null;
        Rect best = findVideoView(decor, 0, new Rect(), null, dw, dh);
        if (best == null || best.width() <= 0 || best.height() <= 0) return null;
        try {
            int vw = SeekController.videoWidth();
            int vh = SeekController.videoHeight();
            if (vw > 0 && vh > 0) {
                float scale = Math.min(best.width() / (float) vw, best.height() / (float) vh);
                int cw = (int) (vw * scale + 0.5f);
                int ch = (int) (vh * scale + 0.5f);
                if (cw > 0 && ch > 0 && cw < best.width() * 0.9f) {
                    int cx = best.left + (best.width() - cw) / 2;
                    int cy = best.top + (best.height() - ch) / 2;
                    return new Rect(cx, cy, cx + cw, cy + ch);
                }
            }
        } catch (Throwable ignored) {
        }
        return best;
    }

    private static Rect findVideoView(View v, int depth, Rect tmp, Rect best, int dw, int dh) {
        if (v == null || depth > 48) return best;
        if (!v.isShown() || v.getAlpha() <= 0.05f) return best;
        if (v instanceof TextureView || v instanceof SurfaceView) {
            int w = v.getWidth();
            int h = v.getHeight();
            if (w > 0 && h > 0) {
                int[] loc = new int[2];
                v.getLocationInWindow(loc);
                tmp.set(loc[0], loc[1], loc[0] + w, loc[1] + h);
                if (tmp.intersect(0, 0, dw, dh)) {
                    if (best == null
                            || (long) tmp.width() * (long) tmp.height() > (long) best.width() * (long) best.height()) {
                        best = new Rect(tmp);
                    }
                }
            }
            return best;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            int n = g.getChildCount();
            for (int i = 0; i < n; i++) {
                best = findVideoView(g.getChildAt(i), depth + 1, tmp, best, dw, dh);
            }
        }
        return best;
    }

    // =====================================================================================
    // 工具
    // =====================================================================================

    private static Method cachedMethod(Class<?> c, String name) {
        String key = c.getName() + "#" + name;
        Object o = METHOD_CACHE.get(key);
        if (o != null) return o == NO_METHOD ? null : (Method) o;
        try {
            Method m = c.getMethod(name);
            try {
                m.setAccessible(true);
            } catch (Throwable ignored) {
            }
            METHOD_CACHE.put(key, m);
            return m;
        } catch (Throwable t) {
            METHOD_CACHE.put(key, NO_METHOD);
            return null;
        }
    }

    private static long clamp(long v, long lo, long hi) {
        if (v < lo) return lo;
        if (v > hi) return hi;
        return v;
    }

    private static void logError(String where, Throwable t) {
        long now = SystemClock.uptimeMillis();
        if (now - sLastErrorLogAt < 3000L) return;
        sLastErrorLogAt = now;
        HookLog.log("seek gesture error in " + where + ": " + Log.getStackTraceString(t));
    }
}
