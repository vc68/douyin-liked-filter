package com.ss.android.ugc.aweme.music.ui;

import X.07yv;
import X.0RCb;
import X.0kDi;
import X.13u8;
import X.C0rHZ;
import X.C0rJ5;
import Y.AObjectS191S0000000_37;
import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.page_params.base.BasePageData;
import com.bytedance.android.ug.expore.dialog_index.sdk.experiment.ClientDialogIndexSwitchExp;
import com.bytedance.android.ug.expore.dialog_index.sdk.lancet.PageInfoManager;
import com.bytedance.apm.agent.v2.instrumentation.ActivityAgent;
import com.bytedance.covode.number.Covode;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.jarvis.experiencemap.UserExpMapManager;
import com.bytedance.jarvis.experiencemap.usersense.touch.InteractionEvent;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes32.dex */
public class MusicDetailActivity extends AmeSSActivity implements 0RCb {
    public static final /* synthetic */ int d = 0;
    public final List<07yv> a = new ArrayList();
    public final IAVPerformance b = IExternalService.Companion.getOrDefault().monitorService().provideAVPerformance();
    public MusicDetailActivityData c;

    static {
        Covode.recordClassIndex(800227);
    }

    public final void onWindowFocusChanged(boolean z) {
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onWindowFocusChanged", true);
        super.onWindowFocusChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void finish() {
        super.finish();
        0kDi.LIZ(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDestroy() {
        if (ClientDialogIndexSwitchExp.isOpen()) {
            PageInfoManager.INSTANCE.doOnActivityDestroy(new WeakReference(this));
        }
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar with = ImmersionBar.with(this);
        with.statusBarColor(2131099720);
        with.autoStatusBarDarkModeEnable(true);
        with.init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onStart() {
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onStart", true);
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        IExternalService.Companion.getOrDefault().benchmarkService().startBenchmark(4);
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onStart", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onStop() {
        super.onStop();
        IExternalService.Companion.getOrDefault().benchmarkService().stopBenchmark();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onResume", true);
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.b.step("music_detail_page", "onResume");
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS191S0000000_37(15))).booleanValue()) {
            IPageWhitelistService LIZ = DowngradePageWhitelistServiceImpl.LIZ();
            IVideoPendant LIZIZ = PendantFactoryImpl.LJI().LIZIZ();
            boolean shouldShowInPage = LIZ.shouldShowInPage("music_detail");
            if (LIZIZ != null) {
                LIZIZ.mobPendantVisible(shouldShowInPage, "music_detail", this);
            }
        }
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onResume", false);
    }

    public final Analysis getAnalysis() {
        long j;
        long j2;
        String metaSongId;
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        long j3 = 0;
        try {
            j2 = Long.parseLong(this.c.getMusicId());
            try {
                j3 = Long.parseLong(this.c.getAwemeId());
                MusicDetailActivityData musicDetailActivityData = this.c;
                String str3 = "";
                if (musicDetailActivityData == null || musicDetailActivityData.getMetaSongId() == null) {
                    metaSongId = "";
                } else {
                    metaSongId = this.c.getMetaSongId();
                }
                MusicDetailActivityData musicDetailActivityData2 = this.c;
                if (musicDetailActivityData2 == null || musicDetailActivityData2.getMusicId() == null) {
                    str = "";
                } else {
                    str = this.c.getMusicId();
                }
                MusicDetailActivityData musicDetailActivityData3 = this.c;
                if (musicDetailActivityData3 == null || musicDetailActivityData3.getPreviousPage() == null) {
                    str2 = "";
                } else {
                    str2 = this.c.getPreviousPage();
                }
                MusicDetailActivityData musicDetailActivityData4 = this.c;
                if (musicDetailActivityData4 != null && musicDetailActivityData4.getEnterMethod() != null) {
                    str3 = this.c.getEnterMethod();
                }
                jSONObject.put("enter_method", str3).put("meta_song_id", metaSongId).put("music_id", str).put("previous_page", str2);
            } catch (Exception e) {
                e = e;
                j = j3;
                j3 = j2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j2 = j3;
                j3 = j;
                Analysis analysis = new Analysis();
                analysis.setLabelName("single_song");
                analysis.setExt_value(j2);
                analysis.setValue(j3);
                analysis.setOpt_json(jSONObject);
                return analysis;
            }
        } catch (Exception e2) {
            e = e2;
            j = 0;
        }
        Analysis analysis2 = new Analysis();
        analysis2.setLabelName("single_song");
        analysis2.setExt_value(j2);
        analysis2.setValue(j3);
        analysis2.setOpt_json(jSONObject);
        return analysis2;
    }

    public final void registerActivityOnKeyDownListener(07yv r2) {
        if (!this.a.contains(r2)) {
            this.a.add(r2);
        }
    }

    public final void unRegisterActivityOnKeyDownListener(07yv r2) {
        List<07yv> list = this.a;
        if (list != null) {
            ((ArrayList) list).remove(r2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(Bundle bundle) {
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onCreate", true);
        String name = getClass().getName();
        List activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.b.start("music_detail_page", "onCreate_start");
        if (ClientDialogIndexSwitchExp.isOpen()) {
            PageInfoManager.INSTANCE.doOnActivityCreate(new WeakReference(this));
        }
        super.onCreate(bundle);
        setContentView(13u8.LIZ(this, 2131567597));
        findViewById(2131369211).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), 2131099720));
        MusicDetailActivityData create = MusicDetailActivityDataProxy.create(getIntent().getExtras());
        this.c = create;
        if (TextUtils.isEmpty(create.getMusicId()) && TextUtils.isEmpty(this.c.getPartnerMusicId())) {
            finish();
        } else {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
            Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("music_detail_fragment_tag");
            if (findFragmentByTag == null) {
                C0rJ5 c0rJ5 = MusicDetailFragment.t;
                C0rHZ c0rHZ = new C0rHZ(((BasePageData) this.c).originBundle);
                c0rJ5.getClass();
                findFragmentByTag = new MusicDetailFragment();
                findFragmentByTag.setArguments(c0rHZ.LIZ);
            }
            findFragmentByTag.setUserVisibleHint(true);
            beginTransaction.replace(2131369211, findFragmentByTag, "music_detail_fragment_tag");
            beginTransaction.commit();
            if (this.c.getEnterTimestamp() != null) {
                final long longValue = currentTimeMillis - this.c.getEnterTimestamp().longValue();
                Task.callInBackground(new Callable() { // from class: X.0rPl
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MusicDetailActivity.m2(MusicDetailActivity.this, longValue);
                        return null;
                    }
                });
            }
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS191S0000000_37(16))).booleanValue() && DowngradePageWhitelistServiceImpl.LIZ().shouldShowInPage("music_detail")) {
            PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig((ViewGroup) findViewById(R.id.content), "single_song");
        }
        this.b.step("music_detail_page", "onCreate_end");
        ActivityAgent.onTrace("com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "onCreate", false);
    }

    public static /* synthetic */ void m2(MusicDetailActivity musicDetailActivity, long j) {
        musicDetailActivity.getClass();
        EventMapBuilder newBuilder = EventMapBuilder.newBuilder();
        newBuilder.appendParam("enter_from", musicDetailActivity.c.getPreviousPage());
        newBuilder.appendParam("enter_method", musicDetailActivity.c.getEnterMethod());
        newBuilder.appendParam("duration", j);
        newBuilder.appendParam("music_id", musicDetailActivity.c.getMusicId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_enter_music_detail_duration", (Map<String, String>) newBuilder.builder(), "com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "lambda$mobEnterDuration$6", "(J)Ljava/lang/Object;", "0");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (UserExpMapManager.isEnabled() && interactionEventType > 0) {
            InteractionEvent.interact(interactionEventType, getClass().getName(), System.currentTimeMillis(), (Map) null);
        }
        if (!isViewValid()) {
            return false;
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (((07yv) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super/*androidx.appcompat.app.AppCompatActivity*/.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && i2 == -1) {
            MusicPassThroughResult serializableExtra = intent.getSerializableExtra(MusicPassThroughResult.class.getName());
            if (serializableExtra != null && this.c.getChooseMusicRequest() != null) {
                serializableExtra.setMusicOrigin("banner");
            }
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        }
    }
}
