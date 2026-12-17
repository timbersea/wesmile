package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatProductCardService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatProductCardServiceTest extends TestBase {

    static WeChatProductCardService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatProductCardService.class);
    }

    @Test
    void ecsgetproductcardinfo() {
        WeChatProductCardService.WeChatEcsgetproductcardinfoReq req =
                new WeChatProductCardService.WeChatEcsgetproductcardinfoReq();
        req.setProductId("1000000000");
        req.setArticleType("newspic");
        req.setCardType(2);
        WeChatProductCardService.WeChatEcsgetproductcardinfoResp resp = service.ecsgetproductcardinfo(req);
        assertNotNull(resp);
    }
}
