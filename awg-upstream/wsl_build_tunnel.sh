set -e
export ANDROID_HOME=/opt/android-sdk
export ANDROID_SDK_ROOT=/opt/android-sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$ANDROID_HOME/cmdline-tools/latest/bin:$PATH
cd /mnt/f/vapecoding/LARP/awg-upstream/amneziawg-android
echo "sdk.dir=/opt/android-sdk" > local.properties
echo "=== gradle версия ==="
./gradlew --version 2>&1 | grep -E "Gradle|Kotlin|JVM" | head
echo "=== сборка :tunnel:assembleRelease (соберёт .so под все arch) ==="
./gradlew :tunnel:assembleRelease --no-daemon 2>&1 | tail -40
echo "TUNNEL_BUILD_EXIT=$?"
echo "=== ищем собранные .so / AAR ==="
find tunnel/build -name "*.so" 2>/dev/null | head -20
find . -name "*.aar" 2>/dev/null | head -5
echo "TUNNEL_BUILD_DONE"
