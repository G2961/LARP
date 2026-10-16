echo "=== running apt/dpkg ==="
ps -eo pid,etime,comm 2>/dev/null | grep -iE 'apt|dpkg|unzip' | head
echo "=== java installed? ==="
which java 2>/dev/null && java -version 2>&1 | head -1 || echo "NO java yet"
echo "=== bison? ==="
which bison 2>/dev/null || echo "NO bison yet"
echo "=== go? ==="
which go 2>/dev/null || echo "NO go yet"
