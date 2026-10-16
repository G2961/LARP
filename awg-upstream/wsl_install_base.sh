set -e
echo "=== apt update ==="
sudo apt-get update -qq 2>&1 | tail -2
echo "=== installing JDK17 + bison + flex + build-essential + unzip ==="
sudo DEBIAN_FRONTEND=noninteractive apt-get install -y -qq openjdk-17-jdk-headless bison flex build-essential unzip wget ca-certificates 2>&1 | tail -5
echo "=== verify ==="
java -version 2>&1 | head -1
bison --version | head -1
make --version | head -1
echo "=== install Go 1.24.2 (linux-amd64) ==="
cd /usr/local
if [ ! -d /usr/local/go ]; then
  sudo wget -q https://go.dev/dl/go1.24.2.linux-amd64.tar.gz -O /tmp/go.tgz
  sudo tar -C /usr/local -xzf /tmp/go.tgz
fi
/usr/local/go/bin/go version
echo "ALL_BASE_DONE"
