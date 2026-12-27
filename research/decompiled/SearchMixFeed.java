package com.ss.android.ugc.aweme.discover.mixfeed;

import X.00ao;
import X.02XB;
import X.0KE5;
import X.0Qx4;
import X.AbstractC23160NBx;
import X.C0N6C;
import X.C0NAS;
import X.C0NAV;
import X.C0NCR;
import X.C0NCU;
import X.C0NCX;
import X.C0NCZ;
import X.C0NG2;
import X.C0NVN;
import X.C18330MxC;
import X.C35940NkV;
import X.C38070Nnw;
import X.InterfaceC17210MvO;
import X.InterfaceC18340MxD;
import X.InterfaceC23190NCa;
import X.InterfaceC23200NCb;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.covode.number.Covode;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.patch.PatchElement;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdVideoBrandExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.commercialize.model.SearchCommerceInfoStruct;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchDslSimplify;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.MixCommentInfo;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.SearchCarBrandAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchCarModelAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchHomeStay;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.discover.model.SearchMovie;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchOperationInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPoi;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.SearchXiGuaVideo;
import com.ss.android.ugc.aweme.discover.model.SubSearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.model.Article;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLayoutTypeExp;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.gson.OrgJSONObjectAdapter;
import com.ss.android.ugc.aweme.search.model.CardProtocalStruct;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.model.card.HostData;
import com.ss.android.ugc.aweme.search.model.card.IChannelLogData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes9.dex */
public class SearchMixFeed extends BaseFlowFeed implements InterfaceC23200NCb, InterfaceC23190NCa, ISearchData, C0N6C, IChannelLogData, FeedbackData, InterfaceC17210MvO, InterfaceC18340MxD, ICommonSubBusinessData, ISearchPrefetchResource {
    public transient int actualItemCount;

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public SearchAdData adData;
    public String adInfoList;

    @SerializedName("ad_module_info")
    public C38070Nnw adModuleInfo;

    @SerializedName("ala_src")
    public String alaSrc;

    @SerializedName("article_list")
    public List<Article> articleList;

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("aweme_mix_info")
    public SearchAwemeMixStruct awemeMixInfo;

    @SerializedName("business_data")
    public BusinessDataItem businessData;
    public int cardColumnNumber;

    @SerializedName("card_type_id")
    public SearchCardTypeId cardExtra;
    public boolean cardHeightPosted;

    @SerializedName("card_id")
    public String cardId;
    public transient int cardType;

    @SerializedName("challenge_list")
    public List<SearchChallenge> challengeList;
    public ChannelLogData channelLogData;
    public int chunkResultStatus;

    @SerializedName("comment_list")
    public List<Comment> commentList;

    @SerializedName("commerce_info")
    public List<SearchCommerceInfoStruct> commerceInfoList;
    public List<SearchCommodityAwemeExtra> commodityList;

    @SerializedName("common_aladdin")
    public CommonAladdin commonAladdin;
    public ReadableMap commonData;
    public Task<SearchMixFeedList> completedDataRequestTask;
    public String customContent;

    @SerializedName("data")
    public Data data;

    @Expose(deserialize = false, serialize = false)
    public transient Map<Object, Set<String>> dirtyFields;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("doc_type")
    public int docType;
    public transient int doubleColumnLayoutType;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("feature_account_title")
    public String featuredAccountTitle;

    @SerializedName("type")
    public int feedType;

    @SerializedName("feedback")
    public C0NG2 feedback;

    @SerializedName("fp")
    public String fp;
    public transient boolean fromChunk;
    public String groupFp;

    @SerializedName("has_more_goods")
    public boolean hasMoreCommodity;

    @SerializedName("has_top_user")
    public boolean hasTopUser;
    public HostData hostDataF;

    @SerializedName("hotspot_info")
    public SearchSpot hotSpot;

    @SerializedName("impression_server_log")
    public JsonObject impressionServerLog;
    public String inFeedAwemeId;

    @SerializedName("view_more")
    public boolean isShowViewMore;

    @SerializedName("is_simple_json")
    public boolean isSimpleJson;

    @SerializedName("item_pitaya_param")
    @JsonAdapter(OrgJSONObjectAdapter.class)
    public JSONObject itemPitayaParam;

    @SerializedName("title")
    public String liveTitle;
    public ReadableMap logExtraFromHorizontal;
    public String mCardIdInOut;

    @SerializedName("card_protocal_struct")
    public CardProtocalStruct mCardProtocalStruct;
    public transient AbstractC23160NBx mCardStatusContext;
    public boolean mCommentExpand;

    @SerializedName("deduplication_config")
    public DeduplicationConfig mDeduplicationConfig;

    @SerializedName("hotel_info")
    public SearchHomeStay mHomeStay;
    public boolean mIsFullSpan;
    public int mLayoutType;

    @SerializedName("log_control")
    public LogControl mLogControl;
    public LogPbBean mLogPbBean;

    @SerializedName("comment_info")
    public MixCommentInfo mMixCommentInfo;
    public Map<String, String> mParentLayoutInfo;

    @SerializedName("words_query_record")
    public RecommendWordMob mRecommendWordMob;

    @SerializedName("prefetch_resource")
    public SearchPrefetchResource mSearchPrefetchResource;

    @SerializedName("micro_app_info")
    public MicroAppInfo miniAppInfo;

    @SerializedName("module_list")
    public 02XB moduleList;

    @SerializedName("movie_info")
    public SearchMovie movieInfo;

    @SerializedName("music_list")
    public List<Music> musicLists;
    public boolean needDivider;
    public boolean needDoubleColumnPlayGuide;
    public boolean needDoubleColumnUpperDivider;
    public boolean needSkipRank;
    public transient boolean needToBeSupplied;

    @SerializedName("activity_info")
    public SearchOperationInfo operation;

    @SerializedName("ops")
    public PatchElement ops;
    public int page;
    public int parentRank;

    @SerializedName("photo_template")
    public C0NCR photoTemplateAladdin;

    @SerializedName("pitaya_doc_feature")
    public JsonObject pitayaDocFeature;

    @SerializedName("poi_info_list")
    public List<SearchPoi> poiList;
    public transient PopularRecommendData popularRecommendData;

    @SerializedName("props")
    public C0NCU propsAladdin;

    @SerializedName("provider_doc_id")
    public long providerDocId;
    public int rank;
    public int rankInSubList;

    @SerializedName("recommend_title")
    public String recommendTitle;

    @SerializedName("relate_list")
    public 00ao relateList;

    @SerializedName("related_word_list")
    public List<RelatedSearchWordItem> relatedWordList;

    @SerializedName("car_brand")
    public SearchCarBrandAladdin searchCarBrandAladdin;

    @SerializedName("car_model")
    public SearchCarModelAladdin searchCarModelAladdin;

    @SerializedName("card_info")
    public C0NAS searchCardInfo;
    public C0NVN searchExtraInAweme;

    @SerializedName("goods_info")
    public SearchMixCommodityData searchMixCommodity;

    @SerializedName("music")
    public SearchMusicAladdin searchMusicAladdin;
    public String searchSource;

    @SerializedName("send_back")
    public String sendBack;

    @SerializedName("log_data")
    public Map<String, String> serverLogData;
    public int statusHistoryLynxCard;

    @SerializedName("sub_card_list")
    public List<SubSearchMixFeed> subList;

    @SerializedName("subcard_common_data")
    public Map<String, Object> subcardCommonData;
    public int totalCountInParent;
    public int traceIsChunk;
    public int traceIsRefresh;
    public int tracePosition;
    public String traceSource;

    @SerializedName("ui_info")
    public SearchCardUiInfo uiInfo;

    @SerializedName("user_list")
    public List<SearchUser> users;

    @SerializedName("waterfall_layout")
    public SearchMixFeed waterfallLayout;

    @SerializedName("collection_live")
    public SearchWeakLiveAladdin weakLiveAladdin;

    @SerializedName("with_bytesync")
    public boolean withByteSync;

    @SerializedName("xigua_video_list")
    public List<SearchXiGuaVideo> xiGuaVideoList;

    static {
        Covode.recordClassIndex(724840);
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public boolean needUpdateComment() {
        return true;
    }

    public SearchAdData getAdData() {
        return this.adData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getAlaSrc() {
        return this.alaSrc;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public Aweme getAweme() {
        return this.aweme;
    }

    public String getCardId() {
        return this.cardId;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getCardIdInOut() {
        return this.mCardIdInOut;
    }

    @Override // X.InterfaceC18340MxD
    public int getCardRankInSubList() {
        return this.rankInSubList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public AbstractC23160NBx getCardStatusContext() {
        return this.mCardStatusContext;
    }

    @Override // X.InterfaceC18340MxD
    public int getCardTotalCountInParent() {
        return this.totalCountInParent;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardTypeId getCardTypeId() {
        return this.cardExtra;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public ChannelLogData getChannelLogData() {
        return this.channelLogData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getDocType() {
        return this.docType;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public String getFp() {
        return this.fp;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public HostData getHostData() {
        return this.hostDataF;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public JsonObject getImpressionJsonObject() {
        return this.impressionServerLog;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getLayoutType() {
        return this.mLayoutType;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public LogControl getLogControl() {
        return this.mLogControl;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public LogPbBean getLogPbBean() {
        return this.mLogPbBean;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean getNeedDoubleColumnUpperDivider() {
        return this.needDoubleColumnUpperDivider;
    }

    @Override // X.InterfaceC17210MvO
    public boolean getNeedSkipRank() {
        return this.needSkipRank;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public PatchElement getOps() {
        return this.ops;
    }

    public Map<String, String> getParentLayoutInfo() {
        return this.mParentLayoutInfo;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public PopularRecommendData getPopularRecommendData() {
        return this.popularRecommendData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource
    public SearchPrefetchResource getPrefetchResource() {
        return this.mSearchPrefetchResource;
    }

    public C0NAV getSearchCardInfo_() {
        return this.searchCardInfo;
    }

    public SearchCardUiInfo getSearchCardUiInfo() {
        return this.uiInfo;
    }

    @Override // X.C0N6C
    public SearchDynamicPatch getSearchDynamicPatch() {
        return this.dynamicPatch;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public String getSendBackStr() {
        return this.sendBack;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData, com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, String> getServerLogData() {
        return this.serverLogData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, Object> getSubcardCommonData() {
        return this.subcardCommonData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardUiInfo getUIInfo() {
        return this.uiInfo;
    }

    @Override // X.InterfaceC18340MxD
    public SearchCardUiInfo obtainUiInfo() {
        return this.uiInfo;
    }

    public String getGroupFp() {
        String str = this.groupFp;
        if (str == null) {
            return this.fp;
        }
        return str;
    }

    public boolean isAweme() {
        if (this.feedType == 1) {
            return true;
        }
        return false;
    }

    public String getFeaturedAccountTitle() {
        if (TextUtils.isEmpty(this.featuredAccountTitle)) {
            return "";
        }
        return this.featuredAccountTitle;
    }

    public String getFeedbackUrl() {
        C0NG2 c0ng2 = this.feedback;
        if (c0ng2 != null) {
            return c0ng2.LIZ;
        }
        return null;
    }

    public String getGeneralCardName() {
        SearchCardTypeId searchCardTypeId = this.cardExtra;
        if (searchCardTypeId == null) {
            return "";
        }
        return searchCardTypeId.getCardName();
    }

    public JSONObject getRawDataJsonInDynamicPatch() {
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null) {
            return searchDynamicPatch.getRawDataJson();
        }
        return null;
    }

    public boolean isFullScreenWidth() {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo != null && searchCardUiInfo.getFullScreenWidth() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0N6C
    public boolean isLynx() {
        if (this.feedType == 999) {
            return true;
        }
        return false;
    }

    public boolean isShowFeedback() {
        C0NG2 c0ng2 = this.feedback;
        if (c0ng2 != null && !TextUtils.isEmpty(c0ng2.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public List<Comment> getCommentList() {
        Aweme aweme;
        if (this.commentList == null || (aweme = this.aweme) == null || !aweme.getAwemeControl().canShowComment()) {
            this.commentList = new ArrayList();
        }
        return this.commentList;
    }

    public Aweme getFirstEpisodeOfVideoMix() {
        SearchAwemeMixStruct searchAwemeMixStruct = this.awemeMixInfo;
        if (searchAwemeMixStruct != null && !CollectionUtils.isEmpty(searchAwemeMixStruct.mixItems)) {
            return (Aweme) this.awemeMixInfo.mixItems.get(0);
        }
        return null;
    }

    public C0NCZ getSearchEffectAladdin() {
        int i = this.feedType;
        if (i == 24) {
            return this.propsAladdin;
        }
        if (i == 23) {
            return this.photoTemplateAladdin;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean isFullSpan() {
        if (SearchLayoutTypeExp.INSTANCE.isOpen()) {
            if (this.mLayoutType == 1) {
                return true;
            }
            return false;
        }
        return this.mIsFullSpan;
    }

    public void noDivider() {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            SearchCardUiInfo searchCardUiInfo2 = new SearchCardUiInfo();
            searchCardUiInfo2.setHideDivider(1);
            this.uiInfo = searchCardUiInfo2;
            return;
        }
        searchCardUiInfo.setHideDivider(1);
    }

    private boolean useMixFeedAsBusinessData() {
        Aweme aweme;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null && aweme2.isAd()) {
            return true;
        }
        C38070Nnw c38070Nnw = this.adModuleInfo;
        if (c38070Nnw != null && (aweme = c38070Nnw.LJ) != null) {
            if (SearchAdDataUtils.isShortVideoBrandSearchAd(AwemeRawAdExtensions.LIZIZ(aweme)) || 0Qx4.LJIILLIIL(this.adModuleInfo)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public SearchMixFeed() {
        this.statusHistoryLynxCard = -1;
        this.docId = "";
        this.isShowViewMore = true;
        this.doubleColumnLayoutType = -1;
        this.rankInSubList = -1;
        this.totalCountInParent = -1;
        this.parentRank = -1;
        this.rank = -1;
        this.commodityList = new ArrayList();
        this.page = -1;
        this.needDivider = true;
        this.needToBeSupplied = false;
        this.isSimpleJson = false;
        this.withByteSync = false;
        this.fromChunk = false;
        this.cardType = -1;
        this.cardHeightPosted = false;
        this.needDoubleColumnUpperDivider = false;
        this.needDoubleColumnPlayGuide = false;
        this.needSkipRank = false;
        this.mIsFullSpan = false;
        this.mCardIdInOut = null;
        this.mLayoutType = -1;
        this.mParentLayoutInfo = null;
        this.commonData = null;
        this.logExtraFromHorizontal = null;
        this.cardId = null;
        this.mCardStatusContext = new AbstractC23160NBx() { // from class: X.0NCV
        };
        this.popularRecommendData = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (X.C0NCW.LIZ(r0) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isNeedDivider() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r1 = r4.uiInfo
            r3 = 0
            if (r1 == 0) goto L17
            java.lang.Integer r0 = r1.getHideDivider()
            if (r0 == 0) goto L17
            java.lang.Integer r0 = r1.getHideDivider()
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L17
            return r3
        L17:
            boolean r0 = r4.isLynx()
            if (r0 == 0) goto L72
            boolean r0 = X.00Se.LIZ
            if (r0 == 0) goto L5d
            int r2 = r4.statusHistoryLynxCard
            r0 = -1
            if (r2 == r0) goto L35
            X.0NCW r1 = X.C0NCW.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.getClass()
            boolean r0 = X.C0NCW.LIZ(r0)
            if (r0 == 0) goto L4b
        L35:
            X.0NWD r2 = X.C0NWD.LIZ
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r1 = r4.dynamicPatch
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment.LIZ()
            r2.getClass()
            int r0 = X.C0NWD.LIZJ(r1, r0)
            r4.statusHistoryLynxCard = r0
        L4b:
            int r0 = r4.statusHistoryLynxCard
        L4d:
            X.0NCW r1 = X.C0NCW.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            boolean r0 = X.C0NCW.LIZ(r0)
            if (r0 == 0) goto L72
            return r3
        L5d:
            X.0NWD r2 = X.C0NWD.LIZ
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r1 = r4.dynamicPatch
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment.LIZ()
            r2.getClass()
            int r0 = X.C0NWD.LIZJ(r1, r0)
            goto L4d
        L72:
            boolean r0 = r4.needDivider
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed.isNeedDivider():boolean");
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        C38070Nnw c38070Nnw;
        Aweme aweme;
        int i = this.feedType;
        switch (i) {
            case ResetAppThemeSetting.ENABLE /* 1 */:
                if (getAweme() == null || !getAweme().isLive()) {
                    return 65280;
                }
                return 100;
            case 9:
                return 65463;
            case 11:
                return 65466;
            case 14:
                if (SearchAdVideoBrandExperiment.LIZ() && (c38070Nnw = this.adModuleInfo) != null && (aweme = c38070Nnw.LJ) != null) {
                    if (SearchAdDataUtils.isShortVideoBrandSearchAd(AwemeRawAdExtensions.LIZIZ(aweme)) || 0Qx4.LJIILLIIL(this.adModuleInfo)) {
                        return 107;
                    }
                    return 65469;
                }
                return 65469;
            case 25:
                return 65510;
            case 26:
                return 65511;
            case 27:
                return 65512;
            case 28:
                return 65508;
            case 40:
                SearchWeakLiveAladdin searchWeakLiveAladdin = this.weakLiveAladdin;
                if (searchWeakLiveAladdin == null || searchWeakLiveAladdin.awemeList == null) {
                    return -1;
                }
                return 40;
            case 60:
                return 118;
            case 69:
                return 132;
            case 90:
                return 154;
            case 102:
                return 1048080;
            case 342:
                return 65280;
            case 998:
                C0NAS c0nas = this.searchCardInfo;
                if (c0nas != null) {
                    if (c0nas.LJJII != null && TextUtils.equals(c0nas.LJIIIIZZ, "douyin_vs_blank_card")) {
                        return 130;
                    }
                    C0NAS c0nas2 = this.searchCardInfo;
                    if (c0nas2.LJJIII != null && TextUtils.equals(c0nas2.LJIIIIZZ, "douyin_vs_video_player")) {
                        return 131;
                    }
                    C0NAS c0nas3 = this.searchCardInfo;
                    if (c0nas3.LJJIII == null || !TextUtils.equals(c0nas3.LJIIIIZZ, "douyin_vs_live_player")) {
                        return 998;
                    }
                    return 133;
                }
                CommonAladdin commonAladdin = this.commonAladdin;
                if (commonAladdin == null || commonAladdin.getAlaSrc() != "douyin_vs_live_player") {
                    return -1;
                }
                return 998;
            case 999:
                return 65514;
            case Integer.MAX_VALUE:
                return 65462;
            default:
                return i;
        }
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27 = this.feedType * 31;
        Aweme aweme = this.aweme;
        int i28 = 0;
        if (aweme != null) {
            i = aweme.hashCode();
        } else {
            i = 0;
        }
        int i29 = (i27 + i) * 31;
        List<SearchUser> list = this.users;
        if (list != null) {
            i2 = list.hashCode();
        } else {
            i2 = 0;
        }
        int i30 = (i29 + i2) * 31;
        List<Music> list2 = this.musicLists;
        if (list2 != null) {
            i3 = list2.hashCode();
        } else {
            i3 = 0;
        }
        int i31 = (i30 + i3) * 31;
        List<SearchChallenge> list3 = this.challengeList;
        if (list3 != null) {
            i4 = list3.hashCode();
        } else {
            i4 = 0;
        }
        int i32 = (i31 + i4) * 31;
        List<Article> list4 = this.articleList;
        if (list4 != null) {
            i5 = list4.hashCode();
        } else {
            i5 = 0;
        }
        int i33 = (i32 + i5) * 31;
        List<RelatedSearchWordItem> list5 = this.relatedWordList;
        if (list5 != null) {
            i6 = list5.hashCode();
        } else {
            i6 = 0;
        }
        int i34 = (i33 + i6) * 31;
        List<SearchPoi> list6 = this.poiList;
        if (list6 != null) {
            i7 = list6.hashCode();
        } else {
            i7 = 0;
        }
        int i35 = (i34 + i7) * 31;
        MicroAppInfo microAppInfo = this.miniAppInfo;
        if (microAppInfo != null) {
            i8 = microAppInfo.hashCode();
        } else {
            i8 = 0;
        }
        int i36 = (i35 + i8) * 31;
        SearchMixCommodityData searchMixCommodityData = this.searchMixCommodity;
        if (searchMixCommodityData != null) {
            i9 = searchMixCommodityData.hashCode();
        } else {
            i9 = 0;
        }
        int i37 = (i36 + i9) * 31;
        SearchMovie searchMovie = this.movieInfo;
        if (searchMovie != null) {
            i10 = searchMovie.hashCode();
        } else {
            i10 = 0;
        }
        int i38 = (i37 + i10) * 31;
        List<SearchXiGuaVideo> list7 = this.xiGuaVideoList;
        if (list7 != null) {
            i11 = list7.hashCode();
        } else {
            i11 = 0;
        }
        int i39 = (i38 + i11) * 31;
        SearchAdData searchAdData = this.adData;
        if (searchAdData != null) {
            i12 = searchAdData.hashCode();
        } else {
            i12 = 0;
        }
        int i40 = (i39 + i12) * 31;
        List<SearchCommerceInfoStruct> list8 = this.commerceInfoList;
        if (list8 != null) {
            i13 = list8.hashCode();
        } else {
            i13 = 0;
        }
        int i41 = (i40 + i13) * 31;
        SearchCarBrandAladdin searchCarBrandAladdin = this.searchCarBrandAladdin;
        if (searchCarBrandAladdin != null) {
            i14 = searchCarBrandAladdin.hashCode();
        } else {
            i14 = 0;
        }
        int i42 = (i41 + i14) * 31;
        SearchCarModelAladdin searchCarModelAladdin = this.searchCarModelAladdin;
        if (searchCarModelAladdin != null) {
            i15 = searchCarModelAladdin.hashCode();
        } else {
            i15 = 0;
        }
        int i43 = (i42 + i15) * 31;
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null) {
            i16 = searchDynamicPatch.hashCode();
        } else {
            i16 = 0;
        }
        int i44 = (i43 + i16) * 31;
        SearchAwemeMixStruct searchAwemeMixStruct = this.awemeMixInfo;
        if (searchAwemeMixStruct != null) {
            i17 = searchAwemeMixStruct.hashCode();
        } else {
            i17 = 0;
        }
        int i45 = (i44 + i17) * 31;
        SearchWeakLiveAladdin searchWeakLiveAladdin = this.weakLiveAladdin;
        if (searchWeakLiveAladdin != null) {
            i18 = searchWeakLiveAladdin.hashCode();
        } else {
            i18 = 0;
        }
        int i46 = (i45 + i18) * 31;
        String str = this.featuredAccountTitle;
        if (str != null) {
            i19 = str.hashCode();
        } else {
            i19 = 0;
        }
        int i47 = (i46 + i19) * 31;
        C0NAS c0nas = this.searchCardInfo;
        if (c0nas != null) {
            i20 = c0nas.hashCode();
        } else {
            i20 = 0;
        }
        int i48 = (i47 + i20) * 31;
        SearchSpot searchSpot = this.hotSpot;
        if (searchSpot != null) {
            i21 = searchSpot.hashCode();
        } else {
            i21 = 0;
        }
        int i49 = (i48 + i21) * 31;
        CommonAladdin commonAladdin = this.commonAladdin;
        if (commonAladdin != null) {
            i22 = commonAladdin.hashCode();
        } else {
            i22 = 0;
        }
        int i50 = (i49 + i22) * 31;
        BusinessDataItem businessDataItem = this.businessData;
        if (businessDataItem != null) {
            i23 = businessDataItem.hashCode();
        } else {
            i23 = 0;
        }
        int i51 = (i50 + i23) * 31;
        Map<String, String> map = this.serverLogData;
        if (map != null) {
            i24 = map.hashCode();
        } else {
            i24 = 0;
        }
        int i52 = (i51 + i24) * 31;
        String str2 = this.recommendTitle;
        if (str2 != null) {
            i25 = str2.hashCode();
        } else {
            i25 = 0;
        }
        int i53 = (i52 + i25) * 31;
        ReadableMap readableMap = this.logExtraFromHorizontal;
        if (readableMap != null) {
            i26 = readableMap.hashCode();
        } else {
            i26 = 0;
        }
        int i54 = (i53 + i26) * 31;
        ReadableMap readableMap2 = this.commonData;
        if (readableMap2 != null) {
            i28 = readableMap2.hashCode();
        }
        return i54 + i28;
    }

    public void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setCardIdInOut(String str) {
        this.mCardIdInOut = str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setChannelLogData(ChannelLogData channelLogData) {
        this.channelLogData = channelLogData;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setCommentList(List<Comment> list) {
        this.commentList = list;
    }

    public void setDividerNeed(boolean z) {
        this.needDivider = z;
    }

    public void setDocType(int i) {
        this.docType = i;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
        this.feedType = i;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setFullSpan(boolean z) {
        this.mIsFullSpan = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLayoutType(int i) {
        this.mLayoutType = i;
    }

    public void setLogControl(LogControl logControl) {
        this.mLogControl = logControl;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLogPbBean(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setNeedDoubleColumnUpperDivider(boolean z) {
        this.needDoubleColumnUpperDivider = z;
    }

    @Override // X.InterfaceC17210MvO
    public void setNeedSkipRank(boolean z) {
        this.needSkipRank = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setParentLayoutInfo(Map<String, String> map) {
        this.mParentLayoutInfo = map;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setPopularRecommendData(PopularRecommendData popularRecommendData) {
        this.popularRecommendData = popularRecommendData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setSendBackStr(String str) {
        this.sendBack = str;
    }

    public void setServerLogData(Map<String, String> map) {
        this.serverLogData = map;
    }

    public void setSubcardCommonData(Map<String, Object> map) {
        this.subcardCommonData = map;
    }

    public static SearchMixFeed asTitle(String str) {
        SearchMixFeed searchMixFeed = new SearchMixFeed();
        searchMixFeed.customContent = str;
        searchMixFeed.setFeedType(65465);
        return searchMixFeed;
    }

    @Override // X.InterfaceC18340MxD
    public void setAlignStyleLayout(int i) {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            searchCardUiInfo = new SearchCardUiInfo();
            this.uiInfo = searchCardUiInfo;
        }
        searchCardUiInfo.setAlignStyleLayout(i);
    }

    public void setLogPb(String str) {
        List<SearchPoi> list = this.poiList;
        if (list == null) {
            return;
        }
        Iterator<SearchPoi> it = list.iterator();
        while (it.hasNext()) {
            it.next().logPb = str;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getSchemaCompat(boolean z) {
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        String str = null;
        if (searchDynamicPatch == null) {
            return null;
        }
        String schema = searchDynamicPatch.getSchema();
        if (z) {
            C18330MxC c18330MxC = C18330MxC.LIZ;
            SearchCardUiInfo searchCardUiInfo = getSearchCardUiInfo();
            c18330MxC.getClass();
            if (C18330MxC.LIZ(searchCardUiInfo) && this.dynamicPatch.getWaterfallLayoutSchema() != null) {
                C0NCX.LIZ.getClass();
                if (C35940NkV.LIZ(this.uiInfo)) {
                    str = this.dynamicPatch.getWaterfallLayoutSingleSchema();
                }
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
                String waterfallLayoutSchema = this.dynamicPatch.getWaterfallLayoutSchema();
                if (!TextUtils.isEmpty(waterfallLayoutSchema)) {
                    return waterfallLayoutSchema;
                }
            }
        }
        return schema;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setRequestId(String str) {
        List<SubSearchMixFeed> list;
        super.setRequestId(str);
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
        if (!CollectionUtils.isEmpty(this.articleList)) {
            Iterator<Article> it = this.articleList.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        SearchMovie searchMovie = this.movieInfo;
        if (searchMovie != null && searchMovie.getAweme() != null) {
            this.movieInfo.getAweme().setRequestId(str);
        }
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null && searchDynamicPatch.getAwemeList() != null) {
            for (Aweme aweme2 : this.dynamicPatch.getAwemeList()) {
                if (aweme2 != null) {
                    aweme2.setRequestId(str);
                }
            }
        }
        SearchDslSimplify.LIZ.getClass();
        if (!SearchDslSimplify.LIZ() && (list = this.subList) != null) {
            Iterator<SubSearchMixFeed> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().setRequestId(str);
            }
        }
    }

    public SearchMixFeed(SearchMixFeed searchMixFeed) {
        this.statusHistoryLynxCard = -1;
        this.docId = "";
        this.isShowViewMore = true;
        this.doubleColumnLayoutType = -1;
        this.rankInSubList = -1;
        this.totalCountInParent = -1;
        this.parentRank = -1;
        this.rank = -1;
        this.commodityList = new ArrayList();
        this.page = -1;
        this.needDivider = true;
        this.needToBeSupplied = false;
        this.isSimpleJson = false;
        this.withByteSync = false;
        this.fromChunk = false;
        this.cardType = -1;
        this.cardHeightPosted = false;
        this.needDoubleColumnUpperDivider = false;
        this.needDoubleColumnPlayGuide = false;
        this.needSkipRank = false;
        this.mIsFullSpan = false;
        this.mCardIdInOut = null;
        this.mLayoutType = -1;
        this.mParentLayoutInfo = null;
        this.commonData = null;
        this.logExtraFromHorizontal = null;
        this.cardId = null;
        this.mCardStatusContext = new AbstractC23160NBx() { // from class: X.0NCV
        };
        this.popularRecommendData = null;
        if (searchMixFeed == null) {
            return;
        }
        this.serverLogData = searchMixFeed.serverLogData;
        this.rank = searchMixFeed.rank;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchMixFeed)) {
            return false;
        }
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        BusinessDataItem businessDataItem = this.businessData;
        if (businessDataItem != null) {
            if (businessDataItem == searchMixFeed.businessData) {
                return true;
            }
            return false;
        }
        if (this.feedType != searchMixFeed.feedType || !0KE5.LIZ(this.aweme, searchMixFeed.aweme) || !0KE5.LIZ(this.users, searchMixFeed.users) || !0KE5.LIZ(this.musicLists, searchMixFeed.musicLists) || !0KE5.LIZ(this.challengeList, searchMixFeed.challengeList) || !0KE5.LIZ(this.articleList, searchMixFeed.articleList) || !0KE5.LIZ(this.relatedWordList, searchMixFeed.relatedWordList) || !0KE5.LIZ(this.poiList, searchMixFeed.poiList) || !0KE5.LIZ(this.miniAppInfo, searchMixFeed.miniAppInfo) || !0KE5.LIZ(this.searchMixCommodity, searchMixFeed.searchMixCommodity) || !0KE5.LIZ(this.movieInfo, searchMixFeed.movieInfo) || !0KE5.LIZ(this.xiGuaVideoList, searchMixFeed.xiGuaVideoList) || !0KE5.LIZ(this.commerceInfoList, searchMixFeed.commerceInfoList) || !0KE5.LIZ(this.searchCarBrandAladdin, searchMixFeed.searchCarBrandAladdin) || !0KE5.LIZ(this.searchCarModelAladdin, searchMixFeed.searchCarModelAladdin) || !0KE5.LIZ(this.dynamicPatch, searchMixFeed.dynamicPatch) || !0KE5.LIZ(this.awemeMixInfo, searchMixFeed.awemeMixInfo)) {
            return false;
        }
        if (!0KE5.LIZ(this.weakLiveAladdin, searchMixFeed.weakLiveAladdin)) {
            return true;
        }
        if (!0KE5.LIZ(this.featuredAccountTitle, searchMixFeed.featuredAccountTitle) || !0KE5.LIZ(this.hotSpot, searchMixFeed.hotSpot) || !0KE5.LIZ(this.commonAladdin, searchMixFeed.commonAladdin) || !0KE5.LIZ(this.serverLogData, searchMixFeed.serverLogData) || !0KE5.LIZ(this.recommendTitle, searchMixFeed.recommendTitle) || !0KE5.LIZ(this.commonData, searchMixFeed.commonData) || !0KE5.LIZ(this.logExtraFromHorizontal, searchMixFeed.logExtraFromHorizontal) || this.doubleColumnLayoutType != searchMixFeed.doubleColumnLayoutType) {
            return false;
        }
        return 0KE5.LIZ(this.adData, searchMixFeed.adData);
    }
}
