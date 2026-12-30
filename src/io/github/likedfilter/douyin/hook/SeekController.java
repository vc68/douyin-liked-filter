package io.github.likedfilter.douyin.hook;

import java.lang.reflect.Method;

/**
 * 播放控制访问层（抖音 33.5.0）。
 *
 * 静态分析结论（详见 docs/DOUYIN_33.5.0_REVERSE_NOTES.md 第 9 节）：
 *   DPlayerFeedUtilsKt.LJII() / X.13Xi.LIZJ()  ->  IPlayerManager（主 Feed 播放管理器单例）
 *   IPlayerManager.getCurrentPosition()  -> long，当前播放位置（毫秒）
 *   IPlayerManager.getDuration()         -> long，视频总时长（毫秒；未就绪时 BasePlayer 返回兜底值 1073741823）
 *   IPlayerManager.seek(float)           -> 参数是百分比 0..100（抖音自带进度条拖动走的就是它）
 *   IPlayerManager.isPrepared() / isPlaying()
 *
 * 模块类由 LSPosed 的模块 ClassLoader 加载，看不到宿主类，所以必须用 HookEntry 传入的宿主 ClassLoader 反射加载。
 */
public final class SeekController {

    /** BasePlayer.getDuration() 在底层播放器为空时的兜底值（0x3FFFFFFF 附近），视为无效时长 */
    private static final long INVALID_DURATION = 0x3FFFFFF0L;

    private static ClassLoader sHostCl;
    private static volatile Object sManager;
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

    /** 取主 Feed 的 IPlayerManager（缓存）；拿不到返回 null */
    public static synchronized Object manager() {
        Object m = sManager;
        if (m != null) return m;
        ClassLoader cl = sHostCl;
        if (cl == null) return null;
        Object pm = null;
        Throwable err = null;
        try {
            Class<?> k = Class.forName("com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt", false, cl);
            Method f = k.getMethod("LJII");
            f.setAccessible(true);
            pm = f.invoke(null);
        } catch (Throwable t) {
            err = t;
        }
        if (pm == null) {
            try {
                Class<?> k = Class.forName("X.13Xi", false, cl);
                Method f = k.getMethod("LIZJ");
                f.setAccessible(true);
                pm = f.invoke(null);
            } catch (Throwable t) {
                if (err == null) err = t;
            }
        }
        if (pm != null) {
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
                sGetPosition = gp;
                sGetDuration = gd;
                sSeek = sk;
                sIsPrepared = ip;
                try {
                    Method gw = c.getMethod("getVideoWidth");
                    Method gh = c.getMethod("getVideoHeight");
                    setAccessible(gw);
                    setAccessible(gh);
                    sGetVideoWidth = gw;
                    sGetVideoHeight = gh;
                } catch (Throwable ignored) {
                }
                sManager = pm;
                HookLog.log("seek: player manager ready: " + c.getName());
                return pm;
            } catch (Throwable t) {
                err = t;
            }
        }
        if (!sLoggedLookupFail) {
            sLoggedLookupFail = true;
            HookLog.log("seek: player manager unavailable: " + err);
        }
        return null;
    }

    private static void setAccessible(Method m) {
        try {
            m.setAccessible(true);
        } catch (Throwable ignored) {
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

    /** 有效时长（毫秒）；未就绪/兜底值返回 -1 */
    public static long validDuration() {
        long d = duration();
        if (d <= 0L || d >= INVALID_DURATION) return -1L;
        return d;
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
}
