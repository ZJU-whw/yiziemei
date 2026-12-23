package com.tl.bjts.swgl.glfw.model.dto.fxdq;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class FxdqSaveDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键（修改必填）
     */
    private BigDecimal id;

    /**
     * 行政区划代码
     */
    @NotEmpty(msg = "行政区划代码不能为空")
    private String xzqhDm;

    /**
     * 行政区划名称
     */
    @NotEmpty(msg = "行政区划名称不能为空")
    private String xzqhMc;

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

    public String getXzqhDm() {
        return xzqhDm;
    }

    public void setXzqhDm(String xzqhDm) {
        this.xzqhDm = xzqhDm;
    }

    public String getXzqhMc() {
        return xzqhMc;
    }

    public void setXzqhMc(String xzqhMc) {
        this.xzqhMc = xzqhMc;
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
