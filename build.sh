#!/bin/bash
# 构建「抖音已赞过滤」模块 APK（不依赖 Gradle，直接用 Android SDK build-tools）
# 可通过环境变量覆盖：JDK / BT(build-tools 目录) / AJ(android.jar) / KS(签名 keystore)
set -e
cd "$(dirname "$0")"

JDK="${JDK:-/d/AndroidDev/jdk}"
BT="${BT:-/d/AndroidDev/sdk/build-tools/35.0.0}"
AJ="${AJ:-/d/AndroidDev/sdk/platforms/android-35/android.jar}"
KS="${KS:-keystore/debug.keystore}"  # 仓库自带签名密钥（勿换，否则已安装用户必须卸载重装才能升级）
JAVAC="$JDK/bin/javac"
JAVA="$JDK/bin/java"
APK_NAME="DouyinLikedFilter-1.1.1.apk"

rm -rf build
mkdir -p build/stub build/classes build/dex dist

echo "[1/6] compile xposed stubs"
"$JAVAC" -encoding UTF-8 -source 8 -target 8 -Xlint:-options -d build/stub $(find stubs -name '*.java')

echo "[2/6] compile module"
"$JAVAC" -encoding UTF-8 -source 8 -target 8 -Xlint:-options \
  -bootclasspath "$AJ" \
  -cp "$AJ;build/stub" \
  -d build/classes $(find src -name '*.java')

echo "[3/6] dex (d8)"
"$JAVA" -cp "$BT/lib/d8.jar" com.android.tools.r8.D8 --release --lib "$AJ" --min-api 28 \
  --output build/dex $(find build/classes -name '*.class')

echo "[4/6] aapt2 link"
"$BT/aapt2.exe" link -o build/base.apk -I "$AJ" \
  --manifest AndroidManifest.xml -A assets \
  --min-sdk-version 28 --target-sdk-version 35 \
  --version-code 3 --version-name 1.1.1

echo "[5/6] package dex"
python - <<'PY'
import zipfile
zin = zipfile.ZipFile('build/base.apk')
zout = zipfile.ZipFile('build/unsigned.apk', 'w', zipfile.ZIP_DEFLATED)
for item in zin.infolist():
    if item.filename == 'classes.dex':
        continue
    zout.writestr(item, zin.read(item.filename))
zout.write('build/dex/classes.dex', 'classes.dex')
zout.close(); zin.close()
print('  packaged classes.dex size =', __import__('os').path.getsize('build/dex/classes.dex'))
PY

"$BT/zipalign.exe" -f -p 4 build/unsigned.apk build/aligned.apk

echo "[6/6] sign"
"$JAVA" -jar "$BT/lib/apksigner.jar" sign \
  --ks "$KS" \
  --ks-pass pass:android --key-pass pass:android --ks-key-alias androiddebugkey \
  --v1-signing-enabled true --v2-signing-enabled true \
  --out "dist/$APK_NAME" build/aligned.apk

"$JAVA" -jar "$BT/lib/apksigner.jar" verify --print-certs "dist/$APK_NAME" | head -3
ls -l "dist/$APK_NAME"
echo "BUILD OK: dist/$APK_NAME"
