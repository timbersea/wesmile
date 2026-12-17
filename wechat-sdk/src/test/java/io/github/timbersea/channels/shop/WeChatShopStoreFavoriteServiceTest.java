package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopStoreFavoriteServiceTest extends TestBase {

    static WeChatShopStoreFavoriteService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopStoreFavoriteService.class);
    }

    @Test
    void getFavoritesCount() {
        WeChatShopStoreFavoriteService.WeChatGetFavoritesCountResp resp = service.getFavoritesCount();
        assertNotNull(resp);
    }
}
