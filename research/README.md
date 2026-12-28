# research/ —— 抖音 33.5.0 逆向资料

目标 App：`com.ss.android.ugc.aweme`，**versionName 33.5.0 / versionCode 330501**（设备 192.168.2.107，TB371FC，Android 13）。
base.apk 约 286 MB，53 个 DEX（解压后约 426 MB）。**APK 本体不入库**（太大），需要时从设备拉：

```bash
adb -s 192.168.2.107:5555 pull "/data/app/~~y1vPiHxJSgMHbtECWsQSsA==/com.ss.android.ugc.aweme-RIfBsaS26fv6kiItYoI5SA==/base.apk" douyin-33.5.0.apk
# 路径可用 adb shell pm path com.ss.android.ugc.aweme 获取
```

## 文件说明

| 文件 | 内容 |
|---|---|
| `endpoints.tsv` | 三个场景 + 已赞列表 + 搜索辅助接口的 URL / 调用方 / 响应模型 / 是否被模块处理（机器可读） |
| `class_index.txt` | 关键类 → 所在 DEX 映射（拿到 APK 后可直接定位 dex，不用全量扫） |
| `REFERENCE_MODULES.md` | 桌面上 6 个第三方抖音 LSPosed 模块（抖X / DYHelper / DouAi / DouyinEnhancer / Dyvv / Zen）的功能盘点与可借鉴点 |
| `decompiled/*.java` | 关键类的 jadx 反编译源码（节选/完整，见下表） |

## decompiled/ 索引

| 文件 | 原类 | 为什么重要 |
|---|---|---|
| `SsResponse.java` | `com.bytedance.retrofit2.SsResponse` | **核心 Hook 点** `success(T body, Response raw)`；字段 body / rawResponse |
| `client_Response.java` | `com.bytedance.retrofit2.client.Response` | 字段 `url` / `getUrl()`，Hook 里取请求 URL |
| `CallServerInterceptor.java` | `com.bytedance.retrofit2.CallServerInterceptor` | `parseResponse` twin 里 `SsResponse.success(response2, response)`；确认没被内联 |
| `ChunkDataStream.java` | `com.bytedance.android.chunkstreamprediction.network.ChunkDataStream` | 流式响应容器；`subscribe(ChunkDataObserver)`、`LIZLLL(12O6)`；**第二个 Hook 点** |
| `ChunkStreamNetworkCore.java` | `com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore` | 搜索页对 ChunkDataStream 的消费：`chunkDataStream.subscribe(chunkStateMachineImpl)` |
| `X_0MrA_SearchFeedModel.java` | `X.0MrA`（`C14590MrA`，SearchFeedModel） | 搜索 v2 的响应/chunk 模型，继承 FeedModel；`businessData` 是卡片列表，`struct` 是树 |
| `FeedModel.java` | `com.ss.ugc.android.cachalot.core.model.FeedModel` | cachalot 通用模型：struct / businessData / renderInfo / logPb |
| `FeedStructModel.java` | `com.ss.ugc.android.cachalot.core.model.FeedStructModel` | 树节点：children / dataId / businessDataItem / layoutType / dynamicPatch |
| `BusinessDataItem.java` | `com.ss.ugc.android.cachalot.core.model.BusinessDataItem` | 卡片数据：dataId / type / data(Object) / cardId / model / log |
| `FlatFeedModelToListHelper.java` | `com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper` | `dataMap: dataId -> BusinessDataItem`，叶子节点按 dataId 绑定数据（**删除时 businessData 与 struct.children 必须同步**） |
| `CachalotBusinessDataItemTypeAdapterFactory.java` | `com.ss.ugc.android.cachalot.common.CachalotBusinessDataItemTypeAdapterFactory` | BusinessDataItem JSON 字段：type / data / data_id / card_id / log；data 按 type 找 CachalotCardDataType |
| `SearchMixFeedList.java` | `com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList` | 旧搜索响应模型：data(List<SearchMixFeed>) / cursor / has_more |
| `SearchMixFeed.java` | `com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed` | 字段 aweme(@SerializedName("aweme_info"))、awemeMixInfo 等 |
| `SearchApi.java` | `com.ss.android.ugc.aweme.discover.api.SearchApi` | 搜索接口定义总表（v1 general/search/stream|single、page/loadmore、pack、dynamic_tab_v2…） |
| `ChallengeAwemeList.java` | `com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList` | **话题页实际响应体**：items(List<Aweme> @aweme_list)、mixList(@mix_list)、cursor、mHasMore |
| `BiColAwemeListResponse.java` | `com.ss.android.ugc.aweme.challenge.api.BiColAwemeListResponse` | 另一话题列表响应模型（d: List<Aweme>） |
| `BiColAwemeListApi.java` | `com.ss.android.ugc.aweme.challenge.api.BiColAwemeListApi` | `@GET("/aweme/v1/challenge/aweme/") Observable<BiColAwemeListResponse>` |
| `ChallengeApi.java` | `com.ss.android.ugc.aweme.challenge.api.ChallengeApi` | 话题全部接口（aweme/single、fresh、detail、search…） |
| `ChallengeMixFeedList.java` | `com.ss.android.ugc.aweme.challenge.singleline.ChallengeMixFeedList` | data(List<ChallengeMixFeed>) |
| `singleline_ChallengeMixFeed.java` | `com.ss.android.ugc.aweme.challenge.singleline.ChallengeMixFeed` | 字段 b(Aweme @SerializedName("aweme")) |
| `DetailAwemeListFragment.java` | `com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment` | 话题视频列表页：BaseAdapter.setData / LLLLLJLJLL 写入 |
| `MusicAwemeApi.java` | `com.ss.android.ugc.aweme.music.api.MusicAwemeApi` | `queryMusicAwemeList(@Url, @QueryMap) -> MusicAwemeList`；URL = Api.LIZIZ + `/aweme/v1/music/aweme/` 或 `/aweme/v1/music/fresh/aweme/` |
| `MusicAwemeList.java` | `com.ss.android.ugc.aweme.music.model.MusicAwemeList` | items(List<Aweme> @aweme_list)、cursor、hasMore |
| `MusicAwemeListNetPreload.java` | `com.ss.android.ugc.aweme.music.presenter.preload.MusicAwemeListNetPreload` | 音乐页预加载，同样走 queryMusicAwemeList |
| `MusicDetailActivity.java` | `com.ss.android.ugc.aweme.music.ui.MusicDetailActivity` | 音乐详情 Activity |
| `MusicDetailFragment.java` | `com.ss.android.ugc.aweme.music.v2.MusicDetailFragment` | 音乐详情 Fragment（C0rIQ detail feed 框架） |
| `BaseAdapter.java` | `com.ss.android.ugc.aweme.common.adapter.BaseAdapter` | setData / addData / LLLLLIL / LLLLLJIL / LLLLLJLJLL / LLLLLILLIL |
| `AwemeList.java` | `com.ss.android.ugc.aweme.discover.model.AwemeList` | getAwemeList() List<Aweme> |
| `SearchAwemeList.java` | `com.ss.android.ugc.aweme.discover.model.SearchAwemeList` | 搜索 Aweme 列表模型（空壳，继承基类） |

> 反编译工具：jadx 1.5.1（`--single-class` 单类模式）。`Aweme` 本身太大（909 方法）未放源码，关键信息：
> `public int userDigg;` 带 `@SerializedName("user_digged")`，`getUserDigg()I`，`isLike()Z`，`setUserDigg`。
