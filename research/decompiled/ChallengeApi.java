package com.ss.android.ugc.aweme.challenge.api;

import X.0RTP;
import X.0iM6;
import X.116U;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.covode.number.Covode;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeCoverShrinkAb;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeRemoveMac;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeCreateResponse;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeList;
import com.ss.android.ugc.aweme.challenge.model.LiveChallengeRecommendResponse;
import com.ss.android.ugc.aweme.challenge.model.SearchChallengeList;
import com.ss.android.ugc.aweme.challenge.model.SearchSugChallengeList;
import com.ss.android.ugc.aweme.challenge.singleline.ChallengeMixFeedList;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes46.dex */
public final class ChallengeApi {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final RealApi LJI;
    public static final RealApi LJII;

    public interface RealApi {
        @GET("/aweme/v1/challenge/create/")
        ListenableFuture<ChallengeCreateResponse> createChallenge(@Query("source_type") int i, @Query("challenge_name") String str, @Query("creation_id") String str2);

        @GET("/aweme/v1/challenge/detail/")
        Task<ChallengeDetail> fetchChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);

        @GET("/aweme/v1/commerce/challenge/detail/")
        Task<ChallengeDetail> fetchCommerceChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);

        @GET
        ListenableFuture<ChallengeAwemeList> getChallengeAwemeList(@Url String str, @QueryMap Map<String, String> map);

        @GET
        ListenableFuture<ChallengeDetail> getChallengeDetail(@Url String str, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/recommend/challenge/")
        ListenableFuture<ChallengeList> getChallengeList(@QueryMap Map<String, String> map);

        @GET("/aweme/v1/live/challenge/recommend/")
        ListenableFuture<LiveChallengeRecommendResponse> getRecommendLiveChallenge(@Query("room_id") String str, @Query("creation_id") String str2);

        @GET("/aweme/v1/live/challenge/recommend/")
        ListenableFuture<LiveChallengeRecommendResponse> getRecommendLiveChallenge_v2(@Query("room_id") String str, @Query("creation_id") String str2, @Query("top_challenge_id") String str3);

        @GET("/aweme/v1/challenge/aweme/single/")
        Task<ChallengeMixFeedList> loadChallengeMixFeedList(@Query("pull_type") int i, @Query("ch_id") String str, @Query("cursor") long j, @Query("count") int i2, @Query("hashtag_name") String str2, @Query("query_type") int i3);

        @GET("/aweme/v1/challenge/fresh/aweme/single/")
        Task<ChallengeMixFeedList> loadFreshChallengeMixFeedList(@Query("pull_type") int i, @Query("ch_id") String str, @Query("cursor") long j, @Query("count") int i2, @Query("hashtag_name") String str2, @Query("query_type") int i3);

        @FormUrlEncoded
        @POST("/aweme/v1/challenge/search/")
        ListenableFuture<SearchChallengeList> searchChallenge(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/search/challengesug/")
        ListenableFuture<SearchSugChallengeList> searchSugChallenge(@Query("keyword") String str, @Query("source") String str2);
    }

    static {
        Covode.recordClassIndex(703854);
        String str = Api.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/aweme/v1/commit/challenge/");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/aweme/v1/challenge/detail/");
        LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("/aweme/v1/challenge/aweme/");
        LIZIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("/aweme/v1/challenge/fresh/aweme/");
        LIZJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("/aweme/v1/commerce/challenge/detail/");
        LIZLLL = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("/aweme/v1/commerce/challenge/aweme/");
        LJ = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(str);
        sb7.append("/aweme/v1/commerce/challenge/fresh/aweme/");
        LJFF = StringBuilderCache.release(sb7);
        Intrinsics.checkNotNullParameter(str, "<this>");
        LJI = (RealApi) RetrofitFactoryExtKt.LIZ().create(str).create(RealApi.class);
        IBuilder createRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(str);
        0iM6 r6 = new 0iM6();
        r6.LIZ(CachePolicy.class, new CachePolicy(15000, 1, 16, (String) null));
        LJII = (RealApi) createRetrofitBuilder.setCommonExtraInfo(r6).build().create(RealApi.class);
    }

    public static Task LIZIZ(String str) {
        return LJI.fetchChallengeDetail(str, null, 0, 0);
    }

    public static Task LIZJ(String str, String str2) {
        return LJI.fetchCommerceChallengeDetail(str, str2, 0, 0);
    }

    public static ChallengeCreateResponse LIZ(String str, String str2) {
        return (ChallengeCreateResponse) LJI.createChallenge(1, str, str2).get();
    }

    public static LiveChallengeRecommendResponse LJ(String str, String str2) {
        return (LiveChallengeRecommendResponse) LJI.getRecommendLiveChallenge(str, str2).get();
    }

    public static SearchSugChallengeList LJII(String str, String str2) {
        SearchSugChallengeList searchSugChallengeList = (SearchSugChallengeList) LJI.searchSugChallenge(str, str2).get();
        searchSugChallengeList.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        searchSugChallengeList.keyword = str;
        return searchSugChallengeList;
    }

    public static LiveChallengeRecommendResponse LJFF(String str, String str2, String str3) {
        return (LiveChallengeRecommendResponse) LJI.getRecommendLiveChallenge_v2(str, str2, str3).get();
    }

    public static ChallengeDetail LJI(int i, String str, String str2, boolean z) {
        String str3;
        boolean LJIIJ = CommerceChallengeServiceImpl.LJJ().LJIIJ(str);
        if (LJIIJ) {
            str3 = LIZLLL;
            116U.LIZIZ("商业化挑战页", "请求挑战赛详情页数据");
        } else {
            str3 = LIZ;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("hashtag_name", str);
            hashMap.put("query_type", String.valueOf(1));
        } else {
            hashMap.put("ch_id", str);
            hashMap.put("query_type", String.valueOf(0));
        }
        if (!TextUtils.isEmpty(str2) && LJIIJ) {
            hashMap.put("preview_id", String.valueOf(str2));
        }
        hashMap.put("click_reason", String.valueOf(i));
        hashMap.put("rec_age_stage", String.valueOf(AccountProxyService.userService().getCurUser().recommendAgeStage));
        ChallengeDetail challengeDetail = (ChallengeDetail) LJII.getChallengeDetail(str3, hashMap).get();
        if (challengeDetail.getRequestInfo() != null) {
            0RTP r2 = 0RTP.LIZ;
            long j = challengeDetail.getRequestInfo().totalTime;
            r2.getClass();
            0RTP.LJIIIIZZ(j);
        }
        return challengeDetail;
    }

    public static ChallengeAwemeList LIZLLL(String str, String str2, long j, int i, int i2, boolean z, String str3, String str4, int i3, String str5, String str6, long j2, boolean z2, boolean z3) {
        String str7;
        Object obj;
        Object obj2;
        boolean LJIIJ = CommerceChallengeServiceImpl.LJJ().LJIIJ(str);
        if (i2 == 2) {
            if (LJIIJ) {
                str7 = LJ;
                116U.LIZIZ("商业化挑战页", "请求挑战赛视频列表");
            } else {
                str7 = LIZIZ;
            }
        } else if (LJIIJ) {
            str7 = LJFF;
            116U.LIZIZ("商业化挑战页", "请求挑战赛视频列表");
        } else {
            str7 = LIZJ;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("hashtag_name", str);
            hashMap.put("query_type", String.valueOf(1));
        } else {
            hashMap.put("ch_id", str);
            hashMap.put("query_type", String.valueOf(0));
        }
        if (str4 != null) {
            hashMap.put("search_id", str4);
        }
        String str8 = "1";
        if (z3) {
            obj = "1";
        } else {
            obj = "0";
        }
        hashMap.put("show_type", obj);
        hashMap.put("cursor", String.valueOf(j));
        hashMap.put("count", String.valueOf(i));
        hashMap.put("type", String.valueOf(5));
        hashMap.put("source", String.valueOf(str3));
        hashMap.put("enter_from", str6);
        if (!ChallengeRemoveMac.LIZ()) {
            hashMap.put("mac_address", TrackMacUtils.LIZ.LIZIZ());
        }
        if (ChallengeCoverShrinkAb.LIZ()) {
            hashMap.put("video_cover_shrink", "372_496");
        }
        hashMap.put("sort_type", String.valueOf(i3));
        hashMap.put("from_group_id", str2);
        if (!TextUtils.isEmpty(str5)) {
            hashMap.put("top_item_id", str5);
        }
        if (SimpleLocationHelper.LJI()) {
            obj2 = "1";
        } else {
            obj2 = "0";
        }
        hashMap.put("location_permission", obj2);
        if (FreeFlowMemberServiceImpl.LJIJ().LJIILL() != 1) {
            str8 = "0";
        }
        hashMap.put("is_order_flow", str8);
        if (j2 > 0) {
            hashMap.put("last_visit_time", String.valueOf(j2));
        }
        if (z2) {
            hashMap.put("is_from_im_friend_recommend", "true");
        }
        ChallengeAwemeList challengeAwemeList = (ChallengeAwemeList) LJII.getChallengeAwemeList(str7, hashMap).get();
        if (challengeAwemeList.getRequestInfo() != null) {
            0RTP r2 = 0RTP.LIZ;
            long j3 = challengeAwemeList.getRequestInfo().totalTime;
            r2.getClass();
            0RTP.LJIIIZ(j3);
        }
        return challengeAwemeList;
    }
}
