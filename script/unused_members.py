#!/usr/bin/env python3
"""统计 private 字段/方法中从未在代码（忽略注释与字符串）里被引用的成员。"""

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SKIP = {"target", ".git", ".idea"}

FIELD = re.compile(
    r"^\s*private\s+(?:static\s+)?(?:final\s+)?(?:transient\s+)?(?:volatile\s+)?"
    r"(?:[\w.]+\s*(?:<[^;=]{0,200}>)?(?:\[\])*)\s+(\w+)\s*(?:=|;)"
)
METHOD = re.compile(
    r"^\s*private\s+(?:static\s+)?(?:final\s+)?(?:synchronized\s+)?"
    r"(?:[\w.]+\s*(?:<[^;=()]{0,200}>)?(?:\[\])*)\s+(\w+)\s*\("
)


def strip_code(text: str) -> str:
    # 先去掉块注释
    text = re.sub(r"/\*.*?\*/", "", text, flags=re.S)
    # 行注释：要求 // 前面不是 ':'（避免把 "https://..." 当成注释）
    text = re.sub(r"(?<![:\w])//[^\n]*", "", text)
    # 最后去字符串字面量
    text = re.sub(r'"(?:\\.|[^"\\])*"', '""', text)
    return text


def main() -> int:
    total = 0
    for path in ROOT.rglob("*.java"):
        if any(p in SKIP for p in path.parts):
            continue
        raw = path.read_bytes().decode("utf-8", "replace")
        code = strip_code(raw)
        for idx, line in enumerate(raw.splitlines(), 1):
            m = FIELD.match(line) or METHOD.match(line)
            if not m:
                continue
            name = m.group(1)
            if name == "serialVersionUID":
                continue
            if len(re.findall(r"\b%s\b" % re.escape(name), code)) <= 1:
                total += 1
                print("%s:%d  %s" % (path.relative_to(ROOT), idx, name))
    print("total: %d" % total)
    return 0


if __name__ == "__main__":
    sys.exit(main())
