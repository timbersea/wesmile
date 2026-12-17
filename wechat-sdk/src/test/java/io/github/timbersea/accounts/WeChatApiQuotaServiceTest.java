package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatApiQuotaService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatApiQuotaServiceTest extends TestBase {

    static WeChatApiQuotaService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatApiQuotaService.class);
    }

    @Test
    void clearQuota() {
        WeChatApiQuotaService.WeChatClearQuotaReq req = new WeChatApiQuotaService.WeChatClearQuotaReq();
        req.setAppid(appid);
        WeChatApiQuotaService.WeChatClearQuotaResp resp = service.clearQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getApiQuota() {
        WeChatApiQuotaService.WeChatGetApiQuotaReq req = new WeChatApiQuotaService.WeChatGetApiQuotaReq();
        //这个参数就是接口方法上retrofit注解的值，查询各个API的配额，调用情况
        req.setCgiPath("/cgi-bin/message/custom/send");
        WeChatApiQuotaService.WeChatGetApiQuotaResp resp = service.getApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getRidInfo() {
        //这个是动态变化的，需要填写自己appid下对应的rid，我测试的时候是通过的
        WeChatApiQuotaService.WeChatGetRidInfoReq req = new WeChatApiQuotaService.WeChatGetRidInfoReq();
        //1、由于查询rid信息属于开发者私密行为，因此仅支持同账号的查询。举个例子，rid=1111，是小程序账号A调用某接口出现的报错，那么则需要使用小程序账号A的access_token调用当前接口查询rid=1111
        // 的详情信息，如果使用小程序账号B的身份查询，则出现报错，错误码为xxx。公众号、第三方平台账号等账号的接口同理。
        //
        //2、如果是第三方服务商代公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手查询调用 api返回的rid，则使用同一账号的authorizer_access_token调用即可。
        //
        //3、rid的有效期只有7天，即只可查询最近7天的rid，查询超过7天的rid会出现报错，错误码为76001
        //
        //4、”/xxx/sns/xxx“这类接口不支持使用该接口，会出现76022报错。
        req.setRid("6b0a65be-174bf27f-2758d745");
        WeChatApiQuotaService.WeChatGetRidInfoResp resp = service.getRidInfo(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuotaByAppSecret() {
        //1、该接口通过 appsecret 调用，解决了 accesss_token 耗尽无法调用「重置 API 调用次数」的问题。
        //
        //2、每个账号每月使用「重置 API 调用次数」与本接口共10次清零操作机会，清零生效一次即用掉一次机会；
        //
        //3、由于指标计算方法或统计时间差异，实时调用量数据可能会出现误差，一般在1%以内
        //
        //4、该接口仅支持POST调用
        //
        //5、如果要清除 获取令牌接口 调用次数或者以服务商身份代商家清除公众号或者小程序调用次数，则需要使用使用AppSecret重置第三方平台API调用次数接口。
        WeChatApiQuotaService.WeChatClearQuotaByAppSecretResp resp =
                service.clearQuotaByAppSecret(appid, appsecret);
        assertNotNull(resp);
    }

    @Test
    void clearApiQuota() {
        WeChatApiQuotaService.WeChatClearApiQuotaReq req = new WeChatApiQuotaService.WeChatClearApiQuotaReq();
        //这个参数就是接口方法上retrofit注解的值
        req.setCgiPath("/cgi-bin/message/custom/send");
        WeChatApiQuotaService.WeChatClearApiQuotaResp resp = service.clearApiQuota(req);
        assertNotNull(resp);
    }
}
