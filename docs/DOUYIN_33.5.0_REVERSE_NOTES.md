# 抖音 33.5.0 逆向笔记（模块开发依据）

> 所有结论都来自对设备上 `com.ss.android.ugc.aweme` 33.5.0（versionCode 330501）base.apk 的静态分析 + 真机日志验证。
> 分析工具见 `tools/`，关键反编译源码见 `research/decompiled/`，接口表见 `research/endpoints.tsv`。

## 0. 一句话结论

三个场景的"已点赞视频"过滤，统一在 **Retrofit 响应解析完成点 `com.bytedance.retrofit2.SsResponse.success(body, rawResponse)`** 做：
用 `rawResponse.getUrl()` 匹配 URL 白名单识别场景，再递归过滤已解析好的响应对象里 `Aweme.getUserDigg() == 1` 的条目。
搜索「综合」tab 走流式 `ChunkDataStream`，额外 Hook `ChunkDataStream.subscribe(ChunkDataObserver)` 包装观察者过滤每个 chunk。

## 1. 已点赞判断

- 模型：`com.ss.android.ugc.aweme.feed.model.Aweme`（`classes7.dex`，909 个方法）
- 字段：`public int userDigg;` 带 `@SerializedName("user_digged")` → JSON `user_digged`
- 方法：`getUserDigg()I`、`isLike()Z`、`setUserDigg`
- 判断：`getUserDigg() == 1` 即已点赞（回退：`isLike()`、反射读 `userDigg` 字段）
- 所有三个场景返回的 `Aweme` 都带 `user_digged`（日志已实证：已赞项 `userDigg=1`，未赞 `userDigg=0`）

## 2. 网络栈（字节版 Retrofit）

- `com.bytedance.retrofit2.CallServerInterceptor`（`classes29.dex`）的 `parseResponse` twin 方法：
  ```java
  T response2 = this.mRequestFactory.toResponse(body);   // 交给 Gson/转换器解析
  return SsResponse.success(response2, response);        // ★ Hook 点：body + rawResponse 同时在手
  ```
- `com.bytedance.retrofit2.SsResponse`（`classes22.dex`）：`public final T body; public final Response rawResponse;`
- `com.bytedance.retrofit2.client.Response`（`classes22.dex`）：`public final String url;` + `getUrl()`
- 注意：代码被 Helios / Lancet 插桩（`com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___` 等），但 `SsResponse.success` 是真实跨类调用，没有被内联（jadx 可见 invoke，实测 Hook 生效）。
- 实测现象：同一个逻辑请求 `SsResponse.success` 会被调用多次（日志里常见 `filtered ...` 后跟两条 `scan ... removed=0`）。过滤逻辑必须幂等；不要假设只调一次。

## 3. 场景一：话题页（topic）

**入口链路**：`ChallengeDetailActivity` → `ChallengeDetailFragment` → `DetailAwemeListFragment`（`classes13.dex`）
列表用 `BaseListPresenter` + `BaseAdapter` 子类（`C0RVY`），刷新 `baseAdapter.setData(OK(list))`、加载更多 `baseAdapter.LLLLLJLJLL(OK(list))`（`BaseAdapter` 在 `classes42.dex`）。

**接口**（均被模块 URL 规则 `/aweme/v1/challenge/aweme/`、`/aweme/v1/challenge/fresh/aweme/` 覆盖）：

| 接口 | 定义处 | 响应模型 |
|---|---|---|
| `GET /aweme/v1/challenge/aweme/` | `BiColAwemeListApi.queryChallengeAwemeList`（Observable）、`ChallengeApi.getChallengeAwemeList(@Url)`、`IFeedLiveShareProfileApi.getChallengeAweme` | 运行时实测 `com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList` |
| `GET /aweme/v1/challenge/aweme/single/` | `ChallengeApi$RealApi.loadChallengeMixFeedList` | `ChallengeMixFeedList`（`data: List<ChallengeMixFeed>`，元素字段 `b` 是 Aweme） |
| `GET /aweme/v1/challenge/fresh/aweme/single/` | `ChallengeApi$RealApi.loadFreshChallengeMixFeedList` | `ChallengeMixFeedList` |

- `ChallengeAwemeList`（`classes3.dex`）：`items: List<Aweme>`（`@SerializedName("aweme_list")`）、`mixList: List<MixCardStruct>`（`@mix_list`）、`cursor`、`mHasMore`。
- 另一模型 `BiColAwemeListResponse`（`classes.dex`）：`d: List<Aweme>`（`@aweme_list`）。
- 模块的通用过滤（`Filter.filterBody`）对「List 元素是 Aweme」直接生效，不需要写死字段名。
- **实测日志**（22:17–22:18）：`filtered scene=topic removed=8 / 3 / 5 / 3`，`url=https://aweme.snssdk.com/aweme/v1/challenge/aweme/`，`body=...ChallengeAwemeList`。
- 未处理：`ChallengeAwemeList.mixList`（合集卡片里的嵌套 Aweme 列表）；`/aweme/v1/commerce/challenge/aweme/`（商业化话题）。

## 4. 场景二：搜索结果（search）—— 33.5.0 实际走 v2 + cachalot

这是最复杂的一块，也是迭代时最容易踩坑的地方。**33.5.0 搜索不用 v1 的 `SearchMixFeedList`**，而是：

### 4.1 接口（实测命中）

| tab | 接口 | 返回 |
|---|---|---|
| 综合 | `POST /aweme/v2/search/general/stream/` | `ChunkDataStream<X.0MrA>`（流式多 chunk） |
| 视频 | `GET /aweme/v2/search/item/` | `X.0MrA`（直接一个 FeedModel） |
| 话题 | `POST /aweme/v2/search/challenge/` | `X.0MrA` |
| 辅助 | `/aweme/v1/search/sug/`、`history_words_get/record`、`vtag`、`middle_page_task`、`middle_page_tabs`、`historyliving/word`、`guess/prefetch/ack`、`refresh_guess_like`、`dynamic_tab_v2` 等 | 无 Aweme 列表 |

> 注意是 **`/aweme/v2/`** 不是 v1。v1 接口（`/aweme/v1/general/search/stream|single/`、`/aweme/v1/general/inner/search/`、`/aweme/v1/search/item/`、`/aweme/v1/search/pack/`、`/aweme/v1/search/page/loadmore/`）定义仍在 `SearchApi$RealApi` 里，但本版本实测搜索走 v2。模块白名单 v1/v2 都覆盖了。

### 4.2 流式消费路径

`ChunkStreamNetworkCore`（`classes9.dex`）：
```java
ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
chunkDataStream.subscribe(chunkStateMachineImpl);   // chunkStateMachineImpl 是 ChunkStateMachineImpl implements ChunkDataObserver
```
- `ChunkDataStream.subscribe(ChunkDataObserver)`（`classes48.dex`）：把 observer 交给内部 `0mTV` 流实现（`LX/17aJ` 等）。
- `ChunkDataObserver` 接口：`onNext(Object)` / `onComplete()` / `onFailed(Throwable)`。
- 模块在 `subscribe` 的 `beforeHookedMethod` 里把 `args[0]` 换成 `Proxy.newProxyInstance(appClassLoader, {ChunkDataObserver}, ChunkObserverHandler)`：
  - `onNext(chunk)` 时先过滤 chunk 再委托原 observer；
  - 其余方法直接委托。
- 因为流式接口的 `SsResponse.success` 拿到的 body 只是 `ChunkDataStream` 壳，过滤不了里面的 chunk，所以必须有这个 Hook。

### 4.3 chunk / 响应模型：`X.0MrA`（= `C14590MrA`，SearchFeedModel，`classes9.dex`）

继承 `com.ss.ugc.android.cachalot.core.model.FeedModel`（cachalot 卡片容器框架）：

```
X.0MrA / FeedModel
├─ businessData : CopyOnWriteArrayList<BusinessDataItem>   // 卡片数据列表
│    └─ BusinessDataItem { dataId:String, type:Integer, data:Object, cardId, model, log }
│         - type=1   : data = SearchMixFeed（com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed）
│         - type=999 : data = DynamicCardData（动态卡片，无 Aweme）
│         - type=6   : data = SearchMixFeed 但 aweme=null（非视频卡）
│         - data 的具体解析类由 CachalotBusinessDataItemTypeAdapterFactory 按 type 查 CachalotCardDataType 决定
│         - JSON 键：type / data / data_id / card_id / log
├─ struct : FeedStructModel（树）
│    └─ children : CopyOnWriteArrayList<FeedStructModel>
│         - 每个叶子节点 { dataId:"0"/"1"/..., layoutType, businessDataItem, dynamicPatch ... }
│         - FlatFeedModelToListHelper 建 dataMap: dataId -> BusinessDataItem（来自 businessData）
│           叶子节点通过 dataId 从 dataMap 绑定 businessDataItem（FlatFeedModelToListHelper 第 602-626 行）
└─ renderInfo / globalConfigJson / businessConfigJson / logPb / ...
```

`SearchMixFeed`（`classes9.dex`）关键字段：`aweme`（`@SerializedName("aweme_info")`，类型 `Aweme`）、`awemeMixInfo`、`adData`、`data` 等。

### 4.4 过滤算法（`Filter.filterCachalot`）

1. 取 `chunk.businessData`（List），从后往前遍历每个 `BusinessDataItem`：
   - 取 `item.data`，用 `awemeInside(data, depth<=3)` 在对象图里找 `Aweme`（`SearchMixFeed.aweme` 直接命中）；
   - `isLiked(aweme)`（`getUserDigg()==1`）→ 从 `businessData` 移除该项，并记录其 `dataId` 到 `removedIds`。
2. 若移除了 ≥1 项，取 `chunk.struct` 递归 `pruneChildren`：
   - 遍历每个节点 `children`，若子节点 `dataId ∈ removedIds` → 从 `children` 移除；否则递归其 children。
3. 必须两边同步删：只删 `businessData` 会导致树节点 dataId 找不到数据（空卡/NPE），只删树节点会残留数据。

### 4.5 实测日志

- 综合 tab：`filtered scene=search(chunk) removed=1 / 1 / 1 / 5`（`chunk=X.0MrA`，`wrapped ChunkDataObserver: ...ChunkStreamNetworkCore$ChunkStateMachineImpl`）
- 视频 tab：`filtered scene=search removed=2` / `removed=3`，`url=https://aweme.snssdk.com/aweme/v2/search/item/`，`body=X.0MrA`
- 话题 tab：`scan scene=search removed=0 body=X.0MrA url=.../aweme/v2/search/challenge/`（该次结果里没有已赞项，规则已覆盖）

### 4.6 旧模型（未实测命中，但代码保留兼容）

- `SearchMixFeedList`（`classes9.dex`）：`c: List<SearchMixFeed>`（`@SerializedName("data")`）、`a`(cursor)、`b`(has_more)
- `SearchMixFeed.aweme` 是 Aweme → `Filter.filterList` 的「包装对象（有 Aweme 字段）」分支可处理
- 响应体若是 `List` 或含 `List` 字段的容器，`Filter.filterBody` 递归 2 层处理

## 5. 场景三：音乐详情页（music）

**入口链路**：`MusicDetailActivity`（`classes32.dex`）→ `MusicDetailFragment`（`music.v2`，`classes32.dex`）→ `C0rIQ`（MusicDetailFeedViewModel，通用 detail feed 框架）→ `MusicAwemeApi.queryMusicAwemeList`。

- `MusicAwemeApi`（`classes29.dex`）：
  ```java
  @GET ListenableFuture<MusicAwemeList> queryMusicAwemeList(@Url String url, @QueryMap Map<String, Object> map);
  static { LIZJ = Api.LIZIZ + "/aweme/v1/music/aweme/"; LIZLLL = Api.LIZIZ + "/aweme/v1/music/fresh/aweme/"; }
  ```
- `MusicAwemeList`（`classes3.dex`）：`items: List<Aweme>`（`@aweme_list`）、`cursor`、`hasMore`
- 预加载 `MusicAwemeListNetPreload`（`classes32.dex`）也走同一接口 → 过滤发生在响应解析点，预加载缓存里拿到的也是过滤后的列表。
- **实测日志**（22:18）：`filtered scene=music removed=3 / 3 / 1 / 1 / 1 / 1`，`url=https://aweme.snssdk.com/aweme/v1/music/aweme/`，`body=...MusicAwemeList`。

## 6. 不能过滤的：已点赞列表（liked）

- 「我 → 喜欢（已点赞）」用 `GET /aweme/v1/aweme/listcollection/`（`UserFavoritesApi$RetrofitApi.fetchCollectAwemeList`、`AwemeFeedApi.getAwemeCollection`、`PandaNetUrl.fetchCollectVideoList`、`CollectFeedApi.getRecommendFeedList`、`SideBarCollectDataApi.getCollectAwemeData`、`PostAwemeRepo$TabApi.fetchCollectionList` 等多处）。
- 其它收藏类：`/aweme/v1/challenge/listcollection/`、`/aweme/v1/music/listcollection/`、`/aweme/v1/mix/listcollection/`、`/aweme/v1/poi/listcollection/`、`/aweme/v1/sticker/listcollection/`、`/aweme/v1/user/music/collect/`。
- 模块用 **URL 白名单** 判定场景：只有命中 topic/music/search 规则的 URL 才过滤，其它一律不碰 → 已赞列表天然不受影响。
- 新增场景时务必确认不会匹配到 `listcollection` 等收藏接口。

## 7. 其他有用观察

- 搜索页在平板上是 `SearchResultActivityForPad`，tab 顺序会变（综合/视频/话题/用户/商品/直播/音乐/团购/图文/小程序）。
- 搜索关键词输入：`input text` 仅 ASCII；提交要点击 desc="搜索" 的节点（keyevent 66 不一定触发搜索）。
- 抖音日志极其啰嗦，`logcat` 环形缓冲很快被冲掉 → 历史日志以模块日志文件（ContentProvider `get_logs`）为准。
- 首屏加载后搜索页还会预取其它 tab 的数据（`/aweme/v2/search/item/` 在切换 tab 前就可能被请求），所以过滤必须在响应层而不是 UI 层。
- `SsResponse.success` 拿到的 body 可能是 `java.lang.String`、`LinkedTreeMap`、`TypedByteArray`（辅助接口），过滤函数对非业务类型快速返回。

## 8. 未覆盖 / 待迭代

- 话题页 `ChallengeAwemeList.mixList`（合集卡片内嵌 Aweme 列表）
- 搜索页的其它 tab（用户/直播/商品/音乐/团购/图文）如果也带已赞视频（当前只覆盖综合/视频/话题）
- 搜索 `page/loadmore` 等接口若返回 `X.0MrA` 已被 `filterCachalot` + URL 规则覆盖，但未逐一实测
- 抖音版本升级后：类名/字段/接口可能变化，优先看 `endpoints.tsv` 里各接口是否还在，再用 `tools/annos.py`、`tools/scan.py` 复核
