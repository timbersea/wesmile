#  微信开发 Java SDK
基于微信开放文档的微信服务端JavaSDK，包含微信支付，公众号，服务号，小程序，开放平台，视频号，微信小店，对话开放平台等全场景。
基于retrofit动态代理封装，简单易用，对spring/非spring环境使用友好，access token管理自动化,过期，失效等场景自动修复，支持token
的外部存储，如redis,mysql等
# wesmile

微信全平台服务端 SDK。用「接口声明 + 动态代理」的方式调用微信官方 HTTP 接口，调用方只关心三件事：**方法、参数、返回体**，不写
URL、不拼 query、不手动换 access_token。

项目起点是 2019 年基于 JDK 动态代理自研的一套「类 MyBatis Mapper」的 SDK；后来发现 Retrofit 已经把这件事做得更完整，于是整体换成
**Retrofit + OkHttp + Jackson** 作为底层，`wechat-sdk` 里的公共核心 `io.github.timbersea.core` 负责 access_token 生命周期与请求治理，其余包只放接口声明与
Req/Resp 实体。随着 AI 编码能力成熟，原本「照着官方文档手抄接口」的重复劳动改由脚本自动完成，五套文档共生成 913 个接口方法（另加
21 个手写方法）。

仓库只拆成 **6 个 Maven 模块**：请求方式相同的平台（公众号 / 服务号 / 小程序 / 开放平台 / 视频号 / 微信小店 / 对话开放平台）合在同一个
`wechat-sdk` jar 里、按包名区分，不再一个平台一个模块；只有认证与加密体系完全不同的微信支付留在独立的 `wechat-pay`。
Spring 集成是 `wechat-spring`，再往上对应两个 Spring Boot Starter：`wechat-sdk-spring-boot-starter`（非支付能力）和
`wechat-pay-spring-boot-starter`（微信支付），外加一个只做测试报告聚合的 `wechat-report`（不发布）。

---

## 一、使用说明

### 1. Spring / Spring Boot 集成

`wechat-spring` 是照 mybatis-spring 的思路写的：**接口声明不动，容器里多出一批代理 bean**。
扫描到的每个接口都会被注册成 `WeChatServiceFactoryBean`，`getObject()` 返回 `weChat.createService(接口)` 的 Retrofit 代理，
所以业务代码注入接口即可，既不用自己 `new WeChat`，也不用关心 Retrofit。

按引入成本从低到高分三段：**① 引 starter**（Boot 工程，配置即可，推荐）、**② 纯 Spring**（不引 Boot，自己注册扫描）、
**③ 全量配置示例**（8 个功能模块的全部可配项，当字典查）。

**① Spring Boot Starter**

按 SDK 与支付拆成两个 starter，按需引入，互不牵连：

- `wechat-sdk-spring-boot-starter`：带进 `wechat-sdk` + `wechat-spring` 与 7 个非支付模块（公众号 / 服务号 / 小程序 / 开放平台 / 视频号 / 微信小店 / 对话开放平台）的自动配置，**不会带进 `wechat-pay`**；
- `wechat-pay-spring-boot-starter`：带进 `wechat-pay` + `wechat-spring` 与微信支付自动配置，只用支付时只引它一个。

两个 starter 均支持 **Spring Boot 2.7.x – 4.0.x**（实测 2.3.1 / 2.5.15 / 2.7.14 / 3.3.5 / 3.5.7 / 4.0.1），
同一个 jar 同时带 `spring.factories` 与 `AutoConfiguration.imports`，Boot 3 / 4 工程不需要换依赖、也不需要额外适配。

配置写在 `application.yml`，**哪个模块配了 `app-id`（支付是 `mch-id`）就装配哪个模块**。最小示例（公众号 + 支付，两个 starter 都引）：

```xml
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-sdk-spring-boot-starter</artifactId>
  <version>2.0.1</version>
</dependency>
<!-- 不用微信支付就不引这个 -->
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-pay-spring-boot-starter</artifactId>
  <version>2.0.1</version>
</dependency>
```

```yaml
wechat:
  official-account:
    app-id: your-appid
    app-secret: your-secret
  pay:
    mch-id: "1900000001"
    serial-no: "5157F09EFDC096DE15EBE81A47057A7232F1B8E1"
    api-v3-key: "0123456789abcdef0123456789abcdef"
    private-key-path: /etc/wechat/apiclient_key.pem
    public-key-id: PUB_KEY_ID_0123456789
    public-key-path: /etc/wechat/pub_key.pem
```

两个 starter 共 8 个功能模块的配置前缀、bean 名与默认扫描包：

| 所属 starter | 功能模块 | 配置前缀 | 客户端 bean | 接口 bean 前缀 | 默认扫描包 | 官方文档 |
| --- | --- | --- | --- | --- | --- | --- |
| `wechat-sdk-spring-boot-starter` | 公众号（订阅号） | `wechat.official-account` | `weChatOfficialAccount` | `oa` | `io.github.timbersea.official.account` | https://developers.weixin.qq.com/doc/subscription/api/ |
| `wechat-sdk-spring-boot-starter` | 服务号 | `wechat.service-accounts` | `weChatServiceAccounts` | `sa` | `io.github.timbersea.service.accounts` | https://developers.weixin.qq.com/doc/service/api/qrcode/qrcodejump/api_qrcodejumpget.html |
| `wechat-sdk-spring-boot-starter` | 小程序 | `wechat.miniapp` | `weChatMiniProgram` | `mp` | `io.github.timbersea.miniapp` | - |
| `wechat-sdk-spring-boot-starter` | 开放平台 | `wechat.open-platform` | `weChatOpenPlatform` | `open` | `io.github.timbersea.open.platform` | https://developers.weixin.qq.com/doc/oplatform/openApi/ |
| `wechat-sdk-spring-boot-starter` | 视频号 | `wechat.channels` | `weChatChannels` | `ch` | `io.github.timbersea.channels`（排除 `…channels.shop`） | - |
| `wechat-sdk-spring-boot-starter` | 微信小店 | `wechat.channels-shop` | `weChatChannelsShop` | `shop` | `io.github.timbersea.channels.shop` | https://developers.weixin.qq.com/doc/store/shop/ |
| `wechat-sdk-spring-boot-starter` | 对话开放平台 | `wechat.conversation-ai` | `weChatConversationAi` | `ai` | `io.github.timbersea.conversation.ai` | - |
| `wechat-pay-spring-boot-starter` | 微信支付 | `wechat.pay` | `weChatPayClient` | `pay` | `io.github.timbersea.pay` | - |

生效条件：配了 `<前缀>.app-id`（支付是 `wechat.pay.mch-id`），否则整块自动配置退让，不会因为少配一个模块就启动失败
（`@ConditionalOnClass` 检查的 SDK 类已随对应 starter 带进来）。另外三个可选属性：`<前缀>.base-packages` 覆盖扫描包、
`<前缀>.client-ref` 指定自己定义的客户端 bean、`<前缀>.api-host` 换接口域名。

视频号与小店是父子包，所以 `wechat.channels` 自动配置扫描时显式排除了 `io.github.timbersea.channels.shop`，两段配置可以同时存在。

非 starter 的 Spring 工程要自己控制某个模块不参与扫描，用 `@WeChatScan(excludePackages = "io.github.timbersea.channels.shop")`。

**业务代码里怎么用**

starter 装配完之后，容器里既有接口代理 bean（`oaWeChatUserService` 这类），也有客户端 bean（`weChatOfficialAccount` 这类）。
各模块的接口是**不同包里的独立类型**（`official.account.WeChatUserService` 与 `service.accounts.WeChatUserService` 是两个类），
按类型注入即可；但 7 个模块的客户端都是 `WeChat` 这同一个类型，**同时开了多个模块时必须用 `@Qualifier` 指定 bean 名**：

```java
import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WechatApiException;
import io.github.timbersea.official.account.WeChatBaseService;
import io.github.timbersea.official.account.WeChatUserService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class FanService {

    /** 公众号接口代理（bean 名 oaWeChatUserService），调用方式和本地方法一样 */
    private final WeChatUserService userService;

    /** 客户端本身：要调扫描包之外的接口，或运行时 createService 时用 */
    private final WeChat weChatOfficialAccount;

    public FanService(WeChatUserService userService,
                      @Qualifier("weChatOfficialAccount") WeChat weChatOfficialAccount) {
        this.userService = userService;
        this.weChatOfficialAccount = weChatOfficialAccount;
    }

    /** 单个用户的关注状态：不写 URL、不拼 query、不换 token */
    public boolean isSubscribed(String openid) {
        WeChatUserService.WeChatUserInfoResp info = userService.userInfo(openid, "zh_CN");
        return info.getSubscribe() != null && info.getSubscribe() == 1;
    }

    /** 拉一页关注者 openid */
    public List<String> firstPageOpenids() {
        WeChatUserService.WeChatGetFansResp resp = userService.getFans(null);
        if (resp.getData() == null || resp.getData().getOpenid() == null) {
            return Collections.emptyList();
        }
        return resp.getData().getOpenid();
    }

    /** 需要换包或临时取接口时，也能直接拿客户端创建 */
    public WeChatBaseService baseService() {
        return weChatOfficialAccount.createService(WeChatBaseService.class);
    }
}
```

`errcode != 0` 的响应不会当成正常对象返回，而是抛 `WechatApiException`（`40001` 已被拦截器自动换 token 重试过），
按业务需要 catch 一次：

```java
try {
    userService.userInfo(openid, "zh_CN");
} catch (WechatApiException e) {
    log.warn("微信接口失败 errcode={} errmsg={} url={}", e.getErrcode(), e.getErrmsg(), e.getUrl());
}
```

**② 纯 Spring（不引 Boot）**

依赖：`wechat-spring`（`wechat-sdk` / `wechat-pay` 在它里面都是 optional，需要自己显式声明）+ 对应的 SDK 模块，例如：

```xml
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-spring</artifactId>
  <version>2.0.1</version>
</dependency>
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-sdk</artifactId>
  <version>2.0.1</version>
</dependency>
<!-- 用到 @WeChatPayScan 时再加 wechat-pay -->
```

```java
@Configuration
@WeChatScan(basePackages = "io.github.timbersea.official.account", beanNamePrefix = "oa")
public class WeChatConfig {
    @Bean
    public WeChatFactoryBean weChat() {
        WeChatFactoryBean factoryBean = new WeChatFactoryBean();
        factoryBean.setAppId("your-appid");
        factoryBean.setAppSecret("your-secret");
        return factoryBean;
    }
}
```

XML 工程等价写法（自定义命名空间，schema 在 jar 里自带）：

```xml
<bean id="weChat" class="io.github.timbersea.spring.wechat.WeChatFactoryBean">
  <property name="appId" value="${wechat.app-id}"/>
  <property name="appSecret" value="${wechat.app-secret}"/>
</bean>
<wechat:scan base-package="io.github.timbersea.official.account" we-chat-ref="weChat" bean-name-prefix="oa"/>
```

也可以完全不用注解，注册一个 `WeChatScannerConfigurer`（`basePackage` / `weChatRef` / `beanNamePrefix` / `excludePackages` /
`lazyInitialization` / `nameGenerator` 都是普通 property）。

命名要点：默认 bean 名是「首字母小写简单类名」，而 `WeChatAiService`、`WeChatUserService` 这类名字在多个模块里重复，
同时扫描两个模块必须加 `beanNamePrefix`（得到 `oaWeChatUserService`、`saWeChatUserService`），
或用 `nameGenerator = FullyQualifiedWeChatBeanNameGenerator.class` 直接以全限定名作 bean 名。
不加前缀又撞名时，容器启动阶段就会报 `conflicts with existing, non-compatible bean definition`，不会拖到运行时。

**③ 全量配置示例（8 个功能模块全开）**

依赖按需引入：`wechat-sdk-spring-boot-starter` 负责 7 个 SDK 平台的自动配置，**不用微信支付就只引它一个**；用到支付时再加 `wechat-pay-spring-boot-starter`，两个 starter 可以同时使用：

```xml
<!-- 7 个 SDK 平台（公众号 / 服务号 / 小程序 / 开放平台 / 视频号 / 微信小店 / 对话开放平台） -->
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-sdk-spring-boot-starter</artifactId>
  <version>2.0.1</version>
</dependency>
<!-- 仅在用到微信支付时引入 -->
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-pay-spring-boot-starter</artifactId>
  <version>2.0.1</version>
</dependency>
```

下面按所属 starter 分成两段，列出 `application.yml` 里 8 个功能模块的全部可配项（注释里标了默认值，用不到的整段或整行删掉即可）。两段同时使用时，合并到同一个 `wechat:` 根节点下即可。

**`wechat-sdk-spring-boot-starter`（7 个 SDK 平台）**

```yaml
wechat:
  # 公众号
  official-account:
    app-id: wx0000000000000001
    app-secret: 00000000000000000000000000000001
    api-host: https://api.weixin.qq.com          # 可选，默认就是这个
    enable-log: true                             # 可选，默认 true，逐条打印请求/响应
    base-packages: io.github.timbersea.official.account     # 可选，默认就是这个包
    client-ref: weChatOfficialAccount            # 可选，改用自定义的 WeChat bean 时填 bean 名

  # 服务号（和公众号不是同一套凭证，别混用）
  service-accounts:
    app-id: wx0000000000000002
    app-secret: 00000000000000000000000000000002
    api-host: https://api.weixin.qq.com
    enable-log: true
    base-packages: io.github.timbersea.service.accounts
    client-ref: weChatServiceAccounts

  # 小程序
  miniapp:
    app-id: wx0000000000000003
    app-secret: 00000000000000000000000000000003
    api-host: https://api.weixin.qq.com
    enable-log: true
    base-packages: io.github.timbersea.miniapp
    client-ref: weChatMiniProgram

  # 开放平台（第三方平台）：app-id/app-secret 填的是 component_appid / component_appsecret
  open-platform:
    app-id: wx0000000000000004
    app-secret: 00000000000000000000000000000004
    api-host: https://api.weixin.qq.com
    enable-log: true
    base-packages: io.github.timbersea.open.platform
    client-ref: weChatOpenPlatform

  # 视频号（自动排除 io.github.timbersea.channels.shop，和小店可同时配置）
  channels:
    app-id: wx0000000000000005
    app-secret: 00000000000000000000000000000005
    api-host: https://api.weixin.qq.com
    enable-log: true
    base-packages: io.github.timbersea.channels
    client-ref: weChatChannels

  # 微信小店
  channels-shop:
    app-id: wx0000000000000006
    app-secret: 00000000000000000000000000000006
    api-host: https://api.weixin.qq.com
    enable-log: true
    base-packages: io.github.timbersea.channels.shop
    client-ref: weChatChannelsShop

  # 对话开放平台：域名与其他模块不同，鉴权走 header 签名（接口方法上显式传 HeaderMap）
  conversation-ai:
    app-id: your-bot-appid
    app-secret: your-bot-token
    api-host: https://openaiapi.weixin.qq.com/
    enable-log: true
    base-packages: io.github.timbersea.conversation.ai
    client-ref: weChatConversationAi
```

**`wechat-pay-spring-boot-starter`（微信支付 APIv3）**

```yaml
wechat:
  # 微信支付 APIv3：没有 app-id，靠 mch-id 触发
  pay:
    mch-id: "1900000001"
    serial-no: "5157F09EFDC096DE15EBE81A47057A7232F1B8E1"
    api-v3-key: "0123456789abcdef0123456789abcdef"   # 必须 32 位
    private-key-path: /etc/wechat/apiclient_key.pem  # 与 private-key（PEM 内容）二选一
    public-key-id: PUB_KEY_ID_0123456789             # 微信支付公钥模式
    public-key-path: /etc/wechat/pub_key.pem         # 与 public-key（PEM 内容）二选一
    platform-certificates:                           # 平台证书，本地有多个就都列上
      - /etc/wechat/wechatpay_1700000000.pem
    base-url: https://api.mch.weixin.qq.com          # 可选，默认就是这个
    verify-signature: true                           # 可选，是否校验应答签名
    strict-verify: true                              # 可选，校验失败是抛异常还是只告警
    base-packages: io.github.timbersea.pay                      # 可选，默认就是这个包
    client-ref: weChatPayClient                      # 可选，改用自定义的支付客户端 bean
```

几点注意：

* **条件装配看的是 `app-id` / `mch-id`**：某一段只写了 `api-host` 之类而没有 id，该模块整块自动配置直接退让，不会报错，也不会生成接口 bean。
* 微信支付的私钥/公钥既可以写 PEM 内容（`private-key: |` / `public-key: |` 多行）代替文件路径（`private-key-path` / `public-key-path`），容器化时更推荐挂载文件 + `*-path`；`platform-certificates` 只接受文件路径列表。
* 8 个功能模块的接口 bean 名一律带前缀（`oa` / `sa` / `mp` / `open` / `ch` / `shop` / `ai` / `pay`），所以 `WeChatUserService` 这种重名接口可以同时注入 `oaWeChatUserService` 和 `saWeChatUserService`；客户端 bean 分别是 `weChatOfficialAccount`、`weChatServiceAccounts`……按需 `@Qualifier` 取。
* 对话开放平台是 header 签名鉴权（`X-APPID` / `X-OPENAI-TOKEN` / `sign`），接口方法上要显式传 `HeaderMap`；如果不想让它走 `access_token` 拦截器，参考「一.6 换域名 / 非 access_token 鉴权的接口」自行组装 Retrofit。

---

### 2. 初始化

```java
import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.InMemoryWxTokenStorage;

// 最简：默认域名 https://api.weixin.qq.com + 内存 token 存储
WeChat weChat = new WeChat(appid, appSecret);

// 等价写法：先构造，再 init
WeChat weChat2 = new WeChat();
weChat2.init(appid, appSecret);

// 自定义域名 / token 存储（多实例共享 token 时换成 Redis 实现，见下）
WeChat custom = new WeChat(appid, appSecret, "https://api.weixin.qq.com",
        new InMemoryWxTokenStorage());
```

`apiHost` 同时作用于**业务接口请求**和**换发 access_token 的请求**：拦截器用同一个 host 拼 `cgi-bin/token`，
走代理或自建网关时不会出现“接口走了自定义域名、换 token 又回落到 api.weixin.qq.com”的错配。

`access_token` 不用自己管：拦截器首次调用时自动换取并缓存，过期或返回 `40001` 时自动重取重试。多实例部署时实现
`WeChatTokenStorage` 接口把 token 放 Redis，可避免各实例频繁换发触发频控。

#### 自定义 access_token 存储

`WeChatTokenStorage` 只有三个方法，语义很窄：

| 方法 | 何时被调用 | 约定 |
| --- | --- | --- |
| `String getToken()` | 每次请求前 | 没有有效 token 就返回 `null`，SDK 会去换发 |
| `void saveToken(String token, long expireSeconds)` | 换到新 token 后 | `expireSeconds` 是微信返回的原始 `expires_in`（7200），**安全余量由实现自己扣**，`InMemoryWxTokenStorage` 扣 60s |
| `void clearToken()` | 收到 `40001` 时 | 清缓存，拦截器随即重换并重放当次请求（最多 3 次） |

Redis 实现（`spring-data-redis` 只是示例依赖，SDK 本身不依赖它）：

```java
public class RedisTokenStorage implements WeChatTokenStorage {

    /** 比微信的 expires_in 提前 60s 过期，避免在临界点上拿到刚失效的 token */
    private static final long SAFE_SECONDS = 60L;

    private final StringRedisTemplate redis;
    private final String key;

    public RedisTokenStorage(StringRedisTemplate redis, String appId) {
        this.redis = redis;
        this.key = "wechat:token:" + appId;
    }

    @Override
    public String getToken() {
        return redis.opsForValue().get(key);
    }

    @Override
    public void saveToken(String token, long expireSeconds) {
        long ttl = Math.max(expireSeconds - SAFE_SECONDS, 60L);
        redis.opsForValue().set(key, token, ttl, TimeUnit.SECONDS);
    }

    @Override
    public void clearToken() {
        redis.delete(key);
    }
}
```

纯 SDK 用法（构造器第 4 个参数就是存储实现）：

```java
WeChat weChat = new WeChat(appId, appSecret, null, new RedisTokenStorage(redis, appId), true);
// 或：new WeChat().init(appId, appSecret, null, new RedisTokenStorage(redis, appId));
```

Spring Boot 工程不用改任何 `wechat.*` 配置，容器里存在 `WeChatTokenStorage` 类型的 bean 就会注入给已启用的模块（见「一.1」）：

```java
@Bean
public WeChatTokenStorage weChatTokenStorage(StringRedisTemplate redis) {
    return new RedisTokenStorage(redis, "wx0000000000000001");
}
```

⚠️ 注意这个接口**不带 appid**，starter 又是把**同一个 storage bean 注入给所有启用的模块**。只开一个功能模块时随便用；
同时开公众号 + 服务号 + 小程序这类多套凭证时，一个固定 key 会互相覆盖 token——这种场景请改用「一.1 ② 纯 Spring」的方式，
每个 appid 各建一个 `WeChat`（各自带 `RedisTokenStorage(redis, 该 appId)`），而不是全局替换这一个 bean。

### 3. 调用查询类接口（POST + 条件体）

微信的「查询」接口大多不是 GET，而是 POST + JSON body（datacube 系列就是典型），请求体用内部 `XxxReq`：

```java
WeChatDataCubeService api = weChat.createService(WeChatDataCubeService.class);

WeChatDataCubeService.WeChatGetusersummaryReq req = new WeChatDataCubeService.WeChatGetusersummaryReq();
req.setBeginDate("2024-01-01");
req.setEndDate("2024-01-07");          // Java 侧 camelCase，序列化自动转 begin_date

WeChatDataCubeService.WeChatGetusersummaryResp resp = api.getusersummary(req);
if (resp.getList() != null) {
    resp.getList().forEach(item ->
            System.out.println(item.getRefDate() + " -> " + item.getNewUser()));
}
```

少数接口是 GET + query 参数（或干脆无参），例如查 API 域名 IP：

```java
WeChatBaseService base = weChat.createService(WeChatBaseService.class);
WeChatBaseService.WeChatGetApiDomainIpResp ipResp = base.getApiDomainIp();
```

### 4. 调用写入类接口（POST + JSON body）

```java
WeChatShopOrderService api = weChat.createService(WeChatShopOrderService.class);

WeChatShopOrderService.WeChatGetorderReq req = new WeChatShopOrderService.WeChatGetorderReq();
req.setOrderId("3705xxxxxx");

WeChatShopOrderService.WeChatGetorderResp resp = api.getorder(req);
```

方法签名里看不到 `access_token`，它由拦截器统一注入；只有换 token 的接口（`WeChatBaseService#getAccessToken`）会显式收
`appid/secret/grant_type`。

### 5. 上传与下载

- 上传类接口标注 `@Multipart`，文件参数是 `MultipartBody.Part`：

```java
MultipartBody.Part part = MultipartBody.Part.createFormData(
  "media", "demo.png",
  RequestBody.create(new File("demo.png"), MediaType.parse("image/png")));
```

- 下载类接口直接返回 `okhttp3.ResponseBody`，自己 `bytes()` 或 `byteStream()` 落盘。

### 6. 换域名 / 非 access_token 鉴权的接口

`WeChat` 支持指定 host。像微信对话开放平台（`https://openaiapi.weixin.qq.com`）这种 **header 签名鉴权**的接口，为避免
`access_token` 拦截器干扰，直接自建 Retrofit 即可（可参考 `wechat-sdk` 测试源码里 `io.github.timbersea.conversation.ai` 的测试基类）：

```java
Retrofit retrofit = new Retrofit.Builder()
  .baseUrl("https://openaiapi.weixin.qq.com/")
  .client(new OkHttpClient())
  .addConverterFactory(WeChatResponseConverterFactory.wrap(JacksonConverterFactory.create()))
  .addCallAdapterFactory(DirectCallAdapterFactory.create())
  .build();

WeChatConversationTokenService api = retrofit.create(WeChatConversationTokenService.class);
Map<String, String> headers = new LinkedHashMap<>();
headers.put("X-APPID", appid);
headers.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
headers.put("nonce", "abcdefghijklmn");
headers.put("sign", sign);                  // md5(Token + timestamp + nonce + md5(body))
api.getAccessToken(headers, req);
```

### 7. 打开调试日志

SDK 用 SLF4J 输出，日志器名 `io.github.timbersea.core.WechatCallLogger`，默认只在 DEBUG 生效。加一段 logback 配置即可看到完整请求/响应：

```xml

<logger name="io.github.timbersea.core.WechatCallLogger" level="DEBUG"/>
```

输出内容（节选，实际格式以 `WechatCallLogger` 为准）：

```
微信接口调用完成 GET -> httpCode=200
  interfaceMethod: WeChatDataCubeService#getupstreammsgdist
  url: https://api.weixin.qq.com/datacube/getupstreammsgdist?access_token=xxx
  requestBody: {"begin_date":"2024-01-01","end_date":"2024-01-02"}
  responseBody: {"list":[{"ref_date":"2024-01-01","count_interval":1,"msg_user":246}]}
```

- `url` 是**拦截器执行后真正发出去的地址**，query string（含 `access_token`）都在里面
- `interfaceMethod` 取自调用对象的 `requestFactory.method`，形如 `接口类#方法名`
- 文件类请求体只描述 `name / fileName / type / size (文件，内容不打印)`，不打印字节流
- 单个 body 超过 4000 字符会截断，避免刷屏

### 8. 异常处理

所有失败都收敛成 `WechatApiException`，异常本身不设 message，`errcode / errmsg / url / requestBody / responseBody`
全部由 `toString()` 带出，直接打日志即可定位：

```java
try {
    api.getorder(req);
} catch (WechatApiException e) {
    // WechatApiException{errcode=40013, errmsg='invalid appid', url='...', requestBody='...', responseBody='...'}
    log.warn("微信接口调用失败: {}", e.toString());
}
```

`errcode` 的含义与处理建议见 [六、错误码](#六错误码)，全量对照表见 [
`docs/wechat-error-codes.md`](docs/wechat-error-codes.md)。

### 9. 微信支付（APIv3）

`wechat-pay` 用独立入口初始化，接口代理拿到后直接调用，签名、应答验签、错误码转换都在拦截器里完成：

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

WeChatPayJsapiService.JsapiPrepayReq req = new WeChatPayJsapiService.JsapiPrepayReq();
req.setAppid("wx8888888888888888");
req.setMchid("1900000001");
req.setDescription("测试商品");
req.setOutTradeNo("TEST2026113000000001");
req.setNotifyUrl("https://example.com/pay/notify");

WeChatPayJsapiService.JsapiPrepayResp resp = jsapi.jsapiPrepay(req);
```

- 关单等无响应体的接口返回 `Void`，不会因 204 空 body 报解析错误；
- 回调验签用 `new WeChatPaySigner(config).verify(timestamp, nonce, body, signature, serial)`；
- 回调解密用 `WeChatPayAesGcm.decryptToString(config, associatedData, nonce, ciphertext)`；
- 业务失败抛 `WeChatPayApiException`，`getCode()` 是字符串业务码（如 `PARAM_ERROR`），不是公众号体系的整型 `errcode`；
- AI 支付（x402）用 `WeChatPayX402Client.create(WeChatPayX402Config...)`，域名与签名头都与普通支付不同。

### 10. 新增接口的两种方式

1. **跑生成器**（推荐，接口多时）：`python script/wechat_api_codegen.py --profile <档案>`。生成源码全部落在 `wechat-sdk` 模块下，按包区分平台：

   | 档案 | 平台 | 包（都在 `wechat-sdk`） | 官方文档 |
   | --- | --- | --- | --- |
   | `subscription` | 公众号（订阅号） | `io.github.timbersea.official.account` | https://developers.weixin.qq.com/doc/subscription/api/ |
   | `service` | 服务号 | `io.github.timbersea.service.accounts` | https://developers.weixin.qq.com/doc/service/api/qrcode/qrcodejump/api_qrcodejumpget.html |
   | `oplatform` | 开放平台 | `io.github.timbersea.open.platform` | https://developers.weixin.qq.com/doc/oplatform/openApi/ |
   | `shop` | 微信小店 | `io.github.timbersea.channels.shop` | https://developers.weixin.qq.com/doc/store/shop/ |
   | `channels` | 视频号 | `io.github.timbersea.channels` | - |

   微信支付单独一套：`python script/wechat_pay_codegen.py [--offline]`，输出在 `wechat-pay`，改接口清单时同步维护 `script/pay_api_catalog.csv`。

2. **手写**（接口少时）：照现有 `*Service` 的写法，一个分组一个接口文件，方法上用 `@GET/@POST("相对路径")`，请求体用内部
   `XxxReq`，响应体继承内部 `WeChatBaseResp`（`errcode`/`errmsg`），字段加 `@JsonProperty` 即可。

---

## 二、模块功能

| 模块 | 内容 | 覆盖能力 | 规模（接口文件 / 方法） |
| --- | --- | --- | --- |
| `wechat-sdk` | `io.github.timbersea.core` | 客户端、token 管理、错误转换、调试日志，所有平台的底座 | 9 个核心类 |
|  | `io.github.timbersea.official.account` | 订阅号（公众号）服务端接口：基础、素材、草稿/发布、用户、标签、菜单、客服、数据统计、黑名单等 | 26 / 134 |
|  | `io.github.timbersea.service.accounts` | 服务号接口：基础、素材/图片、草稿/发布、用户、标签、菜单、客服账号/消息/会话、模板消息与订阅消息、评论、二维码/短链、发票（抬头/平台/报销/非税）、OCR、AI、接口限额等 | 39 / 196 |
|  | `io.github.timbersea.miniapp` | 小程序：登录态、码生成、内容安全、OCR、消息、支付 V2 | 6 / 15（手写） |
|  | `io.github.timbersea.open.platform` | 开放平台（第三方平台）：component ticket、授权账号、代公众号（`Mp*`）与代小程序调用、云开发（`Cloud*`）、广告（`Ams*`）、注册、模板库等 | 50 / 243（220 个唯一路径） |
|  | `io.github.timbersea.channels` | 视频号：基础、直播、橱窗、留资、直播大屏、罗盘达人版、本地生活 | 14 / 49 |
|  | `io.github.timbersea.channels.shop` | 微信小店：店铺、商品、库存、订单、售后、资金、营销、物流、优选联盟、代发、国补等 | 46 / 291 |
|  | `io.github.timbersea.conversation.ai` | 微信对话开放平台（智能对话）：换 token、机器人导入/发布/进度、对话、异步任务 | 3 / 6（手写） |
| `wechat-pay` | `io.github.timbersea.pay` | 微信支付 APIv3：JSAPI/APP/H5/Native/小程序、合单支付、AI 支付（x402）、医保、分账、商家转账、支付分与停车、代金券/委托营销/支付有礼/智慧商圈/支付即服务、投诉、平台证书，自带签名验签与回调解密内核 | 25 / 128（+10 个内核类） |
| `wechat-spring` | `io.github.timbersea.spring.wechat` | 把各模块接口托管成 Spring bean（对标 mybatis-spring），纯 spring-context 即可，不依赖 Spring Boot；`wechat-sdk` / `wechat-pay` 均为 optional 依赖 | 约 20 个类（含 XML 命名空间） |
| `wechat-sdk-spring-boot-starter` | `io.github.timbersea.spring.boot.autoconfigure` | Spring Boot Starter（非支付能力）：引入即带进 `wechat-sdk` + `wechat-spring` 与 7 个功能模块（公众号 / 服务号 / 小程序 / 开放平台 / 视频号 / 微信小店 / 对话开放平台）的自动配置，按配置前缀逐块开关 | 16 个类 |
| `wechat-pay-spring-boot-starter` | `io.github.timbersea.spring.boot.autoconfigure.pay` | Spring Boot Starter（微信支付）：引入即带进 `wechat-pay` + `wechat-spring` 与支付自动配置（客户端 + 支付接口代理），配了 `wechat.pay.mch-id` 才生效 | 2 个类 |
| `wechat-report` | - | 聚合报告模块（`pom`）：排在最后，汇总全部子模块的测试结果，产出根目录一张总报告 | 无代码 |

测试覆盖：生成模块采用「一方法一测试」，全部直连微信线上接口；`wechat-pay` 额外生成一套真实请求测试（未配置商户证书时自动
skip）；手写的 `miniapp`（5 个）与 `conversation.ai`（6 个）覆盖关键链路。
**缺凭证、或接口以业务错误拒绝（没权限 / 测试数据无效）时用例记为跳过而非失败**，所以默认 `mvn test` 永远是绿的，
细节见「四.3 测试凭证」。

---

## 三、技术实现

### 1. 请求链路

```
业务代码
  └─ WeChat#createService(XxxService.class)        // Retrofit 动态代理生成实现
       └─ DirectCallAdapterFactory                 // 同步执行，直接把响应体返回（不用 Call/Enqueue）
            ├─ WeChatTokenRetryInterceptor         // 注入 access_token、40001 自动换发重试
            ├─ WeChatResponseConverterFactory      // 先校验 errcode，再交 Jackson 反序列化
            └─ WechatCallLogger                    // DEBUG 级别输出请求/响应调试日志
```

### 2. 核心组件（`io.github.timbersea.core`）

| 类                                               | 职责                                                                                                                                                                  |
|-------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `WeChat`                                        | SDK 入口。`init(appid, appSecret)` 或 `init(appid, appSecret, apiHost, tokenStorage)`，`createService(Class<T>)` 拿到接口代理。默认域名 `https://api.weixin.qq.com`，可换成自定义 host     |
| `DirectCallAdapterFactory`                      | 同步调用适配器：调用线程内 `call.execute()`，HTTP 非 2xx 抛异常，成功直接返回实体；本身只做编排，日志交给 `WechatCallLogger`                                                                               |
| `WeChatResponseConverterFactory`                | 响应预检：`errcode != 0` 直接抛 `WechatApiException`，避免把错误当业务数据返回；请求体/字符串转换全部代理给 Jackson                                                                                    |
| `WeChatTokenRetryInterceptor`                   | 统一注入 `access_token`（`/cgi-bin/token` 除外）；换发 token 的地址取初始化时传入的 `apiHost`（默认 `https://api.weixin.qq.com`），遇到 `errcode=40001` 清缓存并重新换发，最多重试 3 次；换发失败抛可读异常而不是拿 null 继续跑 |
| `WeChatTokenStorage` / `InMemoryWxTokenStorage` | token 存储抽象与默认内存实现（带过期时间）；可自行实现 Redis 版本实现多实例共享                                                                                                                      |
| `WechatApiException`                            | 统一异常：`errcode`、`errmsg`、`url`、`requestBody`、`responseBody` 全部带出，排查问题不用再翻日志                                                                                          |
| `WechatCallLogger`                              | 调试日志组装器（单一职责）：DEBUG 时输出**带 query 的最终 URL、请求体、响应体、接口方法名**；文件类 body 只输出「文件名 + 大小 + content-type」这样的可读描述，不打印字节流                                                        |

### 3. 接口代码的生成

`script/wechat_api_codegen.py` 按微信官方文档索引自动生成接口与单测：抓索引 → 抓每个 `.md` 详情 →
解析查询参数/请求体/返回体表格 → 生成嵌套 Req/Resp 内部类 → 生成对应 `@Test`。

- 类注释：`<平台> - <分组>接口` + 官方文档地址 + `@author auto-gen`
- 方法注释：文档标题 + `接口英文名：xxx` + 原文描述，字段注释保留文档里的「必填/非必填」说明
- 字段：Java 侧 camelCase，`@JsonProperty` 映射 snake_case
- 文档 bug 兜底：参数表与「返回示例」冲突时以示例为准（例如 datacube 系列把数组 `list` 标成 `object`
  ）；内部类名带父类前缀，避免同一文件里多个接口的同名字段互相串用
- `script/audit_generated.py` 只读审计生成结果：文件数、方法数、文档路径覆盖率、缺失/多余路径、命名问题

### 4. 微信支付模块（`wechat-pay`）

支付走的是另一套协议（APIv3），因此单独成一个 `wechat-pay` 模块，**不依赖 `wechat-sdk`**，只依赖 retrofit、converter-jackson、okhttp、jackson-databind，
只用支付的项目单独引它即可。

```
WeChatPayClient#create(WeChatPayConfig)
  └─ SyncCallAdapterFactory            // 同步执行，方法直接返回实体（不是 Call<T>）
       ├─ WeChatPayAuthInterceptor     // 逐请求签名：WECHATPAY2-SHA256-RSA2048
       ├─ WeChatPayResponseInterceptor // 应答验签 + 非 2xx 的 {code,message} → WeChatPayApiException
       └─ WeChatPayConverterFactory    // 空 body（204 关单）与 Void 返回
```

| 类                       | 职责                                            |
|-------------------------|-----------------------------------------------|
| `WeChatPayConfig`       | 商户号、证书序列号、商户私钥、APIv3 密钥、平台证书或微信支付公钥、域名        |
| `WeChatPaySigner`       | 请求签名串（方法\nURL\n时间戳\n随机串\nbody\n）与应答/回调验签      |
| `WeChatPayAesGcm`       | 回调、平台证书下载的 AEAD_AES_256_GCM 解密                |
| `WeChatPayApiException` | 支付专用异常：`httpCode`、字符串业务码 `code`、`url`、请求/响应原文 |
| `WeChatPayX402Client`   | AI 支付（x402）独立域名与 `SKILLHUB-SHA256-RSA2048` 认证 |

生成器 `script/wechat_pay_codegen.py` 读 `script/pay_api_catalog.csv`，抓官方 markdown 后产出 25 个接口与两类测试：
`*Test` 校验方法名/HTTP 方法/路径与文档一致（离线可跑），`*LiveTest` 用环境变量里的商户证书发真实请求。

### 5. 技术栈

Java 8 目标字节码（本机用 JDK 17 编译验证）、Retrofit 2.9.0、OkHttp 4.9.0、Jackson 2.19.2（版本由 `jackson-bom` 统一）、
SLF4J 2.0.17 + Logback 1.3.12、JUnit Jupiter 5.12.2、Surefire 3.2.5、JaCoCo 0.8.11。

Spring 集成部分的**编译基线**是 **Spring 5.3.29 / Spring Boot 2.7.14**（两条仍支持 Java 8 的版本线），
但**运行时不锁定版本**，实测覆盖 Spring Boot **2.3.1 / 2.5.15 / 2.7.14（Spring 5.x）、3.3.5 / 3.5.7（Spring 6.x）、4.0.1（Spring 7.0.0）**：

- 只用到 `spring-context` / `spring-beans` 的稳定 API，SDK 字节码为 Java 8，Boot 3 / 4 工程本身要求 JDK 17+，直接可用；
- 两个 starter 同时注册 `META-INF/spring.factories`（Boot 2.x）与 `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`（2.7+ / 3.x / 4.x，Boot 4 已移除 `spring.factories` 的自动配置键），不需要为不同大版本换 starter；
- Boot 4 默认换到 Jackson 3（`tools.jackson`），但其 BOM 仍管理 Jackson 2 线（2.20.1），SDK 内部自用 `com.fasterxml.jackson` 解析，与容器的 Jackson 3 互不干扰。

根 POM 之所以逐条声明版本而不 `import` Boot BOM：Boot 3 / 4 的 BOM 会把 Jackson / SLF4J / JUnit 拉到要求 JDK 17 的版本线，
与「Java 8 目标字节码」冲突，所以基线版本由根 POM 固定，运行时由使用方自己的 Boot 版本决定。

---

## 四、编译与测试

### 1. 环境要求

- JDK 8 及以上
- Maven 3.6+（实测 3.9.11）
- 生成器另需 Python 3（仅改接口代码时才用到）

### 2. 编译

```bash
mvn -fae clean test compile          # 全量编译（含测试代码，不跑测试）
mvn -q -pl wechat-sdk test-compile   # 只编译一个大模块（7 个平台已合并进 wechat-sdk，无需再带 -am）
mvn -q -pl wechat-sdk-spring-boot-starter -am test-compile   # 连同依赖的 wechat-sdk / wechat-spring 一起编译
mvn -q -pl wechat-pay-spring-boot-starter -am test-compile   # 连同依赖的 wechat-pay / wechat-spring 一起编译
```

### 3. 测试凭证

仓库内**不保存任何 appid/secret**，`TestBase` 按「环境变量 → 系统属性」的顺序取。取不到时不再抛异常，而是用 JUnit
`Assumptions` **整类跳过**——「本机没配测试账号」不该表现为一堆红色 error，这样 `mvn test` 在任何机器上都是绿的。

| 用途                         | 环境变量                                                                                                                                           | 系统属性（等价写法）                                                               |
|----------------------------|------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------|
| 公众号 / 服务号 / 小程序 / 视频号 / 小店 | `WX_APPID`、`WX_SECRET`                                                                                                                         | `-Dwx.appid`、`-Dwx.secret`                                               |
| 开放平台（第三方平台）                | `WX_COMPONENT_APPID`、`WX_COMPONENT_APPSECRET`（`WX_APPID` 可选）                                                                                   | `-Dwx.componentAppid`、`-Dwx.componentAppsecret`                          |
| 对话开放平台                     | `WX_CONVERSATION_APPID`、`WX_CONVERSATION_TOKEN`                                                                                                | `-Dwx.conversation.appid`、`-Dwx.conversation.token`                      |
| 微信支付 APIv3                 | `WECHAT_PAY_MCH_ID`、`WECHAT_PAY_SERIAL_NO`、`WECHAT_PAY_PRIVATE_KEY`、`WECHAT_PAY_API_V3_KEY`、`WECHAT_PAY_PUBLIC_KEY_ID`、`WECHAT_PAY_PUBLIC_KEY` | `-Dwechat.pay.mchId`、`-Dwechat.pay.serialNo`、`-Dwechat.pay.privateKey` 等 |

支付的两个密钥字段既可传文件路径，也可直接传 PEM 内容；`WECHAT_PAY_BASE_URL` 可选（默认 `https://api.mch.weixin.qq.com`）。
`wechat-pay` 的 `*LiveTest` 在凭证缺失时按 `@Disabled` 等价处理（JUnit `Assumptions` 跳过），不会让本地构建变红。

配了凭证也不代表一定能跑通：多数接口要求 appid 开通对应权限（否则 `48001 api unauthorized`），
而用例里的 openid、订单号、素材 ID 等都是占位值（否则 `40003 invalid openid`）。这些都属于「当前环境不具备条件」，
不是 SDK 自身的问题，所以 `TestBase` 统一把 `WechatApiException`（微信正常应答但业务拒绝）转成**跳过**，
跳过原因里带上 `errcode / errmsg`，总报告里能直接看出是哪个错误码挡住了：

| 结果             | 含义                                                       |
|----------------|----------------------------------------------------------|
| 通过             | 接口真实调用成功，参数与返回体都能正确映射                                    |
| 跳过（缺凭证）        | 环境变量 / `-D` 都没配                                          |
| 跳过（接口拒绝）       | 请求链路是通的，但 appid 没权限或测试数据无效，原因里带 `errcode/errmsg`          |
| 错误             | 代码级问题：响应解析失败、断言失败、连接异常等                                  |

排查 SDK 自身问题时，加 `-Dwx.test.strict=true` 关掉转换，业务错误会恢复成 error：

```bash
mvn -pl wechat-sdk -am test -Dwx.test.strict=true -Dtest=WeChatChannelsLiveServiceTest
```

编译测试安装,注意因为API众多，正确参数无法完全覆盖，可以添加-DskipTests=true 跳过全部测试,直接install

```bash
mvn -fae -pl wechat-sdk -am test install \
  -Dwx.componentAppid=你的component_appid \
  -Dwx.componentAppsecret=你的component_appsecret \
  -Dwx.appid=你的appid \
  -Dwx.secret=你的appsecret \
  -Dsurefire.failIfNoSpecifiedTests=false
```

> 注意：测试会**真实调用微信线上接口**，其中包含发布、删除、退款等写操作。只做编译校验时用 `test-compile`，不要盲目
`mvn test`。

### 4. 只跑某个接口的测试

```bash
mvn -pl wechat-sdk -am test -Dtest=WeChatDataCubeServiceTest#getupstreammsgdist "-Dsurefire.failIfNoSpecifiedTests=false"
```

### 5. 测试日志

测试期日志配置放在**各模块自己的 `src/test/resources/logback-test.xml`**（标准 Maven 布局）。仓库根目录不再有 `config/`
目录，根 `pom.xml` 也不再做 `<testResources>` 转发。带测试的 5 个模块各放一份相同内容：

```
wechat-sdk/src/test/resources/logback-test.xml
wechat-pay/src/test/resources/logback-test.xml
wechat-spring/src/test/resources/logback-test.xml
wechat-sdk-spring-boot-starter/src/test/resources/logback-test.xml
wechat-pay-spring-boot-starter/src/test/resources/logback-test.xml
```

改级别或格式时把这 5 份一起改掉即可，例如：

```xml

<root level="debug">
  <appender-ref ref="STDOUT"/>
</root>
```

`src/test/resources` **只会被复制到 `target/test-classes`，不会进入最终 jar**——发布出去的 `wechat-sdk-2.0.1.jar`、
`wechat-pay-2.0.1.jar` 等里面没有 logback 配置，使用方不受影响。

根目录的 `.mvn/jvm.config`（空文件）保留：让 `mvn` 在子目录执行时也能把 `maven.multiModuleProjectDirectory` 定位到仓库根，
`wechat-report` 调 `script/aggregate_surefire.py` 依赖这个属性。

### 6. 测试报告

每个业务模块各自生成一份 surefire 报告：

```
<module>/target/site/surefire-report.html     # 该模块的用例明细
<module>/target/surefire-reports/             # 原始数据（*.txt / TEST-*.xml）
<module>/target/site/jacoco/index.html        # 覆盖率
```

根目录 `mvn test` 结束后，还会在最后一个模块 `wechat-report` 里汇总出一张总报告：

```
target/site/surefire-report.html
```

总报告包含用例总数、失败/错误/跳过、总耗时、按模块汇总表，以及每个失败用例的 `类名#方法名` 和报错首行（展开就能看到
`errcode`、`rid`、URL）。

* `wechat-report` 必须排在 `<modules>` 最后，Maven 才能读到前面所有模块的测试结果；
* 汇总由 `script/aggregate_surefire.py` 完成，需要本机有 `python`；没有 python 时只告警不中断构建，也可手动执行
  `python script/aggregate_surefire.py` 重新生成；
* 报告只读 `target/surefire-reports`，不会重跑测试，`-DskipTests` 之后生成的是空报告。

---

## 五、安装

```bash
git clone https://github.com/timbersea/wesmile.git
cd wesmile
mvn clean install -DskipTests
```

根工程 `wesmile` 是 `pom` 打包（只做聚合与依赖版本管理），**业务项目引用的是模块 jar**。公众号 / 服务号 / 小程序 / 开放平台 /
视频号 / 微信小店 / 对话开放平台全在同一个 `wechat-sdk` 里，引它就够；支付按需再加 `wechat-pay`：

```xml
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-sdk</artifactId>
  <version>2.0.1</version>
</dependency>
<!-- 可选：用到微信支付 APIv3 才需要 -->
<dependency>
  <groupId>io.github.timbersea</groupId>
  <artifactId>wechat-pay</artifactId>
  <version>2.0.1</version>
</dependency>
```

模块间依赖很简单：`wechat-sdk` 与 `wechat-pay` 彼此独立、互不依赖（各带 retrofit / converter-jackson / jackson-databind，支付多一个 okhttp）；
`wechat-spring` 对 `wechat-sdk` 与 `wechat-pay` 都是 **optional** 依赖（它只是托管接口代理的胶水层，不替使用方决定引哪半），
两个 starter 各自显式带进自己那一半、互不传递：
`wechat-sdk-spring-boot-starter` = `wechat-sdk` + `wechat-spring` + 7 个非支付模块的自动配置（不带 `wechat-pay`），
`wechat-pay-spring-boot-starter` = `wechat-pay` + `wechat-spring` + 支付自动配置（不带 `wechat-sdk`）。
非 starter 的纯 Spring 工程引 `wechat-spring` 时，要自己再声明 `wechat-sdk`（及可选的 `wechat-pay`），也就是上面的依赖一起引。
Spring Boot 业务工程按需引一个或两个 starter 即可（只用公众号/小程序就只引前一个，只用支付就只引后一个），见「一.1」。

坐标 `groupId` 与 Java 包名都统一是 `io.github.timbersea`。

---

## 六、错误码

微信接口失败统一返回 `errcode` + `errmsg`，SDK 把它们收敛成一个异常，业务代码只需要 catch 一次：

```java
try {
    api.getorder(req);
} catch (WechatApiException e) {
    // WechatApiException{errcode=40013, errmsg='invalid appid', url='...', requestBody='...', responseBody='...'}
    log.warn("微信接口调用失败: {}", e.toString());
}
```

其中 `errcode` 是微信侧的整数错误码（成功为 `0`），`errmsg` 是官方英文描述。SDK 在两处做了自动处理：

- `WeChatResponseConverterFactory`：`errcode != 0` 直接抛 `WechatApiException`，不会把错误响应当成业务数据返回；
- `WeChatTokenRetryInterceptor`：`40001`（token 无效）、`42001`（token 超时）自动清缓存、换发并重放请求，最多 3 次。

常见错误码与处理方向：

| 错误码     | 含义                             | 建议处理                                    |
|---------|--------------------------------|-----------------------------------------|
| `40001` | access_token 无效 / AppSecret 错误 | 拦截器已自动重试；仍失败核对 AppSecret 与 appid 是否同一账号 |
| `42001` | access_token 超时                | 已自动换发；频繁出现说明缓存或多实例共享 token 有问题          |
| `40013` | 不合法的 appid                     | 检查 appid 拼写、token 是否由该 appid 换取         |
| `40164` | IP 不在白名单                       | 公众号/开放平台后台加入出口 IP                       |
| `48001` | api 功能未授权                      | 账号本身没有该接口权限，不是代码问题                      |
| `45009` | 接口日调用量超限                       | 降低频次、合并请求，配额按日重置                        |
| `45011` | 分钟级频率限制                        | 指数退避后重试                                 |
| `61004` | 第三方平台 IP 未注册                   | 在开放平台配置白名单 IP                           |
| `61007` | api 未授权给第三方平台                  | 检查授权方权限集                                |

`wechat-pay` 不走 `errcode`：APIv3 的错误体是 `{"code":"PARAM_ERROR","message":"..."}`，SDK 统一抛
`WeChatPayApiException`，`getCode()` 取字符串业务码，`getHttpCode()` 取 HTTP 状态码。

完整错误码表（公共、通用、微信小店、视频号、腾讯小微、商业能力、微信云开发、微信云托管、微信网关共 9 个分类、1556 条）
整理在 **[`docs/wechat-error-codes.md`](docs/wechat-error-codes.md)**，保留官方英文描述与中文说明，可直接全文检索。

该文件由 `script/gen_error_codes_md.py` 从官方文档
[全局错误码](https://developers.weixin.qq.com/doc/oplatform/developers/errCode/index.md) 生成，官方更新后重跑即可刷新：

```bash
python script/gen_error_codes_md.py          # 抓线上文档并覆盖 docs/wechat-error-codes.md
```

---

## 七、目录结构

```
wesmile
├── pom.xml                       # 聚合 POM + 统一依赖版本 + 共享插件配置
├── .mvn/jvm.config               # 让子目录执行 mvn 时也能定位仓库根（聚合报告脚本要用）
├── docs
│   ├── wechat-error-codes.md     # 微信错误码速查表（脚本生成）
│   └── wechat-pay-api-inventory.md  # 微信支付接口清单与生成结果
├── script
│   ├── wechat_api_codegen.py     # 文档 → 接口 + 单测 生成器（--profile 切换五套文档）
│   ├── wechat_pay_codegen.py     # 微信支付文档 → 接口 + 契约测试 + 真实请求测试
│   ├── aggregate_surefire.py     # 汇总各模块 TEST-*.xml 生成总报告
│   ├── audit_generated.py        # 生成结果只读审计（覆盖率 / 命名 / 缺失路径）
│   └── gen_error_codes_md.py     # 官方错误码文档 → Markdown 速查表
├── wechat-sdk                    # 公共核心 + 7 个平台（按包名区分，一个 jar）
│   ├── README.md                 # 各平台包名与官方文档地址
│   └── src/{main,test}/java/io/github/timbersea/
│       ├── core/                 # 客户端、token、异常、日志（底座）
│       ├── official/account/     # 公众号（订阅号）
│       ├── service/accounts/     # 服务号
│       ├── miniapp/              # 小程序
│       ├── open/platform/        # 开放平台（第三方平台）
│       ├── channels/             # 视频号（channels/shop 为微信小店）
│       └── conversation/ai/      # 对话开放平台（智能对话）
├── wechat-pay                    # 微信支付 APIv3（独立依赖，不依赖 wechat-sdk）
├── wechat-spring                 # Spring 集成：@WeChatScan / FactoryBean / XML 命名空间
├── wechat-sdk-spring-boot-starter    # Spring Boot Starter（非支付）：7 个模块的自动配置 + META-INF 注册
├── wechat-pay-spring-boot-starter    # Spring Boot Starter（支付）：微信支付自动配置 + META-INF 注册
└── wechat-report                 # 测试结果聚合模块（pom，不发布）
```

`wechat-sdk` 内部按平台分包，每个包结构一致：

```
io/github/timbersea/<平台>/...   # XxxService 接口 + 内部 Req/Resp/List 等实体
src/test/java/...                # TestBase（读环境变量）+ 一方法一测试
src/test/resources/logback-test.xml  # 测试期日志输出
```

---

## 八、常见问题

**Q：配了 `-Dwx.appid`，代码还是读不到？**

三种常见原因：①在 IDE 里直接 Run 测试，不走 Surefire，`-D` 根本没传进 JVM（用 IDE 时请配 Environment variables）；②`-D`
参数没加引号，PowerShell 把 `-Dwx.appid=xxx` 拆成了两段；③单独 `mvn -pl <module> test` 没带 `-am`，解析到本地仓库里过期的
`wechat-sdk`。排查顺序：先确认 `System.getenv("WX_APPID")` / `System.getProperty("wx.appid")` 有值，再用环境变量方式跑。

**Q：`Could not find artifact io.github.timbersea:wesmile:pom:2.0.1`？**

在 IDE 里单独跑某个模块（`mvn -f wechat-sdk/pom.xml test`）时，模块要从本地仓库解析，而它的父 POM 是根工程的
`io.github.timbersea:wesmile:pom`。根工程从没执行过 `install`，或者改过根 pom 之后没重装，就会出现这个报错。修复：

```bash
mvn -B -N install -DskipTests          # 先把根 POM 装进本地仓库
mvn -B install -DskipTests             # 再把全部模块（wechat-sdk / wechat-pay / wechat-spring / 两个 starter）重装一次
```

之后 IDE 的单模块运行就正常了。改过根 pom（依赖版本、插件配置）后都建议重跑一遍。

**Q：`Invalid appid` / `获取 access_token 失败`？**

凭证本身错误、IP 不在白名单、或该账号没有对应权限集。`WechatApiException` 里会带 `errcode/errmsg` 与真实请求 URL。

**Q：报告里几乎全是「跳过」，是不是测试没跑？**

跑了，是接口被微信拒绝后按约定跳过的。点开用例能看到 `errcode=48001 api unauthorized`（appid 没有该接口权限）或
`errcode=40003 invalid openid`（用例里的 openid 是占位值）。这类跳过只说明当前账号/数据不具备条件；想区分 SDK 自身问题，
用 `-Dwx.test.strict=true` 让它们显形为 error，或用 `-Dtest=某个接口Test` 只跑你有权限的那几个接口。

**Q：为什么 GET 接口的请求体变成了 query 参数？**

Retrofit 不允许 `@GET` 携带 `@Body`，生成器对这类接口统一改成 `@Query`，并在参数注释里注明：
「注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。」

**Q：返回数据里字段全是 null？**

多半是文档结构歧义（例如把数组标成 object）。生成器已用「返回示例」做类型纠偏；如果是手写接口，检查 `@JsonProperty`
的名字是否与真实返回体一致，并确认 `FAIL_ON_UNKNOWN_PROPERTIES` 没有把字段吞掉。

---

## 九、参与贡献与反馈

1. Fork 本仓库
2. 新建 `Feat_xxx` 分支
3. 提交代码（新接口优先走生成器，保持注释与命名一致）
4. 新建 Pull Request

反馈：ngitfk@qq.com
