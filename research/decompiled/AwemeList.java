package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.covode.number.Covode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes13.dex */
public class AwemeList implements Serializable, IAwemeList {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("status_code")
    public int statusCode;

    static {
        Covode.recordClassIndex(725929);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public List<Aweme> getIAwemeList() {
        return this.awemeList;
    }

    public long getICursor() {
        return this.cursor;
    }

    public int getIHasMore() {
        return this.hasMore;
    }

    public int getIStatusCode() {
        return this.statusCode;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public void setICursor(long j) {
        this.cursor = j;
    }

    public void setIHasMore(int i) {
        this.hasMore = i;
    }

    public void setIStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setIAwemeList(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "awemeList");
        this.awemeList = list;
    }

    public void updateData(IAwemeList iAwemeList) {
        AwemeList awemeList;
        Intrinsics.checkNotNullParameter(iAwemeList, "awemeList");
        if ((iAwemeList instanceof AwemeList) && (awemeList = (AwemeList) iAwemeList) != null) {
            this.hasMore &= awemeList.hasMore;
            this.cursor = awemeList.cursor;
            this.statusCode = awemeList.statusCode;
        }
    }
}
