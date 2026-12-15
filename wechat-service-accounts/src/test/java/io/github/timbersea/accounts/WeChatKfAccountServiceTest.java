package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatKfAccountService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatKfAccountServiceTest extends TestBase {

    static WeChatKfAccountService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatKfAccountService.class);
    }

    @Test
    void uploadkfheadimg() {
        WeChatKfAccountService.WeChatUploadkfheadimgResp resp = service.uploadkfheadimg("test",
                okhttp3.MultipartBody.Part.createFormData("media", "test.txt",
                        okhttp3.RequestBody.create("test", okhttp3.MediaType.parse("text/plain"))));
        assertNotNull(resp);
    }

    @Test
    void delkfaccount() {
        WeChatKfAccountService.WeChatDelkfaccountReq req = new WeChatKfAccountService.WeChatDelkfaccountReq();
        req.setKfAccount("test");
        WeChatKfAccountService.WeChatDelkfaccountResp resp = service.delkfaccount(req);
        assertNotNull(resp);
    }

    @Test
    void invitekfworker() {
        WeChatKfAccountService.WeChatInvitekfworkerReq req = new WeChatKfAccountService.WeChatInvitekfworkerReq();
        req.setKfAccount("test");
        req.setInviteWx("test");
        WeChatKfAccountService.WeChatInvitekfworkerResp resp = service.invitekfworker(req);
        assertNotNull(resp);
    }

    @Test
    void getkflist() {
        WeChatKfAccountService.WeChatGetkflistResp resp = service.getkflist("test");
        assertNotNull(resp);
    }

    @Test
    void addkfaccount() {
        WeChatKfAccountService.WeChatAddkfaccountReq req = new WeChatKfAccountService.WeChatAddkfaccountReq();
        req.setKfAccount("test");
        req.setNickname("test");
        WeChatKfAccountService.WeChatAddkfaccountResp resp = service.addkfaccount(req);
        assertNotNull(resp);
    }

    @Test
    void getonlinekflist() {
        WeChatKfAccountService.WeChatGetonlinekflistResp resp = service.getonlinekflist("test");
        assertNotNull(resp);
    }

    @Test
    void updatekfaccount() {
        WeChatKfAccountService.WeChatUpdatekfaccountReq req = new WeChatKfAccountService.WeChatUpdatekfaccountReq();
        req.setKfAccount("test");
        req.setNickname("test");
        WeChatKfAccountService.WeChatUpdatekfaccountResp resp = service.updatekfaccount(req);
        assertNotNull(resp);
    }
}
