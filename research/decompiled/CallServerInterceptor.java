package com.bytedance.retrofit2;

import X.0GDG;
import X.0z2U;
import X.C0nKF;
import android.os.SystemClock;
import com.bytedance.covode.number.Covode;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.ttnet.SsCallTTNetExtend;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.ALogControlOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.network.NetworkUtilsLancet;
import com.ss.android.ugc.aweme.services.ApiMonitorService;
import java.io.IOException;
import java.util.List;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes29.dex */
public class CallServerInterceptor<T> implements Interceptor, IMetricsCollect, IRequestInfo {
    public volatile boolean mCanceled;
    public Throwable mCreationFailure;
    public volatile boolean mExecuted;
    public Request mOriginalRequest;
    public volatile SsCall mRawCall;
    public final RequestFactory<T> mRequestFactory;
    public volatile long mThrottleNetSpeed;

    static {
        Covode.recordClassIndex(657830);
    }

    public static SsResponse com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse(CallServerInterceptor callServerInterceptor, Response response, RetrofitMetrics retrofitMetrics) {
        if (HeliosOptimize.shouldSkip(8400101, callServerInterceptor)) {
            return callServerInterceptor.parseResponse(response, retrofitMetrics);
        }
        Object[] objArr = {response, retrofitMetrics};
        if (HeliosOptimize.shouldSkip(8400101, callServerInterceptor, objArr)) {
            return callServerInterceptor.parseResponse(response, retrofitMetrics);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/retrofit2/client/Response;Lcom/bytedance/retrofit2/RetrofitMetrics;)Lcom/bytedance/retrofit2/SsResponse;", 1073868077);
        extraInfo.psm = 0;
        Result preInvoke = heliosApiHook.preInvoke(8400101, "com/bytedance/retrofit2/CallServerInterceptor", "parseResponse", callServerInterceptor, objArr, "com.bytedance.retrofit2.SsResponse", extraInfo);
        return preInvoke.isIntercept() ? (SsResponse) preInvoke.getReturnValue() : callServerInterceptor.parseResponse(response, retrofitMetrics);
    }

    private SsCall createRawCall(Request request) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_createRawCall(this, request);
    }

    private Response executeCall(SsCall ssCall, RetrofitMetrics retrofitMetrics) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_executeCall(this, ssCall, retrofitMetrics);
    }

    public SsResponse parseResponse(Response response, RetrofitMetrics retrofitMetrics) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_parseResponse(this, response, retrofitMetrics);
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }

    public Request request() {
        return this.mOriginalRequest;
    }

    public synchronized boolean isExecuted() {
        return this.mExecuted;
    }

    public void cancel() {
        this.mCanceled = true;
        if (this.mRawCall != null) {
            this.mRawCall.cancel();
        }
    }

    public void doCollect() {
        if (this.mRawCall instanceof IMetricsCollect) {
            this.mRawCall.doCollect();
        }
    }

    public synchronized void resetExecuted() {
        this.mExecuted = false;
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        if (this.mRawCall instanceof IRequestInfo) {
            return this.mRawCall.getRequestInfo();
        }
        return null;
    }

    public CallServerInterceptor(RequestFactory<T> requestFactory) {
        this.mRequestFactory = requestFactory;
    }

    public SsCall com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___(Request request) {
        return this.mRequestFactory.clientProvider.get().newSsCall(request);
    }

    public boolean setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        if (this.mRawCall != null) {
            return this.mRawCall.setThrottleNetSpeed(j);
        }
        return false;
    }

    public SsResponse intercept(Interceptor.Chain chain) {
        Response response;
        Response putCacheResponse;
        RetrofitMetrics metrics = chain.metrics();
        if (metrics != null) {
            metrics.callServerInterceptorTime = System.currentTimeMillis();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        Request request = chain.request();
        this.mOriginalRequest = request;
        if (metrics != null) {
            metrics.priorityLevel = request.getPriorityLevel();
            metrics.requestPriorityLevel = this.mOriginalRequest.getRequestPriorityLevel();
        }
        synchronized (this) {
            if (!this.mExecuted) {
                this.mExecuted = true;
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        Throwable th = this.mCreationFailure;
        if (th != null) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new Exception(this.mCreationFailure);
        }
        Request request2 = this.mOriginalRequest;
        if (request2 != null) {
            request2.setMetrics(metrics);
        }
        if (this.mRequestFactory.cacheServer != null) {
            if (metrics != null) {
                metrics.requestInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
            response = this.mRequestFactory.cacheServer.getCacheResponse(this.mOriginalRequest);
        } else {
            response = null;
        }
        if (response == null) {
            try {
                this.mRawCall = createRawCall(this.mOriginalRequest);
                if (this.mThrottleNetSpeed > 0) {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    this.mRawCall.setThrottleNetSpeed(this.mThrottleNetSpeed);
                    if (metrics != null) {
                        metrics.setThrottleNetSpeedDuration = SystemClock.uptimeMillis() - uptimeMillis2;
                    }
                }
                if (this.mCanceled) {
                    this.mRawCall.cancel();
                }
                if (metrics != null) {
                    metrics.requestInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                    List<Header> headers = this.mOriginalRequest.headers("content-encoding");
                    if (headers != null && headers.size() > 0) {
                        metrics.requestCompressType = this.mOriginalRequest.headers("content-encoding").get(0).getValue();
                    }
                    metrics.recordInterceptorRequestEnd();
                }
                response = executeCall(this.mRawCall, metrics);
                if (metrics != null) {
                    metrics.callserverExecuteSuccess = true;
                }
                ICacheServer iCacheServer = this.mRequestFactory.cacheServer;
                if (iCacheServer != null && (putCacheResponse = iCacheServer.putCacheResponse(this.mOriginalRequest, response)) != null) {
                    response = putCacheResponse;
                }
            } catch (IOException e) {
                e = e;
                this.mCreationFailure = e;
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                this.mCreationFailure = e;
                throw e;
            } catch (Throwable th2) {
                this.mCreationFailure = th2;
                if (th2 instanceof Exception) {
                    throw th2;
                }
                throw new Exception(th2);
            }
        }
        if (metrics != null) {
            List headers2 = response.headers("content-encoding");
            if (headers2 != null) {
                metrics.responseCompressType = ((Header) headers2.get(0)).getValue();
            }
            metrics.recordInterceptorResponseStart(this);
        }
        long uptimeMillis3 = SystemClock.uptimeMillis();
        SsResponse com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse = com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse(this, response, metrics);
        if (metrics != null) {
            metrics.responseInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis3));
        }
        return com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse;
    }

    public Response com_bytedance_retrofit2_CallServerInterceptor__executeCall$___twin___(SsCall ssCall, RetrofitMetrics retrofitMetrics) {
        if (retrofitMetrics != null) {
            retrofitMetrics.executeCallStartTime = SystemClock.uptimeMillis();
        }
        return ssCall.execute();
    }

    public static SsCall com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_createRawCall(CallServerInterceptor callServerInterceptor, Request request) {
        long currentTimeMillis = System.currentTimeMillis();
        SsCall com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___ = callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___(request);
        if (0z2U.LJIIJJI().LJ && NetworkUtilsLancet.getFeedRequestVersion(request) != -1) {
            0z2U.LJIIJJI().LJII(System.currentTimeMillis() - currentTimeMillis, "feed_create_sslcall");
        }
        ALogControlOptAB.LIZ.getClass();
        if (!ALogControlOptAB.LIZ()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createRawCall: start for->");
                sb.append(request.getUrl());
                CrashlyticsWrapper.log(3, "API_URL", StringBuilderCache.release(sb));
                return com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___;
            } catch (Exception e) {
                CrashlyticsWrapper.catchException(e);
            }
        }
        return com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___;
    }

    public SsResponse<T> com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___(Response response, RetrofitMetrics retrofitMetrics) {
        if (response != null) {
            TypedInput body = response.getBody();
            int status = response.getStatus();
            if (status >= 200 && status < 300) {
                if (status != 204 && status != 205) {
                    if (retrofitMetrics != null) {
                        try {
                            retrofitMetrics.toResponseStartTime = SystemClock.uptimeMillis();
                        } catch (Throwable th) {
                            if (retrofitMetrics != null) {
                                retrofitMetrics.responseConvertSuccess = false;
                            }
                            throw th;
                        }
                    }
                    T response2 = this.mRequestFactory.toResponse(body);
                    if (retrofitMetrics != null) {
                        retrofitMetrics.toResponseEndTime = SystemClock.uptimeMillis();
                    }
                    return SsResponse.success(response2, response);
                }
                return SsResponse.success((Object) null, response);
            }
            return SsResponse.error(body, response);
        }
        throw new IOException("SsResponse is null");
    }

    public static Response com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_executeCall(CallServerInterceptor callServerInterceptor, SsCall ssCall, RetrofitMetrics retrofitMetrics) {
        Request request = callServerInterceptor.mOriginalRequest;
        NetworkUtilsLancet.statNetworkStart(request);
        try {
            return callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__executeCall$___twin___(ssCall, retrofitMetrics);
        } catch (Exception e) {
            if (request != null) {
                C0nKF.LIZ.getClass();
                C0nKF.LIZ(request, e);
            }
            throw e;
        }
    }

    public void cancelNormalRequest(boolean z, Throwable th, boolean z2) {
        this.mCanceled = z;
        if (this.mRawCall != null && (this.mRawCall instanceof SsCallTTNetExtend)) {
            this.mRawCall.cancelNormalRequest(th, z2);
        }
    }

    public static SsResponse com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_parseResponse(CallServerInterceptor callServerInterceptor, Response response, RetrofitMetrics retrofitMetrics) {
        Request request = callServerInterceptor.mOriginalRequest;
        boolean z = 0z2U.LJIIJJI().LJ;
        boolean LJ = 0GDG.LJ();
        NetworkUtilsLancet.statParseStart(request, z, LJ);
        try {
            SsResponse<T> com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___ = callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___(response, retrofitMetrics);
            NetworkUtilsLancet.statParseEnd(request, z, LJ);
            if (request != null) {
                ApiMonitorService.Companion.getInstance().addALog(request.getUrl(), com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___);
            }
            return com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___;
        } catch (Throwable th) {
            if ((th instanceof ApiServerException) && response != null && th.getErrorCode() == 8) {
                TTTokenMonitor.LJI(response.getUrl(), response.getHeaders(), AccountProxyService.userService().isLogin());
            }
            throw th;
        }
    }
}
