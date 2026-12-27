package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.001g;
import X.00Jk;
import X.09q2;
import X.0nS3;
import X.0qFy;
import X.0qFz;
import X.AbstractC17470Mvo;
import X.C10240Mk9;
import X.C10370MkM;
import X.C11900Mmp;
import X.C13290Mp4;
import X.C14140MqR;
import X.C14590MrA;
import X.C17300MvX;
import X.InterfaceC10670Mkq;
import X.InterfaceC16720Mub;
import X.InterfaceC17030Mv6;
import X.InterfaceC17310MvY;
import X.InterfaceC37370Nmo;
import Y.ARunnableS145S0100000_16;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine;
import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2LoadingOptExperiment;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.ModuleLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS319S0000000_16;
import kotlin.jvm.internal.AFLambdaS376S0000000_16;
import kotlin.jvm.internal.ALambdaS537S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public final class ChunkStreamNetworkCore<T extends InterfaceC37370Nmo> extends AbstractC17470Mvo<T> {
    public static final TransmitThreadPoolExecutor LJIIIIZZ;
    public final ModuleLiveData<C10370MkM<T>> LJFF;
    public Set<09q2<C10240Mk9<T>>> LJI;
    public SearchResultShowEvent LJII;

    public static final class ChunkStateMachineImpl<T extends InterfaceC37370Nmo> extends ChunkStateMachine<T> {
        public final ChunkStreamNetworkCore<T> LJ;
        public final RequestType LJFF;
        public final Map<String, Object> LJI;
        public final SearchResultShowEvent LJII;
        public final String LJIIIIZZ;
        public C17300MvX LJIIIZ;
        public 0qFy LJIIJ;
        public Task<?> LJIIJJI;
        public T LJIIL;
        public int LJIILIIL;
        public boolean LJIILJJIL;
        public boolean LJIILL;

        static {
            Covode.recordClassIndex(727922);
        }

        public final C17300MvX LJIIZILJ() {
            C17300MvX c17300MvX = this.LJIIIZ;
            if (c17300MvX != null) {
                return c17300MvX;
            }
            Intrinsics.throwUninitializedPropertyAccessException("extra");
            return null;
        }

        private final boolean LJIJ() {
            Task<?> task = this.LJIIJJI;
            if (task != null && task.isCancelled()) {
                return true;
            }
            0qFy r0 = this.LJIIJ;
            if (r0 != null && r0.LIZIZ()) {
                return true;
            }
            return false;
        }

        public static void LJIJJ(ChunkMetrics chunkMetrics) {
            chunkMetrics.LJ = System.currentTimeMillis();
        }

        public final /* bridge */ /* synthetic */ void onNext(Object obj) {
            LJIIJJI((InterfaceC37370Nmo) obj);
        }

        public static void LJIJI(InterfaceC37370Nmo interfaceC37370Nmo) {
            if (interfaceC37370Nmo instanceof C14590MrA) {
                ((C14590MrA) interfaceC37370Nmo).LIZ().LJIIIIZZ = System.currentTimeMillis();
            }
        }

        public final void LIZLLL(T t) {
            boolean z;
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onBusinessDataReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onBusinessDataReceived");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            ModuleLiveData<C10370MkM<T>> moduleLiveData = this.LJ.LJFF;
            C10370MkM c10370MkM = new C10370MkM(this.LJFF, ChunkStreamSignal.ON_BUSINESS_DATA_RECEIVED, t, LJIIZILJ());
            if (this.LJIILL) {
                z = true;
            } else {
                z = this.LJIILJJIL;
            }
            moduleLiveData.LIZLLL(c10370MkM, new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 30), z);
        }

        public final void LJ(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onForecastPatchReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onForecastPatchReceived");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                ChunkMetrics LIZ = c14590MrA.LIZ();
                LIZ.getClass();
                LIZ.LJIJJ = "type_patch";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            ModuleLiveData.LJII(this.LJ.LJFF, new C10370MkM(this.LJFF, ChunkStreamSignal.ON_PATCH_DATA_RECEIVED, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 31), 2);
        }

        public final void LJFF(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onForecastReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onForecastReceived");
            this.LJIILJJIL = false;
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                ChunkMetrics LIZ = c14590MrA.LIZ();
                LIZ.getClass();
                LIZ.LJIJJ = "type_forecast";
                this.LJIILL = c14590MrA.n;
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            ModuleLiveData.LJII(this.LJ.LJFF, new C10370MkM(this.LJFF, ChunkStreamSignal.ON_FORECAST_DATA_RECEIVED, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 32), 2);
            this.LJIIL = t;
        }

        public final void LJI(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onGlobalDataReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onGlobalDataReceived");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
                if (c14590MrA.r != null) {
                    0nS3.LJ(this.LJIIIIZZ, "post dynamic tab data chunk");
                    this.LJ.LJFF.LIZLLL(new C10370MkM(this.LJFF, ChunkStreamSignal.ON_DYNAMIC_TAB_DATA_RECEIVED, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 33), this.LJIILJJIL);
                    return;
                }
                0nS3.LIZJ(this.LJIIIIZZ, "dynamicTabData is null at onGlobalDataReceived", (Throwable) null);
            }
        }

        public final void LJIIIIZZ(Throwable th) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChunkStateMachineImpl.onHandleFailed ");
                sb.append(Log.getStackTraceString(th));
                searchResultShowEvent.LIZ(StringBuilderCache.release(sb));
            }
            String str = this.LJIIIIZZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ChunkStateMachineImpl.onHandleFailed ");
            sb2.append(Log.getStackTraceString(th));
            0nS3.LJ(str, StringBuilderCache.release(sb2));
            if (LJIJ()) {
                return;
            }
            ChunkStreamNetworkCore<T> chunkStreamNetworkCore = this.LJ;
            chunkStreamNetworkCore.LIZJ = null;
            this.LJIIL = null;
            chunkStreamNetworkCore.LIZLLL.LIZLLL(new C14140MqR(this.LJFF, LoadState.ERROR, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, null, th, 64), AFLambdaS319S0000000_16.get$arr$(290), this.LJIILJJIL);
        }

        public final void LJIIJ(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onMissSignalReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onMissSignalReceived");
            this.LJIILJJIL = true;
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                ChunkMetrics LIZ = c14590MrA.LIZ();
                LIZ.getClass();
                LIZ.LJIJJ = "type_miss_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            ModuleLiveData.LJII(this.LJ.LJFF, new C10370MkM(this.LJFF, ChunkStreamSignal.FORECAST_MISS, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 36), 2);
        }

        public final void LJIIL(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onRealDataReceivedAfterHit");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onRealDataReceivedAfterHit");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            this.LJ.LJFF.LIZLLL(new C10370MkM(this.LJFF, ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 37), this.LJIILJJIL);
        }

        public final void LJIILIIL(T t) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            C10370MkM c10370MkM = new C10370MkM(this.LJFF, ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS, t, LJIIZILJ());
            this.LJ.LIZLLL.LIZLLL(new C14140MqR(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, c10370MkM, null, 128), AFLambdaS319S0000000_16.get$arr$(290), this.LJIILJJIL);
            this.LJ.LJFF.LIZLLL(c10370MkM, new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 38), this.LJIILJJIL);
        }

        public final void LJIILJJIL(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onSequentialRealDataReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onSequentialRealDataReceived");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            this.LJ.LJFF.LIZLLL(new C10370MkM(this.LJFF, ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 39), this.LJIILJJIL);
        }

        public final void LJII(boolean z) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onHandleComplete");
            }
            String str = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChunkStateMachineImpl.onHandleComplete, illegalState: ");
            sb.append(z);
            0nS3.LJ(str, StringBuilderCache.release(sb));
            if (LJIJ()) {
                return;
            }
            ChunkStreamNetworkCore<T> chunkStreamNetworkCore = this.LJ;
            chunkStreamNetworkCore.LIZJ = null;
            this.LJIIL = null;
            if (z) {
                chunkStreamNetworkCore.LIZLLL.LIZLLL(new C14140MqR(this.LJFF, LoadState.ERROR, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, null, new ChunkStreamEndAtIllegalStateException(), 64), AFLambdaS319S0000000_16.get$arr$(290), this.LJIILJJIL);
            }
            this.LJ.LIZLLL.LIZLLL(new C14140MqR(this.LJFF, LoadState.FINISH, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, null, null, 192), AFLambdaS319S0000000_16.get$arr$(290), this.LJIILJJIL);
        }

        public final void LJIIIZ(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onHitSignalReceived");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onHitSignalReceived");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                LJIJJ(c14590MrA.LIZ());
                ChunkMetrics LIZ = c14590MrA.LIZ();
                LIZ.getClass();
                LIZ.LJIJJ = "type_hit_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c14590MrA.LIZ());
                }
            }
            RequestType requestType = this.LJFF;
            ChunkStreamSignal chunkStreamSignal = ChunkStreamSignal.FORECAST_HIT;
            C10370MkM c10370MkM = new C10370MkM(requestType, chunkStreamSignal, this.LJIIL, LJIIZILJ());
            if (Chunk2LoadingOptExperiment.LIZIZ()) {
                ModuleLiveData.LJII(this.LJ.LJFF, new C10370MkM(this.LJFF, chunkStreamSignal, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 34), 2);
                ModuleLiveData.LJFF(this.LJ.LIZLLL, new C14140MqR(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, c10370MkM, null, 128));
            } else {
                ModuleLiveData.LJII(this.LJ.LIZLLL, new C14140MqR(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIIZILJ().LIZ, LJIIZILJ().LIZIZ, LJIIZILJ().LIZJ, c10370MkM, null, 128), null, 6);
                ModuleLiveData.LJII(this.LJ.LJFF, new C10370MkM(this.LJFF, chunkStreamSignal, t, LJIIZILJ()), new ALambdaS537S0200000_16(this, (ChunkStateMachineImpl<int>) t, 35), 2);
            }
        }

        public final void LJIIJJI(T t) {
            Intrinsics.checkNotNullParameter(t, "data");
            if (LJIJ()) {
                return;
            }
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onNext");
            }
            0nS3.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onNext");
            if (t instanceof C14590MrA) {
                C14590MrA c14590MrA = (C14590MrA) t;
                int i = this.LJIILIIL;
                this.LJIILIIL = i + 1;
                ChunkMetrics chunkMetrics = new ChunkMetrics(i, c14590MrA.j, t.ack(), System.currentTimeMillis());
                C14590MrA c14590MrA2 = (C14590MrA) t;
                String valueOf = String.valueOf(i);
                Intrinsics.checkNotNullParameter(valueOf, "<set-?>");
                c14590MrA2.e = valueOf;
                c14590MrA.d = chunkMetrics;
                c14590MrA2.f = this.LJI;
            }
            C13290Mp4.LIZ.getClass();
            if (C13290Mp4.LIZ()) {
                Iterator<09q2<C10240Mk9<T>>> it = this.LJ.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onChanged(new C10370MkM(this.LJFF, ChunkStreamSignal.RAW, t, LJIIZILJ()));
                }
            }
            super.LJIIJJI(t);
            C13290Mp4.LIZ.getClass();
            if (!C13290Mp4.LIZ()) {
                Iterator<09q2<C10240Mk9<T>>> it2 = this.LJ.LJI.iterator();
                while (it2.hasNext()) {
                    it2.next().onChanged(new C10370MkM(this.LJFF, ChunkStreamSignal.RAW, t, LJIIZILJ()));
                }
            }
        }

        public ChunkStateMachineImpl(ChunkStreamNetworkCore<T> chunkStreamNetworkCore, RequestType requestType, Map<String, ? extends Object> map, SearchResultShowEvent searchResultShowEvent) {
            Intrinsics.checkNotNullParameter(chunkStreamNetworkCore, "core");
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(map, "requestParams");
            this.LJ = chunkStreamNetworkCore;
            this.LJFF = requestType;
            this.LJI = map;
            this.LJII = searchResultShowEvent;
            this.LJIIIIZZ = "ChunkStreamNetworkCore";
            this.LJIILJJIL = true;
        }
    }

    static {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        Covode.recordClassIndex(727921);
        if (001g.LIZ) {
            transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        } else {
            transmitThreadPoolExecutor = null;
        }
        LJIIIIZZ = transmitThreadPoolExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChunkStreamNetworkCore(InterfaceC17030Mv6 interfaceC17030Mv6) {
        super(interfaceC17030Mv6, ResponseType.CHUNK_STREAM);
        Intrinsics.checkNotNullParameter(interfaceC17030Mv6, "api");
        this.LJFF = new ModuleLiveData<>();
        this.LJI = new LinkedHashSet();
    }

    public final void LJII(LifecycleOwner lifecycleOwner, final Observer<C10240Mk9<T>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof 09q2) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore$observeResponse$1
                public final /* synthetic */ ChunkStreamNetworkCore<T> a;

                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJI.remove(observer);
                }

                {
                    this.a = this;
                }
            });
            this.LJI.add(observer);
        } else {
            this.LJFF.LIZ(lifecycleOwner, observer);
        }
    }

    @Override // X.AbstractC17470Mvo
    public final Pair<Task<?>, C17300MvX> LIZJ(final RequestType requestType, final Map<String, Object> map, final C11900Mmp c11900Mmp, Set<? extends InterfaceC10670Mkq> set, Map<Executor, ? extends Set<InterfaceC17310MvY>> map2, Set<? extends InterfaceC16720Mub> set2) {
        0qFz r0;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(map, "params");
        Intrinsics.checkNotNullParameter(set, "paramInterceptors");
        Intrinsics.checkNotNullParameter(map2, "responseHandlers");
        Intrinsics.checkNotNullParameter(set2, "requestTaskPrefetchers");
        final ChunkStateMachineImpl chunkStateMachineImpl = new ChunkStateMachineImpl(this, requestType, map, this.LJII);
        chunkStateMachineImpl.LJIILLIIL();
        ModuleLiveData.LJFF.getClass();
        ModuleLiveData.LJII.LJIIIZ();
        SearchResultShowEvent searchResultShowEvent = this.LJII;
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LIZ("ChunkStreamNetworkCore.doRequest");
        }
        0nS3.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest");
        Pair<Task<?>, C17300MvX> LIZJ = super.LIZJ(requestType, map, c11900Mmp, set, map2, set2);
        final Task<?> task = (Task) LIZJ.component1();
        final C17300MvX c17300MvX = (C17300MvX) LIZJ.component2();
        Intrinsics.checkNotNullParameter(c17300MvX, "<set-?>");
        chunkStateMachineImpl.LJIIIZ = c17300MvX;
        chunkStateMachineImpl.LJIIJJI = task;
        0qFy r02 = chunkStateMachineImpl.LJIIJ;
        if (r02 != null) {
            r02.LIZ().LIZIZ(new ARunnableS145S0100000_16(chunkStateMachineImpl, 107));
        }
        final long j = 00Jk.LIZ;
        final ExecutorService executorService = LJIIIIZZ;
        if (executorService == null) {
            executorService = Task.BACKGROUND_EXECUTOR;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.checkNotNull(task, "null cannot be cast to non-null type bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<T of com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore>>");
        Continuation continuation = new Continuation() { // from class: X.0MzP
            public final Object then(Task task2) {
                if (j > 0) {
                    Ref.ObjectRef<C19690MzO> objectRef2 = objectRef;
                    C19710MzQ c19710MzQ = C19710MzQ.LIZ;
                    ExecutorService executorService2 = executorService;
                    Intrinsics.checkNotNullExpressionValue(executorService2, "executor");
                    long j2 = j;
                    c19710MzQ.getClass();
                    C19690MzO LIZ = C19710MzQ.LIZ(executorService2, j2);
                    LIZ.LIZJ = AFLambdaS376S0000000_16.get$arr$(21);
                    objectRef2.element = LIZ;
                }
                return Unit.INSTANCE;
            }
        };
        0qFy r03 = this.LIZJ;
        0qFz r2 = null;
        if (r03 != null) {
            r0 = r03.LIZ();
        } else {
            r0 = null;
        }
        Task continueWith = task.continueWith(continuation, r0);
        Continuation continuation2 = new Continuation() { // from class: X.0MzL
            public final Object then(Task task2) {
                C19690MzO c19690MzO = (C19690MzO) objectRef.element;
                if (c19690MzO != null) {
                    c19690MzO.LIZ = true;
                    Runnable runnable = c19690MzO.LIZIZ;
                    if (runnable != null) {
                        ThreadUtils.LIZ(runnable);
                        c19690MzO.LIZIZ = null;
                    }
                }
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZ("ChunkStreamNetworkCore.doRequest.continueWith");
                }
                0nS3.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith");
                if (task2 != null) {
                    if (task2.isFaulted()) {
                        ChunkStreamNetworkCore<T> chunkStreamNetworkCore = this;
                        chunkStreamNetworkCore.LIZJ = null;
                        SearchResultShowEvent searchResultShowEvent3 = chunkStreamNetworkCore.LJII;
                        if (searchResultShowEvent3 != null) {
                            searchResultShowEvent3.LIZ("ChunkStreamNetworkCore.doRequest.continueWith isFaulted");
                        }
                        0nS3.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith isFaulted");
                        ModuleLiveData.LJFF(this.LIZLLL, new C14140MqR(requestType, LoadState.ERROR, ResponseType.CHUNK_STREAM, map, c11900Mmp, c17300MvX.LIZJ, null, task2.getError(), 64));
                    } else if (!task2.isCancelled()) {
                        ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
                        if (chunkDataStream != null) {
                            SearchResultShowEvent searchResultShowEvent4 = this.LJII;
                            if (searchResultShowEvent4 != null) {
                                searchResultShowEvent4.LIZ("ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                            }
                            0nS3.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                        }
                        ChunkStreamNetworkCore.ChunkStateMachineImpl<T> chunkStateMachineImpl2 = chunkStateMachineImpl;
                        final ChunkStreamNetworkCore<T> chunkStreamNetworkCore2 = this;
                        chunkStateMachineImpl2.LJIIJ = chunkStreamNetworkCore2.LIZJ;
                        if (chunkDataStream != null) {
                            chunkDataStream.LIZ.LIZ(new Logger() { // from class: X.0MzM
                                public final void e(String str, String str2) {
                                    Intrinsics.checkNotNullParameter(str, "tag");
                                    Intrinsics.checkNotNullParameter(str2, "msg");
                                    SearchResultShowEvent searchResultShowEvent5 = chunkStreamNetworkCore2.LJII;
                                    if (searchResultShowEvent5 != null) {
                                        searchResultShowEvent5.LIZ(str2);
                                    }
                                    0nS3.LIZJ(str, str2, (Throwable) null);
                                }

                                public final void i(String str, String str2) {
                                    Intrinsics.checkNotNullParameter(str, "tag");
                                    Intrinsics.checkNotNullParameter(str2, "msg");
                                    SearchResultShowEvent searchResultShowEvent5 = chunkStreamNetworkCore2.LJII;
                                    if (searchResultShowEvent5 != null) {
                                        searchResultShowEvent5.LIZ(str2);
                                    }
                                    0nS3.LJ(str, str2);
                                }
                            });
                            chunkDataStream.subscribe(chunkStateMachineImpl);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        0qFy r04 = this.LIZJ;
        if (r04 != null) {
            r2 = r04.LIZ();
        }
        continueWith.continueWith(continuation2, executorService, r2);
        return new Pair<>(task, c17300MvX);
    }
}
