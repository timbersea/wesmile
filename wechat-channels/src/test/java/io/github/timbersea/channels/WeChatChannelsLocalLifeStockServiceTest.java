package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeStockServiceTest extends TestBase {

    static WeChatChannelsLocalLifeStockService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeStockService.class);
    }

    @Test
    void uploadvouchercode() {
        WeChatChannelsLocalLifeStockService.WeChatUploadvouchercodeReq req =
                new WeChatChannelsLocalLifeStockService.WeChatUploadvouchercodeReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setCodes(new java.util.ArrayList<>());
        WeChatChannelsLocalLifeStockService.WeChatUploadvouchercodeResp resp = service.uploadvouchercode(req);
        assertNotNull(resp);
    }

    @Test
    void updatestock() {
        WeChatChannelsLocalLifeStockService.WeChatUpdatestockReq req =
                new WeChatChannelsLocalLifeStockService.WeChatUpdatestockReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setDiffType(0);
        req.setNum(0);
        WeChatChannelsLocalLifeStockService.WeChatUpdatestockResp resp = service.updatestock(req);
        assertNotNull(resp);
    }
}
