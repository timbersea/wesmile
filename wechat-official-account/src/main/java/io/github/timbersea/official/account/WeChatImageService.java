package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 图像处理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatImageService {

    /**
     * 图片智能裁剪
     * 接口英文名：imgAiCrop
     * 本接口用于对图片主体区域进行智能识别和裁剪
     */
    @POST("cv/img/aicrop")
    WeChatImgAiCropResp imgAiCrop(
            @Query("img_url") String imgUrl,
            @Body WeChatImgAiCropReq req);

    /**
     * 二维码/条码识别
     * 接口英文名：imgQrcode
     * 识别图片中的二维码、条码、DataMatrix和PDF417
     */
    @POST("cv/img/qrcode")
    WeChatImgQrcodeResp imgQrcode(
            @Query("img_url") String imgUrl,
            @Body WeChatImgQrcodeReq req);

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

    class WeChatImgAiCropReq {
        /**
         * 图片文件，小于2M
         * 非必填
         */
        @JsonProperty("img")
        private String img;
        /**
         * 宽高比；如果提供多个宽高比，请以英文逗号“,”分隔，最多支
         * 持5个宽高比
         * 非必填
         */
        @JsonProperty("ratios")
        private String ratios;

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }

        public String getRatios() {
            return ratios;
        }

        public void setRatios(String ratios) {
            this.ratios = ratios;
        }
    }

    class WeChatImgAiCropRespResults {
        /**
         * 左上角x
         */
        @JsonProperty("crop_left")
        private Integer cropLeft;
        /**
         * 左上角y
         */
        @JsonProperty("crop_top")
        private Integer cropTop;
        /**
         * 右下角x
         */
        @JsonProperty("crop_right")
        private Integer cropRight;
        /**
         * 右下角y
         */
        @JsonProperty("crop_bottom")
        private Integer cropBottom;

        public Integer getCropLeft() {
            return cropLeft;
        }

        public void setCropLeft(Integer cropLeft) {
            this.cropLeft = cropLeft;
        }

        public Integer getCropTop() {
            return cropTop;
        }

        public void setCropTop(Integer cropTop) {
            this.cropTop = cropTop;
        }

        public Integer getCropRight() {
            return cropRight;
        }

        public void setCropRight(Integer cropRight) {
            this.cropRight = cropRight;
        }

        public Integer getCropBottom() {
            return cropBottom;
        }

        public void setCropBottom(Integer cropBottom) {
            this.cropBottom = cropBottom;
        }
    }

    class WeChatImgAiCropRespImgSize {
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

    class WeChatImgAiCropResp extends WeChatBaseResp {
        /**
         * 智能裁剪结果
         */
        @JsonProperty("results")
        private List<WeChatImgAiCropRespResults> results;
        /**
         * 图片大小
         */
        @JsonProperty("img_size")
        private WeChatImgAiCropRespImgSize imgSize;

        public List<WeChatImgAiCropRespResults> getResults() {
            return results;
        }

        public void setResults(List<WeChatImgAiCropRespResults> results) {
            this.results = results;
        }

        public WeChatImgAiCropRespImgSize getImgSize() {
            return imgSize;
        }

        public void setImgSize(WeChatImgAiCropRespImgSize imgSize) {
            this.imgSize = imgSize;
        }
    }

    class WeChatImgQrcodeReq {
        /**
         * 图片文件，限制小于 2 M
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

    class WeChatImgQrcodeRespCodeResultsPosLeftTop {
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

    class WeChatImgQrcodeRespCodeResultsPosRightTop {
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

    class WeChatImgQrcodeRespCodeResultsPosRightBottom {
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

    class WeChatImgQrcodeRespCodeResultsPosLeftBottom {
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

    class WeChatImgQrcodeRespCodeResultsPos {
        /**
         * 左上角位置
         */
        @JsonProperty("left_top")
        private WeChatImgQrcodeRespCodeResultsPosLeftTop leftTop;
        /**
         * 右上角位置
         */
        @JsonProperty("right_top")
        private WeChatImgQrcodeRespCodeResultsPosRightTop rightTop;
        /**
         * 右下角位置
         */
        @JsonProperty("right_bottom")
        private WeChatImgQrcodeRespCodeResultsPosRightBottom rightBottom;
        /**
         * 左下角位置
         */
        @JsonProperty("left_bottom")
        private WeChatImgQrcodeRespCodeResultsPosLeftBottom leftBottom;

        public WeChatImgQrcodeRespCodeResultsPosLeftTop getLeftTop() {
            return leftTop;
        }

        public void setLeftTop(WeChatImgQrcodeRespCodeResultsPosLeftTop leftTop) {
            this.leftTop = leftTop;
        }

        public WeChatImgQrcodeRespCodeResultsPosRightTop getRightTop() {
            return rightTop;
        }

        public void setRightTop(WeChatImgQrcodeRespCodeResultsPosRightTop rightTop) {
            this.rightTop = rightTop;
        }

        public WeChatImgQrcodeRespCodeResultsPosRightBottom getRightBottom() {
            return rightBottom;
        }

        public void setRightBottom(WeChatImgQrcodeRespCodeResultsPosRightBottom rightBottom) {
            this.rightBottom = rightBottom;
        }

        public WeChatImgQrcodeRespCodeResultsPosLeftBottom getLeftBottom() {
            return leftBottom;
        }

        public void setLeftBottom(WeChatImgQrcodeRespCodeResultsPosLeftBottom leftBottom) {
            this.leftBottom = leftBottom;
        }
    }

    class WeChatImgQrcodeRespCodeResults {
        /**
         * 码的类型
         */
        @JsonProperty("type_name")
        private String typeName;
        /**
         * 码的信息
         */
        @JsonProperty("data")
        private String data;
        /**
         * 码的坐标
         */
        @JsonProperty("pos")
        private WeChatImgQrcodeRespCodeResultsPos pos;

        public String getTypeName() {
            return typeName;
        }

        public void setTypeName(String typeName) {
            this.typeName = typeName;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }

        public WeChatImgQrcodeRespCodeResultsPos getPos() {
            return pos;
        }

        public void setPos(WeChatImgQrcodeRespCodeResultsPos pos) {
            this.pos = pos;
        }
    }

    class WeChatImgQrcodeRespImgSize {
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

    class WeChatImgQrcodeResp extends WeChatBaseResp {
        /**
         * 处理结果
         */
        @JsonProperty("code_results")
        private List<WeChatImgQrcodeRespCodeResults> codeResults;
        /**
         * 图片大小
         */
        @JsonProperty("img_size")
        private WeChatImgQrcodeRespImgSize imgSize;

        public List<WeChatImgQrcodeRespCodeResults> getCodeResults() {
            return codeResults;
        }

        public void setCodeResults(List<WeChatImgQrcodeRespCodeResults> codeResults) {
            this.codeResults = codeResults;
        }

        public WeChatImgQrcodeRespImgSize getImgSize() {
            return imgSize;
        }

        public void setImgSize(WeChatImgQrcodeRespImgSize imgSize) {
            this.imgSize = imgSize;
        }
    }
}
