package com.ss.android.ugc.aweme.challenge.api;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.QueryMap;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes45.dex */
public interface BiColAwemeListApi {
    @GET("/aweme/v1/challenge/aweme/")
    Observable<BiColAwemeListResponse> queryChallengeAwemeList(@QueryMap Map<String, String> map);
}
