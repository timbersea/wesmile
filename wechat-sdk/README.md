# wechat-sdk

微信服务端 SDK：公共核心 + 各平台接口声明，按包名区分：

| 包 | 平台 | 文档 |
| --- | --- | --- |
| `io.github.timbersea.core` | 客户端、token、异常、日志 | - |
| `io.github.timbersea.official.account` | 公众号（订阅号） | https://developers.weixin.qq.com/doc/subscription/api/ |
| `io.github.timbersea.service.accounts` | 服务号 | https://developers.weixin.qq.com/doc/service/api/qrcode/qrcodejump/api_qrcodejumpget.html |
| `io.github.timbersea.miniapp` | 小程序 | - |
| `io.github.timbersea.open.platform` | 开放平台（第三方平台） | https://developers.weixin.qq.com/doc/oplatform/openApi/ |
| `io.github.timbersea.channels` | 视频号 | - |
| `io.github.timbersea.channels.shop` | 微信小店 | https://developers.weixin.qq.com/doc/store/shop/ |
| `io.github.timbersea.conversation.ai` | 对话开放平台（智能对话） | - |

微信支付 APIv3 是另一套认证与加密体系，在独立的 `wechat-pay` 模块里。