package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopGoodsInfoServiceTest extends TestBase {

    static WeChatShopGoodsInfoService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopGoodsInfoService.class);
    }

    @Test
    void addproduct() {
        WeChatShopGoodsInfoService.WeChatAddproductReq req = new WeChatShopGoodsInfoService.WeChatAddproductReq();
        req.setTitle("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setDeliverMethod(0);
        req.setDeliverAcctType("test");
        req.setCats(new java.util.ArrayList<>());
        req.setCatsV2(new java.util.ArrayList<>());
        req.setExtraService(new WeChatShopGoodsInfoService.WeChatAddproductReqExtraService());
        req.setSkus(new java.util.ArrayList<>());
        WeChatShopGoodsInfoService.WeChatAddproductResp resp = service.addproduct(req);
        assertNotNull(resp);
    }

    @Test
    void deleteproduct() {
        WeChatShopGoodsInfoService.WeChatDeleteproductReq req = new WeChatShopGoodsInfoService.WeChatDeleteproductReq();
        req.setProductId("test");
        WeChatShopGoodsInfoService.WeChatDeleteproductResp resp = service.deleteproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getproduct() {
        WeChatShopGoodsInfoService.WeChatGetproductReq req = new WeChatShopGoodsInfoService.WeChatGetproductReq();
        req.setProductId("test");
        WeChatShopGoodsInfoService.WeChatGetproductResp resp = service.getproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getproductlist() {
        WeChatShopGoodsInfoService.WeChatGetproductlistReq req =
                new WeChatShopGoodsInfoService.WeChatGetproductlistReq();
        req.setPageSize(0);
        WeChatShopGoodsInfoService.WeChatGetproductlistResp resp = service.getproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void updateproduct() {
        WeChatShopGoodsInfoService.WeChatUpdateproductReq req = new WeChatShopGoodsInfoService.WeChatUpdateproductReq();
        req.setTitle("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setDeliverMethod(0);
        req.setDeliverAcctType("test");
        req.setCats(new java.util.ArrayList<>());
        req.setCatsV2(new java.util.ArrayList<>());
        req.setExtraService(new WeChatShopGoodsInfoService.WeChatUpdateproductReqExtraService());
        req.setSkus(new java.util.ArrayList<>());
        WeChatShopGoodsInfoService.WeChatUpdateproductResp resp = service.updateproduct(req);
        assertNotNull(resp);
    }

    @Test
    void updateproductauditfree() {
        WeChatShopGoodsInfoService.WeChatUpdateproductauditfreeReq req =
                new WeChatShopGoodsInfoService.WeChatUpdateproductauditfreeReq();
        req.setProductId(0);
        req.setSkus(new java.util.ArrayList<>());
        WeChatShopGoodsInfoService.WeChatUpdateproductauditfreeResp resp = service.updateproductauditfree(req);
        assertNotNull(resp);
    }

    @Test
    void listingproduct() {
        WeChatShopGoodsInfoService.WeChatListingproductReq req =
                new WeChatShopGoodsInfoService.WeChatListingproductReq();
        req.setProductId("1234234");
        WeChatShopGoodsInfoService.WeChatListingproductResp resp = service.listingproduct(req);
        assertNotNull(resp);
    }

    @Test
    void delistingproduct() {
        WeChatShopGoodsInfoService.WeChatDelistingproductReq req =
                new WeChatShopGoodsInfoService.WeChatDelistingproductReq();
        req.setProductId("1234234");
        WeChatShopGoodsInfoService.WeChatDelistingproductResp resp = service.delistingproduct(req);
        assertNotNull(resp);
    }

    @Test
    void cancelauditproduct() {
        WeChatShopGoodsInfoService.WeChatCancelauditproductReq req =
                new WeChatShopGoodsInfoService.WeChatCancelauditproductReq();
        req.setProductId("324545");
        WeChatShopGoodsInfoService.WeChatCancelauditproductResp resp = service.cancelauditproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getproducth5url() {
        WeChatShopGoodsInfoService.WeChatGetproducth5urlReq req =
                new WeChatShopGoodsInfoService.WeChatGetproducth5urlReq();
        req.setProductId("test");
        WeChatShopGoodsInfoService.WeChatGetproducth5urlResp resp = service.getproducth5url(req);
        assertNotNull(resp);
    }

    @Test
    void getproducttaglink() {
        WeChatShopGoodsInfoService.WeChatGetproducttaglinkReq req =
                new WeChatShopGoodsInfoService.WeChatGetproducttaglinkReq();
        req.setProductId("10000438718054");
        WeChatShopGoodsInfoService.WeChatGetproducttaglinkResp resp = service.getproducttaglink(req);
        assertNotNull(resp);
    }

    @Test
    void getproductqrcode() {
        WeChatShopGoodsInfoService.WeChatGetproductqrcodeReq req =
                new WeChatShopGoodsInfoService.WeChatGetproductqrcodeReq();
        req.setProductId("324545");
        WeChatShopGoodsInfoService.WeChatGetproductqrcodeResp resp = service.getproductqrcode(req);
        assertNotNull(resp);
    }

    @Test
    void getproductscheme() {
        WeChatShopGoodsInfoService.WeChatGetproductschemeReq req =
                new WeChatShopGoodsInfoService.WeChatGetproductschemeReq();
        req.setProductId("324545");
        req.setFromAppid("test");
        req.setExpire(100);
        WeChatShopGoodsInfoService.WeChatGetproductschemeResp resp = service.getproductscheme(req);
        assertNotNull(resp);
    }

    @Test
    void productClassify() {
        WeChatShopGoodsInfoService.WeChatProductClassifyReq req =
                new WeChatShopGoodsInfoService.WeChatProductClassifyReq();
        req.setReqType(0);
        req.setHeadImgs(new java.util.ArrayList<>());
        WeChatShopGoodsInfoService.WeChatProductClassifyResp resp = service.productClassify(req);
        assertNotNull(resp);
    }

    @Test
    void begintimingsale() {
        WeChatShopGoodsInfoService.WeChatBegintimingsaleReq req =
                new WeChatShopGoodsInfoService.WeChatBegintimingsaleReq();
        req.setProductId(0);
        req.setTaskId(0);
        WeChatShopGoodsInfoService.WeChatBegintimingsaleResp resp = service.begintimingsale(req);
        assertNotNull(resp);
    }

    @Test
    void canceltimingsale() {
        WeChatShopGoodsInfoService.WeChatCanceltimingsaleReq req =
                new WeChatShopGoodsInfoService.WeChatCanceltimingsaleReq();
        req.setProductId(0);
        WeChatShopGoodsInfoService.WeChatCanceltimingsaleResp resp = service.canceltimingsale(req);
        assertNotNull(resp);
    }

    @Test
    void externalproductmapping() {
        WeChatShopGoodsInfoService.WeChatExternalproductmappingReq req =
                new WeChatShopGoodsInfoService.WeChatExternalproductmappingReq();
        req.setCatId(6261);
        req.setExternalAttributeName("test");
        WeChatShopGoodsInfoService.WeChatExternalproductmappingResp resp = service.externalproductmapping(req);
        assertNotNull(resp);
    }

    @Test
    void categoryprecheck() {
        WeChatShopGoodsInfoService.WeChatCategoryprecheckReq req =
                new WeChatShopGoodsInfoService.WeChatCategoryprecheckReq();
        WeChatShopGoodsInfoService.WeChatCategoryprecheckResp resp = service.categoryprecheck(req);
        assertNotNull(resp);
    }

    @Test
    void getproductauditstrategy() {
        WeChatShopGoodsInfoService.WeChatGetproductauditstrategyResp resp = service.getproductauditstrategy();
        assertNotNull(resp);
    }

    @Test
    void setproductauditstrategy() {
        WeChatShopGoodsInfoService.WeChatSetproductauditstrategyReq req =
                new WeChatShopGoodsInfoService.WeChatSetproductauditstrategyReq();
        req.setAuditStrategy(new WeChatShopGoodsInfoService.WeChatSetproductauditstrategyReqAuditStrategy());
        WeChatShopGoodsInfoService.WeChatSetproductauditstrategyResp resp = service.setproductauditstrategy(req);
        assertNotNull(resp);
    }

    @Test
    void getproductauditquota() {
        WeChatShopGoodsInfoService.WeChatGetproductauditquotaReq req =
                new WeChatShopGoodsInfoService.WeChatGetproductauditquotaReq();
        WeChatShopGoodsInfoService.WeChatGetproductauditquotaResp resp = service.getproductauditquota(req);
        assertNotNull(resp);
    }

    @Test
    void externalproductmappingnew() {
        WeChatShopGoodsInfoService.WeChatExternalproductmappingnewReq req =
                new WeChatShopGoodsInfoService.WeChatExternalproductmappingnewReq();
        req.setCatId(6261);
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setTitle("-");
        WeChatShopGoodsInfoService.WeChatExternalproductmappingnewResp resp = service.externalproductmappingnew(req);
        assertNotNull(resp);
    }

    @Test
    void productbrandrecommend() {
        WeChatShopGoodsInfoService.WeChatProductbrandrecommendReq req =
                new WeChatShopGoodsInfoService.WeChatProductbrandrecommendReq();
        req.setCatId(6261);
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setTitle("-");
        WeChatShopGoodsInfoService.WeChatProductbrandrecommendResp resp = service.productbrandrecommend(req);
        assertNotNull(resp);
    }

    @Test
    void addproductthirdpartysource() {
        WeChatShopGoodsInfoService.WeChatAddproductthirdpartysourceReq req =
                new WeChatShopGoodsInfoService.WeChatAddproductthirdpartysourceReq();
        req.setSceneValue(0);
        req.setSupplier(new WeChatShopGoodsInfoService.WeChatAddproductthirdpartysourceReqSupplier());
        req.setProductSourceInfo(new WeChatShopGoodsInfoService.WeChatAddproductthirdpartysourceReqProductSourceInfo());
        WeChatShopGoodsInfoService.WeChatAddproductthirdpartysourceResp resp = service.addproductthirdpartysource(req);
        assertNotNull(resp);
    }

    @Test
    void getproductrestrictedinfo() {
        WeChatShopGoodsInfoService.WeChatGetproductrestrictedinfoReq req =
                new WeChatShopGoodsInfoService.WeChatGetproductrestrictedinfoReq();
        req.setProductIds("test");
        WeChatShopGoodsInfoService.WeChatGetproductrestrictedinfoResp resp = service.getproductrestrictedinfo(req);
        assertNotNull(resp);
    }
}
