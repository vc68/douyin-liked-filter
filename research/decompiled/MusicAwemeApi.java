package com.ss.android.ugc.aweme.music.api;

import X.00xN;
import X.0iM6;
import X.15Mh;
import com.bytedance.covode.number.Covode;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.OriginalMusicList;
import com.ss.android.ugc.aweme.music.model.template.MusicTemplateResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ITemplateService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes29.dex */
public final class MusicAwemeApi {
    public static final MusicService LIZ;
    public static final MusicService LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    public interface MusicService {
        @GET("/aweme/v1/original/performance/list/")
        ListenableFuture<MusicPerformanceResponse> fetchMusicPerformance(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") String str3, @Query("count") int i);

        @GET("/aweme/v1/original/music/list/")
        ListenableFuture<OriginalMusicList> fetchOriginalNewStyleMusicList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("scene") int i, @Query("filter") int i2, @Query("load_options") String str3);

        @GET("/aweme/v1/ulike/music/template/")
        ListenableFuture<MusicTemplateResponse> fetchTemplate(@Query("music_id") String str, @Query("match_type") int i, @Query("cut_same_sdk_version") String str2, @Query("effect_sdk_version") String str3, @Query("city_code") String str4, @Query("need_nle_filter") boolean z, @Query("resize_width") int i2, @Query("resize_height") int i3);

        @GET
        ListenableFuture<MusicAwemeList> queryMusicAwemeList(@Url String str, @QueryMap Map<String, Object> map);
    }

    static {
        Covode.recordClassIndex(799669);
        String str = Api.LIZIZ;
        int i = RetrofitFactoryExtKt.LIZ;
        Intrinsics.checkNotNullParameter(str, "<this>");
        LIZ = (MusicService) RetrofitFactoryExtKt.LIZ().create(str).create(MusicService.class);
        IBuilder createRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(str);
        0iM6 r6 = new 0iM6();
        r6.LIZ(CachePolicy.class, new CachePolicy(15000, 1, 16, null));
        LIZIZ = (MusicService) createRetrofitBuilder.setCommonExtraInfo(r6).build().create(MusicService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/aweme/v1/music/aweme/");
        LIZJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/aweme/v1/music/fresh/aweme/");
        LIZLLL = StringBuilderCache.release(sb2);
    }

    public static MusicAwemeList LIZLLL(15Mh r3) {
        String str;
        if (r3.LJII() == 0) {
            str = LIZJ;
        } else {
            str = LIZLLL;
        }
        return (MusicAwemeList) LIZIZ.queryMusicAwemeList(str, r3.LJ()).get();
    }

    public static MusicTemplateResponse LIZJ(String str) {
        int i;
        int i2;
        String str2;
        String str3;
        String str4;
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density > 320.0f) {
            i = 201;
        } else {
            i = 200;
        }
        int[] LIZ2 = 00xN.LIZ(i);
        if (LIZ2 == null) {
            LIZ2 = new int[]{0, 0};
        }
        ITemplateService iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(ITemplateService.class);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            i2 = orNull.abTestService().musicDetailMatchType();
        } else {
            i2 = 0;
        }
        if (iTemplateService != null) {
            str2 = iTemplateService.getCutSameSdkVersion();
            str3 = iTemplateService.getEffectSdkVersion();
            str4 = iTemplateService.getCityCode();
        } else {
            str2 = "";
            str3 = "";
            str4 = str3;
        }
        return (MusicTemplateResponse) LIZIZ.fetchTemplate(str, i2, str2, str3, str4, false, LIZ2[0], LIZ2[1]).get();
    }

    public static OriginalMusicList LIZIZ(String str, String str2, String str3) {
        return (OriginalMusicList) LIZ.fetchOriginalNewStyleMusicList(str, str2, 3, 0, str3).get();
    }

    public static MusicPerformanceResponse LIZ(int i, String str, String str2, String str3) {
        return (MusicPerformanceResponse) LIZ.fetchMusicPerformance(str, str2, str3, i).get();
    }
}
