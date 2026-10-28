"""CI-only, read-only check of the AAR contract used by GoBackendLifecycle."""
import hashlib
import os
from pathlib import Path
import subprocess
import zipfile

if os.environ.get("GITHUB_ACTIONS") != "true":
    raise SystemExit("Run this contract check on GitHub Actions only.")

aar = Path("android/app/libs/tunnel-release.aar")
expected = "8760c4f14739c432f49081203b01a6dd96258416c859b18282ad65afcbbdcb0b"
assert hashlib.sha256(aar.read_bytes()).hexdigest() == expected, "AAR changed: review lifecycle adapter before updating this pin"
jar = Path(os.environ["RUNNER_TEMP"]) / "larp-backend-contract.jar"
with zipfile.ZipFile(aar) as archive:
    jar.write_bytes(archive.read("classes.jar"))
try:
    bytecode = subprocess.run(
        ["javap", "-classpath", str(jar), "-c", "-p", "org.amnezia.awg.backend.GoBackend$VpnService"],
        check=True, capture_output=True, text=True, timeout=30,
    ).stdout
    destroy = bytecode.split("public void onDestroy();", 1)[1].split("public int onStartCommand", 1)[0]
    assert destroy.index("awgTurnOff") < destroy.index("newIncompleteFuture") < destroy.index("android/net/VpnService.onDestroy")
    assert "putstatic" in destroy and "GoBackend.vpnService" in destroy
    print("Pinned AAR lifecycle contract OK: future reset follows native cleanup on service destruction.")
finally:
    jar.unlink(missing_ok=True)
