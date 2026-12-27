package com.bytedance.android.chunkstreamprediction.network;

import X.0mTV;
import X.12O6;
import X.16Li;
import X.C085017aK;
import X.C085817aS;
import X.C086017aU;
import X.C086117aV;
import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes48.dex */
public class ChunkDataStream<T> {
    public 0mTV<T> LIZIZ;
    public final C086017aU LIZ = new C086017aU();
    public final Map<Class<?>, 16Li> LIZJ = new HashMap();
    public C086117aV LIZLLL = new C086117aV();

    static {
        Covode.recordClassIndex(515365);
    }

    public final List<Header> LIZIZ() {
        SsResponse ssResponse = this.LIZLLL.LIZ;
        if (ssResponse == null) {
            return Collections.emptyList();
        }
        return ssResponse.headers();
    }

    public static <T> ChunkDataStream<T> LIZ(0mTV<T> r1) {
        return new ChunkDataStream<>(r1);
    }

    public final void LJFF(SsResponse<?> ssResponse) {
        this.LIZLLL.LIZ = ssResponse;
    }

    public ChunkDataStream(0mTV<T> r2) {
        this.LIZIZ = r2;
    }

    public final <R> ChunkDataStream<R> LIZLLL(12O6<? super T, ? extends R> r4) {
        ChunkDataStream<R> chunkDataStream = new ChunkDataStream<>(new C085817aS(this, r4));
        this.LIZ.LIZ(chunkDataStream.LIZ);
        chunkDataStream.LIZLLL = this.LIZLLL;
        return chunkDataStream;
    }

    public void subscribe(ChunkDataObserver<T> chunkDataObserver) {
        if (this.LIZIZ != null) {
            this.LIZ.i("ChunkDataStream", "subscribe");
            this.LIZIZ.LIZ(this, new C085017aK(this, chunkDataObserver));
        }
        this.LIZIZ = null;
    }

    public final void LIZJ(Object obj) {
        C086017aU c086017aU = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectSessionParams to ");
        sb.append(obj);
        c086017aU.i("ChunkDataStream", StringBuilderCache.release(sb));
        for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
            if (((Class) entry.getKey()).isAssignableFrom(obj.getClass())) {
                ((16Li) entry.getValue()).LIZ(obj);
            }
        }
    }

    public final void LJ(Class<?> cls, 16Li r5) {
        C086017aU c086017aU = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerParamInjector for ");
        sb.append(cls);
        c086017aU.i("ChunkDataStream", StringBuilderCache.release(sb));
        ((HashMap) this.LIZJ).put(cls, r5);
    }
}
