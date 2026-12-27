package com.ss.android.ugc.aweme.challenge.ui;

import X.07MS;
import X.07ah;
import X.09ow;
import X.09pz;
import X.09w6;
import X.0E5R;
import X.0Esc;
import X.0FGi;
import X.0FHk;
import X.0FS9;
import X.0FSA;
import X.0Ffv;
import X.0FoJ;
import X.0N7D;
import X.0hiW;
import X.0hv3;
import X.0id5;
import X.0ifU;
import X.0jET;
import X.0kRb;
import X.0kU9;
import X.0kZO;
import X.0kbY;
import X.0kbZ;
import X.0kba;
import X.0kbb;
import X.0nLq;
import X.0rAE;
import X.0rMV;
import X.0rOr;
import X.C0R7U;
import X.C0RU5;
import X.C0RUK;
import X.C0RVY;
import X.C0RWE;
import X.C0RYI;
import X.C0RYJ;
import X.C0RYK;
import X.C15530RFy;
import X.InterfaceC19390RUu;
import Y.ACListenerS200S0100000_19;
import Y.AObjectS565S0100000_19;
import Y.AObserverS98S0100000_19;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.android.ug.expore.dialog_index.sdk.experiment.ClientDialogIndexSwitchExp;
import com.bytedance.android.ug.expore.dialog_index.sdk.lancet.PageInfoManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.covode.number.Covode;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes13.dex */
public class DetailAwemeListFragment extends C0RUK implements 0kbY, 07MS, 0FoJ, 0hiW, 0N7D<C0RYK>, 0ifU, InterfaceC19390RUu {
    public static final /* synthetic */ int L = 0;
    public boolean A;
    public RecyclerView.ItemDecoration B;
    public Challenge C;
    public boolean D;
    public boolean E;
    public DetailAwemeListProvider K;
    public int d;
    public String e;
    public String f;
    public BaseListPresenter g;
    public String h;
    public String j;
    public DetailAwemeListConfig k;
    public String l;
    public boolean m;
    public float n;
    public RecyclerView o;
    public DmtStatusView p;
    public FrameLayout q;
    public C0RVY r;
    public WrapGridLayoutManager s;
    public 0kba t;
    public int u;
    public C0RWE v;
    public C0RYI w;
    public String x;
    public String y;
    public String z;
    public int c = 3;
    public SparseArray<BaseListPresenter> F = new SparseArray<>();
    public SparseArray<C0RVY> G = new SparseArray<>();
    public SparseBooleanArray H = new SparseBooleanArray();
    public SparseBooleanArray I = new SparseBooleanArray();
    public SparseArray<DmtStatusView> J = new SparseArray<>();

    public interface DetailAwemeListProvider extends Serializable {

        /* renamed from: com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$DetailAwemeListProvider$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Function5 $default$getSpanGroupIndex(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static Function5 $default$getSpanIndex(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static Function1 $default$getSpanSize(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static View $default$onCreateHeaderView(DetailAwemeListProvider detailAwemeListProvider, ViewGroup viewGroup) {
                return null;
            }

            public static void $default$onJumpToDetail(DetailAwemeListProvider detailAwemeListProvider, Aweme aweme) {
            }
        }

        C0RU5 getJumpToVideoParam(C0RU5 c0ru5, Aweme aweme);

        BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity);

        Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanGroupIndex();

        Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanIndex();

        Function1<Integer, Integer> getSpanSize();

        C15530RFy onCreateDetailAwemeViewHolder(View view, String str, 0kbY r3);

        View onCreateHeaderView(ViewGroup viewGroup);

        void onJumpToDetail(Aweme aweme);

        boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i);
    }

    public static abstract class MultiTypeDetailAwemeListProvider implements DetailAwemeListProvider {
        static {
            Covode.recordClassIndex(704014);
        }

        public int getDetailAwemeViewType(int i, Aweme aweme) {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ C0RU5 getJumpToVideoParam(C0RU5 c0ru5, Aweme aweme);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
            return DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
            return DetailAwemeListProvider.CC.$default$getSpanIndex(this);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function1 getSpanSize() {
            return DetailAwemeListProvider.CC.$default$getSpanSize(this);
        }

        public abstract C0R7U onCreateDetailAwemeViewHolder(ViewGroup viewGroup, int i, String str, 0kbY r4);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public C15530RFy onCreateDetailAwemeViewHolder(View view, String str, 0kbY r4) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
            return DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
            DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i);
    }

    static {
        Covode.recordClassIndex(704010);
    }

    public void CK(RecyclerView recyclerView) {
    }

    public DetailAwemeListProvider EK() {
        return null;
    }

    public boolean IK() {
        return false;
    }

    public boolean WK() {
        return true;
    }

    @Override // X.C0RUK
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment";
    }

    @Override // X.C0RUK
    public String getSceneSimpleName() {
        return "DetailAwemeListFragment";
    }

    public boolean isRegisterEventBus() {
        return true;
    }

    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    public final /* synthetic */ void onDelete(09ow r1) {
    }

    public final /* synthetic */ void onItemChanged(int i) {
    }

    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    public final void onItemInserted(List list, int i) {
    }

    public final /* synthetic */ boolean onItemInsertedNew(09pz r2) {
        return false;
    }

    public /* synthetic */ boolean vg() {
        return true;
    }

    @Override // X.InterfaceC19390RUu
    public final View LJJJJZI() {
        return this.o;
    }

    public final void preload() {
        loadMore();
    }

    public WrapGridLayoutManager LK() {
        return new WrapGridLayoutManager(getActivity(), this.c, 0);
    }

    public DmtStatusView.Builder MK() {
        return DmtStatusView.Builder.createDefaultBuilder(getContext());
    }

    public C0RVY NK() {
        return new C0RVY(this.e, this, this, this.K, this.o);
    }

    public final List<Aweme> PK() {
        C0RVY c0rvy = this.r;
        if (c0rvy != null) {
            return ((BaseAdapter) c0rvy).mItems;
        }
        return null;
    }

    @Override // X.InterfaceC19390RUu
    public final boolean T() {
        return this.H.get(this.d, true);
    }

    public final boolean hasMore() {
        return this.I.get(this.d, true);
    }

    public 07ah KK() {
        return new 07ah((int) UIUtils.dip2Px(getContext(), 1.0f));
    }

    @Override // X.InterfaceC19390RUu
    public final void j5() {
        if (isViewValid() && this.o.getChildCount() > 0) {
            this.o.smoothScrollToPosition(0);
        }
    }

    public final void onDestroyView() {
        super.onDestroyView();
        BaseListPresenter baseListPresenter = this.g;
        if (baseListPresenter != null) {
            baseListPresenter.unBindView();
        }
        this.r.LLLLLLLZIL();
        0kba r0 = this.t;
        if (r0 != null) {
            r0.LIZIZ();
        }
    }

    public void onPause() {
        0kba r0;
        super/*com.ss.android.ugc.common.component.fragment.ComponentFragment*/.onPause();
        if (getUserVisibleHint() && (r0 = this.t) != null) {
            r0.LIZIZ();
        }
        try {
            JK();
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
        }
    }

    public void onStop() {
        0kba r0;
        try {
            JK();
        } catch (Exception e) {
            CrashlyticsWrapper.logException(e);
        }
        super/*com.ss.android.ugc.common.component.fragment.ComponentFragment*/.onStop();
        if (getUserVisibleHint() && (r0 = this.t) != null) {
            r0.LIZIZ();
        }
    }

    private void JK() {
        0kbZ childViewHolder;
        if (this.o != null && isViewValid()) {
            int childCount = this.o.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.o, i);
                if (com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = this.o.getChildViewHolder(com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && childViewHolder.getItemViewType() == 0) {
                    childViewHolder.LJJLIIIJLLLLLLLZ();
                }
            }
        }
    }

    public final String QK() {
        int i = this.d;
        if (i != 0 && i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 15) {
                        if (i != 20) {
                            return null;
                        }
                        return "mv_page";
                    }
                    return "prop_page";
                }
                return "poi_page";
            }
            return "challenge";
        }
        return "single_song";
    }

    public final void aL() {
        RecyclerView recyclerView;
        C0RVY c0rvy = this.r;
        if (isViewValid() && (recyclerView = this.o) != null && this.r != null && !c0rvy.I) {
            c0rvy.I = true;
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.o.findViewHolderForAdapterPosition(i);
                if (findViewHolderForAdapterPosition instanceof C0R7U) {
                    C0R7U c0r7u = (C0R7U) findViewHolderForAdapterPosition;
                    c0r7u.m2();
                    LJFF(c0r7u);
                }
            }
        }
    }

    public View createEmptyView() {
        int i;
        int i2 = this.d;
        if (i2 == 4) {
            return LayoutInflater.from(getContext()).inflate(2131561499, (ViewGroup) null);
        }
        if (i2 != 15 && i2 != 0 && i2 != 20) {
            i = 2131831372;
        } else {
            i = 2131831373;
        }
        return GK(i);
    }

    @Override // X.C0RUK, X.C0RUY
    public final JSONObject getRequestId() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = "";
            C0RYJ model = this.g.getModel();
            if (model instanceof C0RYJ) {
                str = model.getRequestId();
            }
            jSONObject.put("request_id", str);
            return jSONObject;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Override // X.InterfaceC19390RUu
    public final void lb() {
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint() && DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkUtils.isNetworkAvailable(getActivity())) {
            oN0(false, false);
            return;
        }
        0kba r0 = this.t;
        if (r0 == null) {
            return;
        }
        r0.LIZIZ();
    }

    public void onResume() {
        if (ClientDialogIndexSwitchExp.isOpen() && (getContext() instanceof IMainActivity)) {
            PageInfoManager.INSTANCE.doOnFragmentResume(new WeakReference(this));
        }
        super/*com.ss.android.ugc.common.component.fragment.ComponentFragment*/.onResume();
        if (getUserVisibleHint()) {
            oN0(false, true);
        }
    }

    @Override // X.InterfaceC19390RUu
    public final void refresh() {
        if (!isViewValid()) {
            return;
        }
        C0RYI c0ryi = this.w;
        boolean z = true;
        if (c0ryi != null) {
            c0ryi.LIZ(true);
        }
        if ((this.p.isLoading() || this.p.mHasLoadSuccess) && !T()) {
            z = false;
        }
        VK(z);
    }

    public final void RK() {
        View GK;
        if (this.d == 4) {
            GK = LayoutInflater.from(getContext()).inflate(2131561500, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GK, 2131404273), new ACListenerS200S0100000_19(this, 39));
        } else {
            GK = GK(2131841489);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(GK, new ACListenerS200S0100000_19(this, 40));
        }
        DmtStatusView dmtStatusView = this.p;
        DmtStatusView.Builder MK = MK();
        MK.setEmptyView(createEmptyView());
        MK.setErrorView(GK);
        dmtStatusView.setBuilder(MK);
    }

    public final void loadMore() {
        boolean sendRequest;
        C0RYI c0ryi;
        this.u = this.d;
        if (this.g != null && !TextUtils.isEmpty(this.f)) {
            DetailAwemeListProvider detailAwemeListProvider = this.K;
            if (detailAwemeListProvider != null && detailAwemeListProvider.sendCustomRequest(this.g, 4)) {
                return;
            }
            if (this.m && !TextUtils.isEmpty(this.x)) {
                sendRequest = this.g.sendRequest(new Object[]{4, this.x, Integer.valueOf(this.u), Boolean.TRUE});
            } else {
                sendRequest = this.g.sendRequest(new Object[]{4, this.f, Integer.valueOf(this.u), Boolean.FALSE});
            }
            if (sendRequest && (c0ryi = this.w) != null) {
                c0ryi.LIZ(false);
            }
        }
    }

    public void initData() {
        boolean z;
        View onCreateHeaderView;
        RK();
        WrapGridLayoutManager LK = LK();
        this.s = LK;
        this.o.setLayoutManager(LK);
        this.o.setOverScrollMode(2);
        07ah KK = KK();
        this.B = KK;
        if (KK != null) {
            this.o.addItemDecoration(KK);
        }
        this.o.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0RYC
            public void onRequestDisallowInterceptTouchEvent(boolean z2) {
            }

            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }

            public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                String str;
                String str2;
                String str3;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                        float y = motionEvent.getY();
                        DetailAwemeListFragment detailAwemeListFragment2 = DetailAwemeListFragment.this;
                        detailAwemeListFragment.n = y - detailAwemeListFragment2.n;
                        String QK = detailAwemeListFragment2.QK();
                        String str4 = 0rAE.LIZ;
                        if (TextUtils.equals("challenge", QK) || TextUtils.equals("single_song", DetailAwemeListFragment.this.QK())) {
                            if (TextUtils.equals("single_song", DetailAwemeListFragment.this.QK())) {
                                str = "music_id";
                                str2 = "music_detail_slide_up";
                                str3 = "music_detail_slide_down";
                            } else {
                                str = "";
                                str2 = "";
                                str3 = str2;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                float f = DetailAwemeListFragment.this.n;
                                if (f > 10.0f) {
                                    EventMapBuilder newBuilder = EventMapBuilder.newBuilder();
                                    newBuilder.appendParam("process_id", DetailAwemeListFragment.this.l);
                                    newBuilder.appendParam(str, DetailAwemeListFragment.this.f);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, newBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment", "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$1", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "0");
                                    return false;
                                }
                                if (f >= -10.0f) {
                                    return false;
                                }
                                EventMapBuilder newBuilder2 = EventMapBuilder.newBuilder();
                                newBuilder2.appendParam("process_id", DetailAwemeListFragment.this.l);
                                newBuilder2.appendParam(str, DetailAwemeListFragment.this.f);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, newBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment", "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$1", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "0");
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                DetailAwemeListFragment.this.n = motionEvent.getY();
                return false;
            }
        });
        0kbb r2 = null;
        if (!0E5R.LIZJ()) {
            r2 = new 0kbb();
            this.o.addOnScrollListener(r2);
        }
        RecyclerView recyclerView = this.o;
        this.t = new 0kba(recyclerView, r2);
        boolean z2 = true;
        0hv3.LIZ(recyclerView, this, 2, true);
        this.o = recyclerView;
        if (this.k.isInDialog) {
            int dp2px = UnitUtils.dp2px(16.0d);
            RecyclerView recyclerView2 = this.o;
            recyclerView2.setPadding(dp2px, recyclerView2.getPaddingTop(), dp2px, this.o.getPaddingBottom());
        }
        FpsRecyclerView fpsRecyclerView = this.o;
        if (fpsRecyclerView instanceof FpsRecyclerView) {
            fpsRecyclerView.setLabel("detail_list");
        }
        FpsMonitorFactory.LIZ(this.e).startRecyclerView(this.o);
        BaseListPresenter baseListPresenter = this.F.get(this.d);
        this.g = baseListPresenter;
        if (baseListPresenter == null) {
            z = true;
        } else {
            z = false;
        }
        DetailAwemeListProvider detailAwemeListProvider = this.K;
        if (detailAwemeListProvider != null) {
            this.g = detailAwemeListProvider.getPresenter(this.d, getActivity());
        }
        BaseListPresenter baseListPresenter2 = this.g;
        if (baseListPresenter2 != null) {
            baseListPresenter2.bindView(new 0Ffv<Aweme>() { // from class: X.0RYB
                public final int a;

                public final void onLoadLatestResult(List<Aweme> list, boolean z3) {
                }

                public final void showLoadLatestError(Exception exc) {
                }

                public final void showLoadLatestLoading() {
                }

                private DmtStatusView LIZ() {
                    if (!DetailAwemeListFragment.this.isViewValid()) {
                        return null;
                    }
                    DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                    if (detailAwemeListFragment.q == null) {
                        return detailAwemeListFragment.p;
                    }
                    return detailAwemeListFragment.J.get(this.a);
                }

                public final void showLoadMoreLoading() {
                    0kRb r0 = DetailAwemeListFragment.this.G.get(this.a);
                    if (r0 != null) {
                        r0.showLoadMoreLoading();
                    }
                }

                public final void showLoading() {
                    DmtStatusView LIZ = LIZ();
                    if (LIZ != null && !LIZ.mHasLoadSuccess) {
                        DetailAwemeListFragment.this.getClass();
                        LIZ.showLoading();
                    }
                }

                public final void showLoadEmpty() {
                    DmtStatusView LIZ = LIZ();
                    if (DetailAwemeListFragment.this.isViewValid()) {
                        if (LIZ != null && LIZ.mHasLoadSuccess) {
                            return;
                        }
                        DetailAwemeListFragment.this.getClass();
                        if (LIZ != null) {
                            DetailAwemeListFragment.this.getClass();
                            LIZ.showEmpty();
                        }
                        DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                        C0RWE c0rwe = detailAwemeListFragment.v;
                        if (c0rwe != null && detailAwemeListFragment.d == this.a) {
                            c0rwe.onLoadResult(detailAwemeListFragment.T(), 1);
                            if (DetailAwemeListFragment.this.T()) {
                                DetailAwemeListFragment.this.v.onFirstLoadCount(0);
                            }
                        }
                        C0RYI c0ryi = DetailAwemeListFragment.this.w;
                        if (c0ryi != null) {
                            c0ryi.getClass();
                        }
                        DetailAwemeListFragment.this.H.put(this.a, false);
                        if (!DetailAwemeListFragment.this.IK()) {
                            return;
                        }
                        DetailAwemeListFragment.this.I.put(this.a, false);
                    }
                }

                {
                    this.a = DetailAwemeListFragment.this.d;
                }

                public final void showLoadMoreError(Exception exc) {
                    0kRb r0 = DetailAwemeListFragment.this.G.get(this.a);
                    if (r0 != null) {
                        r0.showLoadMoreError();
                    }
                    C0RYI c0ryi = DetailAwemeListFragment.this.w;
                    if (c0ryi != null && exc != null) {
                        c0ryi.LIZIZ(exc);
                    }
                }

                public final void showLoadError(Exception exc) {
                    DmtStatusView LIZ = LIZ();
                    if (DetailAwemeListFragment.this.isViewValid()) {
                        if (LIZ != null && LIZ.mHasLoadSuccess) {
                            return;
                        }
                        if (LIZ != null) {
                            0iHs model = DetailAwemeListFragment.this.g.getModel();
                            if (!(model instanceof 0iHs) || CollectionUtils.isEmpty(model.getItems())) {
                                DetailAwemeListFragment.this.getClass();
                                LIZ.showError();
                            }
                        }
                        DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                        C0RWE c0rwe = detailAwemeListFragment.v;
                        if (c0rwe != null && detailAwemeListFragment.d == this.a) {
                            c0rwe.onLoadResult(detailAwemeListFragment.T(), 2);
                            if (DetailAwemeListFragment.this.T()) {
                                DetailAwemeListFragment.this.v.onFirstLoadCount(0);
                            }
                        }
                        C0RYI c0ryi = DetailAwemeListFragment.this.w;
                        if (c0ryi != null && exc != null) {
                            c0ryi.LIZIZ(exc);
                        }
                        DetailAwemeListFragment.this.H.put(this.a, false);
                        if (!DetailAwemeListFragment.this.IK()) {
                            return;
                        }
                        DetailAwemeListFragment.this.I.put(this.a, false);
                    }
                }

                public final void onLoadMoreResult(List<Aweme> list, boolean z3) {
                    if (!DetailAwemeListFragment.this.isViewValid()) {
                        return;
                    }
                    C0RYI c0ryi = DetailAwemeListFragment.this.w;
                    if (c0ryi != null) {
                        c0ryi.LIZJ();
                    }
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    BaseAdapter baseAdapter = DetailAwemeListFragment.this.G.get(this.a);
                    DmtStatusView LIZ = LIZ();
                    if (baseAdapter != null && LIZ != null) {
                        baseAdapter.resetLoadMoreState();
                        if (CollectionUtils.isEmpty(list) && z3) {
                            DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                            if (detailAwemeListFragment.d == this.a) {
                                detailAwemeListFragment.loadMore();
                                return;
                            }
                            return;
                        }
                        List list2 = baseAdapter.mItems;
                        if (list2 == null || list2.size() != list.size() || !list2.containsAll(list)) {
                            DetailAwemeListFragment.this.getClass();
                            List OK = DetailAwemeListFragment.OK(list);
                            DetailAwemeListFragment.this.getClass();
                            baseAdapter.LLLLLJLJLL(OK);
                        }
                        LIZ.setVisibility(4);
                        DetailAwemeListFragment.this.I.put(this.a, z3);
                        DetailAwemeListFragment.this.handleHasMore(z3);
                    }
                }

                public final void onRefreshResult(List<Aweme> list, boolean z3) {
                    int size;
                    if (!DetailAwemeListFragment.this.isViewValid()) {
                        return;
                    }
                    BaseAdapter baseAdapter = DetailAwemeListFragment.this.G.get(this.a);
                    DmtStatusView LIZ = LIZ();
                    if (baseAdapter != null && LIZ != null) {
                        baseAdapter.resetLoadMoreState();
                        DetailAwemeListFragment.this.getClass();
                        baseAdapter.setData(DetailAwemeListFragment.OK(list));
                        DetailAwemeListFragment.this.getClass();
                        if (!CollectionUtils.isEmpty(list)) {
                            LIZ.setLoadSucceed();
                        }
                        LIZ.setVisibility(4);
                        if (!z3) {
                            if (DetailAwemeListFragment.this.d == 4) {
                                baseAdapter.setShowFooter(true);
                                baseAdapter.LLLLIILLL();
                            } else {
                                baseAdapter.setShowFooter(false);
                            }
                            baseAdapter.LLLLIIIILLL((07MS) null);
                        }
                    }
                    DetailAwemeListFragment.this.I.put(this.a, z3);
                    DetailAwemeListFragment detailAwemeListFragment = DetailAwemeListFragment.this;
                    C0RWE c0rwe = detailAwemeListFragment.v;
                    if (c0rwe != null && detailAwemeListFragment.d == this.a) {
                        c0rwe.onLoadResult(detailAwemeListFragment.T(), 0);
                        if (DetailAwemeListFragment.this.T()) {
                            C0RWE c0rwe2 = DetailAwemeListFragment.this.v;
                            if (list == null) {
                                size = 0;
                            } else {
                                size = list.size();
                            }
                            c0rwe2.onFirstLoadCount(size);
                        }
                    }
                    C0RYI c0ryi = DetailAwemeListFragment.this.w;
                    if (c0ryi != null) {
                        c0ryi.LIZJ();
                    }
                    DetailAwemeListFragment.this.H.put(this.a, false);
                    if (DetailAwemeListFragment.this.getUserVisibleHint()) {
                        DetailAwemeListFragment detailAwemeListFragment2 = DetailAwemeListFragment.this;
                        if (detailAwemeListFragment2.d == this.a) {
                            detailAwemeListFragment2.oN0(false, false);
                        }
                    }
                    if (DetailAwemeListFragment.this.d == 4) {
                        PoiMobServiceImpl.LJJIJIIJIL().LJJIIZI(DetailAwemeListFragment.this.g.getModel(), DetailAwemeListFragment.this.e);
                    }
                }
            });
            this.g.LJJIL(this);
            this.F.put(this.d, this.g);
        }
        C0RVY c0rvy = this.G.get(this.d);
        this.r = c0rvy;
        if (c0rvy == null) {
            C0RVY NK = NK();
            this.r = NK;
            NK.LLLLIIIILLL(this);
            C0RVY c0rvy2 = this.r;
            ((0kRb) c0rvy2).j = "detail_list";
            c0rvy2.I = this.D;
            this.G.put(this.d, c0rvy2);
        } else {
            z2 = z;
        }
        DetailAwemeListProvider detailAwemeListProvider2 = this.K;
        if (detailAwemeListProvider2 != null && (onCreateHeaderView = detailAwemeListProvider2.onCreateHeaderView(this.o)) != null) {
            this.r.LLLLLLZ(onCreateHeaderView);
            ((0kRb) this.r).p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0RYH
                public final int getSpanSize(int i) {
                    if (DetailAwemeListFragment.this.r.LLLLLLJ() && i == 0) {
                        return DetailAwemeListFragment.this.c;
                    }
                    return 1;
                }
            };
        }
        if (this.K.getSpanSize() != null || this.K.getSpanIndex() != null || this.K.getSpanGroupIndex() != null) {
            ((0kRb) this.r).p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0RYD
                public final int getSpanSize(int i) {
                    if (DetailAwemeListFragment.this.K.getSpanSize() == null) {
                        if (DetailAwemeListFragment.this.r.LLLLLLJ() && i == 0) {
                            return DetailAwemeListFragment.this.c;
                        }
                        return 1;
                    }
                    return ((Integer) DetailAwemeListFragment.this.K.getSpanSize().invoke(Integer.valueOf(DetailAwemeListFragment.this.r.getBasicItemViewType(i)))).intValue();
                }

                public final int getSpanGroupIndex(int i, int i2) {
                    if (DetailAwemeListFragment.this.K.getSpanGroupIndex() == null) {
                        return super.getSpanGroupIndex(i, i2);
                    }
                    return ((Integer) DetailAwemeListFragment.this.K.getSpanGroupIndex().invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(DetailAwemeListFragment.this.r.getBasicItemViewType(i)), Boolean.valueOf(DetailAwemeListFragment.this.r.LLLLLLJ()), Boolean.valueOf(DetailAwemeListFragment.this.r.isShowFooter()))).intValue();
                }

                public final int getSpanIndex(int i, int i2) {
                    if (DetailAwemeListFragment.this.K.getSpanIndex() == null) {
                        return super.getSpanIndex(i, i2);
                    }
                    return ((Integer) DetailAwemeListFragment.this.K.getSpanIndex().invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(DetailAwemeListFragment.this.r.getBasicItemViewType(i)), Boolean.valueOf(DetailAwemeListFragment.this.r.LLLLLLJ()), Boolean.valueOf(DetailAwemeListFragment.this.r.isShowFooter()))).intValue();
                }
            };
        }
        this.o.setAdapter(this.r);
        this.r.I = this.D;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(getActivity(), 2131845016).show();
        } else if (!this.E && z2) {
            refresh();
        } else if (getUserVisibleHint() && T()) {
            refresh();
        } else if (getUserVisibleHint()) {
            oN0(false, false);
        }
        if (this.q != null) {
            if (this.J.size() == 0) {
                this.J.put(this.d, this.p);
            } else {
                DmtStatusView dmtStatusView = this.p;
                if (dmtStatusView != null) {
                    dmtStatusView.setAlpha(0.0f);
                }
                DmtStatusView dmtStatusView2 = this.J.get(this.d);
                this.p = dmtStatusView2;
                if (dmtStatusView2 == null) {
                    this.p = new DmtStatusView(this.q.getContext());
                    RK();
                    this.q.addView((View) this.p, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
                    this.J.put(this.d, this.p);
                } else {
                    dmtStatusView2.setAlpha(1.0f);
                }
            }
        }
        CK(this.o);
    }

    public final void YK(Challenge challenge) {
        this.C = challenge;
    }

    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    public final void ZK(int i) {
        WrapGridLayoutManager wrapGridLayoutManager = this.s;
        if (wrapGridLayoutManager != null) {
            wrapGridLayoutManager.setSpanCount(i);
        }
    }

    @Override // X.InterfaceC19390RUu
    public final void f3(String str) {
        this.f = str;
        this.m = false;
    }

    public final void handleHasMore(boolean z) {
        0kZO r1 = this.r;
        if (!z) {
            r1.LLLLIIIILLL((07MS) null);
            r1.setShowFooter(true);
            r1.LLLLIILLL();
        }
    }

    public void onBlockUserEvent(09w6 r3) {
        if (r3.LIZJ == 1) {
            refresh();
        }
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        C0RVY c0rvy;
        if (isViewValid() && (c0rvy = this.r) != null) {
            c0rvy.LLLLLZ(followStatus);
        }
    }

    public void setUserVisibleHint(boolean z) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(z);
        if (z) {
            aL();
        }
    }

    public final void SK(int i) {
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
            marginLayoutParams.topMargin = (i / 2) - ((int) UIUtils.dip2Px(getContext(), 72.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, marginLayoutParams);
        }
    }

    @Subscribe
    public void onAntiCrawlerEvent(0nLq r3) {
        String str = r3.LIZ;
        if (str != null) {
            if (str.contains("/aweme/v1/challenge/aweme/?") || str.contains("/aweme/v1/music/fresh/aweme/?")) {
                EventBusWrapper.cancelEventDelivery(r3);
                refresh();
            }
        }
    }

    @Subscribe
    public void onDynamicEvent(0kU9 r3) {
        if (r3.LIZ == 0) {
            oN0(true, false);
            return;
        }
        0kba r0 = this.t;
        if (r0 == null) {
            return;
        }
        r0.LIZIZ();
    }

    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        this.r.notifyItemRemoved(i);
        if (this.r.getBasicItemCount() == 0) {
            this.p.setVisibility(0);
            this.p.showEmpty();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super/*com.ss.android.ugc.common.component.fragment.ComponentFragment*/.onSaveInstanceState(bundle);
        if (bundle != null && WK()) {
            bundle.putSerializable("provider", this.K);
        }
    }

    public static List OK(List list) {
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.isEmpty(list)) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme != null && !aweme.isAd()) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }

    public final DmtTextView GK(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), 2131887864));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), 2131105278));
        dmtTextView.setText(i);
        if (this.A) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), 2131100049));
        }
        return dmtTextView;
    }

    @Subscribe
    public void onVideoEvent(0rOr r4) {
        int i = r4.LIZ;
        if (i == 2) {
            this.g.LJJJIL(AwemeService.LJIJI().getAwemeById((String) r4.LIZIZ));
        } else {
            if (i != 13) {
                return;
            }
            Object obj = r4.LIZIZ;
            if (!(obj instanceof String)) {
                return;
            }
            this.r.LLLLLZL((String) obj);
        }
    }

    @Override // 
    /* renamed from: TK, reason: merged with bridge method [inline-methods] */
    public void LJFF(C0RYK c0ryk) {
        int i;
        String QK = QK();
        if (c0ryk != null && c0ryk.a != 0) {
            boolean z = true;
            if (StringUtils.equal(QK, "single_song")) {
                i = this.d + 4000;
            } else if (StringUtils.equal(QK, "prop_page")) {
                i = this.d + 10000;
            } else {
                if (StringUtils.equal(QK, "mv_page")) {
                    i = this.d + 11000;
                } else if (StringUtils.equal(QK, "poi_page")) {
                    i = 10;
                } else {
                    i = this.d + 3000;
                }
                z = false;
            }
            JSONObject LIZ = RequestIdService.LJ().LIZ(i, (Aweme) c0ryk.a);
            if (z) {
                try {
                    LIZ.put("enter_from", QK);
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            MobClickHelper.onEvent(getContext(), "show", QK, ((Aweme) c0ryk.a).getAid(), this.f, LIZ);
        }
    }

    public void VK(boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.H.put(this.d, false);
        this.u = this.d;
        if (this.g != null && !TextUtils.isEmpty(this.f)) {
            DetailAwemeListProvider detailAwemeListProvider = this.K;
            if (detailAwemeListProvider == null || !detailAwemeListProvider.sendCustomRequest(this.g, 1)) {
                this.g.sendRequest(new Object[]{1, this.f, Integer.valueOf(this.u), Boolean.valueOf(this.m)});
            }
            if (z) {
                this.p.showLoading();
            }
        }
    }

    public void initArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.d = bundle.getInt("detail_aweme_list_type", 0);
        this.e = bundle.getString("event_label", "");
        this.f = bundle.getString("detail_id", "");
        DetailAwemeListConfig detailAwemeListConfig = (DetailAwemeListConfig) bundle.getSerializable("detail_config");
        this.k = detailAwemeListConfig;
        if (detailAwemeListConfig == null) {
            this.k = new DetailAwemeListConfig();
        }
        this.h = bundle.getString("detail_aweme_from", "");
        this.j = bundle.getString("tab_name", "");
        this.l = bundle.getString("process_id", "");
        this.m = bundle.getBoolean("extra_challenge_is_hashtag", false);
        this.x = bundle.getString("extra_challenge_hashtag_name", "");
        this.A = bundle.getBoolean("is_bottomsheet_style", false);
        this.y = bundle.getString("track_params");
        this.z = bundle.getString("search_params");
    }

    public final void oN0(boolean z, boolean z2) {
        0kba r0 = this.t;
        if (r0 != null) {
            r0.LIZ(z, z2);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        ((AmeBaseFragment) this).mUnBinder = new DetailAwemeListFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        DetailAwemeListProvider EK = EK();
        if (EK != null) {
            this.K = EK;
        }
        if (this.K == null && bundle != null && (serializable = bundle.getSerializable("provider")) != null && (serializable instanceof DetailAwemeListProvider)) {
            this.K = (DetailAwemeListProvider) serializable;
        }
        initData();
        IUserService LIZJ = 0FGi.LIZJ();
        AObjectS565S0100000_19 aObjectS565S0100000_19 = new AObjectS565S0100000_19(this, 1);
        0FS9.LIZJ.getClass();
        LIZJ.LJJII(0FSA.LIZ(aObjectS565S0100000_19), new AObserverS98S0100000_19(this, 159));
    }

    public SmartRoute FK(C0RU5 c0ru5, Aweme aweme) {
        SmartRoute buildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
        buildRoute.withParam("id", aweme.getAid());
        buildRoute.withParam("refer", c0ru5.LIZJ);
        buildRoute.withParam("previous_page", this.h);
        String str = "";
        buildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "");
        buildRoute.withParam("video_from", c0ru5.LIZ);
        int i = this.d;
        if (i == 3 || i == 2) {
            str = this.h;
        }
        buildRoute.withParam("video_challenge_profile_from", str);
        buildRoute.withParam("video_type", this.d);
        buildRoute.withParam("profile_enterprise_type", aweme.getEnterpriseType());
        buildRoute.withParam("process_id", this.l);
        buildRoute.withParam(c0ru5.LIZIZ, this.f);
        buildRoute.withParam("tab_name", this.j);
        buildRoute.withParam("structure_enter_method", c0ru5.LJI);
        buildRoute.withParam("extra_sticker_from", c0ru5.LJIIIIZZ);
        buildRoute.withParam("poi_feed_param", c0ru5.LJ);
        buildRoute.withParam("from_group_id", c0ru5.LJFF);
        buildRoute.withParam("track_params", this.y);
        buildRoute.withParam("challenge_task_key", (String) null);
        buildRoute.withParam("prop_search_params", c0ru5.LJII);
        buildRoute.withParam("search_params", this.z);
        return buildRoute;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, 2131561479, viewGroup, false);
        initArguments(getArguments());
        if (this.A && (com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 2131376897)) != null) {
            com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = -1;
        }
        return com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void onClick(View view, Aweme aweme, String str) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        VideoCutDiversionTraceUtil.LIZJ();
        if (aweme != null && getActivity() != null) {
            C0RU5 c0ru5 = new C0RU5();
            c0ru5.LIZJ = str;
            if ("vs_player_detail".equals(this.h)) {
                c0ru5.LIZJ = "vs_player_challenge";
            }
            String QK = QK();
            String str2 = 0rAE.LIZ;
            if (TextUtils.equals("single_song", QK)) {
                c0ru5.LIZLLL = this.l;
            }
            C0RU5 jumpToVideoParam = this.K.getJumpToVideoParam(c0ru5, aweme);
            if (this.g.getModel() != null) {
                List<Aweme> items = this.g.getModel().getItems();
                if (items != null) {
                    for (Aweme aweme2 : items) {
                        if (aweme2 != null) {
                            aweme2.setFromRawChallenge(this.C);
                        }
                    }
                    if (!CollectionUtils.isEmpty(items) && ((Aweme) items.get(0)).isTalentAweme()) {
                        items.remove(0);
                    }
                    this.g.getModel().setItems(items);
                }
                0FHk.LJFF(this.g.getModel());
            }
            if (0Esc.LIZ() && (view.getContext() instanceof Activity)) {
                DetailFeedManager.LIZJ((Activity) view.getContext());
            }
            0id5.LJJIJIL.getClass();
            0jET.LIZJ(str);
            SmartRoute FK = FK(jumpToVideoParam, aweme);
            boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_reuse_external_image", 31744, false);
            if (view != null && (booleanValue || this.A)) {
                FK.withBundleAnimation(ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
            }
            FK.withParam("author_id", aweme.getAuthorUid());
            FK.withParam("diversion_enter_from", getActivity().getIntent().getStringExtra("diversion_enter_from"));
            FK.withParam("from_entrance", getActivity().getIntent().getStringExtra("from_entrance"));
            this.K.onJumpToDetail(aweme);
            FK.open(10086);
            VideoPreLoadHelper.LIZ(aweme);
            0rMV.LJIIIIZZ(str);
        }
    }
}
