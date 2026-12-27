package com.ss.ugc.android.cachalot.core.model;

import X.C0NDD;
import X.C0NEG;
import X.InterfaceC23710NEa;
import Y.ARunnableS145S0100000_16;
import android.os.Looper;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCache;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_3;
import kotlin.jvm.internal.AFLambdaS376S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public final class FeedStructModel implements InterfaceC23710NEa {
    public transient BusinessDataItem businessDataItem;

    @SerializedName("children")
    public CopyOnWriteArrayList<FeedStructModel> children;

    @SerializedName("data_id")
    public String dataId;

    @Expose(deserialize = false, serialize = false)
    public transient Map<Object, ? extends Set<String>> dirtyFields;
    public transient DynamicPatch dynamicPatch;
    public transient Exception error;
    public transient FeedModel feedModel;

    @SerializedName("id")
    public String id;
    public transient Integer indexInFlatList;
    public transient Integer indexInParent;
    public transient boolean isNewAppended;
    public transient Object layoutHelper;

    @SerializedName("layout_info")
    public Map<String, String> layoutInfo;

    @SerializedName("layout_type")
    public Integer layoutType;
    public transient Integer leafCount;
    public LogPbBean logPbBean;
    public transient FeedStructModel parent;

    @SerializedName("render_id")
    public String renderId;
    public RenderInfoItem renderInfoItem;
    public transient C0NDD updateListener;

    @SerializedName("fp")
    public String fp = "";
    public final transient RenderCache.Store store = new RenderCache.Store();
    public final transient LinkedList<Triple<FeedStructModel, Boolean, Integer>> childrenEditQueue = new LinkedList<>();

    static {
        Covode.recordClassIndex(880118);
    }

    @Deprecated(message = "use layoutHelper()")
    public static /* synthetic */ void getLayoutHelper$annotations() {
    }

    public final BusinessDataItem getBusinessDataItem() {
        return this.businessDataItem;
    }

    public final CopyOnWriteArrayList<FeedStructModel> getChildren() {
        return this.children;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final Map<Object, Set<String>> getDirtyFields() {
        return this.dirtyFields;
    }

    public final DynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final Exception getError() {
        return this.error;
    }

    public final String getFp() {
        return this.fp;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getIndexInFlatList() {
        return this.indexInFlatList;
    }

    public final Integer getIndexInParent() {
        return this.indexInParent;
    }

    public final Object getLayoutHelper() {
        return this.layoutHelper;
    }

    public final Map<String, String> getLayoutInfo() {
        return this.layoutInfo;
    }

    public final Integer getLayoutType() {
        return this.layoutType;
    }

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public InterfaceC23710NEa getParent() {
        return this.parent;
    }

    public final String getRenderId() {
        return this.renderId;
    }

    public final RenderInfoItem getRenderInfoItem() {
        return this.renderInfoItem;
    }

    public final C0NDD getUpdateListener() {
        return this.updateListener;
    }

    public final boolean isNewAppended() {
        return this.isNewAppended;
    }

    public final RenderCache.Store store() {
        return this.store;
    }

    /* renamed from: getParent, reason: collision with other method in class */
    public final FeedStructModel m4getParent() {
        return this.parent;
    }

    public final boolean isLeafNode() {
        if (this.dataId != null) {
            return true;
        }
        return false;
    }

    public final boolean isLeafNodeNew() {
        if (this.renderId != null) {
            return true;
        }
        return false;
    }

    public final FeedModel getFeedModel() {
        FeedModel feedModel = this.feedModel;
        if (feedModel != null) {
            return feedModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        return null;
    }

    public final JsonObject getLog() {
        BusinessDataItem businessDataItem = this.businessDataItem;
        if (businessDataItem != null) {
            return businessDataItem.getLog();
        }
        return null;
    }

    public final Integer getLeafCount() {
        if (this.leafCount == null) {
            if (isLeafNode()) {
                this.leafCount = 1;
            } else {
                traverse(AFLambdaS360S0000000_3.get$arr$(437));
            }
        }
        return this.leafCount;
    }

    public final FeedStructModel copy() {
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.id = this.id;
        feedStructModel.layoutType = this.layoutType;
        feedStructModel.layoutInfo = this.layoutInfo;
        feedStructModel.children = this.children;
        feedStructModel.dataId = this.dataId;
        feedStructModel.renderId = this.renderId;
        feedStructModel.fp = this.fp;
        feedStructModel.logPbBean = this.logPbBean;
        feedStructModel.parent = this.parent;
        feedStructModel.setFeedModel(getFeedModel());
        feedStructModel.renderInfoItem = this.renderInfoItem;
        feedStructModel.businessDataItem = this.businessDataItem;
        feedStructModel.indexInParent = this.indexInParent;
        return feedStructModel;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0NEB] */
    public final float getContainerGap() {
        float computedGap = computedGap(this.layoutInfo);
        ?? r2 = new Object() { // from class: X.0NEB
            public int LIZ = 50;

            static {
                Covode.recordClassIndex(879791);
            }

            public final boolean LIZ() {
                int i = this.LIZ;
                if (i > 0) {
                    this.LIZ = i - 1;
                    return true;
                }
                return false;
            }
        };
        for (FeedStructModel feedStructModel = this.parent; r2.LIZ() && feedStructModel != null && feedStructModel.parent != null; feedStructModel = feedStructModel.parent) {
        }
        return computedGap + computedGap(this.layoutInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void performInsertOrDeleteOp() {
        while (!this.childrenEditQueue.isEmpty()) {
            Triple<FeedStructModel, Boolean, Integer> pollFirst = this.childrenEditQueue.pollFirst();
            if (pollFirst != null) {
                if (((Boolean) pollFirst.getSecond()).booleanValue()) {
                    Object first = pollFirst.getFirst();
                    if (first != null) {
                        if (((Number) pollFirst.getThird()).intValue() == Integer.MIN_VALUE) {
                            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = this.children;
                            if (copyOnWriteArrayList != 0) {
                                copyOnWriteArrayList.add(first);
                            }
                        } else {
                            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList2 = this.children;
                            if (copyOnWriteArrayList2 != 0) {
                                copyOnWriteArrayList2.add(((Number) pollFirst.getThird()).intValue(), first);
                            }
                        }
                    }
                } else if (((Number) pollFirst.getThird()).intValue() == Integer.MIN_VALUE) {
                    CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList3 = this.children;
                    if (copyOnWriteArrayList3 != null) {
                        copyOnWriteArrayList3.remove(pollFirst.getFirst());
                    }
                } else {
                    CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList4 = this.children;
                    if (copyOnWriteArrayList4 != null) {
                        copyOnWriteArrayList4.remove(((Number) pollFirst.getThird()).intValue());
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedStructModel(id=");
        sb.append(this.id);
        sb.append(", layoutType=");
        sb.append(this.layoutType);
        sb.append(", layoutInfo=");
        sb.append(this.layoutInfo);
        sb.append(", dataId=");
        sb.append(this.dataId);
        sb.append(", renderId=");
        sb.append(this.renderId);
        sb.append(", log=");
        sb.append(getLog());
        sb.append(", logPbBean=");
        sb.append(this.logPbBean);
        sb.append(", businessDataItem=");
        sb.append(this.businessDataItem);
        sb.append(", renderInfoItem=");
        sb.append(this.renderInfoItem);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBusinessDataItem(BusinessDataItem businessDataItem) {
        this.businessDataItem = businessDataItem;
    }

    public final void setChildren(CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList) {
        this.children = copyOnWriteArrayList;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setDirtyFields(Map<Object, ? extends Set<String>> map) {
        this.dirtyFields = map;
    }

    public final void setDynamicPatch(DynamicPatch dynamicPatch) {
        this.dynamicPatch = dynamicPatch;
    }

    public final void setError(Exception exc) {
        this.error = exc;
    }

    public final void setFp(String str) {
        this.fp = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setIndexInFlatList(Integer num) {
        this.indexInFlatList = num;
    }

    public final void setIndexInParent(Integer num) {
        this.indexInParent = num;
    }

    public final void setLayoutHelper(Object obj) {
        this.layoutHelper = obj;
    }

    public final void setLayoutInfo(Map<String, String> map) {
        this.layoutInfo = map;
    }

    public final void setLayoutType(Integer num) {
        this.layoutType = num;
    }

    public final void setLeafCount(Integer num) {
        this.leafCount = num;
    }

    public final void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public final void setNewAppended(boolean z) {
        this.isNewAppended = z;
    }

    public final void setParent(FeedStructModel feedStructModel) {
        this.parent = feedStructModel;
    }

    public final void setRenderId(String str) {
        this.renderId = str;
    }

    public final void setRenderInfoItem(RenderInfoItem renderInfoItem) {
        this.renderInfoItem = renderInfoItem;
    }

    public final void setUpdateListener(C0NDD c0ndd) {
        this.updateListener = c0ndd;
    }

    public final void removeSelf(boolean z) {
        FeedStructModel feedStructModel = this.parent;
        if (feedStructModel != null) {
            feedStructModel.removeChild(this, z);
        }
    }

    public final void setFeedModel(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "<set-?>");
        this.feedModel = feedModel;
    }

    public final List<FeedStructModel> dfs(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        return depthFirstSearch(this, AFLambdaS376S0000000_16.get$arr$(79), function1);
    }

    private final float computedGap(Map<String, String> map) {
        float f;
        float f2;
        Float floatOrNull;
        Float floatOrNull2;
        Float floatOrNull3;
        float f3 = 0.0f;
        if (map == null) {
            return 0.0f;
        }
        String str = map.get("padding_start");
        if (str != null && (floatOrNull3 = StringsKt.toFloatOrNull(str)) != null) {
            float floatValue = floatOrNull3.floatValue();
            int i = C0NEG.LIZ;
            f = TypedValue.applyDimension(1, floatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            f = 0.0f;
        }
        float f4 = f + 0.0f;
        String str2 = map.get("padding_end");
        if (str2 != null && (floatOrNull2 = StringsKt.toFloatOrNull(str2)) != null) {
            float floatValue2 = floatOrNull2.floatValue();
            int i2 = C0NEG.LIZ;
            f2 = TypedValue.applyDimension(1, floatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            f2 = 0.0f;
        }
        float f5 = f4 + f2;
        String str3 = map.get("item_gap");
        if (str3 != null && (floatOrNull = StringsKt.toFloatOrNull(str3)) != null) {
            float floatValue3 = floatOrNull.floatValue();
            int i3 = C0NEG.LIZ;
            f3 = TypedValue.applyDimension(1, floatValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return f3 + f5;
    }

    private final void requestUpdate(boolean z) {
        if (this.childrenEditQueue.isEmpty()) {
            return;
        }
        FlatForceUpdateFix.LIZ.getClass();
        if (FlatForceUpdateFix.LIZ()) {
            if (z) {
                performInsertOrDeleteOp();
                FeedStructModel feedStructModel = this.parent;
                if (feedStructModel != null) {
                    feedStructModel.requestUpdate(true);
                    return;
                }
                return;
            }
        } else if (z) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                performInsertOrDeleteOp();
                return;
            }
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedStructModel_requestUpdate");
        transmitHandler.post(new ARunnableS145S0100000_16(this, 269));
    }

    public final boolean exist(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        while (true) {
            int i = 0;
            if (linkedList.isEmpty()) {
                return false;
            }
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (((Boolean) function1.invoke(feedStructModel)).booleanValue()) {
                    return true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i);
                        linkedList.offer(feedStructModel2);
                        i = i2;
                    }
                }
            }
        }
    }

    public final void traverse(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        int i = 0;
        boolean z = false;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (feedStructModel.isLeafNode()) {
                    i++;
                }
                if (!z && ((Boolean) function1.invoke(feedStructModel)).booleanValue()) {
                    z = true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i2);
                        linkedList.offer(feedStructModel2);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            this.leafCount = Integer.valueOf(i);
        }
    }

    public final void traverseLeafNode(Function1<? super FeedStructModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        int i = 0;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (feedStructModel.isLeafNodeNew()) {
                    i++;
                    function1.invoke(feedStructModel);
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i2);
                        linkedList.offer(feedStructModel2);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            this.leafCount = Integer.valueOf(i);
        }
    }

    public final void traverseNew(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        boolean z = false;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (!z && ((Boolean) function1.invoke(feedStructModel)).booleanValue()) {
                    z = true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i);
                        linkedList.offer(feedStructModel2);
                        i = i2;
                    }
                }
            }
        }
    }

    public final FeedStructModel copyTree(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "needCopy");
        FeedModel copy = getFeedModel().copy();
        copy.getFlatListHelper().LIZJ(getFeedModel().getFlatListHelper().LJFF());
        FeedStructModel copy2 = copy();
        copy2.children = new CopyOnWriteArrayList<>();
        copy2.setFeedModel(copy);
        copy.setStruct(copy2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(this, copy2);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this);
        while (!arrayDeque.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) arrayDeque.removeFirst();
            Object obj = linkedHashMap.get(feedStructModel);
            Intrinsics.checkNotNull(obj);
            FeedStructModel feedStructModel2 = (FeedStructModel) obj;
            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
            if (copyOnWriteArrayList != null) {
                Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    FeedStructModel next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "child");
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        FeedStructModel copy3 = next.copy();
                        copy3.children = new CopyOnWriteArrayList<>();
                        copy3.setFeedModel(copy);
                        CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList2 = feedStructModel2.children;
                        Intrinsics.checkNotNull(copyOnWriteArrayList2);
                        copyOnWriteArrayList2.add(copy3);
                        linkedHashMap.put(next, copy3);
                        arrayDeque.add(next);
                    }
                }
            }
        }
        return copy2;
    }

    @Override // X.InterfaceC23710NEa
    public void removeChild(InterfaceC23710NEa interfaceC23710NEa, boolean z) {
        Intrinsics.checkNotNullParameter(interfaceC23710NEa, "node");
        if (this.children == null) {
            return;
        }
        this.childrenEditQueue.add(new Triple<>(interfaceC23710NEa, Boolean.FALSE, Integer.MIN_VALUE));
        requestUpdate(z);
    }

    public void addChild(InterfaceC23710NEa interfaceC23710NEa, int i, boolean z) {
        Intrinsics.checkNotNullParameter(interfaceC23710NEa, "node");
        if (this.children == null) {
            return;
        }
        this.childrenEditQueue.add(new Triple<>(interfaceC23710NEa, Boolean.TRUE, Integer.valueOf(i)));
        requestUpdate(z);
    }

    public final <T> List<T> depthFirstSearch(T t, Function1<? super T, ? extends List<? extends T>> function1, Function1<? super T, Boolean> function12) {
        Intrinsics.checkNotNullParameter(function1, "neighbors");
        Intrinsics.checkNotNullParameter(function12, "receiver");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(t);
        ArrayList arrayList = new ArrayList();
        while (!arrayDeque.isEmpty()) {
            Object pop = arrayDeque.pop();
            if (!linkedHashSet.contains(pop)) {
                if (((Boolean) function12.invoke(pop)).booleanValue()) {
                    break;
                }
                linkedHashSet.add(pop);
                arrayList.add(pop);
                Iterator<T> it = ((Iterable) function1.invoke(pop)).iterator();
                while (it.hasNext()) {
                    arrayDeque.push(it.next());
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void removeSelf$default(FeedStructModel feedStructModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        feedStructModel.removeSelf(z);
    }

    public static /* synthetic */ void requestUpdate$default(FeedStructModel feedStructModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        feedStructModel.requestUpdate(z);
    }
}
