echo "=== java/gradle процессы ==="
ps -eo pid,etime,rss,comm 2>/dev/null | grep -iE 'java|gradle|cmake|make|go|ninja' | grep -v grep | head -15
echo "=== качает ли что-то (curl/wget) ==="
ps -eo pid,comm,args 2>/dev/null | grep -iE 'curl|wget' | grep -v grep | head -3
echo "=== gradle dists кэш ==="
ls -la ~/.gradle/wrapper/dists/ 2>/dev/null | head
du -sh ~/.gradle 2>/dev/null
