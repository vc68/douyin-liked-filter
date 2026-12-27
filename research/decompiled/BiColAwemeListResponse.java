package com.ss.android.ugc.aweme.challenge.api;

import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes.dex */
public final class BiColAwemeListResponse extends BaseResponse {

    @SerializedName("cursor")
    public final int a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("rid")
    public final String c;

    @SerializedName("aweme_list")
    public final List<Aweme> d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    static {
        Covode.recordClassIndex(703853);
    }

    public BiColAwemeListResponse() {
        this(0, false, null, null, null, 31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiColAwemeListResponse)) {
            return false;
        }
        BiColAwemeListResponse biColAwemeListResponse = (BiColAwemeListResponse) obj;
        return this.a == biColAwemeListResponse.a && this.b == biColAwemeListResponse.b && Intrinsics.areEqual(this.c, biColAwemeListResponse.c) && Intrinsics.areEqual(this.d, biColAwemeListResponse.d) && Intrinsics.areEqual(this.e, biColAwemeListResponse.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int i = this.a * 31;
        boolean z = this.b;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        String str = this.c;
        int hashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.d;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.e;
        return hashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BiColAwemeListResponse(cursor=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", rid=");
        sb.append(this.c);
        sb.append(", awemeList=");
        sb.append(this.d);
        sb.append(", logPb=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BiColAwemeListResponse(int i, boolean z, String str, List<? extends Aweme> list, LogPbBean logPbBean) {
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = list;
        this.e = logPbBean;
    }

    public /* synthetic */ BiColAwemeListResponse(int i, boolean z, String str, List list, LogPbBean logPbBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) == 0 ? z : false, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? new ArrayList() : list, (i2 & 16) != 0 ? null : logPbBean);
    }
}
