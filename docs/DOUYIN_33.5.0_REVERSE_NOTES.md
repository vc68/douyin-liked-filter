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

## 9. 播放控制与快进快退手势（v1.1.0 新增，v1.1.1 真机验证修正）

> 来自对 33.5.0 base.apk 的静态分析（jadx 单类反编译 + dexdump 字节码）+ 真机（TB371FC 平板，Android 13，抖音 33.5.0）实测日志。

### 9.1 拿到当前播放器：`IPlayerManager`（★ 真机踩坑：别用 `DPlayerFeedUtilsKt.LJII()` 取进度）

- 接口：`com.ss.android.ugc.aweme.video.IPlayerManager`（`classes47.dex`），继承 `IPlayerInfoProvider`。
  关键方法：
  - `long getCurrentPosition()` —— 当前播放位置（**毫秒**）
  - `long getDuration()` —— 视频总时长（**毫秒**）；底层 `BasePlayer.getDuration()` 在播放器为空时返回兜底值 `1073741823`（≈`0x3FFFFFFF`），要当作无效
  - `void seek(float)` —— **参数是百分比 0..100**，不是毫秒！证据：`X.16bD.seekTo(float f)` 里 `int duration = (int) (f * 0.01d * getDuration())` 再 `seekTo(duration)`；
    `FeedPlayContextObserver` 恢复播放进度时也是 `playProgress * 100.0f / duration` 再调 `IPlayerManager.seek(float)`
  - `boolean isPrepared()` / `boolean isPlaying()`
  - `int getVideoWidth()` / `int getVideoHeight()`（视频显示宽高，用于换算画面区域）
- **取哪个实例（真机实测结论）**：
  - `DPlayerFeedUtilsKt.LJII()` 返回 `X.16hH`（包 `C16f7("mainFeed")` 的代理）——真机上它的 `getDuration()`/`getCurrentPosition()` **恒为 0**，拿它 seek 无效！第一版 v1.1.0 就栽在这里（双击/拖动都在“时长无效”处提前退出）。
  - **应该用 `X.13Xi.LIZJ()`** → `PlayerManagerProvider.LIZ()` → 真机返回 **`X.16hG`**（`dur=6734`、`pos` 正常推进），它 `seek(f)` 委托给 `this.LIZIZ`（真正的 player manager），`getDuration()/getCurrentPosition()/getVideoWidth()/getVideoHeight()` 走 `LJJI()`（sim player 的 info provider），数值有效。
  - 真机诊断日志样例：`diag players: LJI=X.16hH{dur=0,pos=0} 13Xi=X.16hG{dur=6734,pos=1483} 0rSB=null LJII=X.16hH{dur=0,pos=0}`
  - 模块实现：`SeekController` 优先 `X.13Xi.LIZJ()`，`validDuration()` 拿不到有效时长时自动换 `DPlayerFeedUtilsKt.LJII()` 候选再试一次（双保险）。
- 调用链：`IPlayerManager.seek(f)` → `C16hG.seek(f)` → `LIZIZ.seek(f)` → `ISimPlayer.seek(f)`（`SimPlayer.seek` → `IPlayer.seekTo(f)` → `SimplifyPlayerImpl.seekTo(f)` → `X.16bD.seekTo(f)`）。抖音自带进度条拖动走的就是它。
- 注意：模块类由 LSPosed 模块 ClassLoader 加载，看不到宿主类，必须用 `lpparam.classLoader` 反射加载宿主类。

### 9.2 双击入口：`BaseListFragmentPanel.handleDoubleClick(MotionEvent)`（真机验证生效）

- 类：`com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel`（`classes51.dex`，实现 `X.0Zzt` 接口）。真机上 `param.thisObject` 实际是子类 `X.0UtJ`（`panel=0UtJ`），方法继承自 BaseListFragmentPanel，Hook 正常命中。
- 两个重载：
  - `handleDoubleClick(MotionEvent)`（1 参）：`if (!mFeedComponentsRoot.disableDoubleClickOnce(getCurrentAweme())) handleDoubleClickInner(event);`
  - `handleDoubleClick(MotionEvent, MotionEvent, MotionEvent)`（3 参）：`if (!mFeedComponentsRoot.interceptDoubleClick(e2, e3)) handleDoubleClick(e1);` —— 内部会调 1 参重载，所以只 Hook 1 参即可全覆盖。
- `handleDoubleClickInner` → `handleBigDiggViewClick(event, viewHolder, aweme)` → 触发点赞/大点赞动画并调用 `IFeedViewHolder.handleDoubleClick(aweme)`。**这就是双击点赞的统一入口**，所以在这里按坐标分流：左/右 1/3 改成 seek 并 `setResult(null)` 吞掉点赞，中间 1/3 放行原生点赞。真机日志：`double-tap seek: forward pos=2484 target=7484 dur=25800 x=1464 videoW=1840`、`double-tap seek: rewind pos=18033 target=13033 ...`，且未触发点赞。
- 调用方：`X.0rRw.LIZLLL(e1,e2,e3)`（触控层双击回调，真机确认会走到；`X.0rRw.LIZJ(e1,e2)` 发 LiveData 是另一条引导逻辑）、`Y.AObserverS116S0100000_37.onChanged$146`（LiveData<MotionEvent>）、`PadKeyboardControlComponent`（键盘 z 键，坐标取屏幕中心）等；没有子类重写该方法。
- 坐标：事件一般是原始 `MotionEvent`（`getRawX/getRawY` 是屏幕坐标，需减去 DecorView 在屏幕上的位置换成窗口坐标）；真机日志里 `xy` 与 `raw` 一致（全屏窗口）。键盘路径是 `MotionEvent.obtain(...)` 造的，`raw == x`。
- 非视频作品（图文等）：`getCurrentAweme().getVideo() == null`，不接管，保持原生双击点赞。

### 9.3 视频渲染 View 与可见区域（真机实测）

- 真机主 Feed 的视频 View 是 **`X.0Z1Z`（`extends SurfaceView`，`classes19.dex`）**，位于 `VideoPinchViewContainer` 内、`SurfaceViewAnchorContainer` 之下；`dumpsys activity top` 可直接看到。
  （静态分析里另见 `com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView`（TextureView），所以查找时 TextureView / SurfaceView 都要认。）
- 运行时从 DecorView 递归找可见（`isShown()`、与窗口相交）的 `TextureView`/`SurfaceView`，取可见面积最大者作为视频区域。真机日志：
  - 横屏（2944x1840）：`vr=0,92,2944,1748(2944x1656)`（视频 View 上下各留 92px）或 `vr=201,0,2743,1840(2542x1840)`（左右各留 201px，看视频比例）；
  - 竖屏（1840x2944）：`vr=0,0,1840,2944`。
- 横屏平板上竖屏视频居中时，View 可能占满全屏而画面只占中间：用 `IPlayerManager.getVideoWidth()/getVideoHeight()` 按 fit-center 换算画面实际显示区域（只在换算后宽度明显小于 View 宽度时采用；宽高若未做旋转校正则换算后不会变窄，自动退回 View 矩形，不会误判）。
- 相邻页（ViewPager 预加载的下一条视频）的 SurfaceView 会出现在 `12021,1840-14474,3680` 之类的位置，与窗口矩形求交后为空，自动被排除。

### 9.4 触摸分发入口与拖动（★ 真机踩坑：补发 CANCEL 会被重入）

- `Activity.dispatchTouchEvent(MotionEvent)` 是框架方法，抖音的 `MainActivity` / `ChallengeActivity` 等虽重写了 `dispatchTouchEvent`，但（经 Lancet 代理后）最终都 `super.dispatchTouchEvent(...)`，所以 Hook `Activity.dispatchTouchEvent` 能拿到所有 Activity 窗口的触摸事件（真机调用栈：`WindowCallback → X.10Cm → X.10Co → WindowCallbackWrapper → MainActivity.dispatchTouchEvent → ...twin... → AmeSSActivity.dispatchTouchEvent → Activity.dispatchTouchEvent(hook)`）。
- 拖动手势在这里做：DOWN 只记录不消费（单击/长按/纵向滑动不受影响）；MOVE 时横向位移 > touchSlop 且 > 1.5×纵向位移才进入拖动；纵向位移先超过 touchSlop 则立刻放弃跟踪交还原生；`ACTION_POINTER_DOWN`（双指）放弃接管。
- **踩坑**：进入拖动时要给 DecorView 补发 `ACTION_CANCEL` 让下层复位。真机上补发 CANCEL 会被宿主/下层再回调进 `Activity.dispatchTouchEvent`（触发我们的 `onTouch` 的 `ACTION_CANCEL` 分支），把 `sVideoRect` 清成 null，回到外层就 `NullPointerException: Rect.left on a null object`，拖动第一下就断了。
  **修复**：`sendCancel` 期间置 `sSendingCancel=true`，`onTouch` 入口检测到它就直接 return false（不动状态）；补发后再兜底检查/恢复 `sTracking/sDragging/sVideoRect`。修复后真机日志：`drag seek start: pos=8018 dur=25800 video=0,0,1840x2944` → `drag seek end: base=8018 target=8558 dur=25800`，连续 4 次拖动均正常。
- 拖动映射：`target = basePos + (dx / 视频宽度) * 总时长`（拖过整个视频宽度 = 走完整段时长），拖动中约每 180ms 实时 `seek` 一次，松手最终定位；结尾留 150ms 余量避免直接触发播完。
- 提示浮层：往当前 Activity 的 DecorView `addView` 一个不可点击的 `TextView`（半透明圆角黑底白字），`Handler.postDelayed` 自动移除。

### 9.5 真机验证记录（2026-12-30，TB371FC / 抖音 33.5.0 / LSPosed 2.1.1）

- v1.1.0 首次安装：Hook 全部装上，但双击/拖动都因 `dur=-1`（`X.16hH` 时长为 0）不生效 → 改 `SeekController` 优先 `X.13Xi.LIZJ()`（`X.16hG`）后双击生效。
- v1.1.0 第二次：双击正常；拖动报 `NullPointerException`（CANCEL 重入）→ 加 `sSendingCancel` 重入保护后拖动生效。
- v1.1.1：双击左/右侧、拖动均真机验证通过，日志无异常；横屏/竖屏下视频区域都正确识别。
