package com.tl.bjts.swgl.glfw.model.dto.fxdq;

import com.tl.common.ext.model.BaseListDTO;

import java.io.Serializable;
import java.util.List;

public class FxdqListDTO  extends BaseListDTO implements Serializable{

    private static final long serialVersionUID = 1L;

    /**
     * 录入税务机关
     */
    private String swjgDm;

    private List<String> preSwjgList;

    /**
     * 行政区划
     */
    private String xzqh;

    /**
     * 有效期起
     */
    private String yxqQ;

    /**
     * 有效期止
     */
    private String yxqZ;

    /**
     * 风险描述
     */
    private String fxms;

    /**
     * 启用标志
     */
    private String qybz = "Y";

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public List<String> getPreSwjgList() {
        return preSwjgList;
    }

    public void setPreSwjgList(List<String> preSwjgList) {
        this.preSwjgList = preSwjgList;
    }

    public String getXzqh() {
        return xzqh;
    }

    public void setXzqh(String xzqh) {
        this.xzqh = xzqh;
    }

    public String getYxqQ() {
        return yxqQ;
    }

    public void setYxqQ(String yxqQ) {
        this.yxqQ = yxqQ;
    }

    public String getYxqZ() {
        return yxqZ;
    }

    public void setYxqZ(String yxqZ) {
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
