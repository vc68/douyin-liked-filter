# 迭代指南（代码地图 + 怎么改）

## 1. 代码地图

```
src/io/github/likedfilter/douyin/
├─ MainActivity.java      模块 App 首页：过滤总开关 / 话题 / 搜索 / 音乐 / 快进快退（总开关 + 双击 + 拖动）/ 详细扫描日志 开关 + 状态文案 + 日志入口
├─ LogActivity.java       运行日志查看页（刷新/清空/长按复制，经 ContentProvider get_logs）
├─ AppPrefs.java          SharedPreferences 封装（settings：master / filter_topic / filter_search / filter_music / debug_log / seek_master / seek_double / seek_drag）
├─ ConfigProvider.java    content://io.github.likedfilter.douyin.config
│                           get_config -> Bundle{master,topic,search,music,debug,seek_master,seek_double,seek_drag}
│                           log(extras msg) -> 追加到 filesDir/hook.log（512KB 轮转 hook.log.old）
│                           get_logs / clear_logs
└─ hook/
   ├─ HookEntry.java      Xposed 入口（assets/xposed_init 指向）。装这些 Hook：
   │                       1) Application.onCreate → 拿 Context（给 HookConfig / HookLog）
   │                       2) SsResponse.success(Object, Response) → 按 URL 场景过滤响应体
   │                       3) ChunkDataStream.subscribe(ChunkDataObserver) → 代理观察者过滤 chunk
   │                       4) SeekGestures.install(cl) → 快进快退手势（见下）
   ├─ Filter.java         核心：isAwemeClass / isLiked(getUserDigg==1) / urlOf / sceneOf(URL 白名单)
   │                       filterBody(通用对象图过滤) / filterCachalot(businessData+struct) /
   │                       describeChunkOnce(调试结构日志) / 反射缓存
   ├─ ChunkObserverHandler.java  动态代理 InvocationHandler：onNext 时 describeChunkOnce + filterCachalot + filterBody
   ├─ SeekController.java 反射访问宿主 IPlayerManager：getCurrentPosition/getDuration（毫秒）、seek(百分比 0..100)、getVideoWidth/Height
   ├─ SeekGestures.java   快进快退手势：Hook BaseListFragmentPanel.handleDoubleClick(MotionEvent)（左右 1/3 快退/快进 5 秒，吞掉点赞；中间放行）
   │                       与 Activity.dispatchTouchEvent（横向拖动 > slop 后补发 CANCEL 再接管，按拖动比例实时 seek）
   │                       视频可见区域查找（DecorView 里可见 TextureView/SurfaceView + 视频宽高比换算）
   ├─ SeekOverlay.java    提示浮层（DecorView 顶层 TextView，自动消失）+ 时间/秒数格式化
   ├─ HookConfig.java     经 ContentProvider 读开关（800ms 缓存）；失败保留旧值/默认全开；Context 兜底 ActivityThread.currentApplication
   └─ HookLog.java        日志：Log.i(tag=DouyinLikedFilter) + 异步队列批量写 ContentProvider（250ms 攒批，队列上限 4000）
```

其它目录：`stubs/`（Xposed API 编译桩）、`assets/xposed_init`、`AndroidManifest.xml`、`build.sh`、`research/`（逆向资料）、`tools/`（分析脚本）、`docs/`（文档）。

## 2. 常见改动怎么做

### 2.1 新增一个过滤场景（比如"某页面"）

1. **找接口**：真机复现该页面，打开「详细扫描日志」，看模块日志里的 `seen url=`（只记含 search 的 URL；其他先临时把 `HookEntry` 里 `seen url` 条件放宽为 `HookConfig.debug()` 全部记录，或对 APK 用 `tools/annos.py <apk> '<路径关键词>'` 查 Retrofit 注解）。
2. **看响应模型**：日志里 `body=<类名>`；用 `tools/scan.py <apk> cls '^L<类名>;$'` 找 DEX → `tools/sig.py` 看字段 → `tools/dc.sh` 反编译。
   - 如果 body 是 `ChunkDataStream`，看 `chunk structure ...` 日志判断是不是 `X.0MrA`（cachalot）——是的话 `filterCachalot` 已通用，不用改过滤逻辑。
   - 如果 body 里有 `List<Aweme>` 或「包装对象（含 Aweme 字段）」的 List，`filterBody` 已通用。
3. **加场景**：
   - `Filter.sceneOf()` 加 URL 规则，返回新的 scene 字符串；
   - 模块 App：`AppPrefs` 加 key；`ConfigProvider.get_config` 加 boolean；`MainActivity` 加一个 Switch 并 `refreshState()` 里计入；`HookConfig` 加字段 + `enabled(scene)` 分支；
   - `ChunkObserverHandler` 若新场景也走 chunk 流，把 `enabled("search")` 改为对应 scene；
   - 注意 URL 规则不要误匹配 `/aweme/v1/aweme/listcollection/` 等收藏接口。
4. **构建 → 安装 → 强停抖音重开 → 复现 → 看日志**，确认 `filtered scene=<新场景> removed=N`。

### 2.2 适配新的抖音版本

1. 从设备拉新 base.apk（`pm path` + `adb pull`），确认 `versionName/versionCode`。
2. `python tools/extract_dex.py <apk> dex` 解出 DEX。
3. 用 `tools/scan.py` 核对关键类是否还在：`Aweme`、`SsResponse`、`client.Response`、`CallServerInterceptor`、`ChunkDataStream`、`ChunkDataObserver`、`X.0MrA`、`FeedModel`、`SearchMixFeedList`、`ChallengeAwemeList`、`MusicAwemeList`。
4. 用 `tools/annos.py` 核对接口路径是否变化（`/aweme/v1/challenge/aweme/`、`/aweme/v1/music/aweme/`、`/aweme/v2/search/` 等）。
5. 若有类改名/字段改名：
   - `Filter.AWEME_CLASS` 改 Aweme 类名；
   - 模型字段变化一般不用改（反射按「List 元素是 Aweme / 包装对象有 Aweme 字段」泛型处理）；cachalot 字段 `businessData` / `struct` / `children` / `dataId` / `data` 若改名，改 `Filter.filterCachalot` / `pruneChildren` / `awemeInside`；
   - URL 规则改 `Filter.sceneOf`。
6. 构建、安装、强停、按回归清单验证（`docs/DEV_AND_DEBUG.md` 第 7 节）。

### 2.2.1 调整快进快退手势

- 步长（默认 5 秒）：`SeekGestures.STEP_MS`；
- 左右触发区（默认各 1/3）：`SeekGestures.SIDE_ZONE`；
- 拖动实时 seek 间隔（默认 180ms）/ 结尾余量：`SeekGestures.LIVE_SEEK_INTERVAL_MS`、`TAIL_GUARD_MS`；
- 拖动灵敏度：`SeekGestures.onTouch` 里 `ratio = (x - sDragStartX) / sVideoRect.width()`，想让"拖半屏走完全程"就把除数乘 0.5；
- 开关：`AppPrefs.KEY_SEEK_*` → `ConfigProvider.get_config` → `HookConfig.seekDoubleEnabled()/seekDragEnabled()` → `MainActivity` 对应 Switch。

### 2.3 改版本号 / 包名 / 文案

- 版本号：`AndroidManifest.xml`（versionCode/versionName）、`build.sh`（`APK_NAME`、`--version-code`、`--version-name`）、`MainActivity` 顶部版本文案、`README.md`。
- 包名 `io.github.likedfilter.douyin`、authority `io.github.likedfilter.douyin.config` 在 Manifest / `ConfigProvider` / `HookConfig` / `HookLog` 多处硬编码，改包名要全部同步。
- **一般不要改包名，也不要换签名密钥**：签名用仓库自带 `keystore/debug.keystore`（`build.sh` 默认 `KS=keystore/debug.keystore`，alias `androiddebugkey`，密码 `android`）。改包名或换密钥会让已安装用户无法覆盖安装（`INSTALL_FAILED_UPDATE_INCOMPATIBLE`），只能卸载重装。

### 2.4 调试技巧

- 新模型结构不明时：在 `Filter` 里加 `describe*` 方法，用 `HookConfig.debug()` 门控，只打印一次（参考 `describeChunkOnce` + `DESCRIBED` 集合）。
- 日志里 `chunk structure` 的 `shape`（如 `n8:t1:SearchMixFeed`）用来区分不同 chunk 形状，最多记 14 种。
- 需要看某接口是否被调用：把 `HookEntry` 里 `seen url` 的 `contains("search")` 临时放宽，或直接在 `SsResponse` Hook 入口无条件 `HookLog.log("url=" + path)`（仅 debug）。

## 3. 发布检查清单

- [ ] `bash build.sh` 通过，`dist/` 下 APK 更新，`*.idsig` 不提交（已在 .gitignore）
- [ ] 真机回归清单（`docs/DEV_AND_DEBUG.md` §7）通过
- [ ] 新踩的坑 / 新发现的结构写进 `docs/`、`research/` 和 `AGENTS.md`
- [ ] 不把抖音 APK、解出的 dex、jadx 全量输出目录提交进仓库
- [ ] 提交前 `git status` 检查无临时文件（`build/` 已忽略）
