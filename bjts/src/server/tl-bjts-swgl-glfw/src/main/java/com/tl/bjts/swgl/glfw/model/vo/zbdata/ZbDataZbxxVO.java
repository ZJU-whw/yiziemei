package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataZbxxVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 指标标识
     */
    private String zbId;

    /**
     * 指标名称
     */
    private String zbSname;

    /**
     * 报告期值
     */
    private String zbVal;

    /**
     * 坏点
     */
    private String badpoint;

    /**
     * 基期值
     */
    private String zbValJq;

    /**
     * 基期坏点
     */
    private String badpointJq;

    public String getZbId() {
        return zbId;
    }

    public void setZbId(String zbId) {
        this.zbId = zbId;
    }

    public String getZbSname() {
        return zbSname;
    }

    public void setZbSname(String zbSname) {
        this.zbSname = zbSname;
    }

    public String getZbVal() {
        return zbVal;
    }

    public void setZbVal(String zbVal) {
        this.zbVal = zbVal;
    }

    public String getBadpoint() {
        return badpoint;
    }

    public void setBadpoint(String badpoint) {
        this.badpoint = badpoint;
    }

    public String getZbValJq() {
        return zbValJq;
    }

    public void setZbValJq(String zbValJq) {
        this.zbValJq = zbValJq;
    }

    public String getBadpointJq() {
        return badpointJq;
    }

    public void setBadpointJq(String badpointJq) {
        this.badpointJq = badpointJq;
    }
}
