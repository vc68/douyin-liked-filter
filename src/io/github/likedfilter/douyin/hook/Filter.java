package io.github.likedfilter.douyin.hook;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 通用的“已点赞视频”过滤：不依赖混淆后的具体模型类名/字段名，
 * 只依赖宿主里的 Aweme 类（com.ss.android.ugc.aweme.feed.model.Aweme）
 * 及其 getUserDigg()（user_digged == 1 表示已点赞）。
 *
 * 对任意响应体对象（含嵌套容器）：
 *  - 找到元素为 Aweme 的 List -> 原地删除已点赞的 Aweme；
 *  - 找到元素为“包装对象”（内部持有 Aweme 字段，如 SearchMixFeed.aweme、ChallengeMixFeed.b）的 List
 *    -> 删除其 Aweme 已点赞的元素。
 */
public final class Filter {

    public static final String AWEME_CLASS = "com.ss.android.ugc.aweme.feed.model.Aweme";
    private static final Object NONE = new Object();

    private static final ConcurrentHashMap<Class<?>, Boolean> AWEME_CACHE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class<?>, Field[]> FIELD_CACHE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class<?>, Object> AWEME_FIELD_CACHE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class<?>, Method> DIGG_METHOD_CACHE = new ConcurrentHashMap<>();
    private static final Method MISSING_METHOD;

    static {
        Method m;
        try {
            m = Filter.class.getDeclaredMethod("noop");
        } catch (Throwable t) {
            m = null;
        }
        MISSING_METHOD = m;
    }

    private Filter() {
    }

    @SuppressWarnings("unused")
    private static void noop() {
    }

    /** 判断类是否为 Aweme 或其子类 */
    public static boolean isAwemeClass(Class<?> c) {
        if (c == null) return false;
        Boolean b = AWEME_CACHE.get(c);
        if (b != null) return b;
        boolean r = false;
        for (Class<?> k = c; k != null && k != Object.class; k = k.getSuperclass()) {
            if (AWEME_CLASS.equals(k.getName())) {
                r = true;
                break;
            }
        }
        AWEME_CACHE.put(c, r);
        return r;
    }

    private static boolean isAppClass(Class<?> c) {
        if (c == null || c.isArray() || c.isPrimitive() || c.isInterface()) return false;
        String n = c.getName();
        if (n.startsWith("java.") || n.startsWith("javax.") || n.startsWith("android.")
                || n.startsWith("androidx.") || n.startsWith("kotlin.") || n.startsWith("kotlinx.")
                || n.startsWith("dalvik.") || n.startsWith("org.json.") || n.startsWith("com.google.")) {
            return false;
        }
        return true;
    }

    private static Field[] fieldsOf(Class<?> c) {
        Field[] fs = FIELD_CACHE.get(c);
        if (fs != null) return fs;
        List<Field> out = new ArrayList<>();
        for (Class<?> k = c; k != null && k != Object.class; k = k.getSuperclass()) {
            String n = k.getName();
            if (n.startsWith("java.") || n.startsWith("javax.") || n.startsWith("android.")
                    || n.startsWith("androidx.") || n.startsWith("kotlin.") || n.startsWith("dalvik.")) {
                break;
            }
            Field[] declared;
            try {
                declared = k.getDeclaredFields();
            } catch (Throwable t) {
                continue;
            }
            for (Field f : declared) {
                if (Modifier.isStatic(f.getModifiers())) continue;
                if (f.isSynthetic()) continue;
                try {
                    f.setAccessible(true);
                    out.add(f);
                } catch (Throwable ignored) {
                }
            }
        }
        fs = out.toArray(new Field[0]);
        FIELD_CACHE.put(c, fs);
        return fs;
    }

    /** 包装对象里直接持有的 Aweme 字段（缓存，找不到返回 null） */
    private static Field awemeFieldOf(Class<?> c) {
        Object o = AWEME_FIELD_CACHE.get(c);
        if (o != null) return o == NONE ? null : (Field) o;
        Field found = null;
        for (Field f : fieldsOf(c)) {
            if (isAwemeClass(f.getType())) {
                found = f;
                break;
            }
        }
        AWEME_FIELD_CACHE.put(c, found == null ? NONE : found);
        return found;
    }

    /** 是否已点赞：user_digged / userDigg == 1（回退：isLike()） */
    public static boolean isLiked(Object aweme) {
        if (aweme == null) return false;
        Class<?> c = aweme.getClass();
        Method m = DIGG_METHOD_CACHE.get(c);
        if (m == null) {
            try {
                m = c.getMethod("getUserDigg");
            } catch (Throwable t) {
                m = MISSING_METHOD;
            }
            if (m != null) DIGG_METHOD_CACHE.put(c, m);
        }
        if (m != null && m != MISSING_METHOD) {
            try {
                Object v = m.invoke(aweme);
                if (v instanceof Number) return ((Number) v).intValue() == 1;
            } catch (Throwable ignored) {
            }
        }
        for (Field f : fieldsOf(c)) {
            if ("userDigg".equals(f.getName())) {
                try {
                    Object v = f.get(aweme);
                    if (v instanceof Number) return ((Number) v).intValue() == 1;
                } catch (Throwable ignored) {
                }
            }
        }
        try {
            Method il = c.getMethod("isLike");
            Object v = il.invoke(aweme);
            if (v instanceof Boolean) return ((Boolean) v).booleanValue();
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** 从响应里取出 URL（com.bytedance.retrofit2.client.Response#getUrl / 字段 url） */
    public static String urlOf(Object response) {
        if (response == null) return null;
        try {
            Method m = response.getClass().getMethod("getUrl");
            Object v = m.invoke(response);
            if (v instanceof String) return (String) v;
        } catch (Throwable ignored) {
        }
        for (Field f : fieldsOf(response.getClass())) {
            if ("url".equals(f.getName())) {
                try {
                    Object v = f.get(response);
                    if (v instanceof String) return (String) v;
                } catch (Throwable ignored) {
                }
            }
        }
        return null;
    }

    /** URL -> 场景：topic / search / music；不在白名单返回 null（已点赞列表等不会命中） */
    public static String sceneOf(String url) {
        if (url == null) return null;
        int q = url.indexOf('?');
        String p = q >= 0 ? url.substring(0, q) : url;
        if (p.contains("/aweme/v1/challenge/aweme/")
                || p.contains("/aweme/v1/challenge/fresh/aweme/")) {
            return "topic";
        }
        if (p.contains("/aweme/v1/music/aweme/")
                || p.contains("/aweme/v1/music/fresh/aweme/")
                || p.contains("/aweme/v1/music/collection/feed/")) {
            return "music";
        }
        if (p.contains("/aweme/v1/search/")
                || p.contains("/aweme/v2/search/")
                || p.contains("/aweme/v1/general/search/")
                || p.contains("/aweme/v2/general/search/")
                || p.contains("/aweme/v1/general/inner/search/")
                || p.contains("/aweme/v2/general/inner/search/")) {
            return "search";
        }
        return null;
    }

    public static String pathOf(String url) {
        if (url == null) return "";
        int q = url.indexOf('?');
        return q >= 0 ? url.substring(0, q) : url;
    }

    private static final Set<String> DESCRIBED = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    private static Field findField(Class<?> c, String name) {
        for (Field f : fieldsOf(c)) {
            if (name.equals(f.getName())) return f;
        }
        return null;
    }

    private static String describeAwemeInside(Object d) {
        if (d == null) return " data=null";
        StringBuilder sb = new StringBuilder();
        Field af = awemeFieldOf(d.getClass());
        if (af == null) {
            sb.append(" awemeField=NONE fields=[");
            int n = 0;
            for (Field f : fieldsOf(d.getClass())) {
                if (n++ >= 10) break;
                try {
                    Object v = f.get(d);
                    if (v == null) continue;
                    sb.append(f.getName()).append(':').append(v instanceof List ? "List" + ((List<?>) v).size() : v.getClass().getSimpleName()).append(' ');
                } catch (Throwable ignored) {
                }
            }
            sb.append(']');
            return sb.toString();
        }
        try {
            Object aw = af.get(d);
            sb.append(" awemeField=").append(af.getName()).append(" aweme=").append(aw == null ? "null" : aw.getClass().getSimpleName());
            if (aw != null) {
                sb.append(" liked=").append(isLiked(aw));
                try {
                    Method m = aw.getClass().getMethod("getUserDigg");
                    sb.append(" userDigg=").append(m.invoke(aw));
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable t) {
            sb.append(" awemeErr=").append(t);
        }
        return sb.toString();
    }

    private static void describeNode(Object node, int depth, int maxDepth, StringBuilder sb) {
        if (node == null) { sb.append("null"); return; }
        sb.append(node.getClass().getSimpleName());
        try {
            Object lt = findField(node.getClass(), "layoutType") != null ? findField(node.getClass(), "layoutType").get(node) : null;
            Object did = findField(node.getClass(), "dataId") != null ? findField(node.getClass(), "dataId").get(node) : null;
            sb.append("{layout=").append(lt).append(",dataId=").append(did);
            Object item = findField(node.getClass(), "businessDataItem") != null ? findField(node.getClass(), "businessDataItem").get(node) : null;
            if (item != null) {
                Object d = findField(item.getClass(), "data") != null ? findField(item.getClass(), "data").get(item) : null;
                sb.append(",data=").append(d == null ? "null" : d.getClass().getSimpleName());
                if (d != null) sb.append(describeAwemeInside(d));
            }
            Object chv = findField(node.getClass(), "children") != null ? findField(node.getClass(), "children").get(node) : null;
            if (chv instanceof List) {
                List<?> cl = (List<?>) chv;
                sb.append(",children=").append(cl.size());
                if (depth < maxDepth) {
                    int n = Math.min(cl.size(), 3);
                    for (int i = 0; i < n; i++) {
                        sb.append(" [" + i + "]");
                        describeNode(cl.get(i), depth + 1, maxDepth, sb);
                    }
                }
            }
            sb.append('}');
        } catch (Throwable t) {
            sb.append("{err:").append(t).append('}');
        }
    }

    /** 调试用：每个 chunk 类只描述一次结构，写入日志 */
    public static void describeChunkOnce(Object chunk) {
        if (chunk == null) return;
        try {
            Object bdv0 = findField(chunk.getClass(), "businessData") != null ? findField(chunk.getClass(), "businessData").get(chunk) : null;
            String shape = "?";
            if (bdv0 instanceof List) {
                List<?> l0 = (List<?>) bdv0;
                shape = "n" + l0.size();
                if (!l0.isEmpty() && l0.get(0) != null) {
                    Object it0 = l0.get(0);
                    Object t0 = findField(it0.getClass(), "type") != null ? findField(it0.getClass(), "type").get(it0) : null;
                    Object d0 = findField(it0.getClass(), "data") != null ? findField(it0.getClass(), "data").get(it0) : null;
                    shape += ":t" + t0 + ":" + (d0 == null ? "null" : d0.getClass().getSimpleName());
                }
            }
            String key = "chunk:" + chunk.getClass().getName() + ":" + shape;
            if (!DESCRIBED.add(key) || DESCRIBED.size() > 14) return;
            StringBuilder sb = new StringBuilder("chunk structure ").append(key).append(" => ");
            Object bdv = bdv0;
            sb.append("businessData=");
            if (bdv instanceof List) {
                List<?> l = (List<?>) bdv;
                sb.append(l.size()).append(" items");
                int n = Math.min(l.size(), 6);
                for (int i = 0; i < n; i++) {
                    Object it = l.get(i);
                    sb.append(" | #").append(i).append(' ');
                    if (it == null) { sb.append("null"); continue; }
                    sb.append(it.getClass().getSimpleName());
                    sb.append(" dataId=").append(getFieldValue(it, "dataId"));
                    Object t = findField(it.getClass(), "type") != null ? findField(it.getClass(), "type").get(it) : null;
                    Object d = findField(it.getClass(), "data") != null ? findField(it.getClass(), "data").get(it) : null;
                    sb.append(" type=").append(t).append(" data=").append(d == null ? "null" : d.getClass().getName());
                    if (d != null) sb.append(describeAwemeInside(d));
                }
            } else {
                sb.append(String.valueOf(bdv));
            }
            Object st = findField(chunk.getClass(), "struct") != null ? findField(chunk.getClass(), "struct").get(chunk) : null;
            sb.append(" || struct=");
            describeNode(st, 0, 2, sb);
            HookLog.log(sb.toString());
        } catch (Throwable t) {
            HookLog.log("describeChunk error: " + t);
        }
    }

    private static Object getFieldValue(Object obj, String name) {
        if (obj == null) return null;
        Field f = findField(obj.getClass(), name);
        if (f == null) return null;
        try {
            return f.get(obj);
        } catch (Throwable t) {
            return null;
        }
    }

    private static String strOf(Object o) {
        return o instanceof String ? (String) o : null;
    }

    /** 在对象图里找一个 Aweme（先看直接字段，再按深度递归） */
    private static Object awemeInside(Object obj, int depth, int maxDepth, IdentityHashMap<Object, Boolean> seen) {
        if (obj == null || depth > maxDepth) return null;
        Class<?> c = obj.getClass();
        if (isAwemeClass(c)) return obj;
        if (obj instanceof List) {
            List<?> l = (List<?>) obj;
            for (int i = 0; i < l.size() && i < 40; i++) {
                Object r = awemeInside(l.get(i), depth + 1, maxDepth, seen);
                if (r != null) return r;
            }
            return null;
        }
        if (!isAppClass(c)) return null;
        if (seen.containsKey(obj)) return null;
        seen.put(obj, Boolean.TRUE);
        for (Field f : fieldsOf(c)) {
            Object v;
            try {
                v = f.get(obj);
            } catch (Throwable t) {
                continue;
            }
            if (v == null) continue;
            if (isAwemeClass(v.getClass())) return v;
            if (v instanceof List || isAppClass(v.getClass())) {
                Object r = awemeInside(v, depth + 1, maxDepth, seen);
                if (r != null) return r;
            }
        }
        return null;
    }

    private static void pruneChildren(Object node, Set<String> removedIds) {
        if (node == null) return;
        Field chF = findField(node.getClass(), "children");
        if (chF == null) return;
        Object chv;
        try {
            chv = chF.get(node);
        } catch (Throwable t) {
            return;
        }
        if (!(chv instanceof List)) return;
        List<?> ch = (List<?>) chv;
        for (int i = ch.size() - 1; i >= 0; i--) {
            Object child;
            try {
                child = ch.get(i);
            } catch (Throwable t) {
                break;
            }
            if (child == null) continue;
            String did = strOf(getFieldValue(child, "dataId"));
            if (did != null && removedIds.contains(did)) {
                removeAt(ch, i);
            } else {
                pruneChildren(child, removedIds);
            }
        }
    }

    /**
     * 过滤搜索 cachalot 流式 chunk（FeedModel 子类，含 businessData / struct 字段）。
     * businessData 元素为 BusinessDataItem{dataId,type,data}，video 卡片的 data 是 SearchMixFeed（含 aweme）。
     * 树节点 struct.children[*] 通过 dataId 关联 businessData 项，所以两边同步删除。
     */
    public static int filterCachalot(Object chunk) {
        if (chunk == null) return 0;
        Field bdF = findField(chunk.getClass(), "businessData");
        if (bdF == null) return 0;
        Object bdv;
        try {
            bdv = bdF.get(chunk);
        } catch (Throwable t) {
            return 0;
        }
        if (!(bdv instanceof List)) return 0;
        List<?> bd = (List<?>) bdv;
        if (bd.isEmpty()) return 0;
        int removed = 0;
        Set<String> removedIds = new HashSet<>();
        for (int i = bd.size() - 1; i >= 0; i--) {
            Object item;
            try {
                item = bd.get(i);
            } catch (Throwable t) {
                break;
            }
            if (item == null) continue;
            Object data = getFieldValue(item, "data");
            if (data == null) continue;
            Object aw = awemeInside(data, 0, 3, new IdentityHashMap<Object, Boolean>());
            if (aw != null && isLiked(aw)) {
                String id = strOf(getFieldValue(item, "dataId"));
                if (removeAt(bd, i)) {
                    removed++;
                    if (id != null && id.length() > 0) removedIds.add(id);
                }
            }
        }
        if (removed > 0) {
            Object root = getFieldValue(chunk, "struct");
            if (root != null) pruneChildren(root, removedIds);
        }
        return removed;
    }

    /**
     * 过滤响应体对象（原地修改）。返回被移除的视频条数。
     */
    public static int filterBody(Object body, String scene) {
        if (body == null) return 0;
        if (body instanceof List) return filterList((List<?>) body, scene);
        if (isAwemeClass(body.getClass())) return 0;
        if (!isAppClass(body.getClass())) return 0;
        return filterContainer(body, scene, 0);
    }

    private static int filterContainer(Object obj, String scene, int depth) {
        if (obj == null || depth > 2) return 0;
        Class<?> c = obj.getClass();
        if (isAwemeClass(c) || !isAppClass(c)) return 0;
        int removed = 0;
        for (Field f : fieldsOf(c)) {
            Object v;
            try {
                v = f.get(obj);
            } catch (Throwable t) {
                continue;
            }
            if (v == null) continue;
            if (v instanceof List) {
                removed += filterList((List<?>) v, scene);
            } else if (!(v instanceof CharSequence) && !(v instanceof Number) && !(v instanceof Boolean)
                    && !(v instanceof Enum) && isAppClass(v.getClass()) && !isAwemeClass(v.getClass())) {
                removed += filterContainer(v, scene, depth + 1);
            }
        }
        return removed;
    }

    private static int filterList(List<?> list, String scene) {
        if (list == null || list.isEmpty()) return 0;
        int removed = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            Object e;
            try {
                e = list.get(i);
            } catch (Throwable t) {
                break;
            }
            if (e == null) continue;
            Class<?> ec = e.getClass();
            if (isAwemeClass(ec)) {
                if (isLiked(e) && removeAt(list, i)) removed++;
            } else if (!(e instanceof CharSequence) && !(e instanceof Number) && !(e instanceof Boolean)
                    && isAppClass(ec)) {
                Field af = awemeFieldOf(ec);
                if (af != null) {
                    Object aw;
                    try {
                        aw = af.get(e);
                    } catch (Throwable t) {
                        continue;
                    }
                    if (aw != null && isAwemeClass(aw.getClass()) && isLiked(aw) && removeAt(list, i)) {
                        removed++;
                    }
                }
            }
        }
        return removed;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static boolean removeAt(List list, int idx) {
        try {
            list.remove(idx);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }
}
