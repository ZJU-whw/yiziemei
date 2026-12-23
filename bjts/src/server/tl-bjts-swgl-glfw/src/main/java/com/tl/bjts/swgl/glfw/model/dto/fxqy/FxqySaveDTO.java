package com.tl.bjts.swgl.glfw.model.dto.fxqy;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class FxqySaveDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键（修改必填）
     */
    private BigDecimal id;

    /**
     * 企业税号
     */
    @NotEmpty(msg = "企业税号不能为空")
    private String qysbh;

    /**
     * 企业名称
     */
    @NotEmpty(msg = "企业名称不能为空")
    private String qymc;

    /**
     * 有效期起 yyyy-MM-dd
     */
    private Date yxqQ;

    /**
     * 有效期止 yyyy-MM-dd
     */
    private Date yxqZ;

    /**
     * 风险描述
     */
    private String fxms;

    /**
     * 启用标志(Y/N)
     */
    @NotEmpty(msg = "启用标志不能为空")
    private String qybz;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getQysbh() {
        return qysbh;
    }

    public void setQysbh(String qysbh) {
        this.qysbh = qysbh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public Date getYxqQ() {
        return yxqQ;
    }

    public void setYxqQ(Date yxqQ) {
        this.yxqQ = yxqQ;
    }

    public Date getYxqZ() {
        return yxqZ;
    }

    public void setYxqZ(Date yxqZ) {
        this.yxqZ = yxqZ;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }
}
