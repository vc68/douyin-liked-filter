package io.github.likedfilter.douyin.hook;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * 包装搜索流式接口的 ChunkDataObserver：
 * 每个 chunk（SearchMixFeedList）在交给宿主观察者前先过滤已点赞视频。
 */
public class ChunkObserverHandler implements InvocationHandler {

    private final Object target;

    public ChunkObserverHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        try {
            if ("onNext".equals(method.getName()) && args != null && args.length == 1 && args[0] != null) {
                Object chunk = args[0];
                try {
                    if (HookConfig.debug()) Filter.describeChunkOnce(chunk);
                    if (!Filter.isAwemeClass(chunk.getClass()) && HookConfig.enabled("search")) {
                        int n = Filter.filterCachalot(chunk);
                        if (n == 0) n = Filter.filterBody(chunk, "search");
                        if (n > 0) {
                            HookLog.log("filtered scene=search(chunk) removed=" + n
                                    + " chunk=" + chunk.getClass().getName());
                        } else if (HookConfig.debug()) {
                            HookLog.log("scan scene=search(chunk) removed=0 chunk=" + chunk.getClass().getName());
                        }
                    }
                } catch (Throwable t) {
                    HookLog.log("chunk filter error: " + t);
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            return method.invoke(target, args);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
