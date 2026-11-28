# -*- coding: utf-8 -*-
"""把微信官方「全局错误码」文档整理成仓库内的 Markdown 速查表。

数据来源：
    https://developers.weixin.qq.com/doc/oplatform/developers/errCode/index.md

用法：
    python script/gen_error_codes_md.py                # 抓线上文档并生成 docs/wechat-error-codes.md
    python script/gen_error_codes_md.py --local xx.md  # 用本地已下载的文档生成
    python script/gen_error_codes_md.py --out xx.md    # 指定输出路径

文档结构是「## 分类标题 + ```json 数组」，脚本按分类顺序逐条输出表格，
保留官方英文描述与中文描述，不重新翻译、不合并错误码。
"""

import argparse
import datetime
import gzip
import json
import os
import re
import urllib.request

URL = "https://developers.weixin.qq.com/doc/oplatform/developers/errCode/index.md"
ROOT = os.path.normpath(os.path.join(os.path.dirname(os.path.abspath(__file__)), ".."))
DEFAULT_OUT = os.path.join(ROOT, "docs", "wechat-error-codes.md")

HEADER = """# 微信错误码速查

> 数据来源：[微信开放文档 · 全局错误码](@@URL@@)
> 拉取时间：@@DATE@@　｜　分类 @@SECTIONS@@ 个，错误码 @@TOTAL@@ 条
> 本文件由 `script/gen_error_codes_md.py` 生成，**请勿手工编辑**；文档更新后重新执行脚本即可。

## 在 SDK 里怎么拿到错误码

所有非 0 的 `errcode` 都会被 `WeChatResponseConverterFactory` 拦下，转成 `WechatApiException`，
异常里带 `errcode / errmsg / url / requestBody / responseBody`，直接 `toString()` 打日志即可定位：

```java
try {
    api.getorder(req);
} catch (WechatApiException e) {
    log.warn("微信接口调用失败: {}", e.toString());
}
```

`access_token` 相关的两个错误码已由 `WeChatTokenRetryInterceptor` 自动处理，业务代码不必关心：

| 错误码 | 拦截器行为 |
| --- | --- |
| `40001`（access_token 无效） | 清空本地缓存，重新换发后重试，最多 3 次 |
| `42001`（access_token 超时） | 同上，按新 token 重放请求 |

重试 3 次仍失败才会抛给调用方，通常意味着 AppSecret 错误、appid 与 token 不匹配，或该账号被限制。

### 高频错误码处理建议

| 错误码 | 含义 | 建议处理 |
| --- | --- | --- |
| `40001` | access_token 无效 / AppSecret 错误 | 拦截器已自动换发重试；仍失败先核对 AppSecret 与 appid 是否属于同一账号 |
| `42001` | access_token 超时 | 已自动换发；频繁出现说明本地缓存或多实例共享 token 有问题（建议实现 Redis 版 `WeChatTokenStorage`） |
| `40013` | 不合法的 appid | 检查 appid 拼写，以及 token 是否由该 appid 换取 |
| `40164` | IP 不在白名单 | 在公众号/开放平台后台把出口 IP 加入白名单 |
| `48001` | api 功能未授权 | 账号未获得该接口权限（未认证、未开通或接口已下线），不是代码问题 |
| `45009` | 接口日调用量超限 | 降低调用频次、合并请求，配额按日重置 |
| `45011` | 分钟级频率限制 | 指数退避后重试，避免并发打满 |
| `61004` | 第三方平台 IP 未注册 | 在开放平台配置白名单 IP |
| `61007` | api 未授权给第三方平台 | 检查授权方权限集与「第三方平台权限说明」 |

## 分类目录

@@TOC@@

---

"""


def fetch(url):
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    with urllib.request.urlopen(req, timeout=60) as resp:
        raw = resp.read()
        # 文档站会返回 gzip（不一定声明 Content-Encoding），按魔数判断更稳
        if raw[:2] == b"\x1f\x8b" or resp.headers.get("Content-Encoding", "").lower() == "gzip":
            raw = gzip.decompress(raw)
        return raw.decode("utf-8")


def parse(text):
    """返回 [(分类标题, [条目...]), ...]，条目保持文档中的原始顺序。"""
    sections = []
    current = None
    in_block = False
    buf = []

    for line in text.splitlines():
        if in_block:
            if line.strip().startswith("```"):
                in_block = False
                data = json.loads("\n".join(buf))
                if current is not None:
                    sections[-1][1].extend(data)
                buf = []
            else:
                buf.append(line)
            continue

        heading = re.match(r"^##\s+(.+?)\s*$", line)
        if heading:
            current = heading.group(1)
            sections.append((current, []))
            continue

        if re.match(r"^```\s*json\s*$", line.strip()):
            in_block = True
            buf = []

    return [(name, items) for name, items in sections if items]


def normalize(item):
    """官方各章节的字段名不统一，这里统一成 (错误码, 英文描述, 中文描述)。

    已观察到的组合：
        错误码 / 英文描述 / 中文描述
        错误码 / 错误信息 / 解决方法
        错误码 / 错误描述 / 说明
        错误码 / 描述
        错误码 / 含义
        errCode / 说明
    """
    code = item.get("错误码") or item.get("errCode") or item.get("errcode")
    en = item.get("英文描述") or item.get("错误信息") or item.get("错误描述") or ""
    zh = item.get("中文描述") or item.get("解决方法") or item.get("说明") or item.get("含义") or item.get("描述") or ""
    return code, en, zh


def cell(value):
    if value is None:
        return "-"
    text = str(value).replace("\r", " ").replace("\n", " ").strip()
    # 官方描述里的站内相对链接改写成绝对地址，仓库里也能点开
    text = text.replace("](/", "](https://developers.weixin.qq.com/")
    text = re.sub(r"\s{2,}", " ", text).replace("|", "\\|").strip()
    return text if text else "-"


def anchor(title):
    return title.lower().replace(" ", "-")


def render(sections, url):
    total = sum(len(items) for _, items in sections)
    toc_lines = [
        "{}. [{}](#{})（{} 条）".format(i + 1, name, anchor(name), len(items))
        for i, (name, items) in enumerate(sections)
    ]
    parts = [
        HEADER.replace("@@URL@@", url)
        .replace("@@DATE@@", datetime.date.today().isoformat())
        .replace("@@SECTIONS@@", str(len(sections)))
        .replace("@@TOTAL@@", str(total))
        .replace("@@TOC@@", "\n".join(toc_lines))
    ]

    for name, items in sections:
        parts.append("## {}（{} 条）\n".format(name, len(items)))
        parts.append("| 错误码 | 英文描述 | 中文描述 / 解决方法 |")
        parts.append("| --- | --- | --- |")
        for item in items:
            code, en, zh = normalize(item)
            parts.append(
                "| `{}` | {} | {} |".format(cell(code), cell(en), cell(zh))
            )
        parts.append("")

    parts.append("---\n")
    parts.append("共 {} 条错误码。表格中的中文描述来自官方文档原文，未做改写；空描述表示官方文档未给出中文说明。\n".format(total))
    return "\n".join(parts)


def main():
    parser = argparse.ArgumentParser(description="生成微信错误码 Markdown 速查表")
    parser.add_argument("--url", default=URL, help="文档地址")
    parser.add_argument("--local", help="使用本地已下载的 .md 文件")
    parser.add_argument("--out", default=DEFAULT_OUT, help="输出文件路径")
    args = parser.parse_args()

    text = open(args.local, encoding="utf-8").read() if args.local else fetch(args.url)
    sections = parse(text)
    if not sections:
        raise SystemExit("未从文档中解析到任何错误码，请检查文档结构是否变化")

    out = os.path.abspath(args.out)
    os.makedirs(os.path.dirname(out), exist_ok=True)
    with open(out, "w", encoding="utf-8", newline="\n") as f:
        f.write(render(sections, args.url))

    total = sum(len(items) for _, items in sections)
    print("sections: {}  codes: {}  -> {}".format(len(sections), total, out))


if __name__ == "__main__":
    main()
