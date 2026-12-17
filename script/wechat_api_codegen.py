#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
微信公众号接口 -> Retrofit 接口代码生成器。

数据源：
    订阅号（公众号）：https://developers.weixin.qq.com/doc/subscription/api/index.md
    服务号：        https://developers.weixin.qq.com/doc/service/api/index.md
流程：抓索引 -> 抓每个接口的详细页 -> 解析参数表 -> 按模板生成 Java 接口文件（含单元测试）。

用法：
    cd script && python wechat_api_codegen.py                    # 订阅号（默认）
    cd script && python wechat_api_codegen.py --profile service   # 服务号
    python script/wechat_api_codegen.py --profile service
    （路径均相对于脚本所在目录解析，与当前工作目录无关）
"""
import argparse
import gzip
import json
import os
import re
import sys
import urllib.request

# 脚本所在目录（script/），所有相对路径都以它为基准
SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))

DOC_HOST = "https://developers.weixin.qq.com"

# ---- 当前生效的配置（默认：订阅号文档，输出到 wechat-sdk 模块的公众号包）----
INDEX_URL = DOC_HOST + "/doc/subscription/api/index.md"
# 生成代码的 Java 包名
PKG = "io.github.timbersea.official.account"
# 生成的 Java 接口输出目录（相对 script/ 的路径）
OUT_DIR = os.path.normpath(os.path.join(
    SCRIPT_DIR, "..", "wechat-sdk", "src", "main", "java", "io", "github", "timbersea", "official", "account"))
# 文档缓存目录（相对 script/ 的路径）
CACHE_DIR = os.path.normpath(os.path.join(SCRIPT_DIR, ".cache"))
# 单元测试输出目录（相对 script/ 的路径）
TEST_OUT_DIR = os.path.normpath(os.path.join(
    SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea"))
# 单元测试所在包
TEST_PKG = "io.github.timbersea"

# 分组标题 -> 接口类名（订阅号文档）
SUBSCRIPTION_GROUP_CLASS = {
    "基础接口": "WeChatBaseService",
    "openApi管理": "WeChatApiQuotaService",
    "自定义菜单": "WeChatMenuService",
    "群发消息": "WeChatMassMessageService",
    "一次性订阅消息": "WeChatSubscribeMessageService",
    "自动回复": "WeChatAutoReplyService",
    "永久素材": "WeChatMaterialService",
    "临时素材": "WeChatMediaService",
    "草稿管理": "WeChatDraftService",
    "商品卡片": "WeChatProductCardService",
    "留言管理": "WeChatCommentService",
    "发布能力": "WeChatPublishService",
    "标签管理": "WeChatTagService",
    "用户信息": "WeChatUserService",
    "黑名单管理": "WeChatBlacklistService",
    "转换openid": "WeChatOpenIdService",
    "客服管理": "WeChatKfAccountService",
    "会话控制": "WeChatKfSessionService",
    "客服消息": "WeChatKfMessageService",
    "数据统计": "WeChatDataCubeService",
    "JS-SDK": "WeChatJsSdkService",
    "开放接口": "WeChatAiService",
    "OCR识别": "WeChatOcrService",
    "图像处理": "WeChatImageService",
    "门店小程序": "WeChatStoreService",
    "微信就医助手": "WeChatMedicalService",
}

# 已手工生成 / 已存在的，不再生成
# 需要跳过的分组（目前全部由生成器产出，含基础接口）
SKIP_GROUPS = set()
# 已存在的独立接口文件，单独成组重新生成
BLACKLIST_PATHS = {
    "cgi-bin/tags/members/getblacklist",
    "cgi-bin/tags/members/batchblacklist",
    "cgi-bin/tags/members/batchunblacklist",
}
BLACKLIST_GROUP = "黑名单管理"


# 真正的 multipart/form-data 上传接口（文档中类型写作 formdata，实为文件上传）
MULTIPART_PATHS = {
    "cgi-bin/media/uploadimg",
    "cgi-bin/media/upload",
    "cgi-bin/material/add_material",
    "customservice/kfaccount/uploadheadimg",
}

# 返回二进制流的接口（文档同时存在 JSON 与文件流两种情况，统一按文件流定义）
BINARY_PATHS = {
    "cgi-bin/media/get",
    "cgi-bin/media/get/jssdk",
}

# 文档表格把参数标为“请求体”，但接口实际只从 query 读取的路径
# （clear_quota/v2 传 JSON body 会返回 41002 appid missing）
QUERY_ONLY_PATHS = {
    "cgi-bin/clear_quota/v2",
}

# 需要补充说明的接口
NOTES = {
    "cgi-bin/media/get": "图片、语音素材直接返回文件流；视频素材返回 JSON（video_url），需按实际业务处理。",
    "cgi-bin/material/get_material": "图文、视频素材返回 JSON；图片、语音素材返回文件流。",
}

# 分组标题 -> 接口类名（微信开放平台 / 第三方平台文档）
# 说明：该文档里 ### 子分组会重名（多处“环境管理”“云函数管理”“数据库管理”），
#      重名的用 "一级标题>子标题" 作为 key；不重名的直接用子标题。
OPLATFORM_GROUP_CLASS = {
    "第三方平台调用凭证": "WeChatComponentTicketService",
    "授权账号管理": "WeChatAuthorizerService",
    "openApi管理": "WeChatOpenApiQuotaService",
    "模板库管理": "WeChatTemplateLibraryService",
    "域名管理": "WeChatThirdPartyDomainService",
    "开放平台账号管理": "WeChatOpenAccountService",
    "注册企业小程序": "WeChatRegisterEntService",
    "复用公众号注册小程序": "WeChatRegisterByOffiAccountService",
    "注册个人小程序": "WeChatRegisterPersonalService",
    "注册试用小程序": "WeChatRegisterBetaService",
    "小程序登录": "WeChatMpLoginService",
    "基础信息管理": "WeChatMpBasicInfoService",
    "小程序微信认证": "WeChatMpAuthService",
    "AI能力管理": "WeChatMpAiConfigService",
    "小程序备案": "WeChatMpIcpFilingService",
    "小程序认证及备案": "WeChatMpAuthIcpService",
    "小程序域名管理": "WeChatMpDomainService",
    "小程序类目管理": "WeChatMpCategoryService",
    "用户隐私保护指引管理": "WeChatMpPrivacyService",
    "地理位置接口申请": "WeChatMpPrivacyInterfaceService",
    "小程序成员管理": "WeChatMpMemberService",
    "小程序代码管理": "WeChatMpCodeService",
    "半屏小程序管理": "WeChatMpEmbeddedService",
    "违规和申诉管理": "WeChatMpAppealService",
    "扫码关注公众号": "WeChatMpSubscribeComponentService",
    "扫普通二维码打开小程序": "WeChatMpQrcodeJumpService",
    "小程序直播": "WeChatMpLiveService",
    "微信物流服务": "WeChatMpLogisticsService",
    "We分析": "WeChatMpWeAnalysisService",
    "结算分成比例": "WeChatAmsShareRatioService",
    "开通流量主": "WeChatAmsOpenService",
    "广告位管理": "WeChatAmsAdUnitService",
    "广告屏蔽": "WeChatAmsAdBlackService",
    "广告数据": "WeChatAmsAdDataService",
    "结算数据": "WeChatAmsSettlementService",
    "公众号关联小程序": "WeChatOaLinkService",
    # —— 以下为跨一级标题重名的子分组，用 “一级标题>子标题” 区分 ——
    "批量代云开发>环境管理": "WeChatCloudBatchEnvService",
    "批量代云开发>云函数管理": "WeChatCloudBatchFunctionService",
    "批量代云开发>数据库管理": "WeChatCloudBatchDbService",
    "批量代云开发>存储管理": "WeChatCloudBatchStorageService",
    "批量代云开发>静态网页管理": "WeChatCloudBatchStaticStoreService",
    "普通代云开发>开通与权限管理": "WeChatCloudCommonAdminService",
    "普通代云开发>环境管理": "WeChatCloudCommonEnvService",
    "普通代云开发>消息推送": "WeChatCloudCommonMsgPushService",
    "普通代云开发>云函数管理": "WeChatCloudCommonFunctionService",
    "普通代云开发>数据库管理": "WeChatCloudCommonDbService",
    "普通代云开发>文件管理": "WeChatCloudCommonFileService",
    "普通代云开发>微信支付": "WeChatCloudCommonPayService",
    "微信云托管>环境管理": "WeChatCloudRunEnvService",
    "微信云托管>服务管理": "WeChatCloudRunServiceService",
}

# 分组标题 -> 接口类名（服务号文档）
SERVICE_GROUP_CLASS = {
    "基础接口": "WeChatBaseService",
    "openApi管理": "WeChatApiQuotaService",
    "自定义菜单": "WeChatMenuService",
    "群发消息": "WeChatMassMessageService",
    "模板消息": "WeChatTemplateMessageService",
    "订阅通知": "WeChatSubscribeNotifyService",
    "一次性订阅消息": "WeChatSubscribeMessageService",
    "自动回复": "WeChatAutoReplyService",
    "客服管理": "WeChatKfAccountService",
    "会话控制": "WeChatKfSessionService",
    "客服消息": "WeChatKfMessageService",
    "永久素材": "WeChatMaterialService",
    "临时素材": "WeChatMediaService",
    "草稿管理": "WeChatDraftService",
    "商品卡片": "WeChatProductCardService",
    "留言管理": "WeChatCommentService",
    "发布能力": "WeChatPublishService",
    "标签管理": "WeChatTagService",
    "用户信息": "WeChatUserService",
    "黑名单管理": "WeChatBlacklistService",
    "转换openid": "WeChatOpenIdService",
    "扫二维码打开小程序": "WeChatQrcodeJumpService",
    "带参二维码": "WeChatQrcodeService",
    "长信息与短链": "WeChatShortUrlService",
    "数据统计": "WeChatDataCubeService",
    "网页授权": "WeChatWebAuthService",
    "JS-SDK": "WeChatJsSdkService",
    "AI开放接口": "WeChatAiService",
    "OCR识别": "WeChatOcrService",
    "图像处理": "WeChatImageService",
    "门店小程序": "WeChatStoreService",
    "商户开票接口": "WeChatInvoiceBizService",
    "开票平台": "WeChatInvoicePlatformService",
    "发票报销": "WeChatInvoiceReimburseService",
    "极速开发票": "WeChatInvoiceTitleService",
    "电子发票自助打印": "WeChatInvoicePrintService",
    "非税票据": "WeChatNonTaxInvoiceService",
    "微信非税缴费": "WeChatNonTaxPayService",
    "微信“一物一码”": "WeChatOneCodeService",
    "微信就医助手": "WeChatMedicalService",
}

# 微信小店（视频号小店）文档的分组 -> 接口类名映射
SHOP_GROUP_CLASS = {
    "通用": "WeChatShopCommonService",
    "资源管理": "WeChatShopResourceService",
    "店铺管理": "WeChatShopStoreService",
    "主页管理": "WeChatShopHomeService",
    "商品排序": "WeChatShopHomeGoodsSortService",
    "主页背景图": "WeChatShopHomeBackgroundService",
    "精选展示位": "WeChatShopHomeShowcaseService",
    "商品分类": "WeChatShopHomeCategoryService",
    "商品管理": "WeChatShopGoodsService",
    "商品": "WeChatShopGoodsInfoService",
    "库存": "WeChatShopStockService",
    "赠品": "WeChatShopGiftService",
    "买赠活动": "WeChatShopGiftPromotionService",
    "商品限时抢购": "WeChatShopFlashSaleService",
    "收藏管理": "WeChatShopFavoriteService",
    "店铺收藏": "WeChatShopStoreFavoriteService",
    "类目管理": "WeChatShopCategoryService",
    "类目规则": "WeChatShopCategoryRuleService",
    "订单管理": "WeChatShopOrderService",
    "资金结算": "WeChatShopFundService",
    "资金账户": "WeChatShopFundAccountService",
    "银行卡": "WeChatShopBankCardService",
    "资金二维码": "WeChatShopFundQrCodeService",
    "营销管理": "WeChatShopMarketingService",
    "售后管理": "WeChatShopAftersaleService",
    "售后单": "WeChatShopAftersaleOrderService",
    "纠纷单": "WeChatShopDisputeService",
    "保障单": "WeChatShopGuaranteeService",
    "商家客服": "WeChatShopKfService",
    "质检管理": "WeChatShopQualityInspectService",
    "物流发货": "WeChatShopDeliveryService",
    "地址管理": "WeChatShopAddressService",
    "运费模板": "WeChatShopFreightTemplateService",
    "电子面单": "WeChatShopElectronicWaybillService",
    "发货": "WeChatShopShipService",
    "区域仓库": "WeChatShopRegionWarehouseService",
    "优选联盟": "WeChatShopAllianceService",
    "带货者操作": "WeChatShopAlliancePromoterService",
    "商品操作": "WeChatShopAllianceGoodsService",
    "品牌资质": "WeChatShopBrandQualificationService",
    "代发管理": "WeChatShopDropshipService",
    "关联代发合作供货商": "WeChatShopDropshipSupplierService",
    "自动分配设置": "WeChatShopDropshipAutoAssignService",
    "代发单管理": "WeChatShopDropshipOrderService",
    "供货管理": "WeChatShopSupplyService",
    "企业微信": "WeChatShopWorkService",
    "连接小程序": "WeChatShopMiniProgramService",
    "基础": "WeChatShopMiniProgramBaseService",
    "合作商家为小程序发放礼物": "WeChatShopMiniProgramGiftService",
    "罗盘商家版": "WeChatShopCompassService",
    "会员营销": "WeChatShopMemberMarketingService",
    "小程序会员服务": "WeChatShopMiniProgramMemberService",
    "小店相关": "WeChatShopMiniProgramMemberShopService",
    "小程序相关": "WeChatShopMiniProgramMemberMpService",
    "国补管理": "WeChatShopSubsidyService",
    "发票管理": "WeChatShopSubsidyInvoiceService",
    "客诉工单": "WeChatShopComplaintService",
}

# 视频号（channels）文档的分组 -> 接口类名映射
CHANNELS_GROUP_CLASS = {
    "基础": "WeChatChannelsCommonService",
    "直播基础信息": "WeChatChannelsLiveService",
    "橱窗管理": "WeChatChannelsWindowService",
    "留资组件管理": "WeChatChannelsLeadsService",
    "留资服务的直播数据": "WeChatChannelsLeadsLiveService",
    "直播大屏数据": "WeChatChannelsLiveDashboardService",
    "罗盘达人版": "WeChatChannelsCompassService",
    "商家管理商品": "WeChatChannelsLocalLifeProductService",
    "商家管理库存": "WeChatChannelsLocalLifeStockService",
    "用户购买流程": "WeChatChannelsLocalLifeOrderService",
    "用户使用流程": "WeChatChannelsLocalLifeVoucherService",
    "商家撤销核销": "WeChatChannelsLocalLifeRevokeService",
    "商家资金对账": "WeChatChannelsLocalLifeFundsService",
    "随时退/自动退": "WeChatChannelsLocalLifeAftersaleService",
}

# 文档档案：不同文档（订阅号 / 服务号）各自一套索引地址、包名、输出目录和命名映射
PROFILES = {
    "subscription": {
        "index_url": DOC_HOST + "/doc/subscription/api/index.md",
        "pkg": "io.github.timbersea.official.account",
        "out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk",
            "src", "main", "java", "io", "github", "timbersea", "official", "account")),
        "cache_dir": os.path.normpath(os.path.join(SCRIPT_DIR, ".cache")),
        "test_out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea")),
        "test_pkg": "io.github.timbersea",
        "group_class": SUBSCRIPTION_GROUP_CLASS,
    },
    "service": {
        "index_url": DOC_HOST + "/doc/service/api/index.md",
        "pkg": "io.github.timbersea.service.accounts",
        "out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk",
            "src", "main", "java", "io", "github", "timbersea", "service", "accounts")),
        "cache_dir": os.path.normpath(os.path.join(SCRIPT_DIR, ".cache-service")),
        "test_out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea", "accounts")),
        "test_pkg": "io.github.timbersea.accounts",
        "group_class": SERVICE_GROUP_CLASS,
    },
    "oplatform": {
        "index_url": DOC_HOST + "/doc/oplatform/openApi/index.md",
        "pkg": "io.github.timbersea.open.platform",
        "out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk",
            "src", "main", "java", "io", "github", "timbersea", "open", "platform")),
        "cache_dir": os.path.normpath(os.path.join(SCRIPT_DIR, ".cache-oplatform")),
        "test_out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea", "open", "platform")),
        "test_pkg": "io.github.timbersea.open.platform",
        "group_class": OPLATFORM_GROUP_CLASS,
        "doc_label": "微信开放平台",
    },
    "shop": {
        "index_url": DOC_HOST + "/doc/store/shop/API/index.md",
        "pkg": "io.github.timbersea.channels.shop",
        "out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk",
            "src", "main", "java", "io", "github", "timbersea", "channels", "shop")),
        "cache_dir": os.path.normpath(os.path.join(SCRIPT_DIR, ".cache-shop")),
        "test_out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea", "channels", "shop")),
        "test_pkg": "io.github.timbersea.channels.shop",
        "group_class": SHOP_GROUP_CLASS,
        "doc_label": "微信小店",
    },
    "channels": {
        "index_url": DOC_HOST + "/doc/channels/api/index.md",
        "pkg": "io.github.timbersea.channels",
        "out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk",
            "src", "main", "java", "io", "github", "timbersea", "channels")),
        "cache_dir": os.path.normpath(os.path.join(SCRIPT_DIR, ".cache-channels")),
        "test_out_dir": os.path.normpath(os.path.join(
            SCRIPT_DIR, "..", "wechat-sdk", "src", "test", "java", "io", "github", "timbersea", "channels")),
        "test_pkg": "io.github.timbersea.channels",
        "group_class": CHANNELS_GROUP_CLASS,
        "doc_label": "视频号",
    },
}


def apply_profile(name):
    """切换文档档案：索引地址、包名、输出目录、分组命名映射一起切换。"""
    global INDEX_URL, PKG, OUT_DIR, CACHE_DIR, TEST_OUT_DIR, TEST_PKG, GROUP_CLASS, DOC_LABEL
    p = PROFILES[name]
    INDEX_URL = p["index_url"]
    PKG = p["pkg"]
    OUT_DIR = p["out_dir"]
    CACHE_DIR = p["cache_dir"]
    TEST_OUT_DIR = p["test_out_dir"]
    TEST_PKG = p["test_pkg"]
    GROUP_CLASS = p["group_class"]
    DOC_LABEL = p.get("doc_label", "公众号服务平台")


# 默认档案（订阅号），保持 import 本模块的其他脚本行为不变
GROUP_CLASS = SUBSCRIPTION_GROUP_CLASS
DOC_LABEL = "公众号服务平台"


def fetch(url):
    os.makedirs(CACHE_DIR, exist_ok=True)
    key = re.sub(r"[^A-Za-z0-9]+", "_", url.split("api/")[-1]) + ".md"
    path = os.path.join(CACHE_DIR, key)
    if os.path.exists(path):
        with open(path, encoding="utf-8", errors="replace") as f:
            cached = f.read()
        if "\n#" in cached or cached.lstrip().startswith("#"):
            return cached
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0",
                                               "Accept-Encoding": "gzip"})
    with urllib.request.urlopen(req, timeout=40) as resp:
        raw = resp.read()
        if resp.headers.get("Content-Encoding", "").lower() == "gzip":
            raw = gzip.decompress(raw)
        text = raw.decode("utf-8", "replace")
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)
    return text


def camel(s):
    parts = re.split(r"[^0-9A-Za-z]+", s)
    out = ""
    for p in parts:
        if not p:
            continue
        p = p.replace("-", "")
        if p.isupper() and len(p) > 1:
            out += p[0] + p[1:].lower()
        else:
            out += p[0].upper() + p[1:]
    return out


def lower_camel(s):
    c = camel(s)
    return c[0].lower() + c[1:] if c else c


def parse_index(text):
    """返回 [(group, [ {title, link, path, desc, parent} ])]

    group 为当前小节标题（## 或 ###），parent 记录所属的 ## 一级标题，
    因为部分文档里 ### 子分组会重名（如多处“环境管理”“数据库管理”）。
    """
    groups = []
    cur = None
    cur_parent = None
    lines = text.splitlines()
    cur_lines = []

    def flush():
        if cur is None:
            return
        block = "\n".join(cur_lines)
        for m in re.finditer(r"```json\s*(.*?)```", block, re.S):
            raw = m.group(1).strip()
            try:
                arr = json.loads(raw)
            except Exception:
                continue
            if not isinstance(arr, list):
                continue
            items = []
            for e in arr:
                if "接口名称" not in e:
                    continue
                title_m = re.match(r"\[(.*?)\]\((.*?)\)", e["接口名称"].strip())
                if not title_m:
                    continue
                items.append(
                    {
                        "title": title_m.group(1).strip(),
                        "link": title_m.group(2).strip(),
                        "path": e.get("请求路径", "").strip(),
                        "desc": (e.get("描述") or "").strip(),
                        "parent": cur_parent if cur_parent != cur else None,
                    }
                )
            if items:
                groups.append((cur, items))

    for line in lines:
        if line.startswith("## "):
            flush()
            cur_parent = line[3:].strip()
            cur = cur_parent
            cur_lines = []
        elif line.startswith("### "):
            flush()
            cur = line[4:].strip()
            cur_lines = []
        else:
            cur_lines.append(line)
    flush()
    return groups


TABLE_PATH_RE = re.compile(r"^#{3,6}\s*(Req|Res|Body)\.(.+?)[\s`(]", re.I)


def parse_example_types(md):
    """从“返回示例”JSON 里推断字段的真实结构：路径 -> array/object/scalar。

    微信文档的参数表偶尔把数组写成 object（例如 datacube 系列返回的 list 实际是数组），
    用返回示例做一次纠偏，避免生成 List 该有的地方生成单对象。
    """
    types = {}
    for m in re.finditer(r"返回示例[^\n]*\n+```\s*json\s*(.*?)```", md, re.S):
        try:
            data = json.loads(m.group(1).strip())
        except Exception:
            continue
        if not isinstance(data, dict):
            continue

        def walk(node, path):
            for key, value in node.items():
                cur = path + (key,)
                if isinstance(value, list):
                    types.setdefault(cur, "array")
                    for item in value:
                        if isinstance(item, dict):
                            walk(item, cur)
                            break
                elif isinstance(value, dict):
                    types.setdefault(cur, "object")
                    walk(value, cur)
                else:
                    types.setdefault(cur, "scalar")

        walk(data, ())
        break
    return types


def parse_detail(md):
    global EXAMPLE_TYPES
    info = {"title": None, "en": None, "method": None, "multipart": False,
            "query": [], "body": [], "resp": [], "tables": {}, "desc": "",
            "binary": False}

    m = re.search(r"^#\s+(.+)$", md, re.M)
    if m:
        info["title"] = m.group(1).strip()
    m = re.search(r"接口英文名：\s*`?([A-Za-z0-9_]+)`?", md)
    if m:
        info["en"] = m.group(1).strip()

    m = re.search(r"```[a-z]*\s*\n?\s*(GET|POST|PUT|DELETE)\s+(\S+)", md, re.I)
    if m:
        info["method"] = m.group(1).upper()

    # 描述：接口英文名之后、第一个 "## 1." 之前的段落
    body = md.split("## 1.")[0]
    desc_lines = []
    for line in body.splitlines():
        s = line.strip()
        if not s or s.startswith("#") or s.startswith(">") or s.startswith("[") or s.startswith("-"):
            continue
        if s.startswith("接口英文名") or s.startswith("```"):
            continue
        desc_lines.append(s)
    info["desc"] = " ".join(desc_lines)[:300]

    # 收集 2/3 章节里的 heading + json 表格
    lines = md.splitlines()
    cur_key = None
    cur_block = []

    def flush_table():
        if cur_key is None:
            return
        block = "\n".join(cur_block)
        for mm in re.finditer(r"```json\s*(.*?)```", block, re.S):
            try:
                arr = json.loads(mm.group(1).strip())
            except Exception:
                continue
            if not isinstance(arr, list) or not arr or not isinstance(arr[0], dict):
                continue
            if "参数名" not in arr[0]:
                continue
            cur_key[1].append(arr)

    for line in lines:
        if line.startswith("#"):
            flush_table()
            cur_block = []
            stripped = line.lstrip("#").strip()
            if "查询参数" in stripped:
                cur_key = (("query",), info["query"])
            elif "请求体" in stripped or "表单参数" in stripped:
                cur_key = (("body",), info["body"])
            elif "返回体" in stripped:
                cur_key = (("resp",), info["resp"])
            else:
                tm = TABLE_PATH_RE.match(line.strip() + " ")
                if tm and stripped:
                    raw = stripped.split("`")[0].strip()
                    raw = re.sub(r"\((Array|Object)[^)]*\)", "", raw, flags=re.I).strip()
                    parts = [p for p in raw.split(".")[1:] if p]
                    key = tuple(parts)
                    info["tables"].setdefault(key, [])
                    cur_key = (key, info["tables"][key])
                else:
                    cur_key = None
        else:
            cur_block.append(line)
    flush_table()

    # 多个 json 块合并成单一字段列表
    for k in ("query", "body", "resp"):
        info[k] = [f for arr in info[k] for f in arr if isinstance(f, dict)]
    info["tables"] = {k: [f for arr in v for f in arr if isinstance(f, dict)]
                      for k, v in info["tables"].items()}
    info["multipart"] = ("multipart/form-data" in md) or any(
        (f.get("类型") or "").strip().lower() in ("formdata", "file") for f in info["body"])

    # 二进制响应判断
    if not info["resp"]:
        info["binary"] = True
    else:
        head = md.split("## 3.")[0]
        if "媒体文件" in md.split("## 4.")[0] and "audio/" in md:
            info["binary"] = True
    EXAMPLE_TYPES = parse_example_types(md)
    return info


EXAMPLE_TYPES = {}

# 文档参数表类型标注有误、按官方返回示例应为数组的字段：key 为 (路径, 字段名)
FIELD_TYPE_OVERRIDES = {
    # getcallbackip 文档把 ip_list 标成 string，实际返回 JSON 数组
    (("cgi-bin/getcallbackip",), "ip_list"): "List<String>",
}


def field_type(fld, path, tables, used_names, request, prefix=""):
    name = (fld.get("参数名") or "").strip()
    override = FIELD_TYPE_OVERRIDES.get((tuple(path), name))
    if override:
        return override
    t = (fld.get("类型") or "").strip().lower()
    child = tables.get(path + (name,))
    # 文档参数表与返回示例冲突时以示例为准（数组被误标成 object 之类）
    example_kind = EXAMPLE_TYPES.get(path + (name,))
    if example_kind == "array" and (t in ("object",) or t.startswith("obj")):
        if child:
            return "List<%s>" % class_for(path + (name,), tables, used_names, request, prefix)
        return "List<String>"
    if example_kind == "object" and t in ("array", "objarray", "array<object>", "obj-array"):
        if child:
            return class_for(path + (name,), tables, used_names, request, prefix)
        return "Object"
    if t in ("object",) or t.startswith("obj") and t != "objarray":
        if child:
            return class_for(path + (name,), tables, used_names, request, prefix)
        return "Object"
    if t in ("array", "objarray", "array<object>", "obj-array"):
        if child:
            return "List<%s>" % class_for(path + (name,), tables, used_names, request, prefix)
        if re.search(r"(tagid|tag_id|group_id|_ids$|id_list)", name) and "openid" not in name:
            return "List<Integer>"
        return "List<String>"
    if t in ("number", "integer", "int"):
        return "Integer"
    if t == "long":
        return "Long"
    if t == "boolean":
        return "Boolean"
    if t == "file":
        return "MultipartBody.Part"
    return "String"


CLASS_NAMES = {}


def class_for(path, tables, used_names, request, prefix=""):
    if (prefix, path) in CLASS_NAMES:
        return CLASS_NAMES[(prefix, path)]
    base = "WeChat" + prefix + "".join(camel(p) for p in path)
    # 深层嵌套时类名会很长，超出 Windows 文件名长度限制，截断后靠后缀保证唯一
    if len(base) > 100:
        base = base[:100]
    name = base
    i = 1
    while name in used_names:
        i += 1
        name = base + str(i)
    used_names.add(name)
    CLASS_NAMES[(prefix, path)] = name
    return name


def clean_note(text):
    """把文档说明整理成 javadoc 文本：去掉 markdown 链接、压缩空白。"""
    if not text:
        return ""
    s = re.sub(r"\[([^\]]*)\]\([^)]*\)", r"\1", str(text))
    s = s.replace("*/", "* /").replace("\r", " ").replace("\n", " ")
    s = re.sub(r"\*\*|`", "", s)
    # javadoc 里出现 \u 会被 javac 当 Unicode 转义（文档里有 “\u0A0\u0020\u3000” 这类正则），转义反斜杠
    s = s.replace("\\u", "\\\\u")
    s = re.sub(r"\s+", " ", s).strip()
    return s


def wrap_note(text, width=58):
    """按显示宽度折行（中文按 2 个宽度计算）。"""
    if not text:
        return []
    lines = []
    cur = ""
    cur_w = 0
    for ch in text:
        w = 2 if ord(ch) > 127 else 1
        if cur_w + w > width:
            lines.append(cur)
            cur, cur_w = ch, w
        else:
            cur += ch
            cur_w += w
    if cur:
        lines.append(cur)
    return lines


def build_class(cls_name, fields, path, tables, used_names, request, extends=None, emitted=None,
                prefix=None):
    """递归生成内部类代码；类名带父类前缀，避免同文件里不同接口的同名字段（如 list）互相串用。"""
    if emitted is None:
        emitted = set()
    if cls_name in emitted:
        return ""
    emitted.add(cls_name)

    if prefix is None:
        prefix = cls_name[len("WeChat"):] if cls_name.startswith("WeChat") else cls_name

    subs = []
    rows = []
    for fld in fields:
        fname = (fld.get("参数名") or "").strip()
        if not fname:
            continue
        field_name = sanitize_field(fname)
        if field_name in [r[0] for r in rows]:
            continue
        jt = field_type(fld, path, tables, used_names, request, prefix)
        child = tables.get(path + (fname,))
        if child and (jt.startswith("List<WeChat") or jt.startswith("WeChat")):
            child_name = class_for(path + (fname,), tables, used_names, request, prefix)
            sub = build_class(child_name, child, path + (fname,), tables, used_names, request,
                              None, emitted, prefix)
            if sub:
                subs.append(sub)
        rows.append((field_name, jt, fname, fld))

    body = ["    class %s%s {" % (cls_name, (" extends " + extends) if extends else "")]
    for field_name, jt, fname, fld in rows:
        note = clean_note(fld.get("说明"))
        body.append("        /**")
        if note:
            lines = wrap_note(note)
            for ln in lines:
                body.append("         * %s" % ln)
        else:
            body.append("         * %s" % fname)
        if str(fld.get("必填") or "").strip() == "否":
            body.append("         * 非必填")
        body.append("         */")
        body.append('        @JsonProperty("%s")' % fname)
        body.append("        private %s %s;" % (jt, field_name))
    for field_name, jt, fname, fld in rows:
        cap = field_name[0].upper() + field_name[1:]
        body.append("")
        body.append("        public %s get%s() {" % (jt, cap))
        body.append("            return %s;" % field_name)
        body.append("        }")
        body.append("")
        body.append("        public void set%s(%s %s) {" % (cap, jt, field_name))
        body.append("            this.%s = %s;" % (field_name, field_name))
        body.append("        }")
    body.append("    }")
    return "\n\n".join(subs + ["\n".join(body)])


JAVA_KEYWORDS = {"class", "public", "private", "static", "final", "void", "int",
                 "new", "return", "package", "import", "interface", "extends"}


def sanitize_field(name):
    n = lower_camel(name)
    if not n:
        n = "value"
    if n[0].isdigit():
        n = "f" + n
    if n in JAVA_KEYWORDS:
        n += "Value"
    return n


# 测试入参取值：优先用文档示例，其次按参数名给合理默认值
SAMPLE_BY_NAME = {
    "appid": "appid",
    "secret": "appsecret",
    "grant_type": "\"client_credential\"",
    "openid": "\"oTestOpenid\"",
    "openid_list": "java.util.Collections.singletonList(\"oTestOpenid\")",
    "openids": "java.util.Collections.singletonList(\"oTestOpenid\")",
    "to_openid": "java.util.Collections.singletonList(\"oTestOpenid\")",
    "media_id": "\"test_media_id\"",
    "type": "\"image\"",
    "action": "\"all\"",
    "check_operator": "\"DEFAULT\"",
    "begin_date": "\"2024-01-01\"",
    "end_date": "\"2024-01-02\"",
    "name": "\"test_name\"",
    "key": "\"test_key\"",
    "url": "\"https://example.com\"",
    "tagid": "1",
    "tag_id": "1",
    "id": "1",
    "lfrom": "\"zh_CN\"",
    "lto": "\"en\"",
    "content": "\"test\"",
    "img_url": "\"https://example.com/test.png\"",
    "img": "\"test\"",
}


def sample_expr(fld, jt, cls):
    name = (fld.get("参数名") or "").strip()
    if jt.startswith("List<"):
        return "new java.util.ArrayList<>()"
    if jt == "Boolean":
        return "false"
    if jt == "Integer":
        ex = (fld.get("示例") or "").strip()
        ok = re.fullmatch(r"-?\d+", ex) and -2 ** 31 <= int(ex) <= 2 ** 31 - 1
        return ex if ok else "0"
    if jt == "Long":
        ex = (fld.get("示例") or "").strip()
        ok = re.fullmatch(r"-?\d+", ex) and -2 ** 63 <= int(ex) <= 2 ** 63 - 1
        return ex + "L" if ok else "0L"
    if jt.startswith("WeChat"):
        return "new %s.%s()" % (cls, jt)
    if jt == "MultipartBody.Part":
        return ('okhttp3.MultipartBody.Part.createFormData("%s", "test.txt", '
                'okhttp3.RequestBody.create(okhttp3.MediaType.parse("text/plain"), "test"))' % name)
    if jt == "RequestBody":
        return 'okhttp3.RequestBody.create(okhttp3.MediaType.parse("application/json"), "{}")'
    if name in SAMPLE_BY_NAME:
        return SAMPLE_BY_NAME[name]
    ex = (fld.get("示例") or "").strip()
    if ex and re.fullmatch(r"[A-Za-z0-9_\-:/.,]{1,40}", ex) and ex.lower() not in (
            "appid", "appsecret", "access_token"):
        return '"%s"' % ex
    return '"test"'


def gen_interface(group, entries, force_class=None):
    class_name = force_class or GROUP_CLASS.get(group) or ("WeChat" + camel(group) + "Service")
    CLASS_NAMES.clear()
    # WeChatBaseResp 是每个接口文件自带的基础响应类，提前占位，避免内部类重名
    used_names = {"WeChatBaseResp"}
    emitted = {"WeChatBaseResp"}
    methods = []
    classes = []
    test_methods = []
    used_methods = set()

    for e in entries:
        url = DOC_HOST + e["link"] + ".md"
        try:
            md = fetch(url)
        except Exception as ex:
            print("  !! fetch fail %s: %s" % (url, ex))
            continue
        info = parse_detail(md)
        if not info["method"]:
            print("  !! no method %s" % url)
            continue

        # 方法名统一成 camelCase（文档里的英文名可能带下划线，如 wedata_login）
        mname = lower_camel(info["en"] or e["path"].split("/")[-1])
        mname = mname[0].lower() + mname[1:]
        base_m = mname
        i = 1
        while mname in used_methods:
            i += 1
            mname = base_m + str(i)
        used_methods.add(mname)

        req_fields = info["body"]
        path_key = e["path"].strip("/")
        info["multipart"] = path_key in MULTIPART_PATHS or any(
            (f.get("类型") or "").strip().lower() == "file" for f in info["body"])
        query_fields = [f for f in info["query"] if (f.get("参数名") or "") != "access_token"]
        resp_fields = [f for f in info["resp"] if (f.get("参数名") or "") not in ("errcode", "errmsg")]

        params = []
        test_args = []
        for f in query_fields:
            jt = "Integer" if (f.get("类型") or "").lower() in ("number", "integer") else "String"
            params.append('@Query("%s") %s %s' % (f["参数名"], jt, sanitize_field(f["参数名"])))
            test_args.append(sample_expr(f, jt, class_name))

        req_cls = None
        extra_note = None
        query_only = path_key in QUERY_ONLY_PATHS
        if req_fields:
            if query_only or (info["method"] == "GET" and not info["multipart"]):
                # 接口实际按 query 传参（或 Retrofit 不允许 GET 携带 @Body），改为 Query 参数
                for f in req_fields:
                    jt = "Integer" if (f.get("类型") or "").lower() in ("number", "integer") else "String"
                    params.append('@Query("%s") %s %s' % (f["参数名"], jt, sanitize_field(f["参数名"])))
                    test_args.append(sample_expr(f, jt, class_name))
                if query_only:
                    extra_note = "官方文档表格标注该参数位于请求体，但接口实际按 query 传参（官方示例亦为 query），故使用 @Query 传递。"
                else:
                    extra_note = "文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。"
            else:
                if info["multipart"]:
                    for f in req_fields:
                        ft = (f.get("类型") or "").strip().lower()
                        if ft in ("file", "formdata", "binary"):
                            params.append("@Part MultipartBody.Part %s" % sanitize_field(f["参数名"]))
                            test_args.append(sample_expr(f, "MultipartBody.Part", class_name))
                        else:
                            params.append('@Part("%s") RequestBody %s' % (f["参数名"], sanitize_field(f["参数名"])))
                            test_args.append(sample_expr(f, "RequestBody", class_name))
                else:
                    req_cls = "WeChat" + camel(mname) + "Req"
                    if req_cls in used_names:
                        req_cls = req_cls + "Req"
                    used_names.add(req_cls)
                    params.append("@Body %s req" % req_cls)
                    test_args.append("req")

        path_key = e["path"].strip("/")
        binary = info["binary"] or path_key in BINARY_PATHS
        resp_cls = "okhttp3.ResponseBody" if binary else ("WeChat" + camel(mname) + "Resp")
        if not binary:
            used_names.add(resp_cls)

        annos = []
        if info["multipart"]:
            annos.append("    @Multipart")
        annos.append('    @%s("%s")' % (info["method"], e["path"].lstrip("/")))

        # 方法注释
        doc = []
        doc.append("    /**")
        doc.append("     * %s" % (info["title"] or e["title"]))
        if info["en"]:
            doc.append("     * 接口英文名：%s" % info["en"])
        if "废弃" in (info["desc"] or "") or "该接口已废弃" in md:
            doc.append("     * @deprecated 该接口已废弃")
            annos.insert(0, "    @Deprecated")
        d = (info["desc"] or e["desc"] or "").replace("*/", "* /")
        if d:
            doc.append("     * %s" % d)
        note = extra_note or NOTES.get(path_key)
        if note:
            doc.append("     * 注：%s" % note)
        doc.append("     */")
        if params:
            decl = "    %s %s(\n            %s);" % (resp_cls, mname, ",\n            ".join(params))
        else:
            decl = "    %s %s();" % (resp_cls, mname)
        methods.append("\n".join(doc) + "\n" + "\n".join(annos) + "\n" + decl)

        # 内部类
        if req_fields and not info["multipart"] and req_cls:
            code = build_class(req_cls, req_fields, (), info["tables"], used_names, True,
                               None, emitted)
            if code:
                classes.append(code)
        if not binary:
            code = build_class(resp_cls, resp_fields, (), info["tables"], used_names, False,
                               "WeChatBaseResp", emitted)
            if code:
                classes.append(code)

        # 单元测试方法（参照 WeChatBaseServiceTest 的写法）
        tlines = []
        if req_cls:
            tlines.append("        %s.%s req = new %s.%s();" % (class_name, req_cls, class_name, req_cls))
            for f in req_fields:
                if str(f.get("必填") or "").strip() == "否":
                    continue
                fname = (f.get("参数名") or "").strip()
                if not fname:
                    continue
                fjt = field_type(f, (), info["tables"], used_names, True,
                                 req_cls[len("WeChat"):] if req_cls.startswith("WeChat") else req_cls)
                field = sanitize_field(fname)
                tlines.append("        req.set%s(%s);" % (field[0].upper() + field[1:],
                                                         sample_expr(f, fjt, class_name)))
        decl_type = "okhttp3.ResponseBody" if binary else ("%s.%s" % (class_name, resp_cls))
        tlines.append("        %s resp = service.%s(%s);" % (decl_type, mname, ", ".join(test_args)))
        tlines.append("        assertNotNull(resp);")
        test_methods.append((mname, "\n".join(tlines)))
        print("  ok %s -> %s" % (e["path"], mname))

    imports = {"com.fasterxml.jackson.annotation.JsonProperty": None,
               "retrofit2.http.Body": None if not any("@Body" in m for m in methods) else True,
               }
    imp = ["import com.fasterxml.jackson.annotation.JsonProperty;"]
    if any("@Body" in m for m in methods):
        imp.append("import retrofit2.http.Body;")
    imp.append("import retrofit2.http.GET;")
    if any("@POST" in m for m in methods):
        imp.append("import retrofit2.http.POST;")
    if any("@Query(" in m for m in methods):
        imp.append("import retrofit2.http.Query;")
    if any("@Multipart" in m for m in methods):
        imp.append("import retrofit2.http.Multipart;")
        imp.append("import retrofit2.http.Part;")
        imp.append("import okhttp3.MultipartBody;")
        imp.append("import okhttp3.RequestBody;")
    if any("List<" in m for m in methods) or any("List<" in c for c in classes):
        imp.append("import java.util.List;")

    header = """package %s;


%s

/**
 * %s - %s接口
 * 官方文档地址：%s
 *
 * @author auto-gen
 */
public interface %s {
""" % (PKG, "\n".join(imp), DOC_LABEL, group, INDEX_URL, class_name)

    base_cls = """    class WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("errcode")
        private Integer errCode;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errMsg;

        public Integer getErrCode() {
            return errCode;
        }

        public void setErrCode(Integer errCode) {
            this.errCode = errCode;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }"""

    java_code = header + "\n" + "\n\n".join(methods) + "\n\n" + base_cls + "\n\n" + "\n\n".join(classes) + "\n}\n"

    test_methods_code = []
    for mname, body in test_methods:
        test_methods_code.append("    @Test\n    void %s() {\n%s\n    }" % (mname, body))

    if TEST_PKG == PKG:
        test_import = ""
    else:
        test_import = "import %s.%s;\n" % (PKG, class_name)

    test_code = """package %s;

%simport org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class %sTest extends TestBase {

    static %s service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(%s.class);
    }

%s
}
""" % (TEST_PKG, test_import, class_name, class_name, class_name, "\n\n".join(test_methods_code))

    return java_code, test_code


def resolve_class_name(group, entries, used_files):
    """分组 -> 类名：先按“一级标题>子标题”找（同名子分组用），再按子标题找，最后按标题推导。"""
    parent = next((e.get("parent") for e in entries if e.get("parent")), None)
    for key in ([parent + ">" + group] if parent else []) + [group]:
        if key in GROUP_CLASS:
            name = GROUP_CLASS[key]
            if name in used_files:
                print("  !! class name conflict: %s (%s)" % (name, key))
                base = name
                i = 1
                while name in used_files:
                    i += 1
                    name = base + str(i)
            return name
    base = "WeChat" + (camel(parent) if parent else "") + camel(group) + "Service"
    name = base
    i = 1
    while name in used_files:
        i += 1
        name = base + str(i)
    return name


def main():
    ap = argparse.ArgumentParser(description="微信公众号/服务号接口 -> Retrofit 代码生成器")
    ap.add_argument("--profile", default="subscription", choices=sorted(PROFILES),
                    help="文档档案：subscription=订阅号（默认），service=服务号")
    args = ap.parse_args()
    apply_profile(args.profile)
    print("profile=%s index=%s" % (args.profile, INDEX_URL))
    print("out=%s" % os.path.relpath(OUT_DIR, SCRIPT_DIR))

    index = fetch(INDEX_URL)
    groups = parse_index(index)

    # 数据统计的四个子分类合并为一个接口
    merged = []
    datacube = []
    for group, entries in groups:
        if group in ("用户数据", "图文数据", "消息数据", "接口数据"):
            datacube.extend(entries)
        else:
            merged.append((group, entries))
    if datacube:
        merged.append(("数据统计", datacube))

    # 索引页里同一个分组可能重复出现（如小店文档里“通用”出现两次），合并成一个接口
    deduped = []
    index_by_key = {}
    for group, entries in merged:
        parent = next((e.get("parent") for e in entries if e.get("parent")), None)
        key = (parent, group)
        if key in index_by_key:
            index_by_key[key][1].extend(entries)
        else:
            item = (group, list(entries))
            index_by_key[key] = item
            deduped.append(item)
    merged = deduped

    # 黑名单三个接口从"用户信息"里拆出来，单独生成 WeChatBlacklistService
    split = []
    for group, entries in merged:
        if group == "用户信息":
            black = [e for e in entries if e["path"].strip("/") in BLACKLIST_PATHS]
            rest = [e for e in entries if e["path"].strip("/") not in BLACKLIST_PATHS]
            if rest:
                split.append((group, rest))
            if black:
                split.append((BLACKLIST_GROUP, black))
        else:
            split.append((group, entries))
    groups = split

    seen_links = set()
    used_files = set()
    total = 0
    for group, entries in groups:
        if group in SKIP_GROUPS:
            print("skip group %s" % group)
            continue
        # 按文档页面去重：有些文档里不同接口共用同一个请求路径（例如 /wxa/operationams），
        # 只按 path 去重会把它们误判为重复而丢掉。
        picked = []
        for e in entries:
            key = e["link"]
            if key in seen_links:
                continue
            seen_links.add(key)
            picked.append(e)
        if not picked:
            continue
        print("== %s (%d)" % (group, len(picked)))
        class_name = resolve_class_name(group, picked, used_files)
        code, test_code = gen_interface(group, picked, class_name)
        used_files.add(class_name)
        os.makedirs(OUT_DIR, exist_ok=True)
        path = os.path.join(OUT_DIR, class_name + ".java")
        with open(path, "w", encoding="utf-8", newline="\n") as f:
            f.write(code)
        total += 1
        if TEST_OUT_DIR:
            os.makedirs(TEST_OUT_DIR, exist_ok=True)
            test_path = os.path.join(TEST_OUT_DIR, class_name + "Test.java")
            with open(test_path, "w", encoding="utf-8", newline="\n") as f:
                f.write(test_code)
            print("   -> %s | %s" % (os.path.relpath(path, SCRIPT_DIR),
                                     os.path.relpath(test_path, SCRIPT_DIR)))
        else:
            print("   -> %s" % os.path.relpath(path, SCRIPT_DIR))
    print("files=%d -> %s" % (total, os.path.relpath(OUT_DIR, SCRIPT_DIR)))


if __name__ == "__main__":
    main()
