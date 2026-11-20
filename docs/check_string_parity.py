#!/usr/bin/env python3
"""Fail if locale string files miss keys present in values/strings.xml."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1] / "app/src/main/res"
KEY = re.compile(r'<string name="([^"]+)"')

def keys(path: Path) -> set[str]:
    return set(KEY.findall(path.read_text(encoding="utf-8")))

base = keys(ROOT / "values/strings.xml")
missing = {}
for folder in ("values-pt-rBR", "values-es", "values-fr"):
    delta = sorted(base - keys(ROOT / folder / "strings.xml"))
    if delta:
        missing[folder] = delta
if missing:
    for folder, names in missing.items():
        print(f"{folder} missing {len(names)} keys:")
        for name in names:
            print(f"  - {name}")
    sys.exit(1)
print(f"OK: {len(base)} keys present in en/pt-BR/es/fr")
