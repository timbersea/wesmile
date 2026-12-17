# 微信支付（APIv3）接口清单与包结构

> 来源：微信支付商户文档中心 https://pay.weixin.qq.com/doc/v3/merchant/ ，按左侧导航逐级整理（支持产品 / 转账产品 /
> 支付分产品 / 营销产品 / 交易支持产品 / 安全工具）。
> 生成时间：2026-11-30

## 一、总体范围

| 顶层菜单   | API 列表（=1 个接口文件） | 文档条目    | 其中服务端接口 |
|--------|------------------|---------|---------|
| 支付产品   | 15               | 151     | 115     |
| 转账产品   | 1                | 26      | 14      |
| 支付分产品  | 2                | 36      | 14      |
| 营销产品   | 5                | 39      | 35      |
| 交易支持产品 | 1                | 14      | 13      |
| 安全工具   | 1                | 1       | 1       |
| **合计** | **25**           | **267** | **192** |

文档条目里含客户端调起（APP / JSAPI / 小程序 / H5 / Native 调起）与回调通知页面，这类不生成 Retrofit 方法。下载账单、下载电子回单使用接口返回的
download_url（动态地址），路径列以 {download_url} 表示。

同一接口内方法按「HTTP 方法 + 路径」去重（商家转账的免确认授权分组与发起转账分组有重复条目）。

## 二、包结构

```
io.github.timbersea.pay
├── core                             # 客户端、签名、验签、解密（待确认后实现）
├── payment
│   ├── jsapi                        WeChatPayJsapiService
│   ├── app                          WeChatPayAppService
│   ├── h5                           WeChatPayH5Service
│   ├── nativepay                    WeChatPayNativeService
│   ├── miniprogram                  WeChatPayMiniProgramService
│   ├── combine
│   │   ├── jsapi                    WeChatPayCombineJsapiService
│   │   ├── app                      WeChatPayCombineAppService
│   │   ├── h5                       WeChatPayCombineH5Service
│   │   ├── nativepay                WeChatPayCombineNativeService
│   │   └── miniprogram              WeChatPayCombineMiniProgramService
│   ├── ai                           WeChatPayAiPayService
│   ├── medical                      WeChatPayMedicalInsuranceService
│   ├── refund                       WeChatPayRefundService
│   ├── bill                         WeChatPayBillService
│   └── profitsharing                WeChatPayProfitSharingService
├── transfer                         WeChatPayTransferService
├── score
│   ├── payscore                     WeChatPayScoreService
│   └── parking                      WeChatPayScoreParkingService
├── marketing
│   ├── coupon                       WeChatPayCouponService
│   ├── partner                      WeChatPayPartnerService
│   ├── gift                         WeChatPayGiftActivityService
│   ├── smartcircle                  WeChatPaySmartCircleService
│   └── staff                        WeChatPayServiceStaffService
├── trade
│   └── complaint                    WeChatPayComplaintService
└── security                         WeChatPayCertificateService
```

## 三、接口文件明细

### 支付产品

#### 1. `io.github.timbersea.pay.payment.jsapi` → `WeChatPayJsapiService`（JSAPI 支付）

文档条目 13 个，服务端接口 10 个。

| #  | 接口               | 方法   | 路径                                                              | 文档                                                                 |
|----|------------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | JSAPI下单          | POST | `/v3/pay/transactions/jsapi`                                    | [4012791856](https://pay.weixin.qq.com/doc/v3/merchant/4012791856) |
| 2  | 微信支付订单号查询订单      | GET  | `/v3/pay/transactions/id/{transaction_id}`                      | [4012791858](https://pay.weixin.qq.com/doc/v3/merchant/4012791858) |
| 3  | 商户订单号查询订单        | GET  | `/v3/pay/transactions/out-trade-no/{out_trade_no}`              | [4012791859](https://pay.weixin.qq.com/doc/v3/merchant/4012791859) |
| 4  | 关闭订单             | POST | `/v3/pay/transactions/out-trade-no/{out_trade_no}/close`        | [4012791860](https://pay.weixin.qq.com/doc/v3/merchant/4012791860) |
| 5  | 退款申请             | POST | `/v3/refund/domestic/refunds`                                   | [4012791862](https://pay.weixin.qq.com/doc/v3/merchant/4012791862) |
| 6  | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4012791863](https://pay.weixin.qq.com/doc/v3/merchant/4012791863) |
| 7  | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4012791864](https://pay.weixin.qq.com/doc/v3/merchant/4012791864) |
| 8  | 申请交易账单           | GET  | `/v3/bill/tradebill`                                            | [4012791866](https://pay.weixin.qq.com/doc/v3/merchant/4012791866) |
| 9  | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                         | [4012791867](https://pay.weixin.qq.com/doc/v3/merchant/4012791867) |
| 10 | 下载账单             | GET  | `{download_url}`                                                | [4012791868](https://pay.weixin.qq.com/doc/v3/merchant/4012791868) |

不生成方法：JSAPI调起支付、支付成功回调通知、退款结果回调通知

#### 2. `io.github.timbersea.pay.payment.app` → `WeChatPayAppService`（APP 支付）

文档条目 13 个，服务端接口 10 个。

| #  | 接口               | 方法   | 路径                                                              | 文档                                                                 |
|----|------------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | APP下单            | POST | `/v3/pay/transactions/app`                                      | [4013070347](https://pay.weixin.qq.com/doc/v3/merchant/4013070347) |
| 2  | 微信支付订单号查询订单      | GET  | `/v3/pay/transactions/id/{transaction_id}`                      | [4013070354](https://pay.weixin.qq.com/doc/v3/merchant/4013070354) |
| 3  | 商户订单号查询订单        | GET  | `/v3/pay/transactions/out-trade-no/{out_trade_no}`              | [4013070356](https://pay.weixin.qq.com/doc/v3/merchant/4013070356) |
| 4  | 关闭订单             | POST | `/v3/pay/transactions/out-trade-no/{out_trade_no}/close`        | [4013070360](https://pay.weixin.qq.com/doc/v3/merchant/4013070360) |
| 5  | 退款申请             | POST | `/v3/refund/domestic/refunds`                                   | [4013070371](https://pay.weixin.qq.com/doc/v3/merchant/4013070371) |
| 6  | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4013070374](https://pay.weixin.qq.com/doc/v3/merchant/4013070374) |
| 7  | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4013070379](https://pay.weixin.qq.com/doc/v3/merchant/4013070379) |
| 8  | 申请交易账单           | GET  | `/v3/bill/tradebill`                                            | [4013070395](https://pay.weixin.qq.com/doc/v3/merchant/4013070395) |
| 9  | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                         | [4013070400](https://pay.weixin.qq.com/doc/v3/merchant/4013070400) |
| 10 | 下载账单             | GET  | `{download_url}`                                                | [4013070401](https://pay.weixin.qq.com/doc/v3/merchant/4013070401) |

不生成方法：APP调起支付、支付成功回调通知、退款结果通知

#### 3. `io.github.timbersea.pay.payment.h5` → `WeChatPayH5Service`（H5 支付）

文档条目 13 个，服务端接口 10 个。

| #  | 接口              | 方法   | 路径                                                              | 文档                                                                 |
|----|-----------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | H5下单            | POST | `/v3/pay/transactions/h5`                                       | [4012791834](https://pay.weixin.qq.com/doc/v3/merchant/4012791834) |
| 2  | 微信支付订单号查询订单     | GET  | `/v3/pay/transactions/id/{transaction_id}`                      | [4012791837](https://pay.weixin.qq.com/doc/v3/merchant/4012791837) |
| 3  | 商户订单号查询订单       | GET  | `/v3/pay/transactions/out-trade-no/{out_trade_no}`              | [4012791838](https://pay.weixin.qq.com/doc/v3/merchant/4012791838) |
| 4  | 关闭订单            | POST | `/v3/pay/transactions/out-trade-no/{out_trade_no}/close`        | [4012791839](https://pay.weixin.qq.com/doc/v3/merchant/4012791839) |
| 5  | 退款申请            | POST | `/v3/refund/domestic/refunds`                                   | [4012810597](https://pay.weixin.qq.com/doc/v3/merchant/4012810597) |
| 6  | 查询单笔退款（按商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4012810601](https://pay.weixin.qq.com/doc/v3/merchant/4012810601) |
| 7  | 发起异常退款          | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4012810603](https://pay.weixin.qq.com/doc/v3/merchant/4012810603) |
| 8  | 申请交易账单          | GET  | `/v3/bill/tradebill`                                            | [4012810606](https://pay.weixin.qq.com/doc/v3/merchant/4012810606) |
| 9  | 申请资金账单          | GET  | `/v3/bill/fundflowbill`                                         | [4012810609](https://pay.weixin.qq.com/doc/v3/merchant/4012810609) |
| 10 | 下载账单            | GET  | `{download_url}`                                                | [4012810615](https://pay.weixin.qq.com/doc/v3/merchant/4012810615) |

不生成方法：H5调起支付、支付成功回调通知、退款结果回调通知

#### 4. `io.github.timbersea.pay.payment.nativepay` → `WeChatPayNativeService`（Native 支付）

文档条目 13 个，服务端接口 10 个。

| #  | 接口               | 方法   | 路径                                                              | 文档                                                                 |
|----|------------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | Native下单         | POST | `/v3/pay/transactions/native`                                   | [4012791877](https://pay.weixin.qq.com/doc/v3/merchant/4012791877) |
| 2  | 微信支付订单号查询订单      | GET  | `/v3/pay/transactions/id/{transaction_id}`                      | [4012791879](https://pay.weixin.qq.com/doc/v3/merchant/4012791879) |
| 3  | 商户订单号查询订单        | GET  | `/v3/pay/transactions/out-trade-no/{out_trade_no}`              | [4012791880](https://pay.weixin.qq.com/doc/v3/merchant/4012791880) |
| 4  | 关闭订单             | POST | `/v3/pay/transactions/out-trade-no/{out_trade_no}/close`        | [4012791881](https://pay.weixin.qq.com/doc/v3/merchant/4012791881) |
| 5  | 退款申请             | POST | `/v3/refund/domestic/refunds`                                   | [4012791883](https://pay.weixin.qq.com/doc/v3/merchant/4012791883) |
| 6  | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4012791884](https://pay.weixin.qq.com/doc/v3/merchant/4012791884) |
| 7  | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4012791885](https://pay.weixin.qq.com/doc/v3/merchant/4012791885) |
| 8  | 申请交易账单           | GET  | `/v3/bill/tradebill`                                            | [4012791887](https://pay.weixin.qq.com/doc/v3/merchant/4012791887) |
| 9  | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                         | [4012791888](https://pay.weixin.qq.com/doc/v3/merchant/4012791888) |
| 10 | 下载账单             | GET  | `{download_url}`                                                | [4012791889](https://pay.weixin.qq.com/doc/v3/merchant/4012791889) |

不生成方法：Native调起支付、支付成功回调通知、退款结果回调通知

#### 5. `io.github.timbersea.pay.payment.miniprogram` → `WeChatPayMiniProgramService`（小程序支付）

文档条目 13 个，服务端接口 10 个。

| #  | 接口               | 方法   | 路径                                                              | 文档                                                                 |
|----|------------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | JSAPI/小程序下单      | POST | `/v3/pay/transactions/jsapi`                                    | [4012791897](https://pay.weixin.qq.com/doc/v3/merchant/4012791897) |
| 2  | 微信支付订单号查询订单      | GET  | `/v3/pay/transactions/id/{transaction_id}`                      | [4012791899](https://pay.weixin.qq.com/doc/v3/merchant/4012791899) |
| 3  | 商户订单号查询订单        | GET  | `/v3/pay/transactions/out-trade-no/{out_trade_no}`              | [4012791900](https://pay.weixin.qq.com/doc/v3/merchant/4012791900) |
| 4  | 关闭订单             | POST | `/v3/pay/transactions/out-trade-no/{out_trade_no}/close`        | [4012791901](https://pay.weixin.qq.com/doc/v3/merchant/4012791901) |
| 5  | 退款申请             | POST | `/v3/refund/domestic/refunds`                                   | [4012791903](https://pay.weixin.qq.com/doc/v3/merchant/4012791903) |
| 6  | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4012791904](https://pay.weixin.qq.com/doc/v3/merchant/4012791904) |
| 7  | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4012791905](https://pay.weixin.qq.com/doc/v3/merchant/4012791905) |
| 8  | 申请交易账单           | GET  | `/v3/bill/tradebill`                                            | [4012791907](https://pay.weixin.qq.com/doc/v3/merchant/4012791907) |
| 9  | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                         | [4012791908](https://pay.weixin.qq.com/doc/v3/merchant/4012791908) |
| 10 | 下载账单             | GET  | `{download_url}`                                                | [4012791909](https://pay.weixin.qq.com/doc/v3/merchant/4012791909) |

不生成方法：小程序调起支付、支付成功回调通知、退款结果回调通知

#### 6. `io.github.timbersea.pay.payment.combine.jsapi` → `WeChatPayCombineJsapiService`（JSAPI 合单支付）

文档条目 12 个，服务端接口 9 个。

| # | 接口               | 方法   | 路径                                                                   | 文档                                                                 |
|---|------------------|------|----------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | JSAPI合单下单        | POST | `/v3/combine-transactions/jsapi`                                     | [4012556926](https://pay.weixin.qq.com/doc/v3/merchant/4012556926) |
| 2 | 查询合单订单           | GET  | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}`       | [4013421222](https://pay.weixin.qq.com/doc/v3/merchant/4013421222) |
| 3 | 关闭合单订单           | POST | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close` | [4013421225](https://pay.weixin.qq.com/doc/v3/merchant/4013421225) |
| 4 | 退款申请             | POST | `/v3/refund/domestic/refunds`                                        | [4013421249](https://pay.weixin.qq.com/doc/v3/merchant/4013421249) |
| 5 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                        | [4013421261](https://pay.weixin.qq.com/doc/v3/merchant/4013421261) |
| 6 | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund`      | [4013421269](https://pay.weixin.qq.com/doc/v3/merchant/4013421269) |
| 7 | 申请交易账单           | GET  | `/v3/bill/tradebill`                                                 | [4013421277](https://pay.weixin.qq.com/doc/v3/merchant/4013421277) |
| 8 | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                              | [4013421284](https://pay.weixin.qq.com/doc/v3/merchant/4013421284) |
| 9 | 下载账单             | GET  | `{download_url}`                                                     | [4013421294](https://pay.weixin.qq.com/doc/v3/merchant/4013421294) |

不生成方法：JSAPI调起支付、合单订单支付成功回调通知、退款结果回调通知

#### 7. `io.github.timbersea.pay.payment.combine.app` → `WeChatPayCombineAppService`（APP 合单支付）

文档条目 12 个，服务端接口 9 个。

| # | 接口               | 方法   | 路径                                                                   | 文档                                                                 |
|---|------------------|------|----------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | App合单下单          | POST | `/v3/combine-transactions/app`                                       | [4012556944](https://pay.weixin.qq.com/doc/v3/merchant/4012556944) |
| 2 | 查询合单订单           | GET  | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}`       | [4012557006](https://pay.weixin.qq.com/doc/v3/merchant/4012557006) |
| 3 | 关闭合单订单           | POST | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close` | [4012577452](https://pay.weixin.qq.com/doc/v3/merchant/4012577452) |
| 4 | 退款申请             | POST | `/v3/refund/domestic/refunds`                                        | [4012556524](https://pay.weixin.qq.com/doc/v3/merchant/4012556524) |
| 5 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                        | [4012556587](https://pay.weixin.qq.com/doc/v3/merchant/4012556587) |
| 6 | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund`      | [4013420988](https://pay.weixin.qq.com/doc/v3/merchant/4013420988) |
| 7 | 申请交易账单           | GET  | `/v3/bill/tradebill`                                                 | [4012556692](https://pay.weixin.qq.com/doc/v3/merchant/4012556692) |
| 8 | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                              | [4012556748](https://pay.weixin.qq.com/doc/v3/merchant/4012556748) |
| 9 | 下载账单             | GET  | `{download_url}`                                                     | [4012085923](https://pay.weixin.qq.com/doc/v3/merchant/4012085923) |

不生成方法：App调起支付、合单订单支付成功回调通知、退款结果回调通知

#### 8. `io.github.timbersea.pay.payment.combine.h5` → `WeChatPayCombineH5Service`（H5 合单支付）

文档条目 12 个，服务端接口 9 个。

| # | 接口               | 方法   | 路径                                                                   | 文档                                                                 |
|---|------------------|------|----------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | H5合单下单           | POST | `/v3/combine-transactions/h5`                                        | [4012556961](https://pay.weixin.qq.com/doc/v3/merchant/4012556961) |
| 2 | 查询合单订单           | GET  | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}`       | [4013421126](https://pay.weixin.qq.com/doc/v3/merchant/4013421126) |
| 3 | 关闭合单订单           | POST | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close` | [4013421130](https://pay.weixin.qq.com/doc/v3/merchant/4013421130) |
| 4 | 退款申请             | POST | `/v3/refund/domestic/refunds`                                        | [4013421148](https://pay.weixin.qq.com/doc/v3/merchant/4013421148) |
| 5 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                        | [4013421156](https://pay.weixin.qq.com/doc/v3/merchant/4013421156) |
| 6 | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund`      | [4013421164](https://pay.weixin.qq.com/doc/v3/merchant/4013421164) |
| 7 | 申请交易账单           | GET  | `/v3/bill/tradebill`                                                 | [4013421176](https://pay.weixin.qq.com/doc/v3/merchant/4013421176) |
| 8 | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                              | [4013421185](https://pay.weixin.qq.com/doc/v3/merchant/4013421185) |
| 9 | 下载账单             | GET  | `{download_url}`                                                     | [4013421189](https://pay.weixin.qq.com/doc/v3/merchant/4013421189) |

不生成方法：H5调起支付、合单订单支付成功回调通知、退款结果回调通知

#### 9. `io.github.timbersea.pay.payment.combine.nativepay` → `WeChatPayCombineNativeService`（Native 合单支付）

文档条目 12 个，服务端接口 9 个。

| # | 接口              | 方法   | 路径                                                                   | 文档                                                                 |
|---|-----------------|------|----------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | Native合单下单      | POST | `/v3/combine-transactions/native`                                    | [4012556982](https://pay.weixin.qq.com/doc/v3/merchant/4012556982) |
| 2 | 查询合单订单          | GET  | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}`       | [4013421316](https://pay.weixin.qq.com/doc/v3/merchant/4013421316) |
| 3 | 关闭合单订单          | POST | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close` | [4013421330](https://pay.weixin.qq.com/doc/v3/merchant/4013421330) |
| 4 | 退款申请            | POST | `/v3/refund/domestic/refunds`                                        | [4013421340](https://pay.weixin.qq.com/doc/v3/merchant/4013421340) |
| 5 | 查询单笔退款（按商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                        | [4013421346](https://pay.weixin.qq.com/doc/v3/merchant/4013421346) |
| 6 | 发起异常退款          | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund`      | [4013421352](https://pay.weixin.qq.com/doc/v3/merchant/4013421352) |
| 7 | 申请交易账单          | GET  | `/v3/bill/tradebill`                                                 | [4013421361](https://pay.weixin.qq.com/doc/v3/merchant/4013421361) |
| 8 | 申请资金账单          | GET  | `/v3/bill/fundflowbill`                                              | [4013421365](https://pay.weixin.qq.com/doc/v3/merchant/4013421365) |
| 9 | 下载账单            | GET  | `{download_url}`                                                     | [4013421368](https://pay.weixin.qq.com/doc/v3/merchant/4013421368) |

不生成方法：Native调起支付、合单订单支付成功回调通知、退款结果回调通知

#### 10. `io.github.timbersea.pay.payment.combine.miniprogram` → `WeChatPayCombineMiniProgramService`（小程序合单支付）

文档条目 12 个，服务端接口 9 个。

| # | 接口               | 方法   | 路径                                                                   | 文档                                                                 |
|---|------------------|------|----------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | 小程序合单下单          | POST | `/v3/combine-transactions/jsapi`                                     | [4012556931](https://pay.weixin.qq.com/doc/v3/merchant/4012556931) |
| 2 | 查询合单订单           | GET  | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}`       | [4013421401](https://pay.weixin.qq.com/doc/v3/merchant/4013421401) |
| 3 | 关闭合单订单           | POST | `/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close` | [4013421404](https://pay.weixin.qq.com/doc/v3/merchant/4013421404) |
| 4 | 退款申请             | POST | `/v3/refund/domestic/refunds`                                        | [4013421410](https://pay.weixin.qq.com/doc/v3/merchant/4013421410) |
| 5 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                        | [4013421421](https://pay.weixin.qq.com/doc/v3/merchant/4013421421) |
| 6 | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund`      | [4013421429](https://pay.weixin.qq.com/doc/v3/merchant/4013421429) |
| 7 | 申请交易账单           | GET  | `/v3/bill/tradebill`                                                 | [4013421450](https://pay.weixin.qq.com/doc/v3/merchant/4013421450) |
| 8 | 申请资金账单           | GET  | `/v3/bill/fundflowbill`                                              | [4013421456](https://pay.weixin.qq.com/doc/v3/merchant/4013421456) |
| 9 | 下载账单             | GET  | `{download_url}`                                                     | [4013421461](https://pay.weixin.qq.com/doc/v3/merchant/4013421461) |

不生成方法：小程序调起支付、合单订单支付成功回调通知、退款结果回调通知

#### 11. `io.github.timbersea.pay.payment.ai` → `WeChatPayAiPayService`（AI 支付（x402））

文档条目 1 个，服务端接口 1 个。

| # | 接口      | 方法   | 路径                | 文档                                                                 |
|---|---------|------|-------------------|--------------------------------------------------------------------|
| 1 | x402预下单 | POST | `/aipay/preorder` | [4035576740](https://pay.weixin.qq.com/doc/v3/merchant/4035576740) |

#### 12. `io.github.timbersea.pay.payment.medical` → `WeChatPayMedicalInsuranceService`（医保支付）

文档条目 7 个，服务端接口 3 个。

| # | 接口                | 方法   | 路径                                               | 文档                                                                 |
|---|-------------------|------|--------------------------------------------------|--------------------------------------------------------------------|
| 1 | 医保自费混合收款下单        | POST | `/v3/med-ins/orders`                             | [4016781466](https://pay.weixin.qq.com/doc/v3/merchant/4016781466) |
| 2 | 使用医保自费混合订单号查看下单结果 | GET  | `/v3/med-ins/orders/mix-trade-no/{mix_trade_no}` | [4016781479](https://pay.weixin.qq.com/doc/v3/merchant/4016781479) |
| 3 | 使用商户订单号查看下单结果     | GET  | `/v3/med-ins/orders/out-trade-no/{out_trade_no}` | [4016781490](https://pay.weixin.qq.com/doc/v3/merchant/4016781490) |

不生成方法：小程序调起医保自费混合支付、JSAPI调起医保自费混合支付、医保混合收款成功通知、医保退款通知

#### 13. `io.github.timbersea.pay.payment.refund` → `WeChatPayRefundService`（订单退款）

文档条目 4 个，服务端接口 3 个。

| # | 接口               | 方法   | 路径                                                              | 文档                                                                 |
|---|------------------|------|-----------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | 申请退款             | POST | `/v3/refund/domestic/refunds`                                   | [4013071036](https://pay.weixin.qq.com/doc/v3/merchant/4013071036) |
| 2 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`                   | [4013071041](https://pay.weixin.qq.com/doc/v3/merchant/4013071041) |
| 3 | 发起异常退款           | POST | `/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund` | [4013071193](https://pay.weixin.qq.com/doc/v3/merchant/4013071193) |

不生成方法：退款结果通知

#### 14. `io.github.timbersea.pay.payment.bill` → `WeChatPayBillService`（账单）

文档条目 3 个，服务端接口 3 个。

| # | 接口     | 方法  | 路径                      | 文档                                                                 |
|---|--------|-----|-------------------------|--------------------------------------------------------------------|
| 1 | 申请交易账单 | GET | `/v3/bill/tradebill`    | [4013071227](https://pay.weixin.qq.com/doc/v3/merchant/4013071227) |
| 2 | 申请资金账单 | GET | `/v3/bill/fundflowbill` | [4013071235](https://pay.weixin.qq.com/doc/v3/merchant/4013071235) |
| 3 | 下载账单   | GET | `{download_url}`        | [4013071238](https://pay.weixin.qq.com/doc/v3/merchant/4013071238) |

#### 15. `io.github.timbersea.pay.payment.profitsharing` → `WeChatPayProfitSharingService`（分账）

文档条目 11 个，服务端接口 10 个。

| #  | 接口       | 方法   | 路径                                                        | 文档                                                                 |
|----|----------|------|-----------------------------------------------------------|--------------------------------------------------------------------|
| 1  | 请求分账     | POST | `/v3/profitsharing/orders`                                | [4012524936](https://pay.weixin.qq.com/doc/v3/merchant/4012524936) |
| 2  | 查询分账结果   | GET  | `/v3/profitsharing/orders/{out_order_no}`                 | [4012525210](https://pay.weixin.qq.com/doc/v3/merchant/4012525210) |
| 3  | 请求分账回退   | POST | `/v3/profitsharing/return-orders`                         | [4012525287](https://pay.weixin.qq.com/doc/v3/merchant/4012525287) |
| 4  | 查询分账回退结果 | GET  | `/v3/profitsharing/return-orders/{out_return_no}`         | [4012526279](https://pay.weixin.qq.com/doc/v3/merchant/4012526279) |
| 5  | 解冻剩余资金   | POST | `/v3/profitsharing/orders/unfreeze`                       | [4012526374](https://pay.weixin.qq.com/doc/v3/merchant/4012526374) |
| 6  | 查询剩余待分金额 | GET  | `/v3/profitsharing/transactions/{transaction_id}/amounts` | [4012457939](https://pay.weixin.qq.com/doc/v3/merchant/4012457939) |
| 7  | 添加分账接收方  | POST | `/v3/profitsharing/receivers/add`                         | [4012528995](https://pay.weixin.qq.com/doc/v3/merchant/4012528995) |
| 8  | 删除分账接收方  | POST | `/v3/profitsharing/receivers/delete`                      | [4012529590](https://pay.weixin.qq.com/doc/v3/merchant/4012529590) |
| 9  | 申请分账账单   | GET  | `/v3/profitsharing/bills`                                 | [4012529628](https://pay.weixin.qq.com/doc/v3/merchant/4012529628) |
| 10 | 下载账单     | GET  | `{download_url}`                                          | [4012289690](https://pay.weixin.qq.com/doc/v3/merchant/4012289690) |

不生成方法：分账动态通知

### 转账产品

#### 16. `io.github.timbersea.pay.transfer` → `WeChatPayTransferService`（商家转账）

文档条目 26 个，服务端接口 14 个（同路径去重后）。

| #  | 接口             | 方法   | 路径                                                                                                       | 文档                                                                 |
|----|----------------|------|----------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | 发起转账           | POST | `/v3/fund-app/mch-transfer/transfer-bills`                                                               | [4012716434](https://pay.weixin.qq.com/doc/v3/merchant/4012716434) |
| 2  | 撤销转账           | POST | `/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/{out_bill_no}/cancel`                              | [4012716458](https://pay.weixin.qq.com/doc/v3/merchant/4012716458) |
| 3  | 商户单号查询转账单      | GET  | `/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/{out_bill_no}`                                     | [4012716437](https://pay.weixin.qq.com/doc/v3/merchant/4012716437) |
| 4  | 微信单号查询转账单      | GET  | `/v3/fund-app/mch-transfer/transfer-bills/transfer-bill-no/{transfer_bill_no}`                           | [4012716457](https://pay.weixin.qq.com/doc/v3/merchant/4012716457) |
| 5  | 商户单号申请电子回单     | POST | `/v3/fund-app/mch-transfer/elecsign/out-bill-no`                                                         | [4012716452](https://pay.weixin.qq.com/doc/v3/merchant/4012716452) |
| 6  | 商户单号查询电子回单     | GET  | `/v3/fund-app/mch-transfer/elecsign/out-bill-no/{out_bill_no}`                                           | [4012716436](https://pay.weixin.qq.com/doc/v3/merchant/4012716436) |
| 7  | 微信单号申请电子回单     | POST | `/v3/fund-app/mch-transfer/elecsign/transfer-bill-no`                                                    | [4012716456](https://pay.weixin.qq.com/doc/v3/merchant/4012716456) |
| 8  | 微信单号查询电子回单     | GET  | `/v3/fund-app/mch-transfer/elecsign/transfer-bill-no/{transfer_bill_no}`                                 | [4012716455](https://pay.weixin.qq.com/doc/v3/merchant/4012716455) |
| 9  | 下载电子回单         | GET  | `{download_url}`                                                                                         | [4013866774](https://pay.weixin.qq.com/doc/v3/merchant/4013866774) |
| 10 | 发起转账并完成免确认收款授权 | POST | `/v3/fund-app/mch-transfer/transfer-bills/pre-transfer-with-authorization`                               | [4014399293](https://pay.weixin.qq.com/doc/v3/merchant/4014399293) |
| 11 | 发起免确认收款授权      | POST | `/v3/fund-app/mch-transfer/user-confirm-authorization`                                                   | [4015901167](https://pay.weixin.qq.com/doc/v3/merchant/4015901167) |
| 12 | 商户单号查询授权结果     | GET  | `/v3/fund-app/mch-transfer/user-confirm-authorization/out-authorization-no/{out_authorization_no}`       | [4014399423](https://pay.weixin.qq.com/doc/v3/merchant/4014399423) |
| 13 | 用户授权后转账        | POST | `/v3/fund-app/mch-transfer/transfer-bills/transfer`                                                      | [4014399371](https://pay.weixin.qq.com/doc/v3/merchant/4014399371) |
| 14 | 解除免确认收款授权      | POST | `/v3/fund-app/mch-transfer/user-confirm-authorization/out-authorization-no/{out_authorization_no}/close` | [4015653811](https://pay.weixin.qq.com/doc/v3/merchant/4015653811) |

不生成方法：Android、iOS、鸿蒙、JSAPI调起用户确认收款、商家转账回调通知、Android、iOS、鸿蒙、JSAPI调起免确认收款授权、免确认收款授权结果通知

### 支付分产品

#### 17. `io.github.timbersea.pay.score.payscore` → `WeChatPayScoreService`（微信支付分）

文档条目 23 个，服务端接口 8 个。

| # | 接口      | 方法   | 路径                                                  | 文档                                                                 |
|---|---------|------|-----------------------------------------------------|--------------------------------------------------------------------|
| 1 | 创建支付分订单 | POST | `/v3/payscore/serviceorder`                         | [4012587900](https://pay.weixin.qq.com/doc/v3/merchant/4012587900) |
| 2 | 查询支付分订单 | GET  | `/v3/payscore/serviceorder`                         | [4012587902](https://pay.weixin.qq.com/doc/v3/merchant/4012587902) |
| 3 | 取消支付分订单 | POST | `/v3/payscore/serviceorder/{out_order_no}/cancel`   | [4012587905](https://pay.weixin.qq.com/doc/v3/merchant/4012587905) |
| 4 | 完结支付分订单 | POST | `/v3/payscore/serviceorder/{out_order_no}/complete` | [4012587955](https://pay.weixin.qq.com/doc/v3/merchant/4012587955) |
| 5 | 修改订单金额  | POST | `/v3/payscore/serviceorder/{out_order_no}/modify`   | [4012587957](https://pay.weixin.qq.com/doc/v3/merchant/4012587957) |
| 6 | 同步订单状态  | POST | `/v3/payscore/serviceorder/{out_order_no}/sync`     | [4012587962](https://pay.weixin.qq.com/doc/v3/merchant/4012587962) |
| 7 | 申请退款    | POST | `/v3/refund/domestic/refunds`                       | [4012587971](https://pay.weixin.qq.com/doc/v3/merchant/4012587971) |
| 8 | 查询退款    | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`       | [4012587973](https://pay.weixin.qq.com/doc/v3/merchant/4012587973) |

不生成方法：Android、iOS、鸿蒙、wx.openBusinessView、wx.navigateToMiniProgram（停止新增）、JSAPI调起支付分确认订单页、确认订单回调通知、支付成功回调通知、退款结果通知、Android、iOS、鸿蒙、wx.openBusinessView、wx.navigateToMiniProgram（停止新增）、JSAPI调起支付分订单详情页

#### 18. `io.github.timbersea.pay.score.parking` → `WeChatPayScoreParkingService`（支付分停车服务）

文档条目 13 个，服务端接口 6 个。

| # | 接口               | 方法   | 路径                                                     | 文档                                                                 |
|---|------------------|------|--------------------------------------------------------|--------------------------------------------------------------------|
| 1 | 创建停车入场           | POST | `/v3/vehicle/parking/parkings`                         | [4012533937](https://pay.weixin.qq.com/doc/v3/merchant/4012533937) |
| 2 | 查询车牌服务开通信息       | GET  | `/v3/vehicle/parking/services/find`                    | [4012534043](https://pay.weixin.qq.com/doc/v3/merchant/4012534043) |
| 3 | 查询订单             | GET  | `/v3/vehicle/transactions/out-trade-no/{out_trade_no}` | [4012534308](https://pay.weixin.qq.com/doc/v3/merchant/4012534308) |
| 4 | 扣费受理             | POST | `/v3/vehicle/transactions/parking`                     | [4012534352](https://pay.weixin.qq.com/doc/v3/merchant/4012534352) |
| 5 | 退款申请             | POST | `/v3/refund/domestic/refunds`                          | [4012557131](https://pay.weixin.qq.com/doc/v3/merchant/4012557131) |
| 6 | 查询单笔退款（通过商户退款单号） | GET  | `/v3/refund/domestic/refunds/{out_refund_no}`          | [4012557161](https://pay.weixin.qq.com/doc/v3/merchant/4012557161) |

不生成方法：停车入场状态变更通知、小程序调起支付分停车服务开通页、H5调起微信支付分停车服务开通页、App拉起微信支付分停车服务开通页、订单支付结果通知、微信垫资还款、退款结果通知

### 营销产品

#### 19. `io.github.timbersea.pay.marketing.coupon` → `WeChatPayCouponService`（代金券）

文档条目 17 个，服务端接口 16 个。

| #  | 接口          | 方法   | 路径                                                       | 文档                                                                 |
|----|-------------|------|----------------------------------------------------------|--------------------------------------------------------------------|
| 1  | 创建代金券批次     | POST | `/v3/marketing/favor/coupon-stocks`                      | [4012534633](https://pay.weixin.qq.com/doc/v3/merchant/4012534633) |
| 2  | 激活代金券批次     | POST | `/v3/marketing/favor/stocks/{stock_id}/start`            | [4012460137](https://pay.weixin.qq.com/doc/v3/merchant/4012460137) |
| 3  | 暂停代金券批次     | POST | `/v3/marketing/favor/stocks/{stock_id}/pause`            | [4012460305](https://pay.weixin.qq.com/doc/v3/merchant/4012460305) |
| 4  | 重启代金券批次     | POST | `/v3/marketing/favor/stocks/{stock_id}/restart`          | [4012460411](https://pay.weixin.qq.com/doc/v3/merchant/4012460411) |
| 5  | 条件查询批次列表    | GET  | `/v3/marketing/favor/stocks`                             | [4012460489](https://pay.weixin.qq.com/doc/v3/merchant/4012460489) |
| 6  | 查询批次详情      | GET  | `/v3/marketing/favor/stocks/{stock_id}`                  | [4012460564](https://pay.weixin.qq.com/doc/v3/merchant/4012460564) |
| 7  | 查询代金券可用商户   | GET  | `/v3/marketing/favor/stocks/{stock_id}/merchants`        | [4012463358](https://pay.weixin.qq.com/doc/v3/merchant/4012463358) |
| 8  | 查询代金券可用单品   | GET  | `/v3/marketing/favor/stocks/{stock_id}/items`            | [4012463442](https://pay.weixin.qq.com/doc/v3/merchant/4012463442) |
| 9  | 下载批次退款明细    | GET  | `/v3/marketing/favor/stocks/{stock_id}/refund-flow`      | [4012463523](https://pay.weixin.qq.com/doc/v3/merchant/4012463523) |
| 10 | 下载批次核销明细    | GET  | `/v3/marketing/favor/stocks/{stock_id}/use-flow`         | [4012463585](https://pay.weixin.qq.com/doc/v3/merchant/4012463585) |
| 11 | 根据商户号查用户的券  | GET  | `/v3/marketing/favor/users/{openid}/coupons`             | [4012534690](https://pay.weixin.qq.com/doc/v3/merchant/4012534690) |
| 12 | 发放指定批次的代金券  | POST | `/v3/marketing/favor/users/{openid}/coupons`             | [4012463767](https://pay.weixin.qq.com/doc/v3/merchant/4012463767) |
| 13 | 查询代金券详情     | GET  | `/v3/marketing/favor/users/{openid}/coupons/{coupon_id}` | [4012486942](https://pay.weixin.qq.com/doc/v3/merchant/4012486942) |
| 14 | 查询代金券消息通知地址 | GET  | `/v3/marketing/favor/callbacks`                          | [4012464070](https://pay.weixin.qq.com/doc/v3/merchant/4012464070) |
| 15 | 设置代金券消息通知地址 | POST | `/v3/marketing/favor/callbacks`                          | [4012464198](https://pay.weixin.qq.com/doc/v3/merchant/4012464198) |
| 16 | 图片上传（营销专用）  | POST | `/v3/marketing/favor/media/image-upload`                 | [4012557233](https://pay.weixin.qq.com/doc/v3/merchant/4012557233) |

不生成方法：核销事件回调通知

#### 20. `io.github.timbersea.pay.marketing.partner` → `WeChatPayPartnerService`（委托营销）

文档条目 2 个，服务端接口 2 个。

| # | 接口       | 方法   | 路径                                 | 文档                                                                 |
|---|----------|------|------------------------------------|--------------------------------------------------------------------|
| 1 | 建立合作关系   | POST | `/v3/marketing/partnerships/build` | [4012380498](https://pay.weixin.qq.com/doc/v3/merchant/4012380498) |
| 2 | 查询合作关系列表 | GET  | `/v3/marketing/partnerships`       | [4012380536](https://pay.weixin.qq.com/doc/v3/merchant/4012380536) |

#### 21. `io.github.timbersea.pay.marketing.gift` → `WeChatPayGiftActivityService`（支付有礼）

文档条目 9 个，服务端接口 9 个。

| # | 接口         | 方法   | 路径                                                                        | 文档                                                                 |
|---|------------|------|---------------------------------------------------------------------------|--------------------------------------------------------------------|
| 1 | 创建全场满额送活动  | POST | `/v3/marketing/paygiftactivity/unique-threshold-activity`                 | [4012487898](https://pay.weixin.qq.com/doc/v3/merchant/4012487898) |
| 2 | 获取活动详情接口   | GET  | `/v3/marketing/paygiftactivity/activities/{activity_id}`                  | [4012487971](https://pay.weixin.qq.com/doc/v3/merchant/4012487971) |
| 3 | 获取活动发券商户号  | GET  | `/v3/marketing/paygiftactivity/activities/{activity_id}/merchants`        | [4012466149](https://pay.weixin.qq.com/doc/v3/merchant/4012466149) |
| 4 | 获取活动指定商品列表 | GET  | `/v3/marketing/paygiftactivity/activities/{activity_id}/goods`            | [4012466448](https://pay.weixin.qq.com/doc/v3/merchant/4012466448) |
| 5 | 终止活动       | POST | `/v3/marketing/paygiftactivity/activities/{activity_id}/terminate`        | [4012466523](https://pay.weixin.qq.com/doc/v3/merchant/4012466523) |
| 6 | 新增活动发券商户号  | POST | `/v3/marketing/paygiftactivity/activities/{activity_id}/merchants/add`    | [4012466671](https://pay.weixin.qq.com/doc/v3/merchant/4012466671) |
| 7 | 获取支付有礼活动列表 | GET  | `/v3/marketing/paygiftactivity/activities`                                | [4012489126](https://pay.weixin.qq.com/doc/v3/merchant/4012489126) |
| 8 | 删除活动发券商户号  | POST | `/v3/marketing/paygiftactivity/activities/{activity_id}/merchants/delete` | [4012466787](https://pay.weixin.qq.com/doc/v3/merchant/4012466787) |
| 9 | 图片上传（营销专用） | POST | `/v3/marketing/favor/media/image-upload`                                  | [4012557248](https://pay.weixin.qq.com/doc/v3/merchant/4012557248) |

#### 22. `io.github.timbersea.pay.marketing.smartcircle` → `WeChatPaySmartCircleService`（智慧商圈）

文档条目 7 个，服务端接口 4 个。

| # | 接口           | 方法   | 路径                                                       | 文档                                                                 |
|---|--------------|------|----------------------------------------------------------|--------------------------------------------------------------------|
| 1 | 商圈会员积分同步     | POST | `/v3/businesscircle/points/notify`                       | [4012534698](https://pay.weixin.qq.com/doc/v3/merchant/4012534698) |
| 2 | 商圈会员积分服务授权查询 | GET  | `/v3/businesscircle/user-authorizations/{openid}`        | [4012534848](https://pay.weixin.qq.com/doc/v3/merchant/4012534848) |
| 3 | 商圈会员待积分状态查询  | GET  | `/v3/businesscircle/users/{openid}/points/commit_status` | [4012534994](https://pay.weixin.qq.com/doc/v3/merchant/4012534994) |
| 4 | 商圈会员停车状态同步   | POST | `/v3/businesscircle/parkings`                            | [4012535502](https://pay.weixin.qq.com/doc/v3/merchant/4012535502) |

不生成方法：商圈会员积分服务授权结果通知、商圈会员场内支付结果通知、商圈会员场内退款结果通知

#### 23. `io.github.timbersea.pay.marketing.staff` → `WeChatPayServiceStaffService`（支付即服务）

文档条目 4 个，服务端接口 4 个。

| # | 接口     | 方法    | 路径                                        | 文档                                                                 |
|---|--------|-------|-------------------------------------------|--------------------------------------------------------------------|
| 1 | 服务人员查询 | GET   | `/v3/smartguide/guides`                   | [4012535123](https://pay.weixin.qq.com/doc/v3/merchant/4012535123) |
| 2 | 服务人员注册 | POST  | `/v3/smartguide/guides`                   | [4012535138](https://pay.weixin.qq.com/doc/v3/merchant/4012535138) |
| 3 | 服务人员更新 | PATCH | `/v3/smartguide/guides/{guide_id}`        | [4012535160](https://pay.weixin.qq.com/doc/v3/merchant/4012535160) |
| 4 | 服务人员分配 | POST  | `/v3/smartguide/guides/{guide_id}/assign` | [4012535161](https://pay.weixin.qq.com/doc/v3/merchant/4012535161) |

### 交易支持产品

#### 24. `io.github.timbersea.pay.trade.complaint` → `WeChatPayComplaintService`（消费者投诉 2.0）

文档条目 14 个，服务端接口 13 个。

| #  | 接口           | 方法     | 路径                                                                             | 文档                                                                 |
|----|--------------|--------|--------------------------------------------------------------------------------|--------------------------------------------------------------------|
| 1  | 查询投诉单列表      | GET    | `/v3/merchant-service/complaints-v2`                                           | [4012533431](https://pay.weixin.qq.com/doc/v3/merchant/4012533431) |
| 2  | 查询投诉单详情      | GET    | `/v3/merchant-service/complaints-v2/{complaint_id}`                            | [4012533436](https://pay.weixin.qq.com/doc/v3/merchant/4012533436) |
| 3  | 查询投诉单协商历史    | GET    | `/v3/merchant-service/complaints-v2/{complaint_id}/negotiation-historys`       | [4012533439](https://pay.weixin.qq.com/doc/v3/merchant/4012533439) |
| 4  | 创建投诉通知回调地址   | POST   | `/v3/merchant-service/complaint-notifications`                                 | [4012458679](https://pay.weixin.qq.com/doc/v3/merchant/4012458679) |
| 5  | 查询投诉通知回调地址   | GET    | `/v3/merchant-service/complaint-notifications`                                 | [4012459014](https://pay.weixin.qq.com/doc/v3/merchant/4012459014) |
| 6  | 更新投诉通知回调地址   | PUT    | `/v3/merchant-service/complaint-notifications`                                 | [4012459282](https://pay.weixin.qq.com/doc/v3/merchant/4012459282) |
| 7  | 删除投诉通知回调地址   | DELETE | `/v3/merchant-service/complaint-notifications`                                 | [4012460452](https://pay.weixin.qq.com/doc/v3/merchant/4012460452) |
| 8  | 回复用户         | POST   | `/v3/merchant-service/complaints-v2/{complaint_id}/response`                   | [4012467254](https://pay.weixin.qq.com/doc/v3/merchant/4012467254) |
| 9  | 反馈处理完成       | POST   | `/v3/merchant-service/complaints-v2/{complaint_id}/complete`                   | [4012467255](https://pay.weixin.qq.com/doc/v3/merchant/4012467255) |
| 10 | 更新退款审批结果     | POST   | `/v3/merchant-service/complaints-v2/{complaint_id}/update-refund-progress`     | [4012467256](https://pay.weixin.qq.com/doc/v3/merchant/4012467256) |
| 11 | 回复需要即时服务的投诉单 | POST   | `/v3/merchant-service/complaints-v2/{complaint_id}/response-immediate-service` | [4017151596](https://pay.weixin.qq.com/doc/v3/merchant/4017151596) |
| 12 | 图片上传接口       | POST   | `/v3/merchant-service/images/upload`                                           | [4012467250](https://pay.weixin.qq.com/doc/v3/merchant/4012467250) |
| 13 | 图片请求接口       | GET    | `/v3/merchant-service/images/{media_id}`                                       | [4012467251](https://pay.weixin.qq.com/doc/v3/merchant/4012467251) |

不生成方法：投诉通知回调

### 安全工具

#### 25. `io.github.timbersea.pay.security` → `WeChatPayCertificateService`（平台证书）

文档条目 1 个，服务端接口 1 个。

| # | 接口     | 方法  | 路径                 | 文档                                                                 |
|---|--------|-----|--------------------|--------------------------------------------------------------------|
| 1 | 下载平台证书 | GET | `/v3/certificates` | [4012551764](https://pay.weixin.qq.com/doc/v3/merchant/4012551764) |

## 四、未纳入范围

- **付款码支付（V2）、刷脸支付、现金红包（V2）、清关报关（V2）**：导航中为 V2 单页文档，没有 API 列表，不生成。
- **医保一码付**：没有独立 API 列表，复用医保支付与退款接口，不单独建文件。
- **小程序发券插件、H5 发券**：页面已下线（302 → 404），跳过。
- **微信支付公钥**：只有「商户签名验签／加解密测试」工具页和「回调接口」说明，没有业务接口，跳过。
- **客户端调起与回调通知**：不生成 Retrofit 方法；回调后续按需生成验签 + AES-GCM 解密工具与通知模型。

## 五、待确认

1. 退款（3 个）、账单（3 个）在 10 个支付产品接口里完全重复，是否抽到 `io.github.timbersea.pay.payment.common`，由各支付接口继承？—— *
   *已确认：抽出并继承。**
2. 是否本轮一并实现 APIv3 鉴权内核（商户私钥 RSA 签名、平台证书 / 微信支付公钥验签、回调 AES-GCM 解密）？—— **已确认：本轮实现。
   **
3. 方法命名是否沿用现有「动词 + 名词」驼峰风格（如 `jsapiPrepay`、`queryOrderByOutTradeNo`、`closeOrder`）？—— **已确认：沿用。**
4. AI 支付 x402 使用独立域名 `aipay.wxpapp.weixin.qq.com` 和 `SKILLHUB-SHA256-RSA2048` 认证，是否单独走一套客户端配置？——
   **已确认：独立配置与客户端。**

## 六、生成结果

代码由 `script/wechat_pay_codegen.py` 依据 `script/pay_api_catalog.csv` 与官方 markdown 自动生成，可重复执行覆盖。

- 接口文件 25 个，方法 128 个（继承去重后），嵌套 Req/Resp 模型若干。
- 契约测试 25 个文件、128 个用例（离线校验方法名/HTTP 方法/路径）；真实请求测试 25 个文件、128 个用例（读环境变量里的商户证书，未配置凭证自动
  skip）；`io.github.timbersea.pay.core` 17 个内核用例。`mvn -pl wechat-pay test` 共 273 个用例，无凭证时 128 个跳过。

### 内核（`io.github.timbersea.pay.core`）

`wechat-pay` 不依赖 `wechat-sdk`（原 `wechat-core`），只依赖 retrofit、converter-jackson、okhttp、jackson-databind，可单独打包使用。

| 类                                           | 职责                                                      |
|---------------------------------------------|---------------------------------------------------------|
| `WeChatPayConfig`                           | 商户号、证书序列号、私钥、APIv3 密钥、平台证书/公钥、域名                        |
| `WeChatPayClient`                           | 组装 Retrofit，注入签名与应答校验拦截器                                |
| `WeChatPaySigner`                           | Authorization 头签名、应答/回调验签                               |
| `WeChatPayAuthInterceptor`                  | 逐请求追加 `WECHATPAY2-SHA256-RSA2048` 头                     |
| `WeChatPayResponseInterceptor`              | 应答验签，非 2xx 的 `{code,message}` 转 `WeChatPayApiException` |
| `WeChatPayApiException`                     | 支付专用异常：httpCode、字符串业务码 code、url、请求/响应原文                 |
| `SyncCallAdapterFactory`                    | 同步直连适配器，接口方法直接返回实体而非 `Call<T>`                          |
| `WeChatPayAesGcm`                           | 回调与证书下载的 AEAD_AES_256_GCM 解密                            |
| `WeChatPayConverterFactory`                 | 空 body（204 关单）与 `Void` 返回处理                             |
| `PemUtils`                                  | 私钥 / 证书 / 公钥 PEM 解析                                     |
| `WeChatPayX402Config`、`WeChatPayX402Client` | AI 支付独立域名与 SKILLHUB 签名                                  |

### 使用示例

```java
WeChatPayConfig config = WeChatPayConfig.create()
  .mchId("1900000001")
  .serialNo("5157F09EFDC096DE15EBE81A47057A7232F1B8E1")
  .privateKeyPem(PemUtils.readFile("apiclient_key.pem"))
  .apiV3Key("01234567890123456789012345678901")
  .publicKeyId("PUB_KEY_ID_0000000000000000000000000000000000")
  .publicKeyPem(PemUtils.readFile("pub_key.pem"));

WeChatPayClient client = WeChatPayClient.create(config);
WeChatPayJsapiService jsapi = client.create(WeChatPayJsapiService.class);

JsapiPrepayResp resp = jsapi.jsapiPrepay(req);
```


