package io.github.likedfilter.douyin.hook;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import java.lang.reflect.Proxy;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class HookEntry implements IXposedHookLoadPackage {

    public static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private static volatile boolean sAppLogged = false;

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (lpparam == null || !TARGET_PKG.equals(lpparam.packageName)) return;
        final ClassLoader cl = lpparam.classLoader;
        HookLog.log("module loaded: pkg=" + lpparam.packageName + " proc=" + lpparam.processName);

        // 1. 获取 Application 上下文（用于读开关、写日志）
        try {
            XposedBridge.hookAllMethods(Application.class, "onCreate", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        if (param.thisObject instanceof Application) {
                            Context ctx = ((Application) param.thisObject).getApplicationContext();
                            if (ctx != null) {
                                HookConfig.setContext(ctx);
                                HookLog.init(ctx);
                                if (!sAppLogged) {
                                    sAppLogged = true;
                                    HookLog.log("application ready: " + ctx.getPackageName());
                                }
                            }
                        }
                    } catch (Throwable t) {
                        HookLog.log("app onCreate hook error: " + Log.getStackTraceString(t));
                    }
                }
            });
        } catch (Throwable t) {
            HookLog.log("hook Application.onCreate failed: " + t);
        }

        // 2. Retrofit 响应解析完成点：SsResponse.success(body, rawResponse)
        //    在这里可以同时拿到 URL 和已经解析好的响应模型，直接原地过滤。
        try {
            Class<?> ss = cl.loadClass("com.bytedance.retrofit2.SsResponse");
            XposedBridge.hookAllMethods(ss, "success", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        if (param.args == null || param.args.length != 2) return;
                        Object body = param.args[0];
                        Object resp = param.args[1];
                        if (body == null || resp == null) return;
                        String url = Filter.urlOf(resp);
                        if (HookConfig.debug() && url != null && url.toLowerCase().contains("search")) {
                            HookLog.log("seen url=" + Filter.pathOf(url) + " body=" + body.getClass().getName());
                        }
                        String scene = Filter.sceneOf(url);
                        if (scene == null) return;
                        if (!HookConfig.enabled(scene)) return;
                        int n = Filter.filterCachalot(body);
                        n += Filter.filterBody(body, scene);
                        if (n > 0) {
                            HookLog.log("filtered scene=" + scene + " removed=" + n
                                    + " body=" + body.getClass().getName() + " url=" + Filter.pathOf(url));
                        } else if (HookConfig.debug()) {
                            HookLog.log("scan scene=" + scene + " removed=0 body=" + body.getClass().getName()
                                    + " url=" + Filter.pathOf(url));
                        }
                    } catch (Throwable t) {
                        HookLog.log("SsResponse.success hook error: " + Log.getStackTraceString(t));
                    }
                }
            });
            HookLog.log("hooked SsResponse.success");
        } catch (Throwable t) {
            HookLog.log("hook SsResponse.success failed: " + Log.getStackTraceString(t));
        }

        // 3. 搜索流式接口：ChunkDataStream.subscribe(observer)，包装观察者过滤每个 chunk
        try {
            Class<?> cds = cl.loadClass("com.bytedance.android.chunkstreamprediction.network.ChunkDataStream");
            final Class<?> obs = cl.loadClass("com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver");
            XposedBridge.hookAllMethods(cds, "subscribe", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    try {
                        if (param.args == null || param.args.length != 1) return;
                        Object o = param.args[0];
                        if (o == null) return;
                        if (Proxy.isProxyClass(o.getClass())) return;
                        param.args[0] = Proxy.newProxyInstance(cl, new Class<?>[]{obs}, new ChunkObserverHandler(o));
                        if (HookConfig.debug()) HookLog.log("wrapped ChunkDataObserver: " + o.getClass().getName());
                    } catch (Throwable t) {
                        HookLog.log("subscribe hook error: " + Log.getStackTraceString(t));
                    }
                }
            });
            HookLog.log("hooked ChunkDataStream.subscribe");
        } catch (Throwable t) {
            HookLog.log("hook ChunkDataStream.subscribe failed (optional): " + t);
        }

        // 4. 快进 / 快退手势（双击左/右侧 ±5 秒、视频上水平拖动快速定位）
        try {
            SeekGestures.install(cl);
        } catch (Throwable t) {
            HookLog.log("install SeekGestures failed: " + Log.getStackTraceString(t));
        }
    }
}
