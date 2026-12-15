package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - OCR识别接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatOcrService {

    /**
     * 菜单识别
     * 接口英文名：menuOcr
     * 本接口用于识别纸质菜单
     */
    @POST("cv/ocr/menu")
    WeChatMenuOcrResp menuOcr(
            @Query("img_url") String imgUrl,
            @Body WeChatMenuOcrReq req);

    /**
     * 通用印刷体识别
     * 接口英文名：commocr
     * 本接口用于识别通用印刷体
     */
    @POST("cv/ocr/comm")
    WeChatCommocrResp commocr(
            @Query("img_url") String imgUrl,
            @Body WeChatCommocrReq req);

    /**
     * 行驶证识别
     * 接口英文名：drivingocr
     * 提供机动车行驶证信息OCR识别
     */
    @POST("cv/ocr/driving")
    WeChatDrivingocrResp drivingocr(
            @Query("img_url") String imgUrl,
            @Body WeChatDrivingocrReq req);

    /**
     * 银行卡识别
     * 接口英文名：bankcardOcr
     * 本接口提供银行卡卡面信息OCR识别
     */
    @POST("cv/ocr/bankcard")
    WeChatBankcardOcrResp bankcardOcr(
            @Query("img_url") String imgUrl,
            @Body WeChatBankcardOcrReq req);

    /**
     * 营业执照识别
     * 接口英文名：bizlicenseOcr
     * 本接口提供营业执照 OCR 识别能力
     */
    @POST("cv/ocr/bizlicense")
    WeChatBizlicenseOcrResp bizlicenseOcr(
            @Query("img_url") String imgUrl,
            @Body WeChatBizlicenseOcrReq req);

    /**
     * 驾驶证识别
     * 接口英文名：drivinglicenseocr
     * 本接口用于驾驶证识别
     */
    @POST("cv/ocr/drivinglicense")
    WeChatDrivinglicenseocrResp drivinglicenseocr(
            @Query("img_url") String imgUrl,
            @Body WeChatDrivinglicenseocrReq req);

    /**
     * 身份证识别
     * 接口英文名：idcardOcr
     * 本接口提供身份证正反面OCR识别功能。
     * 此接口为后台接口，可基于自有业务承载情况，搭配小程序的拍照、相册选照等一起使用，即可完成身份证照片的采集、上传、识别、信息返回等流程，用于需要基于身份证、银行卡等实体卡或证，采集照片或文字信息等的业务场景。
     * 支持已认证的订阅号、服务号、企业号、小程序可直接调用，次数限制为100次/天。如有更高额度调用需求，可前往<a href="https://fuwu.weixin.qq.com/service/detail/000ce4cec24ca026d37900ed551415">服务平台</a>进行购买。
     */
    @POST("cv/ocr/idcard")
    WeChatIdcardOcrResp idcardOcr(
            @Query("img_url") String imgUrl,
            @Body WeChatIdcardOcrReq req);

    class WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("errcode")
        private Integer errCode;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errMsg;

        public Integer getErrCode() {
            return errCode;
        }

        public void setErrCode(Integer errCode) {
            this.errCode = errCode;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatMenuOcrReq {
        /**
         * 图片文件，文件大小限制：小于2M
         * 非必填
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatMenuOcrRespContentMenuItems {
        /**
         * 菜单名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 价格
         */
        @JsonProperty("price")
        private Integer price;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }
    }

    class WeChatMenuOcrRespContent {
        /**
         * 菜单内容列表
         */
        @JsonProperty("menu_items")
        private List<WeChatMenuOcrRespContentMenuItems> menuItems;

        public List<WeChatMenuOcrRespContentMenuItems> getMenuItems() {
            return menuItems;
        }

        public void setMenuItems(List<WeChatMenuOcrRespContentMenuItems> menuItems) {
            this.menuItems = menuItems;
        }
    }

    class WeChatMenuOcrResp extends WeChatBaseResp {
        /**
         * 识别的信息
         */
        @JsonProperty("content")
        private WeChatMenuOcrRespContent content;

        public WeChatMenuOcrRespContent getContent() {
            return content;
        }

        public void setContent(WeChatMenuOcrRespContent content) {
            this.content = content;
        }
    }

    class WeChatCommocrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         * 非必填
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatCommocrRespItemsPosLeftTop {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatCommocrRespItemsPosRightTop {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatCommocrRespItemsPosRightBottom {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatCommocrRespItemsPosLeftBottom {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatCommocrRespItemsPos {
        /**
         * 左上角位置
         */
        @JsonProperty("left_top")
        private WeChatCommocrRespItemsPosLeftTop leftTop;
        /**
         * 右上角位置
         */
        @JsonProperty("right_top")
        private WeChatCommocrRespItemsPosRightTop rightTop;
        /**
         * 右下角位置
         */
        @JsonProperty("right_bottom")
        private WeChatCommocrRespItemsPosRightBottom rightBottom;
        /**
         * 左下角位置
         */
        @JsonProperty("left_bottom")
        private WeChatCommocrRespItemsPosLeftBottom leftBottom;

        public WeChatCommocrRespItemsPosLeftTop getLeftTop() {
            return leftTop;
        }

        public void setLeftTop(WeChatCommocrRespItemsPosLeftTop leftTop) {
            this.leftTop = leftTop;
        }

        public WeChatCommocrRespItemsPosRightTop getRightTop() {
            return rightTop;
        }

        public void setRightTop(WeChatCommocrRespItemsPosRightTop rightTop) {
            this.rightTop = rightTop;
        }

        public WeChatCommocrRespItemsPosRightBottom getRightBottom() {
            return rightBottom;
        }

        public void setRightBottom(WeChatCommocrRespItemsPosRightBottom rightBottom) {
            this.rightBottom = rightBottom;
        }

        public WeChatCommocrRespItemsPosLeftBottom getLeftBottom() {
            return leftBottom;
        }

        public void setLeftBottom(WeChatCommocrRespItemsPosLeftBottom leftBottom) {
            this.leftBottom = leftBottom;
        }
    }

    class WeChatCommocrRespItems {
        /**
         * 位置信息
         */
        @JsonProperty("pos")
        private WeChatCommocrRespItemsPos pos;

        public WeChatCommocrRespItemsPos getPos() {
            return pos;
        }

        public void setPos(WeChatCommocrRespItemsPos pos) {
            this.pos = pos;
        }
    }

    class WeChatCommocrRespImgSize {
        /**
         * 宽度
         */
        @JsonProperty("w")
        private Integer w;
        /**
         * 高度
         */
        @JsonProperty("h")
        private Integer h;

        public Integer getW() {
            return w;
        }

        public void setW(Integer w) {
            this.w = w;
        }

        public Integer getH() {
            return h;
        }

        public void setH(Integer h) {
            this.h = h;
        }
    }

    class WeChatCommocrResp extends WeChatBaseResp {
        /**
         * 识别结果
         */
        @JsonProperty("items")
        private List<WeChatCommocrRespItems> items;
        /**
         * 图片大小
         */
        @JsonProperty("img_size")
        private WeChatCommocrRespImgSize imgSize;

        public List<WeChatCommocrRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatCommocrRespItems> items) {
            this.items = items;
        }

        public WeChatCommocrRespImgSize getImgSize() {
            return imgSize;
        }

        public void setImgSize(WeChatCommocrRespImgSize imgSize) {
            this.imgSize = imgSize;
        }
    }

    class WeChatDrivingocrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatDrivingocrResp extends WeChatBaseResp {
        /**
         * 车牌号码
         */
        @JsonProperty("plate_num")
        private String plateNum;
        /**
         * 车辆类型
         */
        @JsonProperty("vehicle_type")
        private String vehicleType;
        /**
         * 所有人
         */
        @JsonProperty("owner")
        private String owner;
        /**
         * 住址
         */
        @JsonProperty("addr")
        private String addr;
        /**
         * 使用性质
         */
        @JsonProperty("use_character")
        private String useCharacter;
        /**
         * 品牌型号
         */
        @JsonProperty("model")
        private String model;
        /**
         * 车辆识别代号
         */
        @JsonProperty("vin")
        private String vin;
        /**
         * 发动机号码
         */
        @JsonProperty("engine_num")
        private String engineNum;
        /**
         * 注册日期
         */
        @JsonProperty("register_date")
        private String registerDate;
        /**
         * 发证日期
         */
        @JsonProperty("issue_date")
        private String issueDate;
        /**
         * 车牌号码
         */
        @JsonProperty("plate_num_b")
        private String plateNumB;
        /**
         * 号牌
         */
        @JsonProperty("record")
        private String record;
        /**
         * 核定载人数
         */
        @JsonProperty("passengers_num")
        private String passengersNum;
        /**
         * 总质量
         */
        @JsonProperty("total_quality")
        private String totalQuality;
        /**
         * 整备质量
         */
        @JsonProperty("prepare_quality")
        private String prepareQuality;

        public String getPlateNum() {
            return plateNum;
        }

        public void setPlateNum(String plateNum) {
            this.plateNum = plateNum;
        }

        public String getVehicleType() {
            return vehicleType;
        }

        public void setVehicleType(String vehicleType) {
            this.vehicleType = vehicleType;
        }

        public String getOwner() {
            return owner;
        }

        public void setOwner(String owner) {
            this.owner = owner;
        }

        public String getAddr() {
            return addr;
        }

        public void setAddr(String addr) {
            this.addr = addr;
        }

        public String getUseCharacter() {
            return useCharacter;
        }

        public void setUseCharacter(String useCharacter) {
            this.useCharacter = useCharacter;
        }

        public String getModel() {
            return model;
        }

        public void setModel(String model) {
            this.model = model;
        }

        public String getVin() {
            return vin;
        }

        public void setVin(String vin) {
            this.vin = vin;
        }

        public String getEngineNum() {
            return engineNum;
        }

        public void setEngineNum(String engineNum) {
            this.engineNum = engineNum;
        }

        public String getRegisterDate() {
            return registerDate;
        }

        public void setRegisterDate(String registerDate) {
            this.registerDate = registerDate;
        }

        public String getIssueDate() {
            return issueDate;
        }

        public void setIssueDate(String issueDate) {
            this.issueDate = issueDate;
        }

        public String getPlateNumB() {
            return plateNumB;
        }

        public void setPlateNumB(String plateNumB) {
            this.plateNumB = plateNumB;
        }

        public String getRecord() {
            return record;
        }

        public void setRecord(String record) {
            this.record = record;
        }

        public String getPassengersNum() {
            return passengersNum;
        }

        public void setPassengersNum(String passengersNum) {
            this.passengersNum = passengersNum;
        }

        public String getTotalQuality() {
            return totalQuality;
        }

        public void setTotalQuality(String totalQuality) {
            this.totalQuality = totalQuality;
        }

        public String getPrepareQuality() {
            return prepareQuality;
        }

        public void setPrepareQuality(String prepareQuality) {
            this.prepareQuality = prepareQuality;
        }
    }

    class WeChatBankcardOcrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatBankcardOcrResp extends WeChatBaseResp {
        /**
         * 银行卡号
         */
        @JsonProperty("number")
        private String number;

        public String getNumber() {
            return number;
        }

        public void setNumber(String number) {
            this.number = number;
        }
    }

    class WeChatBizlicenseOcrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatBizlicenseOcrRespCertPositionPosLeftTop {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatBizlicenseOcrRespCertPositionPosRightTop {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatBizlicenseOcrRespCertPositionPosRightBottom {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatBizlicenseOcrRespCertPositionPosLeftBottom {
        /**
         * x坐标
         */
        @JsonProperty("x")
        private Integer x;
        /**
         * y坐标
         */
        @JsonProperty("y")
        private Integer y;

        public Integer getX() {
            return x;
        }

        public void setX(Integer x) {
            this.x = x;
        }

        public Integer getY() {
            return y;
        }

        public void setY(Integer y) {
            this.y = y;
        }
    }

    class WeChatBizlicenseOcrRespCertPositionPos {
        /**
         * 左上角位置
         */
        @JsonProperty("left_top")
        private WeChatBizlicenseOcrRespCertPositionPosLeftTop leftTop;
        /**
         * 右上角位置
         */
        @JsonProperty("right_top")
        private WeChatBizlicenseOcrRespCertPositionPosRightTop rightTop;
        /**
         * 右下角位置
         */
        @JsonProperty("right_bottom")
        private WeChatBizlicenseOcrRespCertPositionPosRightBottom rightBottom;
        /**
         * 左下角位置
         */
        @JsonProperty("left_bottom")
        private WeChatBizlicenseOcrRespCertPositionPosLeftBottom leftBottom;

        public WeChatBizlicenseOcrRespCertPositionPosLeftTop getLeftTop() {
            return leftTop;
        }

        public void setLeftTop(WeChatBizlicenseOcrRespCertPositionPosLeftTop leftTop) {
            this.leftTop = leftTop;
        }

        public WeChatBizlicenseOcrRespCertPositionPosRightTop getRightTop() {
            return rightTop;
        }

        public void setRightTop(WeChatBizlicenseOcrRespCertPositionPosRightTop rightTop) {
            this.rightTop = rightTop;
        }

        public WeChatBizlicenseOcrRespCertPositionPosRightBottom getRightBottom() {
            return rightBottom;
        }

        public void setRightBottom(WeChatBizlicenseOcrRespCertPositionPosRightBottom rightBottom) {
            this.rightBottom = rightBottom;
        }

        public WeChatBizlicenseOcrRespCertPositionPosLeftBottom getLeftBottom() {
            return leftBottom;
        }

        public void setLeftBottom(WeChatBizlicenseOcrRespCertPositionPosLeftBottom leftBottom) {
            this.leftBottom = leftBottom;
        }
    }

    class WeChatBizlicenseOcrRespCertPosition {
        /**
         * 位置信息
         */
        @JsonProperty("pos")
        private WeChatBizlicenseOcrRespCertPositionPos pos;

        public WeChatBizlicenseOcrRespCertPositionPos getPos() {
            return pos;
        }

        public void setPos(WeChatBizlicenseOcrRespCertPositionPos pos) {
            this.pos = pos;
        }
    }

    class WeChatBizlicenseOcrRespImgSize {
        /**
         * 宽度
         */
        @JsonProperty("w")
        private Integer w;
        /**
         * 高度
         */
        @JsonProperty("h")
        private Integer h;

        public Integer getW() {
            return w;
        }

        public void setW(Integer w) {
            this.w = w;
        }

        public Integer getH() {
            return h;
        }

        public void setH(Integer h) {
            this.h = h;
        }
    }

    class WeChatBizlicenseOcrResp extends WeChatBaseResp {
        /**
         * 注册号
         */
        @JsonProperty("reg_num")
        private String regNum;
        /**
         * 编号
         */
        @JsonProperty("serial")
        private String serial;
        /**
         * 法定代表人姓名
         */
        @JsonProperty("legal_representative")
        private String legalRepresentative;
        /**
         * 企业名称
         */
        @JsonProperty("enterprise_name")
        private String enterpriseName;
        /**
         * 组成形式
         */
        @JsonProperty("type_of_organization")
        private String typeOfOrganization;
        /**
         * 经营场所/企业住所
         */
        @JsonProperty("address")
        private String address;
        /**
         * 公司类型
         */
        @JsonProperty("type_of_enterprise")
        private String typeOfEnterprise;
        /**
         * 经营范围
         */
        @JsonProperty("business_scope")
        private String businessScope;
        /**
         * 注册资本
         */
        @JsonProperty("registered_capital")
        private String registeredCapital;
        /**
         * 实收资本
         */
        @JsonProperty("paid_in_capital")
        private String paidInCapital;
        /**
         * 营业期限
         */
        @JsonProperty("valid_period")
        private String validPeriod;
        /**
         * 注册日期/成立日期
         */
        @JsonProperty("registered_date")
        private String registeredDate;
        /**
         * 营业执照位置
         */
        @JsonProperty("cert_position")
        private WeChatBizlicenseOcrRespCertPosition certPosition;
        /**
         * 图片大小
         */
        @JsonProperty("img_size")
        private WeChatBizlicenseOcrRespImgSize imgSize;

        public String getRegNum() {
            return regNum;
        }

        public void setRegNum(String regNum) {
            this.regNum = regNum;
        }

        public String getSerial() {
            return serial;
        }

        public void setSerial(String serial) {
            this.serial = serial;
        }

        public String getLegalRepresentative() {
            return legalRepresentative;
        }

        public void setLegalRepresentative(String legalRepresentative) {
            this.legalRepresentative = legalRepresentative;
        }

        public String getEnterpriseName() {
            return enterpriseName;
        }

        public void setEnterpriseName(String enterpriseName) {
            this.enterpriseName = enterpriseName;
        }

        public String getTypeOfOrganization() {
            return typeOfOrganization;
        }

        public void setTypeOfOrganization(String typeOfOrganization) {
            this.typeOfOrganization = typeOfOrganization;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getTypeOfEnterprise() {
            return typeOfEnterprise;
        }

        public void setTypeOfEnterprise(String typeOfEnterprise) {
            this.typeOfEnterprise = typeOfEnterprise;
        }

        public String getBusinessScope() {
            return businessScope;
        }

        public void setBusinessScope(String businessScope) {
            this.businessScope = businessScope;
        }

        public String getRegisteredCapital() {
            return registeredCapital;
        }

        public void setRegisteredCapital(String registeredCapital) {
            this.registeredCapital = registeredCapital;
        }

        public String getPaidInCapital() {
            return paidInCapital;
        }

        public void setPaidInCapital(String paidInCapital) {
            this.paidInCapital = paidInCapital;
        }

        public String getValidPeriod() {
            return validPeriod;
        }

        public void setValidPeriod(String validPeriod) {
            this.validPeriod = validPeriod;
        }

        public String getRegisteredDate() {
            return registeredDate;
        }

        public void setRegisteredDate(String registeredDate) {
            this.registeredDate = registeredDate;
        }

        public WeChatBizlicenseOcrRespCertPosition getCertPosition() {
            return certPosition;
        }

        public void setCertPosition(WeChatBizlicenseOcrRespCertPosition certPosition) {
            this.certPosition = certPosition;
        }

        public WeChatBizlicenseOcrRespImgSize getImgSize() {
            return imgSize;
        }

        public void setImgSize(WeChatBizlicenseOcrRespImgSize imgSize) {
            this.imgSize = imgSize;
        }
    }

    class WeChatDrivinglicenseocrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatDrivinglicenseocrResp extends WeChatBaseResp {
        /**
         * 证号
         */
        @JsonProperty("id_num")
        private String idNum;
        /**
         * 姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 性别
         */
        @JsonProperty("sex")
        private String sex;
        /**
         * 地址
         */
        @JsonProperty("address")
        private String address;
        /**
         * 出生日期
         */
        @JsonProperty("birth_date")
        private String birthDate;
        /**
         * 初次领证日期
         */
        @JsonProperty("issue_date")
        private String issueDate;
        /**
         * 准驾车型
         */
        @JsonProperty("car_class")
        private String carClass;
        /**
         * 有效期限起始日
         */
        @JsonProperty("valid_from")
        private String validFrom;
        /**
         * 有效期限终止日
         */
        @JsonProperty("valid_to")
        private String validTo;
        /**
         * 印章文构
         */
        @JsonProperty("official_seal")
        private String officialSeal;

        public String getIdNum() {
            return idNum;
        }

        public void setIdNum(String idNum) {
            this.idNum = idNum;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSex() {
            return sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getBirthDate() {
            return birthDate;
        }

        public void setBirthDate(String birthDate) {
            this.birthDate = birthDate;
        }

        public String getIssueDate() {
            return issueDate;
        }

        public void setIssueDate(String issueDate) {
            this.issueDate = issueDate;
        }

        public String getCarClass() {
            return carClass;
        }

        public void setCarClass(String carClass) {
            this.carClass = carClass;
        }

        public String getValidFrom() {
            return validFrom;
        }

        public void setValidFrom(String validFrom) {
            this.validFrom = validFrom;
        }

        public String getValidTo() {
            return validTo;
        }

        public void setValidTo(String validTo) {
            this.validTo = validTo;
        }

        public String getOfficialSeal() {
            return officialSeal;
        }

        public void setOfficialSeal(String officialSeal) {
            this.officialSeal = officialSeal;
        }
    }

    class WeChatIdcardOcrReq {
        /**
         * form-data 中媒体文件标识，有filename、filelength、content-
         * type等信息，传这个则不用传 img_url。
         * 非必填
         */
        @JsonProperty("img")
        private String img;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }

    class WeChatIdcardOcrResp extends WeChatBaseResp {
        /**
         * 正面或背面，Front / Back
         */
        @JsonProperty("type")
        private String type;
        /**
         * 正面返回，姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 正面返回，身份证号
         */
        @JsonProperty("id")
        private String id;
        /**
         * 背面返回，有效期
         */
        @JsonProperty("valid_date")
        private String validDate;
        /**
         * 正面返回，地址
         */
        @JsonProperty("addr")
        private String addr;
        /**
         * 正面返回，性别
         */
        @JsonProperty("gender")
        private String gender;
        /**
         * 正面返回，民族
         */
        @JsonProperty("nationality")
        private String nationality;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getValidDate() {
            return validDate;
        }

        public void setValidDate(String validDate) {
            this.validDate = validDate;
        }

        public String getAddr() {
            return addr;
        }

        public void setAddr(String addr) {
            this.addr = addr;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getNationality() {
            return nationality;
        }

        public void setNationality(String nationality) {
            this.nationality = nationality;
        }
    }
}
