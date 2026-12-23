package com.tl.bjts.swgl.glfw.model.dto.mgsp;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class MgspSaveDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键（修改必填）
     */
    private BigDecimal id;

    /**
     * 敏感商品代码
     */
    @NotEmpty(msg = "敏感商品代码不能为空")
    private String mgspDm;

    /**
     * 敏感商品名称
     */
    @NotEmpty(msg = "敏感商品名称不能为空")
    private String mgspMc;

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

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getMgspDm() {
        return mgspDm;
    }

    public void setMgspDm(String mgspDm) {
        this.mgspDm = mgspDm;
    }

    public String getMgspMc() {
        return mgspMc;
    }

    public void setMgspMc(String mgspMc) {
        this.mgspMc = mgspMc;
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
