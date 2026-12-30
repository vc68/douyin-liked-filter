package io.github.likedfilter.douyin.hook;

import java.lang.reflect.Method;

/**
 * 播放控制访问层（抖音 33.5.0）。
 *
 * 静态分析 + 真机日志结论（详见 docs/DOUYIN_33.5.0_REVERSE_NOTES.md 第 9 节）：
 *   X.13Xi.LIZJ()  ->  PlayerManagerProvider.LIZ()  ->  当前实际在播的 IPlayerManager
 *                      （真机实测：主 Feed 上是 X.16hG，dur/pos 有效；它委托给真正的 player manager）
 *   DPlayerFeedUtilsKt.LJII()  ->  X.16hH（包 C16f7("mainFeed") 的代理；真机实测 getDuration()/getCurrentPosition() 恒为 0，不能用来取进度）
 *   IPlayerManager.getCurrentPosition()  -> long，当前播放位置（毫秒）
 *   IPlayerManager.getDuration()         -> long，视频总时长（毫秒；未就绪时 BasePlayer 返回兜底值 1073741823）
 *   IPlayerManager.seek(float)           -> 参数是百分比 0..100（抖音自带进度条拖动走的就是它）
 *   IPlayerManager.isPrepared() / isPlaying() / getVideoWidth() / getVideoHeight()
 *
 * 模块类由 LSPosed 的模块 ClassLoader 加载，看不到宿主类，所以必须用 HookEntry 传入的宿主 ClassLoader 反射加载。
 */
public final class SeekController {

    /** BasePlayer.getDuration() 在底层播放器为空时的兜底值（0x3FFFFFFF 附近），视为无效时长 */
    private static final long INVALID_DURATION = 0x3FFFFFF0L;

    private static final int KIND_13XI = 1;   // X.13Xi.LIZJ()（首选：实际在播的播放器）
    private static final int KIND_LJII = 2;   // DPlayerFeedUtilsKt.LJII()（备选：mainFeed 代理）

    private static ClassLoader sHostCl;
    private static volatile Object sManager;
    private static volatile int sManagerKind;
    private static volatile Method sGetPosition;
    private static volatile Method sGetDuration;
    private static volatile Method sSeek;
    private static volatile Method sIsPrepared;
    private static volatile Method sGetVideoWidth;
    private static volatile Method sGetVideoHeight;
    private static volatile boolean sLoggedLookupFail = false;

    private SeekController() {
    }

    static void init(ClassLoader hostCl) {
        sHostCl = hostCl;
    }

    /** 取当前实际在播的 IPlayerManager（缓存）；拿不到返回 null */
    public static synchronized Object manager() {
        Object m = sManager;
        if (m != null) return m;
        ClassLoader cl = sHostCl;
        if (cl == null) return null;
        Throwable err = null;
        for (int kind : new int[]{KIND_13XI, KIND_LJII}) {
            Object cand = loadCandidate(cl, kind);
            if (cand == null) continue;
            if (bind(cand, kind)) return cand;
        }
        if (!sLoggedLookupFail) {
            sLoggedLookupFail = true;
            HookLog.log("seek: player manager unavailable: " + err);
        }
        return null;
    }

    private static Object loadCandidate(ClassLoader cl, int kind) {
        try {
            if (kind == KIND_13XI) {
                Class<?> k = Class.forName("X.13Xi", false, cl);
                Method f = k.getMethod("LIZJ");
                f.setAccessible(true);
                return f.invoke(null);
            }
            Class<?> k = Class.forName("com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt", false, cl);
            Method f = k.getMethod("LJII");
            f.setAccessible(true);
            return f.invoke(null);
        } catch (Throwable t) {
            return null;
        }
    }

    private static synchronized boolean bind(Object pm, int kind) {
        if (pm == null) return false;
        try {
            Class<?> c = pm.getClass();
            Method gp = c.getMethod("getCurrentPosition");
            Method gd = c.getMethod("getDuration");
            Method sk = c.getMethod("seek", float.class);
            Method ip = c.getMethod("isPrepared");
            setAccessible(gp);
            setAccessible(gd);
            setAccessible(sk);
            setAccessible(ip);
            Method gw = null;
            Method gh = null;
            try {
                gw = c.getMethod("getVideoWidth");
                gh = c.getMethod("getVideoHeight");
                setAccessible(gw);
                setAccessible(gh);
            } catch (Throwable ignored) {
            }
            sGetPosition = gp;
            sGetDuration = gd;
            sSeek = sk;
            sIsPrepared = ip;
            sGetVideoWidth = gw;
            sGetVideoHeight = gh;
            sManager = pm;
            sManagerKind = kind;
            HookLog.log("seek: player manager ready: " + c.getName() + " (kind=" + kind + ")");
            return true;
        } catch (Throwable t) {
            HookLog.log("seek: bind manager failed: " + t);
            return false;
        }
    }

    private static void setAccessible(Method m) {
        try {
            m.setAccessible(true);
        } catch (Throwable ignored) {
        }
    }

    private static long durationOf(Object pm) {
        if (pm == null) return -1L;
        try {
            Method gd = pm.getClass().getMethod("getDuration");
            gd.setAccessible(true);
            Object v = gd.invoke(pm);
            return v instanceof Long ? ((Long) v).longValue() : -1L;
        } catch (Throwable t) {
            return -1L;
        }
    }

    /** 当前播放位置（毫秒）；拿不到返回 -1 */
    public static long position() {
        Object m = manager();
        Method gp = sGetPosition;
        if (m == null || gp == null) return -1L;
        try {
            Object v = gp.invoke(m);
            return v instanceof Long ? ((Long) v).longValue() : -1L;
        } catch (Throwable t) {
            return -1L;
        }
    }

    /** 视频总时长（毫秒）；拿不到返回 -1 */
    public static long duration() {
        Object m = manager();
        Method gd = sGetDuration;
        if (m == null || gd == null) return -1L;
        try {
            Object v = gd.invoke(m);
            return v instanceof Long ? ((Long) v).longValue() : -1L;
        } catch (Throwable t) {
            return -1L;
        }
    }

    /**
     * 有效时长（毫秒）；未就绪/兜底值返回 -1。
     * 当前缓存的管理器取不到有效时长时（例如拿到了没在播的 mainFeed 代理），自动换另一个候选再试一次。
     */
    public static long validDuration() {
        long d = duration();
        if (d > 0L && d < INVALID_DURATION) return d;
        if (switchCandidate()) {
            d = duration();
            if (d > 0L && d < INVALID_DURATION) return d;
        }
        return -1L;
    }

    private static synchronized boolean switchCandidate() {
        Object cur = sManager;
        if (cur == null) return false;
        int next = sManagerKind == KIND_13XI ? KIND_LJII : KIND_13XI;
        Object cand = loadCandidate(sHostCl, next);
        if (cand == null || cand == cur) return false;
        long d = durationOf(cand);
        if (d <= 0L || d >= INVALID_DURATION) return false;
        return bind(cand, next);
    }

    public static boolean isPrepared() {
        Object m = manager();
        Method ip = sIsPrepared;
        if (m == null || ip == null) return false;
        try {
            Object v = ip.invoke(m);
            return v instanceof Boolean && ((Boolean) v).booleanValue();
        } catch (Throwable t) {
            return false;
        }
    }

    /** 视频显示宽度（像素，含旋转校正）；拿不到返回 -1 */
    public static int videoWidth() {
        Object m = manager();
        Method gw = sGetVideoWidth;
        if (m == null || gw == null) return -1;
        try {
            Object v = gw.invoke(m);
            return v instanceof Integer ? ((Integer) v).intValue() : -1;
        } catch (Throwable t) {
            return -1;
        }
    }

    /** 视频显示高度（像素，含旋转校正）；拿不到返回 -1 */
    public static int videoHeight() {
        Object m = manager();
        Method gh = sGetVideoHeight;
        if (m == null || gh == null) return -1;
        try {
            Object v = gh.invoke(m);
            return v instanceof Integer ? ((Integer) v).intValue() : -1;
        } catch (Throwable t) {
            return -1;
        }
    }

    /** 按百分比（0..100）seek */
    public static boolean seekPercent(float pct) {
        Object m = manager();
        Method sk = sSeek;
        if (m == null || sk == null) return false;
        if (pct < 0f) pct = 0f;
        else if (pct > 100f) pct = 100f;
        try {
            sk.invoke(m, pct);
            return true;
        } catch (Throwable t) {
            HookLog.log("seek: seek(" + pct + ") failed: " + t);
            return false;
        }
    }

    // ---------------------------------------------------------------------------------
    // 诊断：列出候选 IPlayerManager 的类名/时长/进度（排查用，正常时不输出）
    // ---------------------------------------------------------------------------------

    public static void diag(android.app.Activity act, Object panel) {
        StringBuilder sb = new StringBuilder("diag players:");
        try {
            ClassLoader cl = sHostCl;
            if (cl == null) {
                HookLog.log("diag players: no host classloader");
                return;
            }
            if (panel != null) {
                try {
                    Method gm = panel.getClass().getMethod("getPlayerManager");
                    gm.setAccessible(true);
                    sb.append(" panelPm=").append(probePm(gm.invoke(panel)));
                } catch (Throwable t) {
                    sb.append(" panelPm=ERR:").append(t);
                }
            }
            sb.append(" 13Xi=").append(probePm(loadCandidate(cl, KIND_13XI)));
            sb.append(" LJII=").append(probePm(loadCandidate(cl, KIND_LJII)));
            try {
                Class<?> k = Class.forName("X.0rSB", false, cl);
                Method f = k.getMethod("LIZ");
                f.setAccessible(true);
                sb.append(" 0rSB=").append(probePm(f.invoke(null)));
            } catch (Throwable t) {
                sb.append(" 0rSB=ERR:").append(t);
            }
        } catch (Throwable t) {
            sb.append(" ERR:").append(t);
        }
        HookLog.log(sb.toString());
    }

    private static String probePm(Object pm) {
        if (pm == null) return "null";
        String cn = pm.getClass().getName();
        String d;
        String p;
        try {
            Method gd = pm.getClass().getMethod("getDuration");
            gd.setAccessible(true);
            d = String.valueOf(gd.invoke(pm));
        } catch (Throwable t) {
            d = "ERR:" + t.getClass().getSimpleName();
        }
        try {
            Method gp = pm.getClass().getMethod("getCurrentPosition");
            gp.setAccessible(true);
            p = String.valueOf(gp.invoke(pm));
        } catch (Throwable t) {
            p = "ERR:" + t.getClass().getSimpleName();
        }
        return cn + "{dur=" + d + ",pos=" + p + "}";
    }
}
