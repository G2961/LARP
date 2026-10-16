set -e
export ANDROID_HOME=/opt/android-sdk
export ANDROID_SDK_ROOT=/opt/android-sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$ANDROID_HOME/cmdline-tools/latest/bin:$PATH
cd /mnt/f/vapecoding/LARP/awg-upstream/amneziawg-android
echo "sdk.dir=/opt/android-sdk" > local.properties
# Конвертируем gradlew/скрипты в unix-переносы, плюс CMake-исходники .c/.h НЕ трогаем.
sudo sed -i 's/\r$//' gradlew 2>/dev/null || sed -i 's/\r$//' gradlew
echo "=== gradle version ==="
bash ./gradlew --version 2>&1 | grep -E "Gradle|Kotlin|JVM" | head -4
echo "=== build :tunnel:assembleRelease ==="
bash ./gradlew :tunnel:assembleRelease --no-daemon 2>&1 | tail -45
echo "TUNNEL_BUILD_DONE"
echo "=== собранные .so ==="
find tunnel/build -name "*.so" 2>/dev/null
echo "=== AAR ==="
find . -name "*.aar" 2>/dev/null | head
