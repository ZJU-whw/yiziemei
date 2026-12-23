package com.tl.bjts.swgl.dzba.model.dto.file;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 查看pdf
 * @作者: likun
 * @时间: 2021/3/25 17:55
 */
public class FileViewPdfDTO {
    @NotEmpty(msg = "业务类型不能为空")
    private String bizType;
    @NotEmpty(msg = "业务主键不能为空")
    private Long bizKey;

    /**
     *  返回信息是否设置文件流（base64编码），默认为false
     *  当是通过WEB端调用，则设置为true
     */
    private Boolean setFileStreamFlag = false;

    public String getBizType() {
        return bizType;
    }

    public void setBizType(String bizType) {
        this.bizType = bizType;
    }

    public Long getBizKey() {
        return bizKey;
    }

    public void setBizKey(Long bizKey) {
        this.bizKey = bizKey;
    }

    public Boolean getSetFileStreamFlag() {
        return setFileStreamFlag;
    }

    public void setSetFileStreamFlag(Boolean setFileStreamFlag) {
        this.setFileStreamFlag = setFileStreamFlag;
    }
}
