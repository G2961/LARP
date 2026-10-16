set -e
export ANDROID_HOME=/opt/android-sdk
echo "=== качаем cmdline-tools ==="
if [ ! -d $ANDROID_HOME/cmdline-tools/latest ]; then
  sudo mkdir -p $ANDROID_HOME/cmdline-tools
  sudo chown -R g2961:g2961 $ANDROID_HOME
  cd /tmp
  wget -q https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip -O ctools.zip
  unzip -q ctools.zip -d $ANDROID_HOME/cmdline-tools
  mv $ANDROID_HOME/cmdline-tools/cmdline-tools $ANDROID_HOME/cmdline-tools/latest
fi
export PATH=$ANDROID_HOME/cmdline-tools/latest/bin:$PATH
export PATH=$ANDROID_HOME/platform-tools:$PATH
echo "=== принимаем лицензии ==="
yes | sdkmanager --licenses >/dev/null 2>&1 || true
echo "=== ставим platform-tools, platforms;android-36, NDK 26.1.10909125, cmake 3.22.1 ==="
sdkmanager "platform-tools" "platforms;android-36" "ndk;26.1.10909125" "cmake;3.22.1" 2>&1 | tail -8
echo "=== что поставилось ==="
ls $ANDROID_HOME/ 2>/dev/null
ls $ANDROID_HOME/ndk 2>/dev/null
echo "SDK_DONE"
