package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.covode.number.Covode;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.model.JsonNullToJsonObjectAdapter;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.0MrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public class C14590MrA extends FeedModel implements 0RYJ, C0McE, C0Me4, InterfaceC37370Nmo, ChunkReadingReportSensitive, 16Lh {
    public transient String a;
    public transient GlobalConfig b;
    public transient BusinessConfig c;
    public transient ChunkMetrics d;
    public transient Map<String, ? extends Object> f;
    public BaseHttpRequestInfo<?> g;

    @SerializedName("time_cost")
    @JsonAdapter(JsonNullToJsonObjectAdapter.class)
    public JsonObject h;

    @SerializedName("result_status")
    public int j;
    public transient long k;
    public transient boolean l;

    @SerializedName("patch")
    public C0MbL m;

    @SerializedName("is_brief")
    public boolean n;

    @SerializedName("ops")
    public final List<FeedModelPatchOp> o;

    @SerializedName("global_update")
    public final boolean p;

    @SerializedName("chunk_ver")
    public int q;

    @SerializedName("dynamic_tab_v2")
    public final SearchDynamicTabResponse r;
    public transient ChunkReadingReport s;
    public transient C13320Mp7 t;
    public transient String e = "pre";

    @SerializedName("ack")
    public int i = -2;

    static {
        Covode.recordClassIndex(727013);
    }

    public final C13320Mp7 LIZIZ() {
        return this.t;
    }

    @Override // X.C0Me4
    public final JsonObject LIZJ() {
        return this.h;
    }

    @Override // X.InterfaceC37370Nmo
    public int ack() {
        return this.i;
    }

    public ChunkReadingReport getChunkReadingReport() {
        return this.s;
    }

    public final String getRequestId() {
        return this.a;
    }

    @Override // X.C0McE
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.g;
    }

    @Override // X.InterfaceC37370Nmo
    public int resultStatus() {
        return this.j;
    }

    public final ChunkMetrics LIZ() {
        ChunkMetrics chunkMetrics = this.d;
        if (chunkMetrics != null) {
            return chunkMetrics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chunkMetrics");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.FeedModel
    public FeedModel copy() {
        C14590MrA c14590MrA = new C14590MrA();
        copyInto(c14590MrA);
        return c14590MrA;
    }

    @Override // X.InterfaceC37370Nmo
    public int size() {
        CopyOnWriteArrayList<BusinessDataItem> businessData = getBusinessData();
        if (businessData != null) {
            return businessData.size();
        }
        return 0;
    }

    @Override // X.C0McE
    public final C19900Mzj getRequestLog() {
        int i = C14610MrC.LIZ;
        BaseHttpRequestInfo<?> requestInfo = getRequestInfo();
        if (requestInfo == null) {
            return null;
        }
        return (C19900Mzj) GsonProtectorUtils.fromJson(C0McE.LJJLIIIJILLIZJL, requestInfo.requestLog, C19900Mzj.class);
    }

    public void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHandleData, this(FeedModel): ");
        sb.append(System.identityHashCode(this));
        0nS3.LJ("SearchFeedModel", StringBuilderCache.release(sb));
        LJ(getStruct());
        try {
            if (getBusinessConfigJson() != null) {
                this.c = (BusinessConfig) GsonProtectorUtils.fromJson(C10440MkT.LJIIJ(), getBusinessConfigJson(), BusinessConfig.class);
            }
        } catch (JsonSyntaxException e) {
            0nS3.LIZJ("SearchFeedModel", "handleBusinessConfig: data error", e);
        }
        try {
            if (getGlobalConfigJson() != null) {
                this.b = (GlobalConfig) GsonProtectorUtils.fromJson(C10440MkT.LJIIJ(), getGlobalConfigJson(), GlobalConfig.class);
            }
        } catch (JsonSyntaxException e2) {
            0nS3.LIZJ("SearchFeedModel", "handleGlobalConfig: data error", e2);
        }
    }

    public final void LJJ(C13320Mp7 c13320Mp7) {
        this.t = c13320Mp7;
    }

    @Override // X.InterfaceC37370Nmo
    public final void setReceivedTimeStamp(long j) {
        this.k = j;
    }

    public final void setRequestId(String str) {
        this.a = str;
    }

    @Override // X.C0McE
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.g = baseHttpRequestInfo;
    }

    public void setChunkReadingReport(ChunkReadingReport chunkReadingReport) {
        Intrinsics.checkNotNullParameter(chunkReadingReport, "o");
        this.s = chunkReadingReport.copy();
    }

    public static void LJ(FeedStructModel feedStructModel) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        if (feedStructModel != null && (children = feedStructModel.getChildren()) != null) {
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                LJ(next);
                Map<String, String> layoutInfo = next.getLayoutInfo();
                if (layoutInfo != null) {
                    HashMap hashMap = new HashMap(layoutInfo);
                    String str = (String) hashMap.get("padding_start");
                    if (str != null && (intOrNull5 = StringsKt.toIntOrNull(str)) != null) {
                        hashMap.put("padding_start", String.valueOf(intOrNull5.intValue()));
                    }
                    String str2 = (String) hashMap.get("padding_end");
                    if (str2 != null && (intOrNull4 = StringsKt.toIntOrNull(str2)) != null) {
                        hashMap.put("padding_end", String.valueOf(intOrNull4.intValue()));
                    }
                    String str3 = (String) hashMap.get("padding_top");
                    if (str3 != null && (intOrNull3 = StringsKt.toIntOrNull(str3)) != null) {
                        hashMap.put("padding_top", String.valueOf(intOrNull3.intValue()));
                    }
                    String str4 = (String) hashMap.get("padding_bottom");
                    if (str4 != null && (intOrNull2 = StringsKt.toIntOrNull(str4)) != null) {
                        hashMap.put("padding_bottom", String.valueOf(intOrNull2.intValue()));
                    }
                    String str5 = (String) hashMap.get("item_gap");
                    if (str5 != null && (intOrNull = StringsKt.toIntOrNull(str5)) != null) {
                        hashMap.put("item_gap", String.valueOf(intOrNull.intValue()));
                    }
                    next.setLayoutInfo(hashMap);
                }
            }
        }
    }
}
