#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
微信支付 APIv3 文档 -> Retrofit 接口代码生成器。

数据源：
    商户文档中心 https://pay.weixin.qq.com/doc/v3/merchant/<docId>
    markdown 版本：同 URL 追加 .md

用法：
    python script/wechat_pay_codegen.py            # 抓文档 + 生成
    python script/wechat_pay_codegen.py --offline  # 只用缓存
"""
import argparse
import csv
import os
import re
import sys
import urllib.request

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
CATALOG = os.path.join(SCRIPT_DIR, "pay_api_catalog.csv")
CACHE_DIR = os.path.join(SCRIPT_DIR, ".cache_pay")
OUT_ROOT = os.path.normpath(os.path.join(SCRIPT_DIR, "..", "wechat-pay", "src", "main", "java"))
TEST_ROOT = os.path.normpath(os.path.join(SCRIPT_DIR, "..", "wechat-pay", "src", "test", "java"))
DOC_HOST = "https://pay.weixin.qq.com/doc/v3/merchant/"

# 中文接口名 -> Java 方法名
TITLE_NAMES = {
    "查询车牌服务开通信息": "queryParkingService",
    "查询代金券可用单品": "queryCouponStockItems",
    "查询代金券可用商户": "queryCouponStockMerchants",
    "查询代金券详情": "queryCouponDetail",
    "查询代金券消息通知地址": "getCouponCallback",
    "查询单笔退款（按商户退款单号）": "queryRefund",
    "查询单笔退款（通过商户退款单号）": "queryRefund",
    "查询订单": "queryParkingOrder",
    "查询分账回退结果": "queryProfitSharingReturn",
    "查询分账结果": "queryProfitSharingResult",
    "查询合单订单": "queryCombineOrder",
    "查询合作关系列表": "queryPartnerships",
    "查询批次详情": "queryCouponStock",
    "查询剩余待分金额": "queryProfitSharingAmounts",
    "查询投诉单列表": "queryComplaints",
    "查询投诉单详情": "queryComplaint",
    "查询投诉单协商历史": "queryComplaintNegotiationHistory",
    "查询投诉通知回调地址": "getComplaintCallback",
    "查询退款": "queryRefund",
    "查询支付分订单": "queryScoreOrder",
    "撤销转账": "cancelTransfer",
    "创建代金券批次": "createCouponStock",
    "创建全场满额送活动": "createPayGiftActivity",
    "创建停车入场": "createParkingEntry",
    "创建投诉通知回调地址": "createComplaintCallback",
    "创建支付分订单": "createScoreOrder",
    "发放指定批次的代金券": "issueCoupon",
    "发起免确认收款授权": "createAuthorization",
    "发起异常退款": "applyAbnormalRefund",
    "发起转账": "createTransfer",
    "发起转账并完成免确认收款授权": "transferWithAuthorization",
    "反馈处理完成": "completeComplaint",
    "服务人员查询": "queryGuides",
    "服务人员分配": "assignGuide",
    "服务人员更新": "updateGuide",
    "服务人员注册": "createGuide",
    "根据商户号查用户的券": "queryUserCoupons",
    "更新投诉通知回调地址": "updateComplaintCallback",
    "更新退款审批结果": "updateRefundApproval",
    "关闭订单": "closeOrder",
    "关闭合单订单": "closeCombineOrder",
    "回复需要即时服务的投诉单": "replyComplaintImmediate",
    "回复用户": "replyComplaint",
    "获取活动发券商户号": "getActivityMerchants",
    "获取活动详情接口": "getActivity",
    "获取活动指定商品列表": "getActivityGoods",
    "获取支付有礼活动列表": "queryPayGiftActivities",
    "激活代金券批次": "activateCouponStock",
    "建立合作关系": "buildPartnership",
    "解除免确认收款授权": "closeAuthorization",
    "解冻剩余资金": "unfreezeProfitSharing",
    "扣费受理": "acceptParkingDeduction",
    "请求分账": "requestProfitSharing",
    "请求分账回退": "requestProfitSharingReturn",
    "取消支付分订单": "cancelScoreOrder",
    "删除分账接收方": "deleteProfitSharingReceiver",
    "删除活动发券商户号": "deleteActivityMerchants",
    "删除投诉通知回调地址": "deleteComplaintCallback",
    "商户单号查询电子回单": "queryReceiptByOutBillNo",
    "商户单号查询授权结果": "queryAuthorizationByOutNo",
    "商户单号查询转账单": "queryTransferByOutBillNo",
    "商户单号申请电子回单": "applyReceiptByOutBillNo",
    "商户订单号查询订单": "queryOrderByOutTradeNo",
    "商圈会员待积分状态查询": "queryCirclePointsCommitStatus",
    "商圈会员积分服务授权查询": "queryCircleAuthorization",
    "商圈会员积分同步": "syncCirclePoints",
    "商圈会员停车状态同步": "syncCircleParking",
    "设置代金券消息通知地址": "setCouponCallback",
    "申请分账账单": "applyProfitSharingBill",
    "申请交易账单": "applyTradeBill",
    "申请退款": "refund",
    "申请资金账单": "applyFundBill",
    "使用商户订单号查看下单结果": "queryMedicalOrderByOutTradeNo",
    "使用医保自费混合订单号查看下单结果": "queryMedicalOrderByMixTradeNo",
    "添加分账接收方": "addProfitSharingReceiver",
    "条件查询批次列表": "queryCouponStocks",
    "同步订单状态": "syncScoreOrder",
    "图片请求接口": "downloadComplaintImage",
    "图片上传（营销专用）": "uploadMarketingImage",
    "图片上传接口": "uploadComplaintImage",
    "退款申请": "refund",
    "完结支付分订单": "completeScoreOrder",
    "微信单号查询电子回单": "queryReceiptByTransferBillNo",
    "微信单号查询转账单": "queryTransferByTransferBillNo",
    "微信单号申请电子回单": "applyReceiptByTransferBillNo",
    "微信支付订单号查询订单": "queryOrderByTransactionId",
    "下载电子回单": "downloadReceipt",
    "下载批次核销明细": "downloadCouponUseFlow",
    "下载批次退款明细": "downloadCouponRefundFlow",
    "下载平台证书": "downloadCertificates",
    "下载账单": "downloadBill",
    "小程序合单下单": "miniProgramCombinePrepay",
    "新增活动发券商户号": "addActivityMerchants",
    "修改订单金额": "modifyScoreOrderAmount",
    "医保自费混合收款下单": "createMedicalOrder",
    "用户授权后转账": "transferAfterAuthorization",
    "暂停代金券批次": "pauseCouponStock",
    "终止活动": "terminateActivity",
    "重启代金券批次": "restartCouponStock",
    "App合单下单": "appCombinePrepay",
    "APP下单": "appPrepay",
    "H5合单下单": "h5CombinePrepay",
    "H5下单": "h5Prepay",
    "JSAPI/小程序下单": "jsapiPrepay",
    "JSAPI合单下单": "jsapiCombinePrepay",
    "JSAPI下单": "jsapiPrepay",
    "Native合单下单": "nativeCombinePrepay",
    "Native下单": "nativePrepay",
    "x402预下单": "x402Preorder",
}

JAVA_KEYWORDS = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
    "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
    "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
    "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
    "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
    "volatile", "while", "true", "false", "null",
}

# 已由公共接口提供的方法（HTTP + path）
INHERITED = {
    "io.github.timbersea.pay.payment.common.WeChatPayRefundApi": {
        ("POST", "/v3/refund/domestic/refunds"),
        ("GET", "/v3/refund/domestic/refunds/{out_refund_no}"),
        ("POST", "/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund"),
    },
    "io.github.timbersea.pay.payment.common.WeChatPayBillApi": {
        ("GET", "/v3/bill/tradebill"),
        ("GET", "/v3/bill/fundflowbill"),
        ("GET", "{download_url}"),
    },
}


def fetch(doc_id, offline=False):
    path = os.path.join(CACHE_DIR, doc_id + ".md")
    if os.path.exists(path):
        with open(path, encoding="utf-8") as f:
            return f.read()
    if offline:
        raise RuntimeError("缓存缺失: " + doc_id)
    url = DOC_HOST + doc_id + ".md"
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    with urllib.request.urlopen(req, timeout=30) as resp:
        text = resp.read().decode("utf-8")
    os.makedirs(CACHE_DIR, exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)
    return text


def clean_desc(text, limit=160):
    text = re.sub(r"<br\s*/?>", " ", text)
    text = re.sub(r"<[^>]+>", " ", text)
    text = re.sub(r"\[([^\]]*)\]\([^)]*\)", r"\1", text)
    text = text.replace("`", "").replace("**", "").replace("\\_", "_").replace("\\*", "*")
    text = re.sub(r"&#124;", "|", text)
    text = re.sub(r"\s+", " ", text).strip()
    if len(text) > limit:
        text = text[:limit].rstrip() + "…"
    text = text.replace("*/", "* /")
    return text


def camel(name):
    parts = re.split(r"[_\-]+", name)
    out = parts[0][:1].lower() + parts[0][1:] if parts[0] else ""
    for p in parts[1:]:
        out += p[:1].upper() + p[1:]
    out = re.sub(r"[^0-9A-Za-z]", "", out)
    if not out:
        out = "value"
    if out[0].isdigit():
        out = "v" + out
    if out in JAVA_KEYWORDS:
        out += "Value"
    return out


def pascal(name):
    c = camel(name)
    return c[:1].upper() + c[1:]


def parse_table(lines, start):
    """读取从 start 开始的连续 markdown 表格，返回 (rows, next_index)。"""
    rows = []
    i = start
    while i < len(lines):
        line = lines[i].strip()
        if not line.startswith("|"):
            break
        if re.match(r"^\|[\s\-:|]+\|$", line):
            i += 1
            continue
        cells = [c.strip() for c in line.strip("|").split("|")]
        if cells and cells[0] == "参数名":
            i += 1
            continue
        if len(cells) >= 4:
            name = cells[0]
            typ = cells[1]
            req = cells[2]
            desc = "|".join(cells[3:])
            if name:
                rows.append((name, typ, req.lower() == "true", desc))
        i += 1
    return rows, i


def parse_doc(text):
    lines = text.splitlines()
    method = path = ""
    for line in lines[:60]:
        m = re.search(r"请求方式[：:]\s*【\s*([A-Z]+)\s*】\s*`?([^`\s]*)", line)
        if m:
            method, path = m.group(1), m.group(2)
            break
    if not method:
        for line in lines[:80]:
            m = re.search(r"请求方式[：:]\s*【?\s*([A-Z]{3,6})\s*】?", line)
            if m:
                method = m.group(1)
                break
    if not path:
        m = re.search(r"/(v3|v2|aipay)/[A-Za-z0-9\-_/{}\.]+", text)
        if m:
            path = m.group(0)

    sections = {}
    cur = None
    sub = None
    in_fence = False
    i = 0
    while i < len(lines):
        line = lines[i]
        if line.strip().startswith("```"):
            in_fence = not in_fence
            i += 1
            continue
        if in_fence:
            i += 1
            continue
        if line.startswith("## "):
            title = line[3:].strip()
            cur = title
            sub = None
            sections.setdefault(cur, {})
            i += 1
            continue
        if line.startswith("### ") and cur:
            sub = line[4:].strip()
            sections[cur].setdefault(sub, [])
            i += 1
            continue
        if line.strip().startswith("|") and cur:
            key = sub or "__root__"
            rows, ni = parse_table(lines, i)
            sections[cur].setdefault(key, []).extend(rows)
            i = ni
            continue
        i += 1

    req = sections.get("请求参数", {})
    resp_tables = []
    for key, rows in sections.get("应答参数", {}).items():
        resp_tables.extend(rows)

    form = []
    query = []
    body = []
    for key, rows in req.items():
        if key.startswith("Form"):
            form.extend(rows)
        elif key.startswith("Query"):
            query.extend(rows)
        elif key.startswith("Body"):
            body.extend(rows)

    resp_text = "\n".join(l for l in lines if l.startswith("|")) if False else text
    binary = False
    if "应答参数" in text:
        tail = text.split("应答参数", 1)[1]
        head = tail.split("## ", 1)[0]
        binary = "二进制流" in head
        no_content = "204" in head and not resp_tables
    else:
        no_content = False
    return {
        "method": method,
        "path": path,
        "query": query,
        "body": body,
        "form": form,
        "resp": resp_tables,
        "binary": binary,
        "no_content": no_content,
    }


class Node:
    def __init__(self, name):
        self.name = name
        self.children = []
        self.type = None
        self.desc = ""
        self.required = False

    def child(self, name):
        for c in self.children:
            if c.name == name:
                return c
        c = Node(name)
        self.children.append(c)
        return c


def build_tree(fields):
    root = Node("")
    for name, typ, required, desc in fields:
        parts = name.split(".")
        node = root
        for p in parts:
            node = node.child(p)
        node.type = typ
        node.desc = desc
        node.required = required
    return root


def java_type(node, class_name, used):
    t = (node.type or "").lower()
    if t.startswith("array"):
        inner = t[t.find("[") + 1:t.find("]")] if "[" in t else "string"
        if inner.startswith("object"):
            return "List<%s>" % class_name
        if inner.startswith("integer") or inner.startswith("int") or inner.startswith("number"):
            return "List<Long>"
        if inner.startswith("boolean"):
            return "List<Boolean>"
        return "List<String>"
    if t.startswith("object"):
        return class_name
    if t.startswith("integer") or t.startswith("int") or t.startswith("number"):
        return "Long"
    if t.startswith("boolean"):
        return "Boolean"
    return "String"


def collect_classes(node, owner_name, classes, indent):
    """为 node 的对象型子节点生成内部类，返回补充后的 classes 列表。"""
    for child in node.children:
        t = (child.type or "").lower()
        is_obj = t.startswith("object") or t.startswith("array[object")
        if not is_obj:
            continue
        cls_name = pascal(child.name)
        # 避免同一父级下重名
        existing = {c[0] for c in classes if c[1] == indent}
        base = cls_name
        n = 2
        while cls_name in existing:
            cls_name = base + str(n)
            n += 1
        classes.append((cls_name, indent, child))
        collect_classes(child, cls_name, classes, indent + 1)


def render_class(cls_name, node, indent):
    pad = "    " * indent
    out = []
    out.append("%sclass %s {" % (pad, cls_name))
    sub_classes = []
    fields = []
    used = set()
    used_cls = set()
    for child in node.children:
        fname = camel(child.name)
        base = fname
        n = 2
        while fname in used:
            fname = base + str(n)
            n += 1
        used.add(fname)
        typ = (child.type or "").lower()
        is_obj = typ.startswith("object") or typ.startswith("array[object")
        cname = pascal(child.name)
        if is_obj:
            cbase = cname
            n = 2
            while cname in used_cls:
                cname = cbase + str(n)
                n += 1
            used_cls.add(cname)
        ftype = java_type(child, cname, used)
        fields.append((fname, ftype, child, cname, is_obj))
        if is_obj:
            sub_classes.append((cname, child))

    for fname, ftype, child, cname, is_obj in fields:
        desc = clean_desc(child.desc)
        if desc:
            out.append("%s    /**" % pad)
            out.append("%s     * %s" % (pad, desc))
            out.append("%s     */" % pad)
        out.append('%s    @JsonProperty("%s")' % (pad, child.name))
        out.append("%s    private %s %s;" % (pad, ftype, fname))
        out.append("")
        cap = fname[:1].upper() + fname[1:]
        out.append("%s    public %s get%s() {" % (pad, ftype, cap))
        out.append("%s        return %s;" % (pad, fname))
        out.append("%s    }" % pad)
        out.append("")
        out.append("%s    public void set%s(%s %s) {" % (pad, cap, ftype, fname))
        out.append("%s        this.%s = %s;" % (pad, fname, fname))
        out.append("%s    }" % pad)
        out.append("")
    for cname, child in sub_classes:
        out.append("")
        out.append(render_class(cname, child, indent + 1))
    out.append("%s}" % pad)
    return "\n".join(out)


def build_interface(rows, pkg, iface, extends):
    methods = []
    classes = []
    seen = set()
    inherit = set()
    for e in extends.split(","):
        e = e.strip()
        if e in INHERITED:
            inherit |= INHERITED[e]
    for r in rows:
        key = (r["httpMethod"], r["path"])
        if key in seen:
            continue
        seen.add(key)
        if key in inherit:
            continue
        methods.append(r)
    return methods


def render_method_and_models(r):
    doc_id = r["docId"]
    text = fetch(doc_id, OFFLINE)
    info = parse_doc(text)
    title = r["title"]
    name = TITLE_NAMES.get(title)
    if not name:
        raise RuntimeError("缺少方法名映射: " + title)

    # 方法注释：取正文首段
    body_text = text.split("## 接口说明")[0]
    body_text = re.sub(r"^>.*$", "", body_text, flags=re.M)
    summary = clean_desc(body_text, 180) or title

    path = info["path"] or r["path"]
    http = r["httpMethod"]
    args = []
    imports = set()

    # 动态下载地址（账单文件、电子回单等返回 download_url 的场景，parser 可能把文档页地址误当路径）
    dynamic = path == "{download_url}" or ".md" in path.lower() or "download_url" in path.lower()
    if dynamic:
        imports.add("retrofit2.http.GET")
        imports.add("retrofit2.http.Url")
        imports.add("okhttp3.ResponseBody")
        return {
            "code": '    /**\n     * %s\n     *\n     * 使用接口返回的 download_url（动态地址）直接下载。\n     */\n    @GET\n    ResponseBody %s(@Url String downloadUrl);' % (title, name),
            "imports": imports,
            "classes": [],
            "name": name,
            "http": "GET",
            "path": "",
        }

    path_params = re.findall(r"\{([^}]+)\}", path)
    for p in path_params:
        args.append('@Path("%s") String %s' % (p, camel(p)))
        imports.add("retrofit2.http.Path")

    # Query 参数
    for qname, qtype, qreq, qdesc in info["query"]:
        if "." in qname:
            continue
        args.append('@Query("%s") %s %s' % (qname, "Long" if qtype.lower().startswith("int") else "String", camel(qname)))
        imports.add("retrofit2.http.Query")

    # multipart：文档中解析到 form-data 字段，或图片上传类接口（部分文档页未给出 form 表格）
    multipart = bool(info["form"]) or "image-upload" in path.lower() or "/images/upload" in path.lower()
    if multipart:
        imports.add("retrofit2.http.Multipart")
        imports.add("retrofit2.http.POST")
        imports.add("retrofit2.http.Part")
        imports.add("okhttp3.MultipartBody")
        imports.add("okhttp3.RequestBody")
        form = [(f, t) for f, t, _q, _d in info["form"] if "." not in f]
        if "image-upload" in path.lower() or "/images/upload" in path.lower():
            if not any(f == "file" for f, _t in form):
                form.insert(0, ("file", "file"))
            if not any(f == "meta" for f, _t in form):
                form.append(("meta", "object"))
        if not form:
            form = [("file", "file"), ("meta", "object")]
        for fname, ftype in form:
            if ftype.lower() == "file":
                args.append('@Part MultipartBody.Part %s' % camel(fname))
            else:
                args.append('@Part("%s") RequestBody %s' % (fname, camel(fname)))
        ret = pascal(name) + "Resp" if info["resp"] else "Void"

    # body
    body_cls = None
    if info["body"] and not multipart:
        roots = [b for b in info["body"] if "." not in b[0]]
        if roots:
            body_cls = pascal(name) + "Req"
            args.append("@Body %s req" % body_cls)
            imports.add("retrofit2.http.Body")

    if info["binary"]:
        ret = "ResponseBody"
        imports.add("okhttp3.ResponseBody")
    elif info["resp"]:
        ret = pascal(name) + "Resp"
    else:
        ret = "Void"

    ann = "@%s(\"%s\")" % (http.upper(), path)
    if multipart:
        ann = "@Multipart\n    @POST(\"%s\")" % path
    else:
        imports.add("retrofit2.http." + http.upper())

    sig = "    %s\n    %s %s(%s);" % (ann, ret, name, ", ".join(args))
    comment = "    /**\n     * %s\n     */" % summary

    # 模型
    class_code = []
    if body_cls:
        tree = build_tree(info["body"])
        class_code.append(render_class(body_cls, tree, 1))
    if info["resp"]:
        tree = build_tree(info["resp"])
        class_code.append(render_class(pascal(name) + "Resp", tree, 1))
    if multipart:
        for fname, ftype, freq, fdesc in info["form"]:
            if "." in fname:
                continue
            if not ftype.lower().startswith("object"):
                continue
            # multipart 的非文件 part 以 RequestBody 传入，调用方自行序列化，无需生成模型类
            break

    return {
        "code": comment + "\n" + sig,
        "imports": imports,
        "classes": class_code,
        "name": name,
        "http": "POST" if multipart else http.upper(),
        "path": path,
    }


def write_interface(pkg, iface, extends, api_title, rows):
    imports = {"com.fasterxml.jackson.annotation.JsonProperty"}
    method_codes = []
    class_codes = []
    for r in rows:
        res = render_method_and_models(r)
        imports |= res["imports"]
        method_codes.append(res["code"])
        class_codes.extend(res["classes"])

    # 兜底：方法引用了 Req/Resp 但未生成模型时补空类，避免编译失败
    declared = set()
    for c in class_codes:
        m = re.search(r"\bclass\s+(\w+)", c)
        if m:
            declared.add(m.group(1))
    for code in list(method_codes):
        for ref in re.findall(r"\b(\w+(?:Req|Resp))\b", code):
            if ref not in declared:
                declared.add(ref)
                class_codes.append("    class %s {\n    }" % ref)

    if any("List<" in c for c in method_codes + class_codes):
        imports.add("java.util.List")

    parts = []
    parts.append("package %s;" % pkg)
    parts.append("")
    for imp in sorted(imports):
        parts.append("import %s;" % imp)
    parts.append("")
    parts.append("/**")
    parts.append(" * 微信支付 - %s" % api_title)
    parts.append(" * 官方文档：https://pay.weixin.qq.com/doc/v3/merchant/")
    parts.append(" *")
    parts.append(" * @author auto-gen")
    parts.append(" */")
    ext = ""
    if extends.strip():
        ext = " extends " + extends
    parts.append("public interface %s%s {" % (iface, ext))
    for code in method_codes:
        parts.append("")
        parts.append(code)
    for code in class_codes:
        parts.append("")
        parts.append(code)
    parts.append("}")

    rel = os.path.join(*pkg.split("."))
    out_dir = os.path.join(OUT_ROOT, rel)
    os.makedirs(out_dir, exist_ok=True)
    out_file = os.path.join(out_dir, iface + ".java")
    with open(out_file, "w", encoding="utf-8") as f:
        f.write("\n".join(parts) + "\n")
    return out_file


def live_call(iface, r):
    """拼出真实请求测试里的一行调用表达式。"""
    info = parse_doc(fetch(r["docId"], OFFLINE))
    path = info["path"] or r["path"]
    name = TITLE_NAMES[r["title"]]
    if ".md" in path.lower() or "download_url" in path.lower():
        return "api().%s(PayTestBase.downloadUrl())" % name

    args = []
    for p in re.findall(r"\{([^}]+)\}", path):
        args.append('PayTestBase.sample("%s")' % p)
    for qname, qtype, _qreq, _qdesc in info["query"]:
        if "." in qname:
            continue
        if qname == "mchid":
            args.append("PayTestBase.mchId()")
        elif qtype.lower().startswith(("int", "number")):
            args.append('PayTestBase.sampleLong("%s")' % qname)
        else:
            args.append('PayTestBase.sample("%s")' % qname)

    multipart = bool(info["form"]) or "image-upload" in path.lower() or "/images/upload" in path.lower()
    if multipart:
        args.append("PayTestBase.filePart()")
        args.append("PayTestBase.metaPart()")
    elif info["body"] and any("." not in b[0] for b in info["body"]):
        args.append("new %s.%sReq()" % (iface, pascal(name)))

    return "api().%s(%s)" % (name, ", ".join(args))


def write_live_test(pkg, iface, api_title, rows):
    """生成真实请求测试：未配置商户证书时整类跳过。"""
    parts = []
    parts.append("package %s;" % pkg)
    parts.append("")
    parts.append("import io.github.timbersea.pay.PayTestBase;")
    parts.append("import org.junit.jupiter.api.BeforeAll;")
    parts.append("import org.junit.jupiter.api.Test;")
    parts.append("")
    parts.append("/**")
    parts.append(" * %s 真实请求测试：读取环境变量里的商户证书直连微信支付。" % api_title)
    parts.append(" * <p>")
    parts.append(" * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。")
    parts.append(" */")
    parts.append("class %sLiveTest extends PayTestBase {" % iface)
    parts.append("")
    parts.append("    private static %s api;" % iface)
    parts.append("")
    parts.append("    private static %s api() {" % iface)
    parts.append("        if (api == null) {")
    parts.append("            api = PayTestBase.api(%s.class);" % iface)
    parts.append("        }")
    parts.append("        return api;")
    parts.append("    }")
    for r in rows:
        parts.append("")
        parts.append("    @Test")
        parts.append("    void %s() {" % TITLE_NAMES[r["title"]])
        parts.append("        assumeConfigured();")
        parts.append("        call(() -> %s);" % live_call(iface, r))
        parts.append("    }")
    parts.append("}")

    rel = os.path.join(*pkg.split("."))
    out_dir = os.path.join(TEST_ROOT, rel)
    os.makedirs(out_dir, exist_ok=True)
    out_file = os.path.join(out_dir, iface + "LiveTest.java")
    with open(out_file, "w", encoding="utf-8") as f:
        f.write("\n".join(parts) + "\n")
    return out_file


def specs_for(rows):
    """从目录行推导测试用的方法名/HTTP 方法/路径，与生成接口保持一致。"""
    specs = []
    for r in rows:
        name = TITLE_NAMES.get(r["title"])
        if not name:
            raise RuntimeError("缺少方法名映射: " + r["title"])
        info = parse_doc(fetch(r["docId"], OFFLINE))
        path = info["path"] or r["path"]
        if ".md" in path.lower() or "download_url" in path.lower():
            path = ""
        specs.append((name, r["httpMethod"].upper(), path))
    return specs


def write_test(pkg, iface, api_title, specs):
    verbs = sorted({s[1] for s in specs})
    parts = []
    parts.append("package %s;" % pkg)
    parts.append("")
    parts.append("import io.github.timbersea.pay.PayApiContractTestSupport;")
    parts.append("import org.junit.jupiter.api.Test;")
    for v in verbs:
        parts.append("import retrofit2.http.%s;" % v)
    parts.append("")
    parts.append("/**")
    parts.append(" * %s 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。" % api_title)
    parts.append(" */")
    parts.append("class %sTest extends PayApiContractTestSupport {" % iface)
    for name, http, path in specs:
        parts.append("")
        parts.append("    @Test")
        parts.append("    void %s() {" % name)
        parts.append('        assertEndpoint(%s.class, "%s", %s.class, "%s");' % (iface, name, http, path))
        parts.append("    }")
    parts.append("}")

    rel = os.path.join(*pkg.split("."))
    out_dir = os.path.join(TEST_ROOT, rel)
    os.makedirs(out_dir, exist_ok=True)
    out_file = os.path.join(out_dir, iface + "Test.java")
    with open(out_file, "w", encoding="utf-8") as f:
        f.write("\n".join(parts) + "\n")
    return out_file


def main():
    global OFFLINE
    parser = argparse.ArgumentParser()
    parser.add_argument("--offline", action="store_true")
    args = parser.parse_args()
    OFFLINE = args.offline

    with open(CATALOG, encoding="utf-8-sig") as f:
        rows = list(csv.DictReader(f))

    groups = {}
    for r in rows:
        key = (r["package"], r["interface"], r["extends"], r["product"])
        groups.setdefault(key, []).append(r)

    count = 0
    for (pkg, iface, extends, product), items in groups.items():
        methods = build_interface(items, pkg, iface, extends)
        path = write_interface(pkg, iface, extends, product, methods)
        write_test(pkg, iface, product, specs_for(methods))
        write_live_test(pkg, iface, product, methods)
        count += 1
        print("%-58s %2d methods" % (path.replace(OUT_ROOT + os.sep, ""), len(methods)))
    print("interfaces: %d" % count)


OFFLINE = False

if __name__ == "__main__":
    main()
