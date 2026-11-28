# -*- coding: utf-8 -*-
"""
微信公众号接口代码 —— 生成结果体检脚本（只读，不修改任何文件）

一、用途
    在 wechat_api_codegen.py 跑完之后执行，核对生成的 Retrofit 接口是否完整、形态是否安全：
      1) 统计：接口文件数、接口方法数、内部类数，并检查同一文件内是否有重名内部类。
      2) 形态：GET 是否被误加了 @Body / @Multipart（Retrofit 运行期会直接抛异常）、
               参数列表是否残留多余逗号、方法引用的响应/请求内部类是否真的存在。
      3) 覆盖：把官方索引页声明的全部接口路径，与代码里 @GET/@POST 的路径做双向差集，
               报出 missing（文档有代码无）与 extra（代码有文档无）。

二、前置条件
    - 需与 wechat_api_codegen.py 放在同一目录（本脚本 import 它作为库使用，
      OUT_DIR / fetch() / parse_index() / INDEX_URL 全部复用生成器那一份配置，不重复维护路径）。
    - 正常情况下不需要网络：索引页会先读 script/.cache/ 下的缓存；
      只有当缓存不存在或内容不像 markdown 时才会重新联网抓取。

三、执行方式
    cd D:\\Code\\wesmile\\script
    python audit_generated.py                 # 审计订阅号（公众号）生成结果
    python audit_generated.py service         # 审计服务号生成结果
    也可以在其他任意工作目录执行（路径全部基于本文件所在目录推导）：
    python D:\\Code\\wesmile\\script\\audit_generated.py service
    档案名与 wechat_api_codegen.py 的 --profile 取值一致（subscription / service）；
    不传参数时与生成器默认值一样，审计订阅号那一份。

四、输出与判读
    files=26 methods=134 classes=398
    doc_paths=134 covered=134 missing=0 extra=0

    -- missing (not generated) --        文档有、代码没有的接口路径（漏生成）
    -- issues --                        问题清单，打印 none 表示通过

    通过口径：missing=0 且 extra=0 且 issues 为 none。
    注意：本脚本始终以退出码 0 结束，不用于 CI 成败判定，
          如需门禁请解析输出中的 "missing=" 与 "issues" 段。

五、检查范围与边界
    - 只扫描 OUT_DIR 下的 WeChat*.java 接口文件，不检查单元测试代码。
    - 覆盖率基于“接口路径集合”比较，验证的是路径全覆盖；
      各接口的参数/响应字段是否解析齐全、注释是否完整，由生成器负责，不在本脚本校验范围内。
    - classes 统计只识别行首 4 个空格缩进的 "class Xxx" 嵌套类声明，
      若调整缩进或改成 public class，该数值会偏低，仅作趋势参考。
"""

import glob, os, re, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import wechat_api_codegen as g

# 可选：python audit_generated.py service  -> 审计服务号文档的生成结果
if len(sys.argv) > 1 and sys.argv[1] in getattr(g, "PROFILES", {}):
    g.apply_profile(sys.argv[1])

# 与生成器共用同一份相对路径配置
D = g.OUT_DIR
files = sorted(glob.glob(os.path.join(D, "WeChat*.java")))
paths = {}
issues = []
total_methods = 0
classes_total = 0

for f in files:
    t = open(f, encoding="utf-8").read()
    base = os.path.basename(f)
    names = re.findall(r"(?m)^\s{4}class (\w+)", t)
    dups = [n for n in set(names) if names.count(n) > 1]
    if dups:
        issues.append("%s duplicate class %s" % (base, dups))
    classes_total += len(names)
    for m in re.finditer(r"@(GET|POST|PUT|DELETE)\(\"([^\"]+)\"\)\s*\n\s*([\w\.]+)\s+(\w+)\(([^;]*?)\);", t, re.S):
        verb, path, rtype, name, args = m.groups()
        total_methods += 1
        paths[path] = base
        if verb == "GET" and ("@Body" in args or "@Multipart" in args):
            issues.append("%s/%s GET with body" % (base, name))
        if args.strip() and args.strip().endswith(","):
            issues.append("%s/%s dangling comma" % (base, name))
        # 方法引用的响应类必须存在
        if rtype.startswith("WeChat") and rtype not in names:
            issues.append("%s/%s missing type %s" % (base, name, rtype))
        for used in re.findall(r"(?:@Body |List<)(WeChat\w+)", args):
            if used not in names:
                issues.append("%s/%s missing req type %s" % (base, name, used))

# 文档接口覆盖检查
index = g.fetch(g.INDEX_URL)
groups = g.parse_index(index)
doc_paths = set()
for grp, entries in groups:
    for e in entries:
        doc_paths.add(e["path"].strip("/"))
missing = sorted(p for p in doc_paths if p not in paths)
extra = sorted(p for p in paths if p not in doc_paths)

print("files=%d methods=%d classes=%d" % (len(files), total_methods, classes_total))
print("doc_paths=%d covered=%d missing=%d extra=%d" % (len(doc_paths), len(doc_paths) - len(missing), len(missing), len(extra)))
print("\n-- missing (not generated) --")
for p in missing:
    print("  " + p)
print("\n-- issues --")
for i in issues:
    print("  " + i)
if not issues:
    print("  none")
