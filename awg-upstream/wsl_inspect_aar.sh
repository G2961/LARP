cd /mnt/f/vapecoding/LARP/awg-upstream/amneziawg-android
AAR=tunnel/build/outputs/aar/tunnel-release.aar
echo "=== размер AAR ==="
ls -lh $AAR
echo "=== содержимое AAR ==="
unzip -l $AAR | head -40
echo "=== классы в AAR ==="
unzip -l $AAR | grep -iE "\.class" | head -30
echo "=== jni .so в AAR ==="
unzip -l $AAR | grep -iE "\.so"
