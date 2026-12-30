# AGENTS.md —— 给接手的 AI / 开发者

你在维护一个 **LSPosed（Xposed）模块「抖音已赞过滤」**：在抖音 33.5.0 里过滤掉已点赞的视频，覆盖 **话题页 / 搜索结果 / 音乐详情页** 三个场景，每个场景可在模块 App 里单独开关；「我 → 喜欢（已点赞）」列表**不能**被过滤。
v1.1.0 起还提供**快进/快退手势**：双击视频左/右侧快退/快进 5 秒（中间 1/3 仍是原生点赞）、在视频上水平拖动快速定位进度（可在模块 App 里分别开关）。

当前状态：**v1.1.1**。过滤功能三个场景均已在真机日志验证生效（话题 removed=8/3/5/3、音乐 removed=3/3/1/1/1/1、搜索 chunk removed=1/1/1/5 与 item removed=2/3）；快进快退手势（双击左/右侧 ±5 秒、水平拖动定位）已在真机（TB371FC / 抖音 33.5.0）验证通过（回归清单见 `docs/DEV_AND_DEBUG.md` §7 第 8~16 条）。

## 先读哪些文件

| 需求 | 看这里 |
|---|---|
| 怎么构建、装到设备、看日志、常见坑 | `docs/DEV_AND_DEBUG.md` |
| 抖音 33.5.0 逆向结论（接口/模型/为什么这么 Hook） | `docs/DOUYIN_33.5.0_REVERSE_NOTES.md` |
| 改代码 / 加场景 / 适配新版本 | `docs/ITERATION_GUIDE.md` |
| 接口→模型对照表、类→DEX 索引 | `research/endpoints.tsv`、`research/class_index.txt` |
| 关键类反编译源码（28 个，已节选好） | `research/decompiled/`（索引见 `research/README.md`） |
| APK 静态分析脚本（纯 Python） | `tools/`（说明见 `tools/README.md`） |
| 第三方抖音模块功能盘点（参考思路） | `research/REFERENCE_MODULES.md` |
| 模块源码 | `src/io/github/likedfilter/douyin/`（入口 `hook/HookEntry.java`，核心 `hook/Filter.java`，快进快退 `hook/Seek*.java`） |

## 核心设计（一句话版）

- Hook `com.bytedance.retrofit2.SsResponse.success(Object body, Response raw)` → 用 `raw.getUrl()` 匹配 URL 白名单判定场景（topic/music/search）→ 原地过滤已解析的响应对象里 `Aweme.getUserDigg()==1` 的条目。
- 搜索「综合」tab 是流式 `ChunkDataStream`，额外 Hook `ChunkDataStream.subscribe(ChunkDataObserver)`，用 `java.lang.reflect.Proxy` 包装观察者，在 `onNext(chunk)` 里过滤 `X.0MrA`（cachalot `FeedModel`：同步从 `businessData` 列表和 `struct` 树按 `dataId` 删除）。
- 开关/日志走模块 App 的 ContentProvider：`content://io.github.likedfilter.douyin.config`（`get_config` / `log` / `get_logs` / `clear_logs`），800ms 缓存。
- 只认宿主 `com.ss.android.ugc.aweme.feed.model.Aweme` 和 `userDigg`，不依赖混淆类名。
- 快进/快退：双击走 `BaseListFragmentPanel.handleDoubleClick(MotionEvent)`（双击点赞统一入口，左右 1/3 改为 seek 并吞掉点赞，中间 1/3 放行）；拖动走 `Activity.dispatchTouchEvent`（横向拖动超 slop 后给下层发 CANCEL 再接管——补发 CANCEL 会被重入，必须 `sSendingCancel` 保护；纵向/单击/双指不碰）；seek 走 **`X.13Xi.LIZJ()`** 拿到的 `IPlayerManager`（真机是 `X.16hG`；`seek(float)` 参数是 0..100 百分比，`getCurrentPosition()/getDuration()` 是毫秒；`DPlayerFeedUtilsKt.LJII()` 的 `X.16hH` 时长恒为 0，别用）。

## 常用命令

```bash
# 构建（不依赖 Gradle；路径可用 JDK/BT/AJ/KS 环境变量覆盖）
bash build.sh

# 安装 + 强停重启抖音（必须强停，LSPosed 只在进程启动时注入）
ADB=/d/bx/platform-tools/adb; D=192.168.2.107:5555
"$ADB" -s $D install -r dist/DouyinLikedFilter-1.1.1.apk
"$ADB" -s $D shell "am force-stop com.ss.android.ugc.aweme; sleep 1; monkey -p com.ss.android.ugc.aweme -c android.intent.category.LAUNCHER 1"

# 读模块日志（历史以日志文件为准，logcat 会被抖音日志冲掉）
"$ADB" -s $D shell "content call --uri content://io.github.likedfilter.douyin.config --method get_logs"
"$ADB" -s $D shell "content call --uri content://io.github.likedfilter.douyin.config --method clear_logs"
"$ADB" -s $D shell "logcat -d -s DouyinLikedFilter:I | tail -50"

# 分析抖音 APK（APK 需自己从设备拉，仓库不含）
python tools/extract_dex.py douyin-33.5.0.apk dex
python tools/scan.py douyin-33.5.0.apk cls '^LX/0MrA;$'
python tools/annos.py douyin-33.5.0.apk '^/aweme/v2/search/'
```

## 硬性约束 / 注意

1. **不要把抖音 APK、解出的 dex、jadx 全量输出、`build/`、`*.idsig` 提交进仓库**（APK 286MB，没意义）。
2. `stubs/` 是仅编译用的 Xposed API 桩：`XposedBridge.hookAllMethods` 必须返回 `Set<XC_MethodHook.Unhook>`（写成 void 会在 LSPosed 2.1.1 上 `NoSuchMethodError`，全部 Hook 静默失效——这是踩过的坑）。
3. 过滤白名单绝不能匹配到 `/aweme/v1/aweme/listcollection/` 等收藏/已赞列表接口。
4. 改完模块必须重新 `install -r` + 强停抖音再开；否则跑的还是旧进程里的旧模块。
4.1 **不要改包名 `io.github.likedfilter.douyin`、authority `io.github.likedfilter.douyin.config`，也不要更换签名密钥**。仓库自带 `keystore/debug.keystore`（alias `androiddebugkey`，密码 `android`，证书 SHA-256 `43805eab87e002fd16baa70eb1389459e80ed04fd40e29d8934e886faa4090b4`），`build.sh` 默认用它；换密钥/改包名会导致已安装用户 `INSTALL_FAILED_UPDATE_INCOMPATIBLE`，只能卸载重装、配置丢失。
5. 每次改动后跑 `docs/DEV_AND_DEBUG.md` §7 的手动回归清单；有真机时可用 `tools/ui.py` 辅助点界面。
6. 新发现（新接口、新模型、新坑）请同步写进 `docs/` / `research/`，保持本仓库可自解释。
