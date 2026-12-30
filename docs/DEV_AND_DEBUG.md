# 开发、部署与调试手册

## 1. 本机工具链（制作时使用）

| 工具 | 路径 | 说明 |
|---|---|---|
| JDK 17 | `/d/AndroidDev/jdk`（`bin/javac`、`bin/java`） | 编译 + d8 + apksigner |
| Android SDK build-tools 35.0.0 | `/d/AndroidDev/sdk/build-tools/35.0.0` | aapt2 / d8.jar / zipalign / apksigner.jar |
| Android platform | `/d/AndroidDev/sdk/platforms/android-35/android.jar` | 编译 bootclasspath |
| jadx 1.5.1 | `/d/AndroidDev/dl/tools/jadx/bin/jadx` | 单类反编译（`--single-class`） |
| adb | `/d/bx/platform-tools/adb` | 设备 192.168.2.107:5555 |
| Python 3.13 | `python` | 分析脚本、打包 dex |
| debug keystore | **仓库内 `keystore/debug.keystore`**（`build.sh` 默认 KS） | alias `androiddebugkey`，store/key 密码均为 `android`，证书 SHA-256 `43805eab...faa4090b4`。**勿换密钥/勿改包名**，否则老用户无法覆盖安装 |

`build.sh` 里的路径都可用环境变量覆盖：`JDK` / `BT` / `AJ` / `KS`；其中 `KS` 默认就是仓库里的 `keystore/debug.keystore`，**发版必须用它**（换了签名，已安装用户只能卸载重装）。

## 2. 设备环境

- 设备：`192.168.2.107:5555`，联想 TB371FC（平板），Android 13，分辨率 2944x1840 横屏，density 340。
- 已装 Magisk（`adb shell su -c '...'` 可直接 root）、LSPosed **2.1.1（versionCode 7790）**、RevancedXposed。
- 抖音：`com.ss.android.ugc.aweme` 33.5.0（330501），系统可卸载应用，base.apk 路径：
  `/data/app/~~y1vPiHxJSgMHbtECWsQSsA==/com.ss.android.ugc.aweme-RIfBsaS26fv6kiItYoI5SA==/base.apk`

## 3. 构建

```bash
cd douyin-liked-filter
bash build.sh        # 产物 dist/DouyinLikedFilter-1.0.0.apk
```

流程：编译 `stubs/`（Xposed API 桩，仅编译用）→ 编译 `src/`（classpath=android.jar + build/stub）→ d8 生成 classes.dex（只含 src 的类）→ aapt2 link（manifest + assets/xposed_init）→ python 把 classes.dex 塞进 APK → zipalign → apksigner（v1+v2）→ 校验。

## 4. 安装与启用

```bash
ADB=/d/bx/platform-tools/adb; D=192.168.2.107:5555
"$ADB" -s $D install -r dist/DouyinLikedFilter-1.0.0.apk
# 首次安装后 LSPosed 会自动把模块登记进 /data/adb/lspd/config/modules_config.db（注意 WAL）
# 在 LSPosed 管理器里启用模块 + 作用域勾选「抖音」（或 root 直接改 DB，不建议）
"$ADB" -s $D shell "am force-stop com.ss.android.ugc.aweme; sleep 1; monkey -p com.ss.android.ugc.aweme -c android.intent.category.LAUNCHER 1"
```

**关键**：装/更新模块或改作用域后必须 **强停抖音再打开**，LSPosed 只在进程启动时注入；否则旧进程里没有模块（现象：日志空、`/proc/<pid>/maps` 里没有模块 apk）。

检查 LSPosed 是否登记/启用（拉 DB 要连 `-wal` `-shm` 一起拉，否则看不到最新数据）：

```bash
mkdir -p lspdb && cd lspdb
for f in modules_config.db modules_config.db-wal modules_config.db-shm; do
  "$ADB" -s $D exec-out "su -c 'cat /data/adb/lspd/config/$f'" > "$f"
done
python - <<'PY'
import sqlite3
con = sqlite3.connect('modules_config.db'); cur = con.cursor()
cur.execute("select * from modules_state where module_pkg_name like '%likedfilter%'"); print(cur.fetchall())
cur.execute("select * from scope where module_pkg_name like '%likedfilter%'"); print(cur.fetchall())
PY
```

## 5. 日志与调试

模块有两条日志通道：

1. `logcat`，tag = `DouyinLikedFilter`（`adb shell logcat -d -s DouyinLikedFilter:I`）。抖音日志量极大，环形缓冲很快被冲掉，**只适合看刚发生的事**。
2. 模块 App 的日志文件（`filesDir/hook.log`，512KB 轮转），通过 ContentProvider 跨进程写入，**历史记录以它为准**：

```bash
# 读日志（返回内容里 \n 是转义的两字符，用 python 展开）
"$ADB" -s $D shell "content call --uri content://io.github.likedfilter.douyin.config --method get_logs"
# 清空日志
"$ADB" -s $D shell "content call --uri content://io.github.likedfilter.douyin.config --method clear_logs"
# 读当前开关配置
"$ADB" -s $D shell "content call --uri content://io.github.likedfilter.douyin.config --method get_config"
```

Provider 方法（`content://io.github.likedfilter.douyin.config`）：`get_config`（返回 Bundle{master,topic,search,music,debug}）、`log`（extras msg）、`get_logs`、`clear_logs`。

**详细扫描日志** 打开后（模块 App 里「详细扫描日志」开关，`debug=true`），日志会多出：
- `seen url=<path> body=<class>`：所有 URL 含 "search" 的响应
- `scan scene=... removed=0 body=... url=...`：命中白名单但没过滤到东西
- `chunk structure chunk:X.0MrA:...`：每个 chunk 形状首次出现时的结构摘要（businessData 项的 dataId/type/data 类 + aweme/userDigg，struct 树）
- `wrapped ChunkDataObserver: <class>`：流式观察者被包装
- `filtered scene=... removed=N ...`：真正过滤掉的记录（无论 debug 开关都会记）

**排查 Hook 没生效**：先看 logcat 是否有 `module loaded: pkg=com.ss.android.ugc.aweme`、`hooked SsResponse.success`、`hooked ChunkDataStream.subscribe`、`application ready`；有 `failed: java.lang.NoSuchMethodError` 说明编译桩签名与 LSPosed 真实 API 不一致（见下节）。

## 6. 常见坑（都踩过）

1. **Xposed API 桩签名必须和真实的一致**。LSPosed 2.1.1 旧版兼容层的 `XposedBridge.hookAllMethods(Class, String, XC_MethodHook)` 返回 `Set<XC_MethodHook.Unhook>`；桩写成 `void` 会在运行期 `NoSuchMethodError`（JVM 方法描述符包含返回类型），三个 Hook 全部装不上，日志一条都没有。LSPosed 内部把旧 API 混淆成 `RalgAIrQKFjweg.GS.iR.X.*`，但按 `de.robv.android.xposed.*` 解析。
2. **必须强停抖音**：LSPosed 只在进程启动注入；模块 App 进程里的 "New modules detected" 不代表抖音进程已加载。
3. 抖音会创建多个 `Application` 实例，`Application.onCreate` Hook 会触发多次 → 日志用 `sAppLogged` 去重。
4. 搜索接口是 **`/aweme/v2/search/...`**，不是 v1；响应是 cachalot 模型 `X.0MrA`，不是 `SearchMixFeedList`。
5. cachalot 过滤必须 **businessData 与 struct.children 同步按 dataId 删除**；`BusinessDataItem.data` 声明为 `Object`，不能只看字段类型，要在 `data` 对象图里找 `Aweme`（`SearchMixFeed.aweme`）。
6. 同一个请求 `SsResponse.success` 可能被调用多次 → 过滤要幂等，日志里 `removed=0` 的重复 `scan` 正常。
7. `Filter` 遍历对象图时跳过 `java.* / javax.* / android.* / androidx.* / kotlin.* / dalvik.* / org.json.* / com.google.*`，并用深度限制（2~3）防环。
8. 平板上抖音是横屏，`uiautomator dump` 的 bounds 就是物理像素（2944x1840）；`input text` 只支持 ASCII；提交搜索要点 `desc="搜索"` 的节点而不是 keyevent 66；从搜索页返回要按多次 `keyevent 4`（结果页→建议页→首页）。
9. 重装 APK 后立刻启动抖音偶尔会用到旧 APK 路径，等 1-2 秒或再强停一次。
10. `adb shell content call` 的输出里换行是 `\n` 字面量，解析时先替换。
11. **签名密钥必须用仓库自带的 `keystore/debug.keystore`**（证书 SHA-256 `43805eab87e002fd16baa70eb1389459e80ed04fd40e29d8934e886faa4090b4`），包名必须是 `io.github.likedfilter.douyin`。其他 AI 接手时如果重新生成 debug keystore 或改了包名，打出来的 APK 签名/包名不一致，`install -r` 会报 `INSTALL_FAILED_UPDATE_INCOMPATIBLE`，只能卸载重装（模块配置全丢）——这是踩过的坑。

## 7. 手动回归清单

测试前确认：模块已启用、作用域含抖音、抖音是强停后重启的、日志已清空、详细扫描日志可开可不开。

1. 搜索 `abracadabra`（或任意有已赞视频的词）：综合 tab 与视频 tab 里已赞视频消失；日志有 `filtered scene=search(chunk)` 与 `filtered scene=search ... /aweme/v2/search/item/`。
2. 进一个含已赞视频的话题：已赞视频消失；日志有 `filtered scene=topic ... ChallengeAwemeList`。
3. 点视频右下角音乐进音乐详情页：已赞视频消失；日志有 `filtered scene=music ... MusicAwemeList`。
4. 「我 → 喜欢（已点赞）」列表：内容完整，不被过滤（日志里不应出现 `/aweme/v1/aweme/listcollection/` 的 filtered）。
5. 模块里关掉某个场景开关（约 1 秒后）再进对应页面：不再过滤；重新打开恢复。
6. 关闭总开关：三个场景都不过滤。
7. 检查无崩溃（`adb shell logcat -d -b crash | tail`）、列表无错位/空白页异常（整页全已赞时变空页属预期，上滑加载下一页）。

### 快进快退手势（v1.1.0 新增，v1.1.1 已真机验证通过）

8. 首页信息流任意视频：**双击视频右侧 1/3** → 进度快进 5 秒，屏幕上方出现「快进 +5 秒 0:15 / 0:30」提示，**不点赞**；日志有 `double-tap seek: forward pos=... target=... dur=...`。
9. **双击视频左侧 1/3** → 进度快退 5 秒（到 0 为止），提示「快退 -5 秒 ...」，不点赞；日志 `double-tap seek: rewind ...`。
10. **双击视频中间 1/3** → 仍是原生点赞（红心动画），无 seek 日志。
11. **在视频上水平拖动** → 出现提示浮层并跟随显示目标时间，拖动中画面/进度实时变化，松手定位到目标位置；日志 `drag seek start: ...` 与 `drag seek end: base=... target=... dur=...`。
12. 回归原生手势：单击暂停/继续、上下滑切换视频、长按倍速/长按面板、双击右侧按钮（点赞/评论/收藏/分享）均正常；图文作品双击仍是点赞；进入评论区后滚动/输入不受影响。
13. 模块 App 里分别关闭「双击两侧 ±5 秒」「拖动视频快进快退」「启用快进快退（总开关）」（约 1 秒生效）：对应手势恢复原生行为（双击=点赞）。
14. 若手势无反应：看日志是否有 `hooked BaseListFragmentPanel.handleDoubleClick`、`hooked Activity.dispatchTouchEvent`；有 `seek: player manager unavailable` 说明 `X.13Xi.LIZJ()` / `DPlayerFeedUtilsKt.LJII()` 取播放器失败（类/方法改名）；日志有 `double-tap seek failed` / `seek: seek(...) failed` 说明 seek 调用异常。
15. 排查播放器时长：打开「详细扫描日志」后双击会多一行 `dbl: ... dur=.. pos=.. vr=..`；若 `dur<=0` 会自动打 `diag players: 13Xi=X.16hG{dur=...,pos=...} LJII=X.16hH{dur=0,pos=0}` 并切到有效候选。**真机结论：取进度/seek 要用 `X.13Xi.LIZJ()`（X.16hG），`DPlayerFeedUtilsKt.LJII()`（X.16hH）时长恒为 0，不能用**。
16. 拖动相关的坑：进入拖动时给 DecorView 补发 `ACTION_CANCEL` 会被宿主重入回调进 `Activity.dispatchTouchEvent`，必须用 `sSendingCancel` 重入保护（否则日志报 `seek gesture error in dispatchTouchEvent: ... Rect.left on a null object`）。
