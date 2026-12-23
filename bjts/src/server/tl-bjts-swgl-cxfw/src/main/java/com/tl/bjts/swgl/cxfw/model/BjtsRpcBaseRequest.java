package com.tl.bjts.swgl.cxfw.model;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @description
 * @author: Mamf
 * @date: 2026/11/10 19:43
 */
public class BjtsRpcBaseRequest {

    /**
     * 功能号，取值见 YwlyBizCodeEnum
     */
    @NotEmpty(msg = "【功能号】不能为空")
    private String bizCode;

    /**
     * 业务流水号，幂等键；同一次业务操作（含重试）使用同一个值
     */
    @NotEmpty(msg = "【业务流水号】不能为空")
    private String bizId;

    /**
     * 企业登记序号，由数据交换服务反查后传入
     */
    @NotEmpty(msg = "【企业登记序号】不能为空")
    private String djxh;

    /**
     * 纳税人识别号，由数据交换服务反查后传入
     */
    @NotEmpty(msg = "【纳税人识别号】不能为空")
    private String nsrsbh;

    /**
     * 企业名称，由数据交换服务反查后传入
     */
    @NotEmpty(msg = "【企业名称】不能为空")
    private String qyMc;

    /**
     * 主管退税机关代码，由数据交换服务反查后传入
     */
    @NotEmpty(msg = "【主管退税机关代码】不能为空")
    private String swjgdm;

    public String getBizCode() {
        return this.bizCode;

    }

    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    public String getBizId() {
        return this.bizId;

    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyMc() {
        return this.qyMc;

    }

    public void setQyMc(String qyMc) {
        this.qyMc = qyMc;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
