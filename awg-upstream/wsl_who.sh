echo "=== whoami ==="; whoami
echo "=== sudo -n (no password) test ==="; sudo -n true 2>&1 && echo "PASSWORDLESS SUDO OK" || echo "sudo needs password"
echo "=== /etc/sudoers.d ==="; ls /etc/sudoers.d/ 2>/dev/null
