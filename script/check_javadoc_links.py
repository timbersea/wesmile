#!/usr/bin/env python3
"""检查 javadoc 链接改写是否留下坏链接。"""

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SKIP = {"target", ".git", ".idea"}


def main() -> int:
    leftover = nested = empty_href = 0
    plain = 0
    samples = []
    ANCHOR = re.compile(r'<a href="[^"]*">[^<]*</a>')
    for p in ROOT.rglob("*.java"):
        if any(x in SKIP for x in p.parts):
            continue
        t = p.read_bytes().decode("utf-8", "replace")
        for line in t.splitlines():
            s = line.lstrip()
            if not (s.startswith("*") or s.startswith("//")):
                continue
            if "{@code" in line or "{@link" in line:
                continue
            if re.search(r"https?://", ANCHOR.sub("", line)):
                plain += 1
                if len(samples) < 3:
                    samples.append("%s: %s" % (p.relative_to(ROOT), line.strip()[:80]))

        leftover += len(re.findall(r"\]\(https?://", t))
        nested += len(re.findall(r'<a href="[^"]*<a ', t))
        empty_href += len(re.findall(r'href="\s', t))
        for m in re.finditer(r"\]\(https?://[^\s)]*", t):
            if len(samples) < 3:
                samples.append("%s: %s" % (p.relative_to(ROOT), m.group(0)[:60]))
    print("leftover markdown links:", leftover)
    print("nested anchors:", nested)
    print("empty href:", empty_href)
    print("plain urls in comments:", plain)
    for s in samples:
        print("  ", s)
    return 0


if __name__ == "__main__":
    sys.exit(main())
