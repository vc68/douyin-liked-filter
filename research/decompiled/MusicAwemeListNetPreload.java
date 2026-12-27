package com.ss.android.ugc.aweme.music.presenter.preload;

import X.0AYT;
import X.0AYU;
import X.0Rii;
import X.C0rG5;
import X.C0rHX;
import X.C0rI0;
import X.C11200rHy;
import android.os.Bundle;
import com.bytedance.covode.number.Covode;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.music.api.MusicAwemeApi;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes32.dex */
public final class MusicAwemeListNetPreload implements C0rI0<Object, Unit> {
    static {
        Covode.recordClassIndex(800102);
    }

    @Override // X.C0rI0
    public 0AYU getPreloadStrategy() {
        return 0AYT.LIZ();
    }

    @Override // X.C0rI0
    public boolean handleException(IOException iOException) {
        int i = 0AYT.LIZ;
        throw iOException;
    }

    @Override // X.InterfaceC11210rHz
    public boolean enable(Bundle bundle) {
        int i = 0AYT.LIZ;
        int i2 = C11200rHy.LIZ;
        return true;
    }

    @Override // X.C0rI0
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        Object createFailure;
        Intrinsics.checkNotNullParameter(function1, "create");
        try {
            Result.Companion companion = Result.Companion;
            MusicDetailFragmentDataProxy.Companion.getClass();
            MusicDetailFragmentData LIZIZ = C0rHX.LIZIZ(bundle);
            C0rG5.LIZ.getClass();
            MusicAwemeList LIZLLL = MusicAwemeApi.LIZLLL(C0rG5.LIZIZ(LIZIZ));
            Intrinsics.checkNotNullExpressionValue(LIZLLL, "queryMusicAwemeList(\n   …m(pageData)\n            )");
            0Rii.LIZ(LIZLLL);
            createFailure = Unit.INSTANCE;
            Result.constructor-impl(createFailure);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            createFailure = ResultKt.createFailure(th);
            Result.constructor-impl(createFailure);
        }
        Throwable th2 = Result.exceptionOrNull-impl(createFailure);
        if (th2 != null) {
            EnsureManager.ensureNotReachHere(th2, "MusicAwemeListNetPreload preload error");
        }
    }
}
