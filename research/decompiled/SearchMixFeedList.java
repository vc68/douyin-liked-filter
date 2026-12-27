package com.ss.android.ugc.aweme.discover.mixfeed;

import X.0Sii;
import X.16Lh;
import X.C0MbL;
import X.C13320Mp7;
import X.InterfaceC17180MvL;
import X.InterfaceC37370Nmo;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.covode.number.Covode;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.single.idl_minifier.IdlIdentifiable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public class SearchMixFeedList extends SearchApiResult implements 0Sii, IdlIdentifiable, ChunkReadingReportSensitive, 16Lh, InterfaceC17180MvL, InterfaceC37370Nmo {

    @SerializedName("cursor")
    public int a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("data")
    public List<SearchMixFeed> c;

    @SerializedName("tab_hide")
    public long d;

    @SerializedName("stream_tag")
    public Map<String, Object> e;

    @SerializedName("sati_param_for_pitaya")
    public JsonObject f;

    @SerializedName("chunk_ver")
    public int g;

    @SerializedName("ops")
    public List<Object> h;

    @SerializedName("backtrace")
    public String i = "";

    @SerializedName("ack")
    public int j = -2;

    @SerializedName("result_status")
    public int k;

    @SerializedName("is_brief")
    public boolean l;

    @SerializedName("activity_tag")
    public ActivityTag m;
    public transient ChunkReadingReport n;

    @SerializedName("patch")
    public C0MbL o;

    static {
        Covode.recordClassIndex(724842);
    }

    public final void LJJ(C13320Mp7 c13320Mp7) {
    }

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final String getIdlIdentifier() {
        return null;
    }

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final void setIdlIdentifier(String str) {
    }

    public final void setJsonData(String str) {
    }

    @Override // X.InterfaceC37370Nmo
    public final void setReceivedTimeStamp(long j) {
    }

    @Override // X.InterfaceC37370Nmo
    public final int ack() {
        return this.j;
    }

    public final ChunkReadingReport getChunkReadingReport() {
        return this.n;
    }

    @Override // X.InterfaceC17180MvL
    public final boolean hasMore() {
        return this.b;
    }

    @Override // X.InterfaceC37370Nmo
    public final int resultStatus() {
        return this.k;
    }

    @Override // X.InterfaceC17180MvL
    public final int getListCount() {
        List<SearchMixFeed> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC37370Nmo
    public final int size() {
        List<SearchMixFeed> list = this.c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final void setChunkReadingReport(ChunkReadingReport chunkReadingReport) {
        this.n = chunkReadingReport.copy();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.SearchApiResult, com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final void setRequestId(String str) {
        super.setRequestId(str);
        List<SearchMixFeed> list = this.c;
        if (list != null) {
            Iterator<SearchMixFeed> it = list.iterator();
            while (it.hasNext()) {
                it.next().setRequestId(str);
            }
        }
    }
}
