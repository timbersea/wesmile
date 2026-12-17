package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatInvoiceTitleService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatInvoiceTitleServiceTest extends TestBase {

    static WeChatInvoiceTitleService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatInvoiceTitleService.class);
    }

    @Test
    void invoicebizgetusertitleurl() {
        WeChatInvoiceTitleService.WeChatInvoicebizgetusertitleurlReq req =
                new WeChatInvoiceTitleService.WeChatInvoicebizgetusertitleurlReq();
        WeChatInvoiceTitleService.WeChatInvoicebizgetusertitleurlResp resp = service.invoicebizgetusertitleurl(req);
        assertNotNull(resp);
    }

    @Test
    void invoicebizgetselecttitleurl() {
        WeChatInvoiceTitleService.WeChatInvoicebizgetselecttitleurlReq req =
                new WeChatInvoiceTitleService.WeChatInvoicebizgetselecttitleurlReq();
        WeChatInvoiceTitleService.WeChatInvoicebizgetselecttitleurlResp resp = service.invoicebizgetselecttitleurl(req);
        assertNotNull(resp);
    }

    @Test
    void invoicescantitle() {
        WeChatInvoiceTitleService.WeChatInvoicescantitleReq req =
                new WeChatInvoiceTitleService.WeChatInvoicescantitleReq();
        req.setScanText("xxx_scan_data_xxx");
        WeChatInvoiceTitleService.WeChatInvoicescantitleResp resp = service.invoicescantitle(req);
        assertNotNull(resp);
    }
}
