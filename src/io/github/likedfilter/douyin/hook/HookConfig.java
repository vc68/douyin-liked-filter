package io.github.likedfilter.douyin.hook;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;

import java.lang.reflect.Method;

/**
 * 从模块 App 的 ContentProvider 读取开关配置（带 ~800ms 缓存）。
 * 读取失败时保留上一次已知值（默认全开）。
 */
public final class HookConfig {
    public static final String AUTHORITY = "io.github.likedfilter.douyin.config";
    private static final Uri URI = Uri.parse("content://" + AUTHORITY);
    private static final long TTL_MS = 800L;

    private static volatile Context sCtx;
    private static volatile long sLastRead = -TTL_MS - 1000L;
    private static volatile boolean sMaster = true;
    private static volatile boolean sTopic = true;
    private static volatile boolean sSearch = true;
    private static volatile boolean sMusic = true;
    private static volatile boolean sDebug = false;
    private static volatile boolean sSeekMaster = true;
    private static volatile boolean sSeekDouble = true;
    private static volatile boolean sSeekDrag = true;
    private static volatile boolean sReadFailLogged = false;

    private HookConfig() {
    }

    static void setContext(Context ctx) {
        sCtx = ctx;
    }

    public static boolean debug() {
        return sDebug;
    }

    private static Context currentApp() {
        Context c = sCtx;
        if (c != null) return c;
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Method m = at.getDeclaredMethod("currentApplication");
            m.setAccessible(true);
            Object app = m.invoke(null);
            if (app instanceof Context) {
                c = (Context) app;
                sCtx = c;
                HookLog.init(c);
                return c;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static boolean enabled(String scene) {
        ensureFresh();
        if (!sMaster) return false;
        if ("topic".equals(scene)) return sTopic;
        if ("search".equals(scene)) return sSearch;
        if ("music".equals(scene)) return sMusic;
        return false;
    }

    /** 双击左/右侧快退/快进 5 秒 */
    public static boolean seekDoubleEnabled() {
        ensureFresh();
        return sSeekMaster && sSeekDouble;
    }

    /** 在视频上水平拖动快速定位 */
    public static boolean seekDragEnabled() {
        ensureFresh();
        return sSeekMaster && sSeekDrag;
    }

    private static void ensureFresh() {
        Context ctx = currentApp();
        if (ctx == null) return; // 应用上下文还没就绪：按默认全开
        long now = SystemClock.elapsedRealtime();
        if (now - sLastRead > TTL_MS) refresh(ctx, now);
    }

    private static synchronized void refresh(Context ctx, long now) {
        if (now - sLastRead <= TTL_MS) return;
        sLastRead = now;
        try {
            ContentResolver cr = ctx.getContentResolver();
            Bundle b = cr.call(URI, "get_config", null, null);
            if (b != null) {
                sMaster = b.getBoolean("master", true);
                sTopic = b.getBoolean("topic", true);
                sSearch = b.getBoolean("search", true);
                sMusic = b.getBoolean("music", true);
                sDebug = b.getBoolean("debug", false);
                sSeekMaster = b.getBoolean("seek_master", true);
                sSeekDouble = b.getBoolean("seek_double", true);
                sSeekDrag = b.getBoolean("seek_drag", true);
            }
        } catch (Throwable t) {
            if (!sReadFailLogged) {
                sReadFailLogged = true;
                HookLog.log("config provider unavailable, using defaults: " + t);
            }
        }
    }
}
