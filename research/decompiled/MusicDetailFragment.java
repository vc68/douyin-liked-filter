package com.ss.android.ugc.aweme.music.v2;

import X.0Hzg;
import X.0JgE;
import X.0RVk;
import X.0Rfs;
import X.0nLq;
import X.13u8;
import X.AbstractC11470rIz;
import X.C05820qxg;
import X.C0rHX;
import X.C0rIQ;
import X.C0rJ5;
import X.C0rJ8;
import X.C0rK6;
import X.C0rKA;
import X.C11160rHu;
import X.C11240rIc;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.covode.number.Covode;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailTitlePresenter;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_37;
import kotlin.jvm.internal.ALambdaS821S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes32.dex */
public class MusicDetailFragment extends Fragment implements SceneInterface {
    public static final C0rJ5 t;
    public MusicDetailFragmentData c;
    public MagicReportData d;
    public DmtStatusView g;
    public MusicDetailRecyclerView h;
    public MusicDetailViewModel j;
    public C0rIQ k;
    public MusicInterestViewModel l;
    public MusicDetailTitlePresenter m;
    public C11160rHu n;
    public C0rJ8 o;
    public MusicDetailBottomController p;
    public C0rK6 r;
    public long e = -1;
    public boolean f = true;
    public final Lazy q = LazyKt.lazy(AFLambdaS340S0000000_37.get$arr$(560));
    public final Lazy s = LazyKt.lazy(new ALambdaS821S0100000_37(this, 377));

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rJ5] */
    static {
        Covode.recordClassIndex(800614);
        t = new Object() { // from class: X.0rJ5
            static {
                Covode.recordClassIndex(800615);
            }
        };
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/v2/MusicDetailFragment";
    }

    public String getSceneSimpleName() {
        return "MusicDetailFragment";
    }

    public final String EK() {
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        return musicDetailFragmentData.getMusicId();
    }

    public final MusicDetailRecyclerView GK() {
        MusicDetailRecyclerView musicDetailRecyclerView = this.h;
        if (musicDetailRecyclerView != null) {
            return musicDetailRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final MusicDetailTitlePresenter IK() {
        MusicDetailTitlePresenter musicDetailTitlePresenter = this.m;
        if (musicDetailTitlePresenter != null) {
            return musicDetailTitlePresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitlePresenter");
        return null;
    }

    public ViewModelProvider JK() {
        return new ViewModelProvider(requireActivity());
    }

    private final boolean CK() {
        Music music;
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        String str = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (musicDetailFragmentData.getCandidateMusic() != null) {
            return true;
        }
        MusicDetailFragmentData musicDetailFragmentData2 = this.c;
        if (musicDetailFragmentData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData2 = null;
        }
        Aweme aweme = musicDetailFragmentData2.getAweme();
        if (aweme != null && (music = aweme.getMusic()) != null) {
            str = music.getMusicName();
        }
        return !TextUtils.isEmpty(str);
    }

    private final void MK() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity()");
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        C0rIQ c0rIQ = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        MusicDetailListMonitor musicDetailListMonitor = new MusicDetailListMonitor(requireActivity, musicDetailFragmentData, JK());
        String EK = EK();
        if (EK == null) {
            EK = "";
        }
        musicDetailListMonitor.LJFF(EK);
        C0rIQ c0rIQ2 = this.k;
        if (c0rIQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicDetailFeedViewModel");
        } else {
            c0rIQ = c0rIQ2;
        }
        c0rIQ.j41(false);
    }

    public final String FK() {
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (!TextUtils.isEmpty(musicDetailFragmentData.getStickerIds())) {
            C11240rIc c11240rIc = C11240rIc.LIZ;
            MusicDetailFragmentData musicDetailFragmentData2 = this.c;
            if (musicDetailFragmentData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData2 = null;
            }
            String stickerIds = musicDetailFragmentData2.getStickerIds();
            c11240rIc.getClass();
            ArrayList LIZ = C11240rIc.LIZ(stickerIds);
            if (!LIZ.isEmpty()) {
                return (String) LIZ.get(0);
            }
        }
        return null;
    }

    public final void LK() {
        DmtStatusView dmtStatusView = this.g;
        MusicDetailFragmentData musicDetailFragmentData = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        if (dmtStatusView.showOnRefresh(false)) {
            MusicDetailViewModel musicDetailViewModel = this.j;
            if (musicDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
                musicDetailViewModel = null;
            }
            MusicDetailFragmentData musicDetailFragmentData2 = this.c;
            if (musicDetailFragmentData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
            } else {
                musicDetailFragmentData = musicDetailFragmentData2;
            }
            musicDetailViewModel.n41(musicDetailFragmentData);
            MK();
            NK();
        }
    }

    public final void NK() {
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        MusicDetailFragmentData musicDetailFragmentData2 = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (musicDetailFragmentData.getChooseMusicRequest() != null) {
            return;
        }
        MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) JK().get(MusicInterestViewModel.class);
        MusicDetailFragmentData musicDetailFragmentData3 = this.c;
        if (musicDetailFragmentData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
        } else {
            musicDetailFragmentData2 = musicDetailFragmentData3;
        }
        musicInterestViewModel.d = musicDetailFragmentData2;
        musicInterestViewModel.n41(EK());
        this.l = musicInterestViewModel;
    }

    public LifecycleOwner getLifecycleOwner() {
        0JgE r2 = 0JgE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MusicDetailFragmentV2.kt#getLifecycleOwner], tools detail, mStatusView, requireActivity()=");
        sb.append(requireActivity());
        ToolsLogUtil.d(r2, StringBuilderCache.release(sb));
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity()");
        return requireActivity;
    }

    public void onDestroyView() {
        super.onDestroyView();
        AbstractC11470rIz abstractC11470rIz = (AbstractC11470rIz) this.s.getValue();
        Object obj = abstractC11470rIz.a;
        if (obj instanceof MusicDetailActivity) {
            ((MusicDetailActivity) obj).unRegisterActivityOnKeyDownListener(abstractC11470rIz);
        }
        EventBusWrapper.unregister(this);
        MusicInterestViewModel musicInterestViewModel = this.l;
        if (musicInterestViewModel != null) {
            musicInterestViewModel.reset();
        }
        C0rK6 c0rK6 = this.r;
        if (c0rK6 != null) {
            c0rK6.LJ();
        }
    }

    public final void onResume() {
        super.onResume();
        this.e = System.currentTimeMillis();
        if (this.f && NetworkUtils.isNetworkAvailable(requireContext())) {
            MK();
            NK();
        }
        this.f = false;
    }

    public final void onPause() {
        super.onPause();
        C11160rHu c11160rHu = this.n;
        C0rJ8 c0rJ8 = null;
        if (c11160rHu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
            c11160rHu = null;
        }
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent = MusicDetailCollectBubbleDismissEvent.Pause;
        c11160rHu.n41(musicDetailCollectBubbleDismissEvent);
        C0rJ8 c0rJ82 = this.o;
        if (c0rJ82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectToLunaVM");
        } else {
            c0rJ8 = c0rJ82;
        }
        c0rJ8.o41(musicDetailCollectBubbleDismissEvent);
        if (this.e != -1) {
            MobClickHelper.onEvent(getContext(), "stay_time", "single_song", String.valueOf(System.currentTimeMillis() - this.e), EK());
            this.e = -1L;
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(0nLq r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        String str = r6.LIZ;
        if (str != null && StringsKt.contains$default(str, "/aweme/v1/music/detail/?", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(r6);
            LK();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        C11160rHu c11160rHu = this.n;
        C0rJ8 c0rJ8 = null;
        if (c11160rHu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
            c11160rHu = null;
        }
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent = MusicDetailCollectBubbleDismissEvent.Scroll;
        c11160rHu.n41(musicDetailCollectBubbleDismissEvent);
        C0rJ8 c0rJ82 = this.o;
        if (c0rJ82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectToLunaVM");
        } else {
            c0rJ8 = c0rJ82;
        }
        c0rJ8.o41(musicDetailCollectBubbleDismissEvent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(0Rfs r4) {
        C11160rHu c11160rHu = this.n;
        MDMusic mDMusic = null;
        if (c11160rHu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
            c11160rHu = null;
        }
        MusicDetailViewModel musicDetailViewModel = this.j;
        if (musicDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
            musicDetailViewModel = null;
        }
        MusicDetail musicDetail = (MusicDetail) musicDetailViewModel.k41().getValue();
        if (musicDetail != null) {
            mDMusic = musicDetail.music;
        }
        c11160rHu.p41(r4, mDMusic);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectToLunaEvent(C05820qxg c05820qxg) {
        C0rJ8 c0rJ8 = this.o;
        MDMusic mDMusic = null;
        if (c0rJ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectToLunaVM");
            c0rJ8 = null;
        }
        MusicDetailViewModel musicDetailViewModel = this.j;
        if (musicDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
            musicDetailViewModel = null;
        }
        MusicDetail musicDetail = (MusicDetail) musicDetailViewModel.k41().getValue();
        if (musicDetail != null) {
            mDMusic = musicDetail.music;
        }
        c0rJ8.q41(c05820qxg, mDMusic);
    }

    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof ViewModelStoreOwner) {
            ViewModelProvider JK = JK();
            JK.get(C11160rHu.class);
            JK.get(MusicDetailPlayerVM.class);
            ViewModel viewModel = JK.get(MusicDetailViewModel.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "provider.get(MusicDetailViewModel::class.java)");
            this.j = (MusicDetailViewModel) viewModel;
            ViewModel viewModel2 = JK.get(C0rIQ.class);
            Intrinsics.checkNotNullExpressionValue(viewModel2, "provider.get(MusicDetailFeedViewModel::class.java)");
            this.k = (C0rIQ) viewModel2;
            ViewModel viewModel3 = JK.get(C11160rHu.class);
            Intrinsics.checkNotNullExpressionValue(viewModel3, "provider.get(MusicDetailCollectionVM::class.java)");
            this.n = (C11160rHu) viewModel3;
            ViewModel viewModel4 = JK.get(C0rJ8.class);
            Intrinsics.checkNotNullExpressionValue(viewModel4, "provider.get(MusicDetail…lectToLunaVM::class.java)");
            this.o = (C0rJ8) viewModel4;
        }
    }

    public final void KK(C0rKA c0rKA, MusicModel musicModel) {
        ((ReuseMobParamModel) this.q.getValue()).setStartPreloadTime(System.currentTimeMillis());
        ((ReuseMobParamModel) this.q.getValue()).setStayTime(this.e);
        String str = null;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, (Function0) null, 1, (Object) null).getEffectFetchService().fetchEffectModelTask((ReuseMobParamModel) this.q.getValue());
        c0rKA.LJII = (ReuseMobParamModel) this.q.getValue();
        String FK = FK();
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (!TextUtils.isEmpty(musicDetailFragmentData.getCustomizedPropInfo())) {
            C11240rIc c11240rIc = C11240rIc.LIZ;
            MusicDetailFragmentData musicDetailFragmentData2 = this.c;
            if (musicDetailFragmentData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData2 = null;
            }
            String customizedPropInfo = musicDetailFragmentData2.getCustomizedPropInfo();
            c11240rIc.getClass();
            ArrayList LIZ = C11240rIc.LIZ(customizedPropInfo);
            if (LIZ.size() > 1) {
                str = (String) LIZ.get(1);
            }
        }
        c0rKA.LJ(FK, musicModel, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:115|(1:117)|118|(9:120|121|122|123|124|125|126|(1:128)|129)|135|123|124|125|126|(0)|129) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x04b6, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x04b7, code lost:
    
        r2 = kotlin.Result.Companion;
        r3 = kotlin.ResultKt.createFailure(r3);
        kotlin.Result.constructor-impl(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 1315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        super.onActivityResult(i, i2, intent);
        if (i == 0 && i2 == -1 && intent != null && (stringExtra = intent.getStringExtra("MUSIC_TITLE")) != null) {
            MusicDetailViewModel musicDetailViewModel = this.j;
            if (musicDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
                musicDetailViewModel = null;
            }
            musicDetailViewModel.m41(stringExtra);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        ToolsLogUtil.d(0JgE.LIZIZ, "[MusicDetailFragmentV2.kt onCreateView] tools detail, music crash");
        Bundle arguments = getArguments();
        if (arguments != null) {
            MusicDetailFragmentDataProxy.Companion.getClass();
            MusicDetailFragmentData LIZIZ = C0rHX.LIZIZ(arguments);
            this.c = LIZIZ;
            TrackParams trackingParams = LIZIZ.getTrackingParams();
            if (trackingParams != null) {
                0RVk.LJ(trackingParams.getOriginBundle());
            }
            MusicDetailFragmentData musicDetailFragmentData = this.c;
            MusicDetailFragmentData musicDetailFragmentData2 = null;
            if (musicDetailFragmentData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData = null;
            }
            musicDetailFragmentData.setHalfScreen(Boolean.FALSE);
            MusicDetailFragmentData musicDetailFragmentData3 = this.c;
            if (musicDetailFragmentData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData3 = null;
            }
            this.d = 0Hzg.LIZ(musicDetailFragmentData3.getEnterRouteUri());
            C0rIQ c0rIQ = this.k;
            if (c0rIQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDetailFeedViewModel");
                c0rIQ = null;
            }
            MusicDetailFragmentData musicDetailFragmentData4 = this.c;
            if (musicDetailFragmentData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
            } else {
                musicDetailFragmentData2 = musicDetailFragmentData4;
            }
            c0rIQ.a = musicDetailFragmentData2;
        }
        return 13u8.LIZIZ(getContext(), 2131568858, viewGroup, false, -1);
    }
}
