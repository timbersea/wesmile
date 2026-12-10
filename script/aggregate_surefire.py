#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""汇总各子模块的 surefire 测试结果，生成一张总的 HTML 报告。

用法（在仓库根目录执行）：
    python script/aggregate_surefire.py

输出：
    target/site/surefire-report.html

说明：
    - 只读取各模块 target/surefire-reports/TEST-*.xml，不重新跑测试；
    - 模块顺序按根 pom.xml 的 <module> 声明顺序排列；
    - 单个模块自己的报告仍在 <module>/target/site/surefire-report.html。
"""
import io
import os
import re
import sys
import time
import xml.etree.ElementTree as ET

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT_FILE = os.path.join(ROOT, "target", "site", "surefire-report.html")


def module_order():
    """从根 pom.xml 读 <module> 顺序，读不到就退化成目录名排序。"""
    pom = os.path.join(ROOT, "pom.xml")
    try:
        text = io.open(pom, encoding="utf-8").read()
        mods = re.findall(r"<module>\s*([^<]+?)\s*</module>", text)
        return mods
    except IOError:
        return []


def read_suite(xml_path):
    """解析一个 TEST-*.xml，返回 dict；损坏文件返回 None。"""
    try:
        tree = ET.parse(xml_path)
    except Exception as exc:  # 文件可能正在写入或被其它进程占用
        sys.stderr.write("跳过无法解析的文件 %s: %s\n" % (xml_path, exc))
        return None
    suite = tree.getroot()
    if suite.tag != "testsuite":
        return None

    def num(attr):
        try:
            return int(float(suite.get(attr) or 0))
        except ValueError:
            return 0

    cases = []
    for case in suite.findall("testcase"):
        problem = None
        for tag in ("failure", "error"):
            node = case.find(tag)
            if node is not None:
                problem = {
                    "type": tag,
                    "message": (node.get("message") or "").strip().replace("\n", " ")[:300],
                }
                break
        skipped = case.find("skipped") is not None
        cases.append({
            "class": case.get("classname") or "",
            "name": case.get("name") or "",
            "time": case.get("time") or "0",
            "problem": problem,
            "skipped": skipped,
        })

    return {
        "name": suite.get("name") or os.path.basename(xml_path),
        "tests": num("tests"),
        "failures": num("failures"),
        "errors": num("errors"),
        "skipped": num("skipped"),
        "time": float(suite.get("time") or 0),
        "cases": cases,
    }


def collect():
    """返回 [(module, [suite...]), ...]，只保留有测试结果的模块。

    模块既可能是根目录下的顶层模块，也可能是聚合工程里的子模块
    （如 wechat-spring-boot-starters/wechat-spring-boot-autoconfigure），
    因此这里递归查找所有 target/surefire-reports。
    """
    order = module_order()
    found = {}
    for dirpath, dirnames, _ in os.walk(ROOT):
        dirnames[:] = [d for d in dirnames if d not in (".git", ".idea", "node_modules", "src")]
        if os.path.basename(dirpath) != "target":
            continue
        # target 下不需要再往下找，处理完就剪枝
        dirnames[:] = []
        reports = os.path.join(dirpath, "surefire-reports")
        if not os.path.isdir(reports):
            continue
        module_dir = os.path.dirname(dirpath)
        module = os.path.relpath(module_dir, ROOT).replace(os.sep, "/")
        suites = []
        for name in sorted(os.listdir(reports)):
            if name.startswith("TEST-") and name.endswith(".xml"):
                suite = read_suite(os.path.join(reports, name))
                if suite:
                    suites.append(suite)
        if suites:
            found[module] = suites

    result = []
    used = set()
    for top in order:
        if top in found:
            result.append((top, found[top]))
            used.add(top)
        # 聚合工程的子模块紧跟在父模块后面
        for key in sorted(found):
            if key.startswith(top + "/"):
                result.append((key, found[key]))
                used.add(key)
    # 不在 <module> 里但有余量结果的目录，附在最后
    result.extend(sorted((k, v) for k, v in found.items() if k not in used))
    return result


def esc(text):
    return (text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace('"', "&quot;"))


def build_html(modules):
    total = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0, "time": 0.0}
    rows = []
    detail_blocks = []

    for module, suites in modules:
        m = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0, "time": 0.0}
        for s in suites:
            for key in m:
                m[key] += s[key]
        for key in total:
            total[key] += m[key]

        # 报告本身在 <root>/target/site/ 下，回到仓库根固定退两级（嵌套模块同理）
        link = "../../%s/target/site/surefire-report.html" % module
        status = "通过" if m["failures"] == 0 and m["errors"] == 0 else "有失败"
        css = "ok" if status == "通过" else "bad"
        rows.append(
            "<tr><td><a href=\"%s\">%s</a></td><td>%d</td>"
            "<td class=\"num\">%d</td><td class=\"num\">%d</td><td class=\"num\">%d</td>"
            "<td class=\"num\">%.2fs</td><td class=\"%s\">%s</td></tr>"
            % (esc(link), esc(module), m["tests"], m["failures"], m["errors"],
               m["skipped"], m["time"], css, status))

        problems = []
        for s in suites:
            for c in s["cases"]:
                if c["problem"]:
                    problems.append(
                        "<tr><td>%s</td><td>%s#%s</td><td>%s</td><td class=\"msg\">%s</td></tr>"
                        % (esc(module), esc(c["class"].split(".")[-1]), esc(c["name"]),
                           c["problem"]["type"], esc(c["problem"]["message"])))
        if problems:
            detail_blocks.append(
                "<h2>%s 失败明细（%d）</h2>\n<table class=\"list\">\n"
                "<tr><th>模块</th><th>测试类</th><th>结果</th><th>信息</th></tr>\n%s\n</table>"
                % (esc(module), len(problems), "\n".join(problems)))

    generated = time.strftime("%Y-%m-%d %H:%M:%S")
    html = u"""<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="UTF-8">
<title>微信 SDK 单元测试汇总</title>
<style>
  body { font-family: "Microsoft YaHei", Arial, sans-serif; margin: 28px; color: #222; }
  h1 { font-size: 22px; margin-bottom: 4px; }
  h2 { font-size: 16px; margin-top: 28px; }
  .meta { color: #666; font-size: 13px; margin-bottom: 18px; }
  table { border-collapse: collapse; width: 100%%; font-size: 13px; }
  th, td { border: 1px solid #ddd; padding: 6px 10px; text-align: left; }
  th { background: #f5f6f8; font-weight: 600; }
  td.num { text-align: right; font-variant-numeric: tabular-nums; }
  td.ok { color: #1a7f37; }
  td.bad { color: #c62828; font-weight: 600; }
  table.list { margin-top: 8px; }
  td.msg { color: #555; }
  .summary { display: flex; gap: 26px; margin: 14px 0 22px; }
  .card { border: 1px solid #e3e3e3; border-radius: 6px; padding: 10px 16px; min-width: 110px; }
  .card b { display: block; font-size: 20px; margin-top: 4px; }
  .card span { color: #666; font-size: 12px; }
</style>
</head>
<body>
<h1>微信 SDK 单元测试汇总</h1>
<div class="meta">生成时间：%(generated)s &nbsp;|&nbsp; 模块数：%(module_count)d &nbsp;|&nbsp;
数据来源：各模块 target/surefire-reports</div>

<div class="summary">
  <div class="card"><span>用例总数</span><b>%(tests)d</b></div>
  <div class="card"><span>失败</span><b>%(failures)d</b></div>
  <div class="card"><span>错误</span><b>%(errors)d</b></div>
  <div class="card"><span>跳过</span><b>%(skipped)d</b></div>
  <div class="card"><span>总耗时</span><b>%(time).1fs</b></div>
</div>

<h2>按模块汇总</h2>
<table>
<tr><th>模块</th><th>用例</th><th>失败</th><th>错误</th><th>跳过</th><th>耗时</th><th>状态</th></tr>
%(rows)s
</table>
%(details)s
</body>
</html>
""" % {
        "generated": generated,
        "module_count": len(modules),
        "tests": total["tests"],
        "failures": total["failures"],
        "errors": total["errors"],
        "skipped": total["skipped"],
        "time": total["time"],
        "rows": "\n".join(rows),
        "details": "\n".join(detail_blocks) if detail_blocks else "<h2>失败明细</h2><p>没有失败用例。</p>",
    }
    return html


def main():
    modules = collect()
    if not modules:
        sys.stderr.write("没有找到任何 surefire 测试结果，先跑 mvn test\n")
        return 1
    out_dir = os.path.dirname(OUT_FILE)
    if not os.path.isdir(out_dir):
        os.makedirs(out_dir)
    io.open(OUT_FILE, "w", encoding="utf-8", newline="\n").write(build_html(modules))

    total_tests = sum(s["tests"] for _, suites in modules for s in suites)
    bad = sum(s["failures"] + s["errors"] for _, suites in modules for s in suites)
    print("聚合报告已生成: %s" % OUT_FILE)
    print("模块 %d 个，用例 %d 个，失败/错误 %d 个" % (len(modules), total_tests, bad))
    return 0


if __name__ == "__main__":
    sys.exit(main())
