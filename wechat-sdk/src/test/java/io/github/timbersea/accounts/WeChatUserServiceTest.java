package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatUserService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatUserServiceTest extends TestBase {

    static WeChatUserService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatUserService.class);
    }

    @Test
    void userInfo() {
        WeChatUserService.WeChatUserInfoResp resp = service.userInfo("oTestOpenid", "zh_CN");
        assertNotNull(resp);
    }

    @Test
    void batchUserinfo() {
        WeChatUserService.WeChatBatchUserinfoReq req = new WeChatUserService.WeChatBatchUserinfoReq();
        req.setUserList(new java.util.ArrayList<>());
        WeChatUserService.WeChatBatchUserinfoResp resp = service.batchUserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void getFans() {
        WeChatUserService.WeChatGetFansResp resp = service.getFans("OPENID");
        assertNotNull(resp);
    }

    @Test
    void updateRemark() {
        WeChatUserService.WeChatUpdateRemarkReq req = new WeChatUserService.WeChatUpdateRemarkReq();
        req.setOpenid("oTestOpenid");
        req.setRemark("pangzi");
        WeChatUserService.WeChatUpdateRemarkResp resp = service.updateRemark(req);
        assertNotNull(resp);
    }
}
