package com.ss.android.ugc.aweme.challenge.singleline;

import X.0RYJ;
import com.bytedance.covode.number.Covode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.List;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes.dex */
public class ChallengeMixFeedList extends BaseResponse implements 0RYJ {
    public String a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("data")
    public List<ChallengeMixFeed> d;

    @SerializedName("log_pb")
    public LogPbBean e;

    static {
        Covode.recordClassIndex(703969);
    }

    public final String getRequestId() {
        return this.a;
    }

    public final void setRequestId(String str) {
        this.a = str;
        for (BaseFlowFeed baseFlowFeed : this.d) {
            if (baseFlowFeed != null) {
                baseFlowFeed.setRequestId(str);
            }
        }
    }
}
