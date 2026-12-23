package com.tl.bjts.swgl.cxfw.model.dto.ywly;

/**
 * 说明：批量处理失败项
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBatchFailDTO {

    /**
     * 入参数组下标（从 1 开始）
     */
    private Integer index;

    /**
     * 备案ID
     */
    private Long baId;

    private String ywy;

    private String zjhm;

    /**
     * 细分错误码，见 YwlyRpcResultCode 中 3001~3011
     */
    private Integer errorCode;

    /**
     * 错误提示，可直接展示给用户
     */
    private String errorMsg;

    public String getYwy() {
        return this.ywy;

    }

    public void setYwy(String ywy) {
        this.ywy = ywy;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public YwlyBatchFailDTO() {
    }

    public YwlyBatchFailDTO(Integer index, Long baId, String ywy, String zjhm, Integer errorCode, String errorMsg) {
        this.index = index;
        this.baId = baId;
        this.ywy = ywy;
        this.zjhm = zjhm;
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public Long getBaId() {
        return baId;
    }

    public void setBaId(Long baId) {
        this.baId = baId;
    }

    public Integer getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
}
