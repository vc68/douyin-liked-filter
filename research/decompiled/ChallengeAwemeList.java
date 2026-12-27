package com.ss.android.ugc.aweme.challenge.model;

import X.0McE;
import X.0McF;
import X.0Mzj;
import X.0RYJ;
import com.bytedance.covode.number.Covode;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes3.dex */
public final class ChallengeAwemeList extends BaseResponse implements 0RYJ, 0McE {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("has_more")
    public int mHasMore;

    @SerializedName("rid")
    public String mRequestId;

    @SerializedName("mix_list")
    public List<MixCardStruct> mixList;
    public BaseHttpRequestInfo<?> requestInfo;

    static {
        Covode.recordClassIndex(703928);
    }

    public final /* synthetic */ 0Mzj getRequestLog() {
        return 0McF.LIZ(this);
    }

    public final String getRequestId() {
        return this.mRequestId;
    }

    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.requestInfo;
    }

    public final void setRequestId(String str) {
        this.mRequestId = str;
    }

    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }
}
