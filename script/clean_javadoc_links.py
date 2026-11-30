#!/usr/bin/env python3
"""整理 javadoc 里的文档地址，消除 "Link specified as plain text" 告警。

做三件事：
1. 删掉正文里的 Markdown 图片 `![](https://...)`（原文档的截图，对代码无用，
   且经常被硬折行折断，留在注释里只能产生坏链接）；
2. 把被硬折成两行的 URL 接回一行（要求续行严格是一个 URL 片段，
   避免把 `*/`、`@POST(...)` 这类代码行吞进注释）；
3. 把 Markdown 链接 `[文字](url)` 和裸 URL 改成 `<a href="url">...</a>`。

用法：
    python script/clean_javadoc_links.py --dry-run    # 只统计，不改文件
    python script/clean_javadoc_links.py              # 原地改写
"""

import argparse
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SKIP_DIRS = {"target", ".git", ".idea"}

# Markdown 链接 [文字](https://...)
MD_LINK = re.compile(r"\[([^\]\n]+)\]\((https?://[^)\s]+)\)")
# Markdown 图片 ![alt](https://...)，允许被折断（没有右括号）
MD_IMAGE = re.compile(r"!\[[^\]\n]*\]\(https?://[^)\s]*(?:\))?")
# 裸 URL，排除句末标点
BARE_URL = re.compile(r"https?://[^\s<>\"'）)\]，。；、]+")
# 行尾是一个没写完的 URL
OPEN_URL_TAIL = re.compile(r"https?://[^\s<>\"'）)\]，。；、]*$")
# 续行必须像 URL 的继续部分：以 . / ? & # 开头，或以域名片段（xxx.）开头；
# 显式排除 */ 、@POST(...) 这类代码行
URL_CONT = re.compile(r"^(?:[./?&#]|[A-Za-z0-9][A-Za-z0-9-]*\.)")


def strip_comment_prefix(line: str) -> str:
    s = line.lstrip()
    if s.startswith("*"):
        s = s[1:]
    elif s.startswith("//"):
        s = s[2:]
    else:
        return s
    if s.startswith(" "):
        s = s[1:]
    return s


def join_wrapped_urls(lines):
    """把被硬折成两行的 URL 接回一行，返回 (新行列表, 合并次数)。"""
    out, merges = [], 0
    i = 0
    while i < len(lines):
        cur = lines[i]
        hops = 0
        while i + 1 < len(lines) and hops < 4:
            body = cur.rstrip("\r\n")
            if not OPEN_URL_TAIL.search(body):
                break
            raw_next = lines[i + 1].lstrip()
            if raw_next.startswith("*/"):
                break
            nxt_body = strip_comment_prefix(lines[i + 1]).strip()
            if not URL_CONT.match(nxt_body):
                break
            ending = cur[len(body):]
            cur = body + nxt_body + ending
            merges += 1
            hops += 1
            i += 1
        out.append(cur)
        i += 1
    return out, merges


def is_comment_line(line: str) -> bool:
    s = line.lstrip()
    return s.startswith("*") or s.startswith("//")


def escape_amp(url: str) -> str:
    return url.replace("&", "&amp;")


def fix_line(line: str, stats: dict) -> str:
    if not is_comment_line(line) or "http" not in line:
        return line
    if "{@code" in line or "{@literal" in line:
        return line

    if "![" in line:
        new_line, n = MD_IMAGE.subn("", line)
        if n:
            stats["images"] += n
            ending = line[len(line.rstrip("\r\n")):]
            line = new_line.rstrip() + ending

    def md(m):
        text, url = m.group(1), m.group(2)
        stats["markdown"] += 1
        return '<a href="%s">%s</a>' % (escape_amp(url), text)

    line = MD_LINK.sub(md, line)

    out, idx = [], 0
    for m in BARE_URL.finditer(line):
        out.append(line[idx:m.start()])
        head = line[:m.start()]
        tail = line[m.end():]
        url = m.group(0)
        if head.rstrip().endswith('href="') or head.rstrip().endswith('">') or tail.startswith('">'):
            out.append(url)
        else:
            stats["bare"] += 1
            safe = escape_amp(url)
            out.append('<a href="%s">%s</a>' % (safe, safe))
        idx = m.end()
    out.append(line[idx:])
    return "".join(out)


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args()

    stats = {"markdown": 0, "bare": 0, "joins": 0, "images": 0, "files": 0}
    changed = []

    for path in ROOT.rglob("*.java"):
        if any(part in SKIP_DIRS for part in path.parts):
            continue
        text = path.read_bytes().decode("utf-8")
        lines = text.splitlines(keepends=True)
        joined, merges = join_wrapped_urls(lines)
        new_text = "".join(fix_line(line, stats) for line in joined)
        if new_text != text:
            stats["joins"] += merges
            stats["files"] += 1
            changed.append(path)
            if not args.dry_run:
                path.write_bytes(new_text.encode("utf-8"))

    print("files changed: %d" % stats["files"])
    print("wrapped url lines merged: %d" % stats["joins"])
    print("markdown images removed: %d" % stats["images"])
    print("markdown links: %d" % stats["markdown"])
    print("bare urls wrapped: %d" % stats["bare"])
    return 0


if __name__ == "__main__":
    sys.exit(main())
