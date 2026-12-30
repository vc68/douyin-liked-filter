# 抖音已赞过滤（LSPosed 模块）

> A LSPosed module for Douyin 33.5.0 that hides videos you have already liked in **topic pages**, **search results** and **music detail pages**, with per-scene toggles in the module app. Also adds fast-forward / rewind gestures: double-tap the left/right side of the video for -5s / +5s, or drag horizontally on the video to scrub quickly.

适配设备上当前的抖音版本 **33.5.0（versionCode 330501）**，用于把以下场景中**你已经点赞过的视频**自动过滤掉：

1. 话题页（话题 / 挑战详情里的视频列表）
2. 搜索结果（综合 / 视频等搜索结果）
3. 音乐详情页（视频右下角点击音乐进入的页面）

> 「我 → 喜欢（已点赞）」列表**不会**被过滤。

此外还提供**快进 / 快退手势**（v1.1.0 新增，v1.1.1 真机验证通过）：

1. **双击视频左侧**：快退 5 秒；
2. **双击视频右侧**：快进 5 秒（双击中间 1/3 仍是原生点赞，不会误触）；
3. **在视频上水平拖动**：按拖动距离快速定位进度（拖过整个视频宽度 = 走完整段时长），拖动时实时显示目标时间，松手定位。

## 仓库结构

```
├─ dist/DouyinLikedFilter-1.1.1.apk   已签名安装包（最新，可直接下载安装）
├─ src/                               模块源码（App + Hook）
├─ stubs/                             仅编译用的 Xposed API 桩（不打进 APK）
├─ build.sh                           无 Gradle 构建脚本（aapt2 + javac + d8 + zipalign + apksigner）
├─ keystore/debug.keystore            ★ 签名密钥（仓库自带，别换！换了老用户无法覆盖安装）
├─ AGENTS.md                          ★ 给 AI / 接手开发者的入口（状态、命令、约束、资料索引）
├─ docs/
│  ├─ DOUYIN_33.5.0_REVERSE_NOTES.md  抖音 33.5.0 逆向结论（接口、模型、cachalot 结构、日志证据）
│  ├─ DEV_AND_DEBUG.md                环境、构建、安装、日志调试、踩坑、回归清单
│  └─ ITERATION_GUIDE.md              代码地图、如何加场景 / 适配新版本
├─ research/
│  ├─ README.md                       逆向资料索引
│  ├─ endpoints.tsv                   接口 → 模型 → 是否过滤 对照表
│  ├─ class_index.txt                 关键类 → 所在 DEX 索引
│  └─ decompiled/                     28 个关键类的 jadx 反编译源码
└─ tools/                             纯 Python 的 APK 静态分析脚本（扫描/注解/签名/jadx 单类/UI 自动化）
```

> 抖音 APK 本体（286MB）**不在仓库里**，需要时按 `research/README.md` 从设备拉取。
> 想继续迭代：把本仓库链接 + `AGENTS.md` 丢给 AI 即可，无需重新拆包。

## 启用步骤

1. 打开 **LSPosed 管理器 → 模块**，找到「抖音已赞过滤」，打开开关；
2. 点进模块，**作用域勾选「抖音」（com.ss.android.ugc.aweme）**；
3. 强行停止抖音后重新打开；
4. 打开模块 App「抖音已赞过滤」，按需开关各场景（开关修改约 1 秒内生效，无需重启抖音）。

模块 App 里的开关：

| 开关 | 说明 |
|---|---|
| 启用过滤（总开关） | 关闭后所有场景都不生效 |
| 话题页 | 话题/挑战详情页视频列表过滤已赞 |
| 搜索结果 | 搜索结果页视频过滤已赞 |
| 音乐详情页 | 右下角音乐入口进入的页面过滤已赞 |
| 详细扫描日志 | 排查问题时打开：每个命中的接口都记一条扫描记录（平时只在真正过滤掉视频时记录） |
| 启用快进快退（总开关） | 关闭后下面两个手势都不生效 |
| 双击两侧 ±5 秒 | 双击视频左侧快退 5 秒、右侧快进 5 秒；中间 1/3 仍是原生点赞 |
| 拖动视频快进快退 | 在视频上左右拖动快速定位进度：拖过整个视频宽度 = 走完整段时长 |

## 日志与排障

- 模块 App 首页 → **查看运行日志**（可刷新 / 清空 / 长按复制），显示抖音进程内模块的运行记录；
- 快进快退手势也会写日志：`hooked BaseListFragmentPanel.handleDoubleClick`、`hooked Activity.dispatchTouchEvent`（安装结果），`double-tap seek: forward/rewind pos=... target=... dur=... x=... videoW=...`（双击生效），`drag seek start/end ...`（拖动生效）；
- 也可以用 adb：`adb logcat -s DouyinLikedFilter`；
- 日志里会记录：模块加载的进程、Hook 安装结果、每次过滤的 `scene / removed / body / url`、异常堆栈。

如果某个场景不生效：

1. 打开「详细扫描日志」；
2. 去抖音复现一次（进话题页 / 搜一次 / 点开音乐页并上下滑几下）；
3. 回到模块 → 查看运行日志，把内容发给开发者。

日志里没有对应 `url=` 记录 → 该场景走了别的接口（需要补 URL 规则）；
有 `scan ... removed=0` 但列表里确实有已赞视频 → 该接口可能没返回 `user_digged`（需要换判断方式）。

## 实现原理（针对抖音 33.5.0 实测结构）

- **统一 Hook 点**：`com.bytedance.retrofit2.SsResponse.success(body, rawResponse)`（Retrofit 解析完响应体的位置），
  同时拿到请求 URL（`com.bytedance.retrofit2.client.Response#getUrl()`）和已解析的响应模型对象。
- **按 URL 白名单识别场景**（其他接口一律不碰，所以点赞列表天然不会被过滤）：
  - 话题：`/aweme/v1/challenge/aweme/`、`/aweme/v1/challenge/fresh/aweme/`
    （对应 `BiColAwemeListResponse.aweme_list`、`ChallengeMixFeedList.data[].aweme`）
  - 音乐：`/aweme/v1/music/aweme/`、`/aweme/v1/music/fresh/aweme/`、`/aweme/v1/music/collection/feed/`
    （对应 `MusicAwemeList.aweme_list`）
  - 搜索：`/aweme/v2/search/*`、`/aweme/v1/search/*`、`/aweme/v1|v2/general/search/*`、`/aweme/v1/general/inner/search/*`
    （33.5.0 实测走 v2：`X.0MrA`（cachalot `FeedModel`，`businessData[].data=SearchMixFeed.aweme`）；旧模型 `SearchMixFeedList.data[].aweme_info` 也兼容）
- **通用过滤**：不依赖混淆类名，只认宿主 `com.ss.android.ugc.aweme.feed.model.Aweme`；
  已赞判断为 `getUserDigg() == 1`（即 JSON 的 `user_digged`）。递归遍历响应对象中的 List：
  - 元素是 Aweme → 已赞则移除；
  - 元素是包装对象（内部有 Aweme 字段，如 `SearchMixFeed.aweme`、`ChallengeMixFeed.b`）→ 其 Aweme 已赞则移除整个元素。
  列表原地删除（Gson 生成的是 ArrayList），`cursor / has_more` 等字段保持不变。
- **搜索流式接口**：综合 tab 走 `/aweme/v2/search/general/stream/`（`ChunkDataStream<X.0MrA>`），
  额外 Hook `ChunkDataStream.subscribe(observer)`，用动态代理包装观察者，在每个 chunk 交给宿主前过滤：
  从 `businessData` 列表删掉 `data` 里含已赞 Aweme 的项，并按 `dataId` 同步从 `struct` 树的 `children` 里删掉对应节点。
  视频 tab `/aweme/v2/search/item/` 直接返回 `X.0MrA`，由 `SsResponse.success` Hook 走同一套 `filterCachalot`。
- **配置/日志通道**：模块 App 内 `ConfigProvider`（`content://io.github.likedfilter.douyin.config`），
  抖音进程通过 `ContentResolver.call` 读开关（800ms 缓存）、异步批量写日志，不依赖 XSharedPreferences。
- **快进快退手势（v1.1.0）**：
  - **双击**：Hook 抖音双击点赞的统一入口 `com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel.handleDoubleClick(MotionEvent)`
    （3 参重载内部也调它）。按双击坐标落在「视频可见区域」的左/右 1/3 分别快退/快进 5 秒，并 `setResult(null)` 吞掉这次原生点赞；
    中间 1/3 不处理，保持原生双击点赞。图文等非视频作品不接管。
  - **拖动**：Hook `android.app.Activity.dispatchTouchEvent`，在视频可见区域（窗口内可见的 `TextureView`/`SurfaceView`，
    抖音是 `KeepSurfaceTextureView`；横屏平板上按视频宽高比换算成画面实际显示区域）按下后，
    横向位移超过 touchSlop 且横向占优 → 给下层 View 补发 `ACTION_CANCEL` 复位，接管后续事件；
    位移占视频宽度的比例映射到整段时长（拖动中约每 180ms 实时 seek 一次，松手最终定位）。
    纵向滑动 / 单击 / 长按 / 双指一律不碰，交还原生。
  - **seek 通道**：`X.13Xi.LIZJ()`（回退 `DPlayerFeedUtilsKt.LJII()`）拿到当前在播的 `IPlayerManager`（真机为 `X.16hG`；
    注意 `DPlayerFeedUtilsKt.LJII()` 的 `X.16hH` 时长/进度恒为 0，不能用来取进度），
    `getCurrentPosition()/getDuration()` 为毫秒，`seek(float)` 的参数是**百分比 0..100**（与抖音自带进度条一致）。
  - **提示浮层**：直接加到当前 Activity 的 DecorView 顶层（半透明圆角黑底白字，`clickable=false` 不拦触摸），自动消失。

## 实测补充（33.5.0 真机日志结论）

- 话题页：`/aweme/v1/challenge/aweme/` → `ChallengeAwemeList`，日志已见 `filtered scene=topic removed=8/3/5/3`。
- 音乐页：`/aweme/v1/music/aweme/` → `MusicAwemeList`，日志已见 `filtered scene=music removed=3/3/1/1/1/1`。
- 搜索：实际走 **v2** 接口 + cachalot 模型
  - 综合 tab：`/aweme/v2/search/general/stream/` → 流式 `ChunkDataStream`，每个 chunk 是 `X.0MrA`（cachalot `FeedModel`，`businessData[]` 里 `SearchMixFeed.aweme` 带 `userDigg`，`struct` 树按 `dataId` 关联），日志已见 `filtered scene=search(chunk) removed=1/1/1/5`。
  - 视频 tab：`/aweme/v2/search/item/` → 直接返回 `X.0MrA`，日志已见 `filtered scene=search removed=2/3`。
  - 话题 tab：`/aweme/v2/search/challenge/` 同样被 v2 规则覆盖。
- 注意：LSPosed 2.1.1 的旧版 Xposed API 里 `XposedBridge.hookAllMethods` 返回 `Set<XC_MethodHook.Unhook>`，编译桩必须一致，否则运行期 `NoSuchMethodError`。

## 已知限制 / 风险

- 过滤发生在响应层：如果某一页返回的视频**全部**是已赞，该页会被过滤成空页，需要继续上滑加载下一页（不会死循环，日志会记录 `removed=N`）。
- 过滤后不会改写 `has_more`、`cursor`、统计数据等字段。
- 若 33.5.0 某些场景接口未返回 `user_digged`（静态分析无法验证），会出现“扫描到但 removed=0”，需要按日志反馈后补充判断方式。
- 只适配抖音 `com.ss.android.ugc.aweme` 33.5.0；抖音升级后类/接口可能变化，需重新确认。
- 快进快退手势基于 33.5.0 的类/方法实现（`BaseListFragmentPanel.handleDoubleClick`、`X.13Xi.LIZJ()` 的 `IPlayerManager`），已在真机验证；
  若双击/拖动无反应，先看模块日志里是否有 `hooked ...` 与 `double-tap seek` / `drag seek` 记录（见 `docs/DEV_AND_DEBUG.md` §7）。
- 拖动只接管**横向**拖动：视频页里若某个横向手势（如评论区里横向滑动）被识别为拖动，可能触发进度定位；纵向滑动切视频不受影响。
- 直播、图文作品没有可 seek 的时长，手势自动不生效（保持原生行为）。
- 双击左右两侧的快进/快退会替代这次双击点赞；想给视频点赞请双击中间 1/3 或点右侧红心。

## 签名与包名（重要，别改）

- **包名**：`io.github.likedfilter.douyin`（`AndroidManifest.xml`、`ConfigProvider`、`HookConfig`、`HookLog` 里写死，必须一致）；
- **签名密钥**：`keystore/debug.keystore`（仓库自带，alias `androiddebugkey`，store/key 密码均为 `android`），`build.sh` 默认用它签名，证书 SHA-256 = `43805eab87e002fd16baa70eb1389459e80ed04fd40e29d8934e886faa4090b4`；
- 用其他密钥 / 改包名重新打包，**已安装用户无法覆盖安装**（`INSTALL_FAILED_UPDATE_INCOMPATIBLE`），只能卸载重装、配置全丢。所以任何 AI / 开发者接手时：**不要重新生成 keystore、不要改包名/authority**，直接用仓库里的密钥 `bash build.sh` 即可（可用环境变量 `KS=` 覆盖，但发版必须用仓库内密钥）。

## 重新构建

```bash
bash build.sh   # 输出 dist/DouyinLikedFilter-1.1.1.apk（默认用仓库内 keystore/debug.keystore 签名）
```

## License

[MIT](LICENSE)
