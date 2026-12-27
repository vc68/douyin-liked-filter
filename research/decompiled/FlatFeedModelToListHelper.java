package com.ss.ugc.android.cachalot.core.model;

import X.0nS3;
import X.C0ND4;
import X.C0NDD;
import X.C0NE9;
import X.C0NEA;
import X.C0NEH;
import X.InterfaceC17790MwK;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutHelper;
import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.exception.FlatDataException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS308S0000000_6;
import kotlin.jvm.internal.ALambdaS101S1000000_3;
import kotlin.jvm.internal.ALambdaS114S1000000_16;
import kotlin.jvm.internal.ALambdaS576S0200000_3;
import kotlin.jvm.internal.ALambdaS852S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public final class FlatFeedModelToListHelper implements C0NDD, InterfaceC17790MwK, TreeEditApi {
    public final FeedModel a;
    public final Lazy b;
    public boolean c;
    public GeneralFeedContainerCore d;
    public boolean e;
    public C0NEA f;
    public LayoutHelper g;
    public Integer h;
    public boolean i;
    public Map<String, BusinessDataItem> j;
    public Map<String, RenderInfoItem> k;
    public final List<FeedStructModel> l;
    public boolean m;
    public volatile List<FeedStructModel> n;

    static {
        Covode.recordClassIndex(880122);
    }

    @Override // X.InterfaceC17790MwK
    public final boolean LJFF() {
        return this.i;
    }

    public final List<FeedStructModel> LJIIJ() {
        return this.l;
    }

    public final Map<String, BusinessDataItem> LJIIIZ() {
        if (this.j.isEmpty()) {
            Map<String, BusinessDataItem> map = this.j;
            CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it = businessData.iterator();
                while (it.hasNext()) {
                    BusinessDataItem next = it.next();
                    String dataId = next.getDataId();
                    if (!TextUtils.isEmpty(dataId)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateDataMap, put data, dataId: ");
                        sb.append(dataId);
                        sb.append(", ");
                        sb.append(System.identityHashCode(next));
                        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(dataId);
                        map.put(dataId, next);
                    }
                }
            }
        }
        return this.j;
    }

    public final Map<String, RenderInfoItem> LJIIL() {
        if (this.k.isEmpty()) {
            Map<String, RenderInfoItem> map = this.k;
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = this.a.getRenderInfo();
            if (renderInfo != null) {
                Iterator<RenderInfoItem> it = renderInfo.iterator();
                while (it.hasNext()) {
                    RenderInfoItem next = it.next();
                    String str = next.LIZ;
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateRenderInfoMap, put renderInfo, renderId: ");
                        sb.append(str);
                        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(str);
                        map.put(str, next);
                    }
                }
            }
        }
        return this.k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.alibaba.android.vlayout.LayoutHelper> LJIIJJI() {
        /*
            r7 = this;
            java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r0 = r7.n
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r0.iterator()
            r5 = 0
            r2 = r5
        Ld:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r4 = r6.next()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
            com.alibaba.android.vlayout.LayoutHelper r0 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJII(r4)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L92
            com.alibaba.android.vlayout.LayoutHelper r2 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJII(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r0 = r2 instanceof X.0IFI
            if (r0 == 0) goto L6a
            boolean r0 = com.alibaba.android.vlayout.settings.StickySupportItemGapSettings.isOpen()
            if (r0 == 0) goto L7f
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r4.m4getParent()
            if (r0 == 0) goto L54
            java.util.Map r0 = r0.getLayoutInfo()
            if (r0 == 0) goto L54
            r1 = r2
            X.0IFI r1 = (X.0IFI) r1
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r4.m4getParent()
            if (r0 == 0) goto L7d
            java.util.Map r0 = r0.getLayoutInfo()
        L4d:
            r1.LIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L6a
        L54:
            r1 = r2
            X.0IFI r1 = (X.0IFI) r1
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r4.m4getParent()
            if (r0 == 0) goto L7b
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.m4getParent()
            if (r0 == 0) goto L7b
            java.util.Map r0 = r0.getLayoutInfo()
        L67:
            r1.LIZ(r0)
        L6a:
            r3.add(r2)
            r0 = 0
            r2.setItemCount(r0)
        L71:
            int r0 = r2.getItemCount()
            int r0 = r0 + 1
            r2.setItemCount(r0)
            goto Ld
        L7b:
            r0 = r5
            goto L67
        L7d:
            r0 = r5
            goto L4d
        L7f:
            r1 = r2
            X.0IFI r1 = (X.0IFI) r1
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r4.m4getParent()
            if (r0 == 0) goto L90
            java.util.Map r0 = r0.getLayoutInfo()
        L8c:
            r1.LIZ(r0)
            goto L6a
        L90:
            r0 = r5
            goto L8c
        L92:
            if (r2 == 0) goto Ld
            goto L71
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper.LJIIJJI():java.util.List");
    }

    @Override // X.InterfaceC17790MwK
    public final List<FeedStructModel> LJI() {
        CopyOnWriteArrayList<FeedStructModel> children;
        CopyOnWriteArrayList<FeedStructModel> children2;
        int i;
        int i2;
        if (this.c || (!this.e && this.f != null)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flatList is dirty, reproduce it. shouldUpdate: ");
                sb.append(this.c);
                sb.append(", layoutTypeResolved: ");
                sb.append(this.e);
                0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("flatList is dirty, try flatList in async thread. shouldUpdate: ");
                sb2.append(this.c);
                sb2.append(", layoutTypeResolved: ");
                sb2.append(this.e);
                0nS3.LJIIIIZZ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2), new Throwable());
                FlatSkipAsyncFix.LIZ.getClass();
                if (FlatSkipAsyncFix.LIZ()) {
                    0nS3.LJIIIIZZ("FlatFeedModelToListHelper", "skip flatList()", (Throwable) null);
                    return this.n;
                }
                0nS3.LJIIIIZZ("FlatFeedModelToListHelper", "not skip flatList()", (Throwable) null);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("do flatList, feedModel: ");
            sb3.append(System.identityHashCode(this.a));
            sb3.append(", feedStructModel: ");
            sb3.append(System.identityHashCode(this.a.getStruct()));
            0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb3));
            0nS3.LIZ.getClass();
            FeedStructModel struct = this.a.getStruct();
            if (struct != null) {
                struct.setUpdateListener(this);
            }
            FeedStructModel struct2 = this.a.getStruct();
            if (struct2 != null) {
                struct2.setFeedModel(this.a);
            }
            ArrayList arrayList = new ArrayList();
            Integer num = this.h;
            if (num == null) {
                FeedStructModel struct3 = this.a.getStruct();
                if (struct3 != null) {
                    num = struct3.getLayoutType();
                } else {
                    num = null;
                }
            }
            if (this.f != null) {
                this.e = true;
            } else {
                0nS3.LJIIIIZZ("FlatFeedModelToListHelper", "flatList, feedLayoutHelperProvider is null", (Throwable) null);
            }
            LayoutHelper layoutHelper = this.g;
            if (layoutHelper == null) {
                C0NEA c0nea = this.f;
                if (c0nea != null) {
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = 1;
                    }
                    layoutHelper = c0nea.get(i2);
                } else {
                    layoutHelper = null;
                }
            }
            FeedStructModel struct4 = this.a.getStruct();
            if (struct4 != null && (children = struct4.getChildren()) != null) {
                Iterator<FeedStructModel> it = children.iterator();
                Integer num2 = num;
                while (it.hasNext()) {
                    FeedStructModel next = it.next();
                    if (next.getLayoutType() == null) {
                        next.setLayoutType(num);
                    }
                    if (!Intrinsics.areEqual(next.getLayoutType(), num2)) {
                        num2 = next.getLayoutType();
                        C0NEA c0nea2 = this.f;
                        if (c0nea2 != null) {
                            if (num2 != null) {
                                i = num2.intValue();
                            } else {
                                i = 1;
                            }
                            layoutHelper = c0nea2.get(i);
                        } else {
                            layoutHelper = null;
                        }
                    }
                    if (next.getChildren() == null || (this.i && (children2 = next.getChildren()) != null && children2.isEmpty())) {
                        FeedStructModel struct5 = this.a.getStruct();
                        Intrinsics.checkNotNull(struct5);
                        LJIILIIL(next, struct5, num2, layoutHelper, arrayList);
                    } else {
                        next.setParent(this.a.getStruct());
                        LJII(next);
                        LJIIIIZZ(next, arrayList, num2, layoutHelper);
                    }
                }
            }
            ((ArrayList) this.l).clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FeedStructModel feedStructModel = (FeedStructModel) it2.next();
                if (FlatFeedModelToListHelperKt.LJII(feedStructModel) instanceof C0NEH) {
                    ((ArrayList) this.l).add(feedStructModel);
                    it2.remove();
                }
            }
            0nS3.LIZ.getClass();
            this.n = arrayList;
            FlatShouldUpdateFix.LIZ.getClass();
            if (FlatShouldUpdateFix.LIZ()) {
                this.c = false;
            }
        }
        return this.n;
    }

    @Override // X.InterfaceC17790MwK
    public final void LIZJ(boolean z) {
        this.i = z;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final FlatFeedModelToListHelper$makeNodeEditTransaction$1 LIZ(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "e");
        return new FlatFeedModelToListHelper$makeNodeEditTransaction$1(feedStructModel, this);
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return LIZLLL(new ALambdaS101S1000000_3(str, 5));
    }

    public final boolean LJIILL(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "e");
        return LIZ(feedStructModel).remove();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction locateByDataId(String str) {
        Intrinsics.checkNotNullParameter(str, "dataId");
        return LIZLLL(new ALambdaS114S1000000_16(str, 7));
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction locateByFp(String str) {
        Intrinsics.checkNotNullParameter(str, "fp");
        return LIZLLL(new ALambdaS114S1000000_16(str, 8));
    }

    public FlatFeedModelToListHelper(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        this.a = feedModel;
        this.b = LazyKt.lazy(AFLambdaS308S0000000_6.get$arr$(1217));
        this.c = true;
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new ArrayList();
        this.n = CollectionsKt.emptyList();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction LIZLLL(Function1<? super FeedStructModel, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "receiver");
        LinkedList linkedList = new LinkedList();
        FeedStructModel struct = this.a.getStruct();
        if (struct == null) {
            return C0NE9.LIZ;
        }
        linkedList.offer(struct);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        struct.traverse(new ALambdaS576S0200000_3(function1, objectRef, 80));
        FeedStructModel feedStructModel = (FeedStructModel) objectRef.element;
        if (feedStructModel == null) {
            return C0NE9.LIZ;
        }
        return new FlatFeedModelToListHelper$makeNodeEditTransaction$1(feedStructModel, this);
    }

    public final NodeEditTransaction LJIILJJIL(FeedStructModel feedStructModel) {
        String dataId;
        String fp;
        Intrinsics.checkNotNullParameter(feedStructModel, "e");
        String id = feedStructModel.getId();
        if ((id == null || id.length() == 0) && (((dataId = feedStructModel.getDataId()) == null || dataId.length() == 0) && ((fp = feedStructModel.getFp()) == null || fp.length() == 0))) {
            return C0NE9.LIZ;
        }
        return LIZLLL(new ALambdaS852S0100000_16(feedStructModel, 143));
    }

    @Override // X.C0NDD
    public final void LJJLI(Set<C0ND4> set) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdate, updateOperation != null: ");
        if (set != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        this.c = true;
        GeneralFeedContainerCore generalFeedContainerCore = this.d;
        if (generalFeedContainerCore != null) {
            generalFeedContainerCore.LJJLI(set);
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final String findFpByDataId(String str) {
        boolean z;
        CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
        if (businessData != null && !businessData.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "-1";
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData2 = this.a.getBusinessData();
        Intrinsics.checkNotNull(businessData2);
        Iterator<BusinessDataItem> it = businessData2.iterator();
        while (it.hasNext()) {
            BusinessDataItem next = it.next();
            if ((next.getData() instanceof ICommonSubBusinessData) && Intrinsics.areEqual(str, next.getDataId())) {
                Object data = next.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.api.ICommonSubBusinessData");
                return ((ICommonSubBusinessData) data).getFp();
            }
        }
        return "-1";
    }

    @Override // X.InterfaceC17790MwK
    public final void LIZIZ(FeedModel feedModel) {
        CopyOnWriteArrayList<FeedStructModel> children;
        CopyOnWriteArrayList<FeedStructModel> children2;
        Intrinsics.checkNotNullParameter(feedModel, "nextPageModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mergeFeedModel, curFeedModel: ");
        sb.append(System.identityHashCode(this.a));
        sb.append(", nextFeedModel: ");
        sb.append(System.identityHashCode(feedModel));
        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        0nS3.LIZ.getClass();
        FlatFeedModelToListHelper LJI = FlatFeedModelToListHelperKt.LJI(feedModel);
        LJI.f = this.f;
        if (!LJI().isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt.last(LJI());
            LJI.g = FlatFeedModelToListHelperKt.LJII(feedStructModel);
            LJI.h = feedStructModel.getLayoutType();
        }
        feedModel.getFlatList();
        JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
        if (businessConfigJson != null) {
            this.a.setBusinessConfigJson(businessConfigJson);
        }
        JsonElement globalConfigJson = feedModel.getGlobalConfigJson();
        if (globalConfigJson != null) {
            this.a.setGlobalConfigJson(globalConfigJson);
        }
        JsonObject extra = feedModel.getExtra();
        if (extra != null) {
            this.a.setExtra(extra);
        }
        JsonObject log = feedModel.getLog();
        if (log != null) {
            this.a.setLog(log);
        }
        LogPbBean logPb = feedModel.getLogPb();
        if (logPb != null) {
            this.a.setLogPb(logPb);
        }
        FeedStructModel struct = feedModel.getStruct();
        if (struct != null && (children = struct.getChildren()) != null) {
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                next.setParent(this.a.getStruct());
                FeedStructModel struct2 = this.a.getStruct();
                if (struct2 != null && (children2 = struct2.getChildren()) != null) {
                    children2.add(next);
                }
            }
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
        if (businessData != null) {
            Collection<? extends BusinessDataItem> businessData2 = feedModel.getBusinessData();
            if (businessData2 == null) {
                businessData2 = CollectionsKt.emptyList();
            }
            businessData.addAll(businessData2);
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData3 = feedModel.getBusinessData();
        if (businessData3 != null) {
            Iterator<BusinessDataItem> it2 = businessData3.iterator();
            while (it2.hasNext()) {
                BusinessDataItem next2 = it2.next();
                String dataId = next2.getDataId();
                if (dataId != null) {
                    if (((LinkedHashMap) LJIIIZ()).get(dataId) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dataMap overwrite! dataId: ");
                        sb2.append(dataId);
                        0nS3.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2), (Throwable) null);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("put to dataMap, dataId: ");
                    sb3.append(dataId);
                    sb3.append(", ");
                    sb3.append(System.identityHashCode(next2));
                    0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb3));
                    LJIIIZ().put(dataId, next2);
                }
            }
        }
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = this.a.getRenderInfo();
        if (renderInfo != null) {
            Collection<? extends RenderInfoItem> renderInfo2 = feedModel.getRenderInfo();
            if (renderInfo2 == null) {
                renderInfo2 = CollectionsKt.emptyList();
            }
            renderInfo.addAll(renderInfo2);
        }
        CopyOnWriteArrayList<RenderInfoItem> renderInfo3 = feedModel.getRenderInfo();
        if (renderInfo3 != null) {
            Iterator<RenderInfoItem> it3 = renderInfo3.iterator();
            while (it3.hasNext()) {
                RenderInfoItem next3 = it3.next();
                String str = next3.LIZ;
                if (str != null) {
                    if (((LinkedHashMap) LJIIL()).get(str) != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("renderInfoMap overwrite! renderId: ");
                        sb4.append(str);
                        0nS3.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb4), (Throwable) null);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("put to renderInfoMap, renderId: ");
                    sb5.append(str);
                    0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb5));
                    LJIIL().put(str, next3);
                }
            }
        }
        Iterator<T> it4 = feedModel.getFlatList().iterator();
        while (it4.hasNext()) {
            ((FeedStructModel) it4.next()).setFeedModel(this.a);
        }
        ArrayList arrayList = new ArrayList(this.n);
        arrayList.addAll(feedModel.getFlatList());
        Iterator it5 = arrayList.iterator();
        int i = 0;
        while (it5.hasNext()) {
            Object next4 = it5.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((FeedStructModel) next4).setIndexInFlatList(Integer.valueOf(i));
            i = i2;
        }
        this.n = arrayList;
        0nS3.LIZ.getClass();
    }

    private final void LJII(FeedStructModel feedStructModel) {
        boolean z;
        Boolean bool;
        Class<?> cls;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assignBusinessData, feedStructModel: ");
        sb.append(System.identityHashCode(feedStructModel));
        sb.append(", id: ");
        sb.append(feedStructModel.getId());
        sb.append(", dataId: ");
        sb.append(feedStructModel.getDataId());
        sb.append(", renderId: ");
        sb.append(feedStructModel.getRenderId());
        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        if (feedStructModel.getDataId() != null && feedStructModel.getBusinessDataItem() == null) {
            0nS3.LJ("FlatFeedModelToListHelper", "businessDataItem is null, assign from dataMap");
            Map<String, BusinessDataItem> LJIIIZ = LJIIIZ();
            String dataId = feedStructModel.getDataId();
            Intrinsics.checkNotNull(dataId);
            BusinessDataItem businessDataItem = (BusinessDataItem) ((LinkedHashMap) LJIIIZ).get(dataId);
            if (businessDataItem != null) {
                if (businessDataItem.getData() != null) {
                    if (businessDataItem.getType() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dataItem: ");
                        sb2.append(System.identityHashCode(businessDataItem));
                        sb2.append(", dataItem.type: ");
                        sb2.append(businessDataItem.getType());
                        sb2.append(", dataItem.data.class: ");
                        Object data = businessDataItem.getData();
                        if (data != null) {
                            cls = data.getClass();
                        } else {
                            cls = null;
                        }
                        sb2.append(cls);
                        0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                        businessDataItem.setModel(this.a);
                        feedStructModel.setBusinessDataItem(businessDataItem);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Struct ");
                        sb3.append(feedStructModel.getId());
                        sb3.append(" business_data.type is null for data_id ");
                        sb3.append(feedStructModel.getDataId());
                        sb3.append(", fp ");
                        sb3.append(feedStructModel.getFp());
                        sb3.append('.');
                        throw new FlatDataException(StringBuilderCache.release(sb3), 5);
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Struct ");
                    sb4.append(feedStructModel.getId());
                    sb4.append(" business_data.data is null for data_id ");
                    sb4.append(feedStructModel.getDataId());
                    sb4.append(", fp ");
                    sb4.append(feedStructModel.getFp());
                    sb4.append('.');
                    throw new FlatDataException(StringBuilderCache.release(sb4), 3);
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("assignBusinessData, Struct ");
                sb5.append(feedStructModel.getId());
                sb5.append(" data not found for data_id ");
                sb5.append(feedStructModel.getDataId());
                sb5.append(", fp ");
                sb5.append(feedStructModel.getFp());
                sb5.append('.');
                0nS3.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb5), (Throwable) null);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Struct ");
                sb6.append(feedStructModel.getId());
                sb6.append(" data not found for data_id ");
                sb6.append(feedStructModel.getDataId());
                sb6.append(", fp ");
                sb6.append(feedStructModel.getFp());
                sb6.append('.');
                throw new FlatDataException(StringBuilderCache.release(sb6), 1);
            }
        } else if (feedStructModel.getDataId() == null) {
            if (feedStructModel.getChildren() == null) {
                if (!this.i) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Struct(");
                    sb7.append(System.identityHashCode(feedStructModel));
                    sb7.append(") ");
                    sb7.append(feedStructModel.getId());
                    sb7.append(" data_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb7), 1);
                }
            } else {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null && children.isEmpty()) {
                    FlatSaveEmptyLayoutNodeExperiment.LIZ.getClass();
                    if (FlatSaveEmptyLayoutNodeExperiment.LIZ()) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("Struct(");
                        sb8.append(System.identityHashCode(feedStructModel));
                        sb8.append(") ");
                        sb8.append(feedStructModel.getId());
                        sb8.append(" data_id is null, maybe empty layout node");
                        0nS3.LJIIIIZZ("FlatFeedModelToListHelper", StringBuilderCache.release(sb8), (Throwable) null);
                    } else if (!this.i) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("Struct(");
                        sb9.append(System.identityHashCode(feedStructModel));
                        sb9.append(") ");
                        sb9.append(feedStructModel.getId());
                        sb9.append(" data_id is null.");
                        throw new FlatDataException(StringBuilderCache.release(sb9), 1);
                    }
                }
            }
        }
        if (feedStructModel.getRenderId() != null && feedStructModel.getRenderInfoItem() == null) {
            0nS3.LJ("FlatFeedModelToListHelper", "renderInfoItem is null, assign from renderInfoMap");
            Map<String, RenderInfoItem> LJIIL = LJIIL();
            String renderId = feedStructModel.getRenderId();
            Intrinsics.checkNotNull(renderId);
            feedStructModel.setRenderInfoItem((RenderInfoItem) ((LinkedHashMap) LJIIL).get(renderId));
            if (!this.i && feedStructModel.getRenderInfoItem() == null) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("Struct(");
                sb10.append(System.identityHashCode(feedStructModel));
                sb10.append(") ");
                sb10.append(feedStructModel.getId());
                sb10.append(" render_info not found for render_id ");
                sb10.append(feedStructModel.getRenderId());
                sb10.append('.');
                throw new FlatDataException(StringBuilderCache.release(sb10), 4);
            }
            return;
        }
        if (feedStructModel.getRenderId() == null) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("cur node children status - it.children == null: ");
            if (feedStructModel.getChildren() == null) {
                z = true;
            } else {
                z = false;
            }
            sb11.append(z);
            sb11.append(", it.children?.isEmpty(): ");
            CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel.getChildren();
            if (children2 != null) {
                bool = Boolean.valueOf(children2.isEmpty());
            } else {
                bool = null;
            }
            sb11.append(bool);
            0nS3.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb11));
            if (feedStructModel.getChildren() == null) {
                if (!this.i) {
                    if (!((Boolean) this.b.getValue()).booleanValue()) {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("Struct(");
                        sb12.append(System.identityHashCode(feedStructModel));
                        sb12.append(") ");
                        sb12.append(feedStructModel.getId());
                        sb12.append(" render_id is null.");
                        0nS3.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb12), (Throwable) null);
                        return;
                    }
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("Struct(");
                    sb13.append(System.identityHashCode(feedStructModel));
                    sb13.append(") ");
                    sb13.append(feedStructModel.getId());
                    sb13.append(" render_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb13), 2);
                }
                return;
            }
            CopyOnWriteArrayList<FeedStructModel> children3 = feedStructModel.getChildren();
            if (children3 != null && children3.isEmpty()) {
                FlatSaveEmptyLayoutNodeExperiment.LIZ.getClass();
                if (FlatSaveEmptyLayoutNodeExperiment.LIZ()) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("Struct(");
                    sb14.append(System.identityHashCode(feedStructModel));
                    sb14.append(") ");
                    sb14.append(feedStructModel.getId());
                    sb14.append(" render_id is null, maybe empty layout node");
                    0nS3.LJIIIIZZ("FlatFeedModelToListHelper", StringBuilderCache.release(sb14), (Throwable) null);
                    return;
                }
                if (!this.i) {
                    if (!((Boolean) this.b.getValue()).booleanValue()) {
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append("Struct(");
                        sb15.append(System.identityHashCode(feedStructModel));
                        sb15.append(") ");
                        sb15.append(feedStructModel.getId());
                        sb15.append(" render_id is null.");
                        0nS3.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb15), (Throwable) null);
                        return;
                    }
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("Struct(");
                    sb16.append(System.identityHashCode(feedStructModel));
                    sb16.append(") ");
                    sb16.append(feedStructModel.getId());
                    sb16.append(" render_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb16), 2);
                }
            }
        }
    }

    private final void LJIIIIZZ(FeedStructModel feedStructModel, List<FeedStructModel> list, Integer num, LayoutHelper layoutHelper) {
        CopyOnWriteArrayList<FeedStructModel> children;
        int i;
        LayoutHelper layoutHelper2 = layoutHelper;
        feedStructModel.setFeedModel(this.a);
        Integer layoutType = feedStructModel.getLayoutType();
        if (layoutType != null && !Intrinsics.areEqual(layoutType, num)) {
            C0NEA c0nea = this.f;
            if (c0nea != null) {
                layoutHelper2 = c0nea.get(layoutType.intValue());
            }
            layoutHelper2 = null;
        } else if (layoutHelper2 == null) {
            C0NEA c0nea2 = this.f;
            if (c0nea2 != null) {
                layoutHelper2 = c0nea2.get(1);
            }
            layoutHelper2 = null;
        }
        CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel.getChildren();
        if (children2 != null) {
            Iterator<FeedStructModel> it = children2.iterator();
            Integer num2 = layoutType;
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                if (next.getLayoutInfo() == null && feedStructModel.getLayoutInfo() != null && next.getChildren() != null) {
                    next.setLayoutInfo(feedStructModel.getLayoutInfo());
                }
                if (next.getLayoutType() == null) {
                    next.setLayoutType(layoutType);
                }
                if (!Intrinsics.areEqual(next.getLayoutType(), num2)) {
                    num2 = next.getLayoutType();
                    C0NEA c0nea3 = this.f;
                    if (c0nea3 != null) {
                        if (num2 != null) {
                            i = num2.intValue();
                        } else {
                            i = 1;
                        }
                        layoutHelper2 = c0nea3.get(i);
                    } else {
                        layoutHelper2 = null;
                    }
                }
                CopyOnWriteArrayList<FeedStructModel> children3 = next.getChildren();
                if (children3 == null || children3.isEmpty() || (this.i && (children = next.getChildren()) != null && children.isEmpty())) {
                    LJIILIIL(next, feedStructModel, num2, layoutHelper2, list);
                } else {
                    if (next.getChildren() != null && (!r0.isEmpty())) {
                        next.setParent(feedStructModel);
                        LJII(next);
                        LJIIIIZZ(next, list, num2, layoutHelper2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJII(r11) != null) goto L11;
     */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0074: INVOKE (r5 I:java.lang.String) = (r9 I:com.ss.ugc.android.cachalot.core.model.FeedStructModel) VIRTUAL call: com.ss.ugc.android.cachalot.core.model.FeedStructModel.getDataId():java.lang.String A[MD:():java.lang.String (m)] (LINE:84279412), block:B:21:0x0070 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.ss.ugc.android.cachalot.core.model.FeedStructModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LJIILIIL(com.ss.ugc.android.cachalot.core.model.FeedStructModel r11, com.ss.ugc.android.cachalot.core.model.FeedStructModel r12, java.lang.Integer r13, com.alibaba.android.vlayout.LayoutHelper r14, java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r15) {
        /*
            r10 = this;
            r9 = r11
            r9.setParent(r12)     // Catch: java.lang.Exception -> L6f
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r10.a     // Catch: java.lang.Exception -> L6f
            r9.setFeedModel(r0)     // Catch: java.lang.Exception -> L6f
            r9.setLayoutType(r13)     // Catch: java.lang.Exception -> L6f
            if (r14 == 0) goto L26
            boolean r0 = r10.m     // Catch: java.lang.Exception -> L6f
            if (r0 != 0) goto L23
            com.ss.ugc.android.cachalot.core.ab.IgnoreExistLayoutHelperAB r0 = com.ss.ugc.android.cachalot.core.ab.IgnoreExistLayoutHelperAB.LIZ     // Catch: java.lang.Exception -> L6f
            r0.getClass()     // Catch: java.lang.Exception -> L6f
            boolean r0 = com.ss.ugc.android.cachalot.core.ab.IgnoreExistLayoutHelperAB.LIZ()     // Catch: java.lang.Exception -> L6f
            if (r0 != 0) goto L23
            com.alibaba.android.vlayout.LayoutHelper r0 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJII(r9)     // Catch: java.lang.Exception -> L6f
            if (r0 != 0) goto L26
        L23:
            r9.setLayoutHelper(r14)     // Catch: java.lang.Exception -> L6f
        L26:
            r10.LJII(r9)     // Catch: java.lang.Exception -> L6f
            java.util.ArrayList r15 = (java.util.ArrayList) r15     // Catch: java.lang.Exception -> L6f
            int r0 = r15.size()     // Catch: java.lang.Exception -> L6f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L6f
            r9.setIndexInFlatList(r0)     // Catch: java.lang.Exception -> L6f
            boolean r0 = r10.i     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L6b
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r9.getRenderInfoItem()     // Catch: java.lang.Exception -> L6f
            if (r0 != 0) goto L6b
            java.lang.String r2 = "FlatFeedModelToListHelper"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = "handleLeafNode, renderInfoItem == null for data_id "
            r1.append(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = r9.getDataId()     // Catch: java.lang.Exception -> L6f
            r1.append(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = ", fp "
            r1.append(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = r9.getFp()     // Catch: java.lang.Exception -> L6f
            r1.append(r0)     // Catch: java.lang.Exception -> L6f
            r0 = 46
            r1.append(r0)     // Catch: java.lang.Exception -> L6f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L6f
            X.0nS3.LJ(r2, r0)     // Catch: java.lang.Exception -> L6f
            return
        L6b:
            r15.add(r9)     // Catch: java.lang.Exception -> L6f
            return
        L6f:
            r3 = move-exception
            X.0NEf r1 = X.C23760NEf.LIZ
            com.ss.ugc.android.cachalot.core.model.FeedModel r4 = r10.a
            java.lang.String r5 = r9.getDataId()
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r10.a
            java.lang.String r6 = r0.getContainerName()
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r10.a
            java.lang.String r7 = r0.getBusinessName()
            java.lang.String r0 = r9.getDataId()
            if (r0 == 0) goto Lf8
            java.lang.Integer r8 = kotlin.text.StringsKt.toIntOrNull(r0)
        L8e:
            r1.getClass()
            X.0Nh9 r2 = X.C23760NEf.LIZIZ(r4, r5, r6, r7, r8, r9)
            r1 = 100
            int r0 = X.C23760NEf.LIZ()
            X.C23760NEf.LIZJ(r2, r1, r0, r3)
            X.0NEq r1 = X.C23870NEq.LIZ
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r10.a
            java.lang.String r0 = r0.getContainerName()
            com.ss.ugc.android.cachalot.core.monitor.CachalotEvent r4 = r1.LJIIIIZZ(r0)
            X.01i5 r2 = new X.01i5
            r2.<init>()
            r4.LIZLLL = r2
            java.lang.String r0 = r9.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "id"
            r2.LIZIZ(r0, r1)
            X.01i5 r2 = r4.LIZLLL
            if (r2 == 0) goto Lcf
            java.lang.Integer r0 = r9.getLayoutType()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "layout_type"
            r2.LIZIZ(r0, r1)
        Lcf:
            X.01i5 r2 = r4.LIZLLL
            if (r2 == 0) goto Le0
            java.lang.String r0 = r9.getDataId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "data_id"
            r2.LIZIZ(r0, r1)
        Le0:
            X.01i5 r2 = r4.LIZLLL
            if (r2 == 0) goto Lf1
            java.lang.String r0 = r9.getRenderId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "render_id"
            r2.LIZIZ(r0, r1)
        Lf1:
            X.C23870NEq.LJIIJ(r4, r3)
            r9.setError(r3)
            return
        Lf8:
            r8 = 0
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper.LJIILIIL(com.ss.ugc.android.cachalot.core.model.FeedStructModel, com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.Integer, com.alibaba.android.vlayout.LayoutHelper, java.util.List):void");
    }
}
