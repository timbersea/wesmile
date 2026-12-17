package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 地址管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopAddressService {

    /**
     * 添加地址
     * 接口英文名：addaddress
     * 可通过该接口添加地址
     */
    @POST("channels/ec/merchant/address/add")
    WeChatAddaddressResp addaddress(
            @Body WeChatAddaddressReq req);

    /**
     * 获取地址列表
     * 接口英文名：getaddresslist
     * 可通过该接口获取地址列表
     */
    @POST("channels/ec/merchant/address/list")
    WeChatGetaddresslistResp getaddresslist(
            @Body WeChatGetaddresslistReq req);

    /**
     * 获取地址详情
     * 接口英文名：getaddress
     * 可通过该接口获取地址详情
     */
    @POST("channels/ec/merchant/address/get")
    WeChatGetaddressResp getaddress(
            @Body WeChatGetaddressReq req);

    /**
     * 更新地址
     * 接口英文名：updateaddress
     * 可通过该接口更新地址
     */
    @POST("channels/ec/merchant/address/update")
    WeChatUpdateaddressResp updateaddress(
            @Body WeChatUpdateaddressReq req);

    /**
     * 删除地址
     * 接口英文名：deleteaddress
     * 可通过该接口删除地址
     */
    @POST("channels/ec/merchant/address/delete")
    WeChatDeleteaddressResp deleteaddress(
            @Body WeChatDeleteaddressReq req);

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

    class WeChatAddaddressReqAddressDetailAddressInfo {
        /**
         * 收货人姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
         */
        @JsonProperty("house_number")
        private String houseNumber;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountyName() {
            return countyName;
        }

        public void setCountyName(String countyName) {
            this.countyName = countyName;
        }

        public String getDetailInfo() {
            return detailInfo;
        }

        public void setDetailInfo(String detailInfo) {
            this.detailInfo = detailInfo;
        }

        public String getNationalCode() {
            return nationalCode;
        }

        public void setNationalCode(String nationalCode) {
            this.nationalCode = nationalCode;
        }

        public String getTelNumber() {
            return telNumber;
        }

        public void setTelNumber(String telNumber) {
            this.telNumber = telNumber;
        }

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatAddaddressReqAddressDetailAddressType {
        /**
         * 1:表示同城配送
         * 非必填
         */
        @JsonProperty("same_city")
        private Integer sameCity;
        /**
         * 1:表示用户自提
         * 非必填
         */
        @JsonProperty("pickup")
        private Integer pickup;

        public Integer getSameCity() {
            return sameCity;
        }

        public void setSameCity(Integer sameCity) {
            this.sameCity = sameCity;
        }

        public Integer getPickup() {
            return pickup;
        }

        public void setPickup(Integer pickup) {
            this.pickup = pickup;
        }
    }

    class WeChatAddaddressReqAddressDetail {
        /**
         * 地址id
         */
        @JsonProperty("address_id")
        private Integer addressId;
        /**
         * 联系人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 地区信息
         */
        @JsonProperty("address_info")
        private WeChatAddaddressReqAddressDetailAddressInfo addressInfo;
        /**
         * 座机
         * 非必填
         */
        @JsonProperty("landline")
        private String landline;
        /**
         * 是否为发货地址
         */
        @JsonProperty("send_addr")
        private Boolean sendAddr;
        /**
         * 是否为收货地址
         */
        @JsonProperty("default_send")
        private Boolean defaultSend;
        /**
         * 是否为默认发货地址
         */
        @JsonProperty("recv_addr")
        private Boolean recvAddr;
        /**
         * 是否为默认收货地址
         */
        @JsonProperty("default_recv")
        private Boolean defaultRecv;
        /**
         * 创建时间戳（秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳（秒）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 线下配送地址类型
         */
        @JsonProperty("address_type")
        private WeChatAddaddressReqAddressDetailAddressType addressType;

        public Integer getAddressId() {
            return addressId;
        }

        public void setAddressId(Integer addressId) {
            this.addressId = addressId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatAddaddressReqAddressDetailAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatAddaddressReqAddressDetailAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public String getLandline() {
            return landline;
        }

        public void setLandline(String landline) {
            this.landline = landline;
        }

        public Boolean getSendAddr() {
            return sendAddr;
        }

        public void setSendAddr(Boolean sendAddr) {
            this.sendAddr = sendAddr;
        }

        public Boolean getDefaultSend() {
            return defaultSend;
        }

        public void setDefaultSend(Boolean defaultSend) {
            this.defaultSend = defaultSend;
        }

        public Boolean getRecvAddr() {
            return recvAddr;
        }

        public void setRecvAddr(Boolean recvAddr) {
            this.recvAddr = recvAddr;
        }

        public Boolean getDefaultRecv() {
            return defaultRecv;
        }

        public void setDefaultRecv(Boolean defaultRecv) {
            this.defaultRecv = defaultRecv;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public WeChatAddaddressReqAddressDetailAddressType getAddressType() {
            return addressType;
        }

        public void setAddressType(WeChatAddaddressReqAddressDetailAddressType addressType) {
            this.addressType = addressType;
        }
    }

    class WeChatAddaddressReq {
        /**
         * 地址信息
         */
        @JsonProperty("address_detail")
        private WeChatAddaddressReqAddressDetail addressDetail;

        public WeChatAddaddressReqAddressDetail getAddressDetail() {
            return addressDetail;
        }

        public void setAddressDetail(WeChatAddaddressReqAddressDetail addressDetail) {
            this.addressDetail = addressDetail;
        }
    }

    class WeChatAddaddressResp extends WeChatBaseResp {
        /**
         * 新的地址id
         */
        @JsonProperty("address_id")
        private String addressId;

        public String getAddressId() {
            return addressId;
        }

        public void setAddressId(String addressId) {
            this.addressId = addressId;
        }
    }

    class WeChatGetaddresslistReq {
        /**
         * 获取的偏移量
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 获取的个数
         */
        @JsonProperty("limit")
        private Integer limit;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }
    }

    class WeChatGetaddresslistResp extends WeChatBaseResp {
        /**
         * 地址id列表
         */
        @JsonProperty("address_id_list")
        private List<Integer> addressIdList;

        public List<Integer> getAddressIdList() {
            return addressIdList;
        }

        public void setAddressIdList(List<Integer> addressIdList) {
            this.addressIdList = addressIdList;
        }
    }

    class WeChatGetaddressReq {
        /**
         * 地址id
         */
        @JsonProperty("address_id")
        private String addressId;

        public String getAddressId() {
            return addressId;
        }

        public void setAddressId(String addressId) {
            this.addressId = addressId;
        }
    }

    class WeChatGetaddressRespAddressDetailAddressInfo {
        /**
         * 收货人姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         */
        @JsonProperty("house_number")
        private String houseNumber;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountyName() {
            return countyName;
        }

        public void setCountyName(String countyName) {
            this.countyName = countyName;
        }

        public String getDetailInfo() {
            return detailInfo;
        }

        public void setDetailInfo(String detailInfo) {
            this.detailInfo = detailInfo;
        }

        public String getNationalCode() {
            return nationalCode;
        }

        public void setNationalCode(String nationalCode) {
            this.nationalCode = nationalCode;
        }

        public String getTelNumber() {
            return telNumber;
        }

        public void setTelNumber(String telNumber) {
            this.telNumber = telNumber;
        }

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatGetaddressRespAddressDetailAddressType {
        /**
         * 1:表示同城配送
         */
        @JsonProperty("same_city")
        private Integer sameCity;
        /**
         * 1:表示用户自提
         */
        @JsonProperty("pickup")
        private Integer pickup;

        public Integer getSameCity() {
            return sameCity;
        }

        public void setSameCity(Integer sameCity) {
            this.sameCity = sameCity;
        }

        public Integer getPickup() {
            return pickup;
        }

        public void setPickup(Integer pickup) {
            this.pickup = pickup;
        }
    }

    class WeChatGetaddressRespAddressDetail {
        /**
         * 地址id
         */
        @JsonProperty("address_id")
        private Integer addressId;
        /**
         * 联系人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 地区信息
         */
        @JsonProperty("address_info")
        private WeChatGetaddressRespAddressDetailAddressInfo addressInfo;
        /**
         * 座机
         */
        @JsonProperty("landline")
        private String landline;
        /**
         * 是否为发货地址
         */
        @JsonProperty("send_addr")
        private Boolean sendAddr;
        /**
         * 是否为默认发货地址
         */
        @JsonProperty("default_send")
        private Boolean defaultSend;
        /**
         * 是否为收货地址
         */
        @JsonProperty("recv_addr")
        private Boolean recvAddr;
        /**
         * 是否为默认收货地址
         */
        @JsonProperty("default_recv")
        private Boolean defaultRecv;
        /**
         * 创建时间戳（秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳（秒）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 线下配送地址类型
         */
        @JsonProperty("address_type")
        private WeChatGetaddressRespAddressDetailAddressType addressType;

        public Integer getAddressId() {
            return addressId;
        }

        public void setAddressId(Integer addressId) {
            this.addressId = addressId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatGetaddressRespAddressDetailAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatGetaddressRespAddressDetailAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public String getLandline() {
            return landline;
        }

        public void setLandline(String landline) {
            this.landline = landline;
        }

        public Boolean getSendAddr() {
            return sendAddr;
        }

        public void setSendAddr(Boolean sendAddr) {
            this.sendAddr = sendAddr;
        }

        public Boolean getDefaultSend() {
            return defaultSend;
        }

        public void setDefaultSend(Boolean defaultSend) {
            this.defaultSend = defaultSend;
        }

        public Boolean getRecvAddr() {
            return recvAddr;
        }

        public void setRecvAddr(Boolean recvAddr) {
            this.recvAddr = recvAddr;
        }

        public Boolean getDefaultRecv() {
            return defaultRecv;
        }

        public void setDefaultRecv(Boolean defaultRecv) {
            this.defaultRecv = defaultRecv;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public WeChatGetaddressRespAddressDetailAddressType getAddressType() {
            return addressType;
        }

        public void setAddressType(WeChatGetaddressRespAddressDetailAddressType addressType) {
            this.addressType = addressType;
        }
    }

    class WeChatGetaddressResp extends WeChatBaseResp {
        /**
         * 地址详情
         */
        @JsonProperty("address_detail")
        private WeChatGetaddressRespAddressDetail addressDetail;

        public WeChatGetaddressRespAddressDetail getAddressDetail() {
            return addressDetail;
        }

        public void setAddressDetail(WeChatGetaddressRespAddressDetail addressDetail) {
            this.addressDetail = addressDetail;
        }
    }

    class WeChatUpdateaddressReqAddressDetailAddressInfo {
        /**
         * 收货人姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
         */
        @JsonProperty("house_number")
        private String houseNumber;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountyName() {
            return countyName;
        }

        public void setCountyName(String countyName) {
            this.countyName = countyName;
        }

        public String getDetailInfo() {
            return detailInfo;
        }

        public void setDetailInfo(String detailInfo) {
            this.detailInfo = detailInfo;
        }

        public String getNationalCode() {
            return nationalCode;
        }

        public void setNationalCode(String nationalCode) {
            this.nationalCode = nationalCode;
        }

        public String getTelNumber() {
            return telNumber;
        }

        public void setTelNumber(String telNumber) {
            this.telNumber = telNumber;
        }

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatUpdateaddressReqAddressDetailAddressType {
        /**
         * 1:表示同城配送
         * 非必填
         */
        @JsonProperty("same_city")
        private Integer sameCity;
        /**
         * 1:表示用户自提
         * 非必填
         */
        @JsonProperty("pickup")
        private Integer pickup;

        public Integer getSameCity() {
            return sameCity;
        }

        public void setSameCity(Integer sameCity) {
            this.sameCity = sameCity;
        }

        public Integer getPickup() {
            return pickup;
        }

        public void setPickup(Integer pickup) {
            this.pickup = pickup;
        }
    }

    class WeChatUpdateaddressReqAddressDetail {
        /**
         * 地址id
         */
        @JsonProperty("address_id")
        private Integer addressId;
        /**
         * 联系人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 地区信息
         */
        @JsonProperty("address_info")
        private WeChatUpdateaddressReqAddressDetailAddressInfo addressInfo;
        /**
         * 座机
         * 非必填
         */
        @JsonProperty("landline")
        private String landline;
        /**
         * 是否为发货地址
         */
        @JsonProperty("send_addr")
        private Boolean sendAddr;
        /**
         * 是否为收货地址
         */
        @JsonProperty("default_send")
        private Boolean defaultSend;
        /**
         * 是否为默认发货地址
         */
        @JsonProperty("recv_addr")
        private Boolean recvAddr;
        /**
         * 是否为默认收货地址
         */
        @JsonProperty("default_recv")
        private Boolean defaultRecv;
        /**
         * 创建时间戳（秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳（秒）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 线下配送地址类型
         */
        @JsonProperty("address_type")
        private WeChatUpdateaddressReqAddressDetailAddressType addressType;

        public Integer getAddressId() {
            return addressId;
        }

        public void setAddressId(Integer addressId) {
            this.addressId = addressId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatUpdateaddressReqAddressDetailAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatUpdateaddressReqAddressDetailAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public String getLandline() {
            return landline;
        }

        public void setLandline(String landline) {
            this.landline = landline;
        }

        public Boolean getSendAddr() {
            return sendAddr;
        }

        public void setSendAddr(Boolean sendAddr) {
            this.sendAddr = sendAddr;
        }

        public Boolean getDefaultSend() {
            return defaultSend;
        }

        public void setDefaultSend(Boolean defaultSend) {
            this.defaultSend = defaultSend;
        }

        public Boolean getRecvAddr() {
            return recvAddr;
        }

        public void setRecvAddr(Boolean recvAddr) {
            this.recvAddr = recvAddr;
        }

        public Boolean getDefaultRecv() {
            return defaultRecv;
        }

        public void setDefaultRecv(Boolean defaultRecv) {
            this.defaultRecv = defaultRecv;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public WeChatUpdateaddressReqAddressDetailAddressType getAddressType() {
            return addressType;
        }

        public void setAddressType(WeChatUpdateaddressReqAddressDetailAddressType addressType) {
            this.addressType = addressType;
        }
    }

    class WeChatUpdateaddressReq {
        /**
         * 地址信息
         */
        @JsonProperty("address_detail")
        private WeChatUpdateaddressReqAddressDetail addressDetail;

        public WeChatUpdateaddressReqAddressDetail getAddressDetail() {
            return addressDetail;
        }

        public void setAddressDetail(WeChatUpdateaddressReqAddressDetail addressDetail) {
            this.addressDetail = addressDetail;
        }
    }

    class WeChatUpdateaddressResp extends WeChatBaseResp {
    }

    class WeChatDeleteaddressReq {
        /**
         * 地址id
         */
        @JsonProperty("address_id")
        private String addressId;

        public String getAddressId() {
            return addressId;
        }

        public void setAddressId(String addressId) {
            this.addressId = addressId;
        }
    }

    class WeChatDeleteaddressResp extends WeChatBaseResp {
    }
}
