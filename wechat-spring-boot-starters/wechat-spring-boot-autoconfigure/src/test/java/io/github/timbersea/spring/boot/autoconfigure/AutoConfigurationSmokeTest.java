package io.github.timbersea.spring.boot.autoconfigure;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.spring.boot.autoconfigure.channels.WeChatChannelsAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.channelsshop.WeChatChannelsShopAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.conversationai.WeChatConversationAiAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.miniapp.WeChatMiniProgramAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.officialaccount.WeChatOfficialAccountAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.openplatform.WeChatOpenPlatformAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.pay.WeChatPayAutoConfiguration;
import io.github.timbersea.spring.boot.autoconfigure.serviceaccounts.WeChatServiceAccountsAutoConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 逐个 starter 验证：配了 app-id 就装配客户端 + 接口代理，没配就整体退让。
 *
 * <p>全程不发起真实请求，只验证 bean 装配结果。
 *
 * @author qian
 */
class AutoConfigurationSmokeTest {

    private static final String APP_ID = "wx-test-appid";

    private static final String APP_SECRET = "wx-test-appsecret";

    @Test
    void assemblesOfficialAccount() {
        runner(WeChatOfficialAccountAutoConfiguration.class)
                .withPropertyValues("wechat.official-account.app-id=" + APP_ID,
                        "wechat.official-account.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatOfficialAccount", WeChat.class));
                    assertTrue(context.containsBean("oaWeChatUserService"));
                    assertNotNull(context.getBean("oaWeChatUserService"));
                });
    }

    @Test
    void assemblesServiceAccounts() {
        runner(WeChatServiceAccountsAutoConfiguration.class)
                .withPropertyValues("wechat.service-accounts.app-id=" + APP_ID,
                        "wechat.service-accounts.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatServiceAccounts", WeChat.class));
                    assertTrue(context.containsBean("saWeChatUserService"));
                });
    }

    @Test
    void assemblesMiniProgram() {
        runner(WeChatMiniProgramAutoConfiguration.class)
                .withPropertyValues("wechat.miniapp.app-id=" + APP_ID,
                        "wechat.miniapp.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatMiniProgram", WeChat.class));
                    assertTrue(context.containsBean("mpWeChatMiniProgramService"));
                });
    }

    @Test
    void assemblesOpenPlatform() {
        runner(WeChatOpenPlatformAutoConfiguration.class)
                .withPropertyValues("wechat.open-platform.app-id=" + APP_ID,
                        "wechat.open-platform.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatOpenPlatform", WeChat.class));
                    assertTrue(context.containsBean("openWeChatAmsOpenService"));
                });
    }

    @Test
    void channelsExcludesShopPackage() {
        runner(WeChatChannelsAutoConfiguration.class)
                .withPropertyValues("wechat.channels.app-id=" + APP_ID,
                        "wechat.channels.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatChannels", WeChat.class));
                    assertTrue(context.containsBean("chWeChatChannelsLiveService"));
                    // shop 是 channels 的子包，未被排除时会在这里出现重复的代理
                    assertFalse(context.containsBean("chWeChatShopAddressService"));
                });
    }

    @Test
    void assemblesChannelsShop() {
        runner(WeChatChannelsShopAutoConfiguration.class)
                .withPropertyValues("wechat.channels-shop.app-id=" + APP_ID,
                        "wechat.channels-shop.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatChannelsShop", WeChat.class));
                    assertTrue(context.containsBean("shopWeChatShopAddressService"));
                });
    }

    @Test
    void assemblesConversationAi() {
        runner(WeChatConversationAiAutoConfiguration.class)
                .withPropertyValues("wechat.conversation-ai.app-id=" + APP_ID,
                        "wechat.conversation-ai.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertNotNull(context.getBean("weChatConversationAi", WeChat.class));
                    assertTrue(context.containsBean("aiWeChatConversationBotService"));
                });
    }

    @Test
    void assemblesPay() {
        String privateKey = RsaTestKeys.toPrivateKeyPem(RsaTestKeys.generate());
        runner(WeChatPayAutoConfiguration.class)
                .withPropertyValues(
                        "wechat.pay.mch-id=1900000001",
                        "wechat.pay.serial-no=5157F09EFDC096DE15EBE81A47057A7232F1B8E1",
                        "wechat.pay.api-v3-key=0123456789abcdef0123456789abcdef",
                        "wechat.pay.verify-signature=false",
                        "wechat.pay.private-key=" + privateKey)
                .run(context -> {
                    assertNotNull(context.getBean("weChatPayClient", WeChatPayClient.class));
                    assertTrue(context.containsBean("payWeChatPayJsapiService"));
                });
    }

    @Test
    void channelsAndShopCanLiveTogether() {
        runner(WeChatChannelsAutoConfiguration.class, WeChatChannelsShopAutoConfiguration.class)
                .withPropertyValues("wechat.channels.app-id=" + APP_ID,
                        "wechat.channels.app-secret=" + APP_SECRET,
                        "wechat.channels-shop.app-id=" + APP_ID,
                        "wechat.channels-shop.app-secret=" + APP_SECRET)
                .run(context -> {
                    assertTrue(context.containsBean("chWeChatChannelsLiveService"));
                    assertTrue(context.containsBean("shopWeChatShopAddressService"));
                });
    }

    @Test
    void backsOffWithoutAppId() {
        runner(WeChatOfficialAccountAutoConfiguration.class)
                .run(context -> {
                    assertFalse(context.containsBean("weChatOfficialAccount"));
                    assertFalse(context.containsBean("oaWeChatUserService"));
                });
    }

    private ApplicationContextRunner runner(Class<?>... configurations) {
        return new ApplicationContextRunner().withConfiguration(AutoConfigurations.of(configurations));
    }
}
