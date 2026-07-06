#!/usr/bin/env python3
"""Capture Neighbor Tool Share screenshots on a connected emulator/device."""

from __future__ import annotations

import re
import subprocess
import sys
import time
from pathlib import Path

PKG = "com.neighbortoolshare.debug"
OUT = Path(__file__).resolve().parent / "screenshots"
UI_REMOTE = "/sdcard/ui.xml"
UI_LOCAL = Path("/tmp/nts-ui.xml")


def run(args: list[str], check: bool = True) -> subprocess.CompletedProcess[str]:
    return subprocess.run(args, check=check, text=True, capture_output=True)


def adb(*args: str, check: bool = True) -> subprocess.CompletedProcess[str]:
    return run(["adb", *args], check=check)


def dump_ui() -> str:
    adb("shell", "uiautomator", "dump", UI_REMOTE)
    adb("pull", UI_REMOTE, str(UI_LOCAL))
    return UI_LOCAL.read_text(encoding="utf-8")


def texts(xml: str) -> list[str]:
    return [m.group(1) for m in re.finditer(r'text="([^"]+)"', xml)]


def find_bounds(xml: str, needle: str, exact: bool = True) -> tuple[int, int] | None:
    pattern = re.compile(
        r'text="([^"]*)"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"'
    )
    # Prefer exact matches; fall back to contains only when exact=False.
    matches: list[tuple[int, int, str]] = []
    for text, x1, y1, x2, y2 in pattern.findall(xml):
        if text == needle:
            return (int(x1) + int(x2)) // 2, (int(y1) + int(y2)) // 2
        if not exact and needle in text:
            matches.append(((int(x1) + int(x2)) // 2, (int(y1) + int(y2)) // 2, text))
    if matches:
        # Shortest containing text tends to be the button, not a sentence.
        matches.sort(key=lambda item: len(item[2]))
        return matches[0][0], matches[0][1]
    return None


def find_edittext(xml: str) -> tuple[int, int] | None:
    pattern = re.compile(
        r'class="[^"]*EditText"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"'
    )
    m = pattern.search(xml)
    if not m:
        return None
    x1, y1, x2, y2 = map(int, m.groups())
    return (x1 + x2) // 2, (y1 + y2) // 2


def tap(x: int, y: int) -> None:
    adb("shell", "input", "tap", str(x), str(y))
    time.sleep(1.1)


def tap_text(needle: str, exact: bool = True, required: bool = True) -> bool:
    xml = dump_ui()
    point = find_bounds(xml, needle, exact=exact)
    if point is None:
        print(f"  miss tap: {needle!r} | visible={texts(xml)[:12]}")
        if required:
            raise RuntimeError(f"Could not find text: {needle}")
        return False
    print(f"  tap {needle!r} @ {point}")
    tap(*point)
    return True


def type_text(value: str) -> None:
    # `adb shell input text` treats spaces specially; encode common symbols.
    escaped = (
        value.replace(" ", "%s")
        .replace("@", "%40")
        .replace(".", "%2E")
    )
    adb("shell", "input", "text", escaped)
    time.sleep(0.3)


def hide_keyboard() -> None:
    adb("shell", "input", "keyevent", "111", check=False)
    time.sleep(0.2)


def swipe_up() -> None:
    adb("shell", "input", "swipe", "672", "2200", "672", "800", "300")
    time.sleep(0.5)


def system_back() -> None:
    adb("shell", "input", "keyevent", "4")
    time.sleep(0.9)


def tap_back() -> None:
    xml = dump_ui()
    if find_bounds(xml, "Back") is None:
        for _ in range(4):
            swipe_up()
            if find_bounds(dump_ui(), "Back") is not None:
                break
    if find_bounds(dump_ui(), "Back") is None:
        system_back()
        return
    tap_text("Back")


def shot(name: str) -> None:
    dest = OUT / name
    data = subprocess.check_output(["adb", "exec-out", "screencap", "-p"])
    # Some adb builds insert CRLF; normalize PNG header
    if data.startswith(b"\r\n"):
        data = data.replace(b"\r\n", b"\n")
    dest.write_bytes(data)
    print(f"saved {name} ({len(data)} bytes)")


def launch_fresh() -> None:
    adb("shell", "pm", "clear", PKG)
    adb(
        "shell",
        "monkey",
        "-p",
        PKG,
        "-c",
        "android.intent.category.LAUNCHER",
        "1",
    )
    time.sleep(2.5)


def fill_first_edittext(value: str) -> None:
    xml = dump_ui()
    point = find_edittext(xml)
    if point is None:
        raise RuntimeError(f"No EditText for value {value!r}; texts={texts(xml)[:20]}")
    tap(*point)
    type_text(value)
    hide_keyboard()


def main() -> int:
    OUT.mkdir(parents=True, exist_ok=True)
    print("Launching fresh install…")
    launch_fresh()

    shot("01-profile-selection.png")

    tap_text("Restore demo data", required=False)
    time.sleep(0.8)
    tap_text("Borrower")
    time.sleep(0.8)
    shot("02-borrower-hub.png")

    tap_text("Sign in")
    time.sleep(0.8)
    shot("03-sign-in.png")
    fill_first_edittext("ava@neighbor.demo")
    tap_text("Send code")
    time.sleep(1.2)
    shot("04-otp.png")
    fill_first_edittext("123456")
    tap_text("Verify and continue")
    time.sleep(1.4)
    shot("05-borrower-hub-signed-in.png")

    tap_text("Edit profile")
    time.sleep(0.9)
    shot("06-profile.png")
    tap_text("Back")

    tap_text("Addresses")
    time.sleep(0.9)
    shot("07-address.png")
    tap_text("Back")

    tap_text("Verification")
    time.sleep(0.9)
    shot("08-verification.png")
    tap_text("Back")

    tap_text("Discover tools")
    time.sleep(1.4)
    shot("09-discovery.png")

    tap_text("Search tools")
    time.sleep(0.9)
    shot("10-search.png")
    fill_first_edittext("drill")
    tap_text("Search")
    time.sleep(1.2)
    shot("10-search-results.png")

    # Open first tool title from results (skip chrome labels).
    skip = {
        "Search tools",
        "What do you need?",
        "Search",
        "Back",
        "Try again",
        "Searching nearby tools",
        "Search drills, ladders, and more in your neighborhood.",
        "No matching tools",
        "Try another keyword or clear filters.",
        "drill",
    }
    opened = False
    candidates = [
        c
        for c in texts(dump_ui())
        if c not in skip and "·" not in c and not c.startswith("$") and len(c) >= 8
    ]
    # Prefer longer titles (tool names) over short chrome.
    candidates.sort(key=len, reverse=True)
    for candidate in candidates:
        if tap_text(candidate, required=False):
            opened = True
            time.sleep(1.1)
            break
    if not opened:
        raise RuntimeError(f"Could not open a search result; candidates={candidates}")
    # Confirm we left search.
    if "Request booking" not in texts(dump_ui()) and "Tool details" not in texts(dump_ui()):
        raise RuntimeError(f"Item detail did not open; visible={texts(dump_ui())[:20]}")
    shot("11-item-detail.png")

    tap_text("Request booking")
    time.sleep(1.1)
    shot("12-booking-request.png")
    tap_back()
    tap_back()
    tap_back()

    # Back on discovery
    tap_text("Map and list")
    time.sleep(0.9)
    shot("13-map-list.png")
    system_back()
    system_back()

    tap_text("My bookings")
    time.sleep(0.9)
    shot("14-borrower-bookings.png")
    system_back()

    tap_text("Switch demo profile")
    time.sleep(0.8)
    tap_text("Restore demo data", required=False)
    time.sleep(0.5)
    tap_text("Lender")
    time.sleep(1.0)
    shot("15-lender-hub.png")

    if "Sign in" in texts(dump_ui()):
        tap_text("Sign in")
        time.sleep(0.7)
        fill_first_edittext("marcus@neighbor.demo")
        tap_text("Send code")
        time.sleep(1.0)
        fill_first_edittext("123456")
        tap_text("Verify and continue")
        time.sleep(1.2)
    shot("15-lender-hub-signed-in.png")

    tap_text("Tool inventory")
    time.sleep(1.1)
    shot("16-lender-inventory.png")
    tap_back()

    tap_text("Add tool")
    time.sleep(0.9)
    shot("17-item-editor.png")
    tap_back()

    tap_text("Incoming bookings")
    time.sleep(0.9)
    shot("18-incoming-bookings.png")
    tap_back()

    tap_text("Switch demo profile")
    time.sleep(0.7)
    tap_text("Admin / operations")
    time.sleep(0.9)
    shot("19-admin-hub.png")
    tap_text("Switch demo profile")
    time.sleep(0.7)
    tap_text("Neighborhood / trust")
    time.sleep(0.9)
    shot("20-neighborhood-hub.png")

    print("Done. Files in", OUT)
    for path in sorted(OUT.glob("*.png")):
        print(" -", path.name, path.stat().st_size)
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as exc:  # noqa: BLE001
        print("ERROR:", exc, file=sys.stderr)
        xml = dump_ui() if True else ""
        print("Visible:", texts(xml)[:30], file=sys.stderr)
        raise SystemExit(1)
