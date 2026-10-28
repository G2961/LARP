"""Create a test-only certificate in memory and upload it to GitHub Actions Secrets.

Requires Python cryptography and an authenticated gh CLI. Does not install any
certificate locally or write the private key/PFX/password to disk.
"""

import argparse
import base64
from datetime import datetime, timedelta, timezone
import json
import secrets
import subprocess

from cryptography import x509
from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import rsa
from cryptography.hazmat.primitives.serialization import pkcs12
from cryptography.x509.oid import ExtendedKeyUsageOID, NameOID


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--repo", required=True, help="GitHub owner/repository")
    args = parser.parse_args()
    secret_name = "WINDOWS_TEST_SIGNING_BUNDLE"
    existing = subprocess.run(
        ["gh", "secret", "list", "--repo", args.repo, "--json", "name"],
        check=True, capture_output=True, text=True,
    )
    if any(item["name"] == secret_name for item in json.loads(existing.stdout)):
        raise SystemExit(f"{secret_name} already exists; refusing to replace the signing identity.")

    key = rsa.generate_private_key(public_exponent=65537, key_size=3072)
    name = x509.Name([x509.NameAttribute(NameOID.COMMON_NAME, "LARP Test Publisher")])
    now = datetime.now(timezone.utc)
    cert = (
        x509.CertificateBuilder()
        .subject_name(name).issuer_name(name).public_key(key.public_key())
        .serial_number(x509.random_serial_number())
        .not_valid_before(now - timedelta(minutes=5))
        .not_valid_after(now + timedelta(days=365 * 5))
        .add_extension(x509.BasicConstraints(ca=False, path_length=None), critical=True)
        .add_extension(x509.KeyUsage(
            digital_signature=True, content_commitment=False, key_encipherment=False,
            data_encipherment=False, key_agreement=False, key_cert_sign=False,
            crl_sign=False, encipher_only=False, decipher_only=False,
        ), critical=True)
        .add_extension(x509.ExtendedKeyUsage([ExtendedKeyUsageOID.CODE_SIGNING]), critical=False)
        .add_extension(x509.SubjectKeyIdentifier.from_public_key(key.public_key()), critical=False)
        .sign(key, hashes.SHA256())
    )
    password = secrets.token_urlsafe(48)
    pfx = pkcs12.serialize_key_and_certificates(
        b"LARP Test Publisher", key, cert, None,
        serialization.BestAvailableEncryption(password.encode("ascii")),
    )
    fingerprint = cert.fingerprint(hashes.SHA256()).hex()
    bundle = json.dumps({
        "pfx": base64.b64encode(pfx).decode("ascii"),
        "password": password,
        "certificateSha256": fingerprint,
    })
    subprocess.run(
        ["gh", "secret", "set", secret_name, "--repo", args.repo],
        input=bundle, text=True, capture_output=True, check=True,
    )
    print(f"Created {secret_name} for {args.repo} (private key stored only in GitHub Secrets).")
    print(f"Public certificate SHA-256: {fingerprint}")
    print("Self-signed TEST identity; not automatically trusted by Windows.")


if __name__ == "__main__":
    main()
