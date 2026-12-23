package com.tl.bjts.swgl.cxfw.model.dto.ywry;

/**
 * 说明：风险名库解除／撤销入参
 * 说明：一期统一为「撤销」动作，FXZT 置 3，历史作为留痕保留
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class FxmkReleaseDTO {

    /**
     * 风险记录ID，必填
     */
    private String fxmkid;

    /**
     * 解除/撤销原因，必填
     */
    private String jcyy;

    /**
     * 操作人代码（控制器回填）
     */
    private String czryDm;

    /**
     * 操作人名称（控制器回填）
     */
    private String czryMc;

    /**
     * 操作人主管退税机关代码（控制器回填，用于跨机关维护校验）
     */
    private String swjgDm;

    /**
     * 当前操作员辖区代码（控制器回填）
     */
    private String qxdm;

    public String getFxmkid() {
        return fxmkid;
    }

    public void setFxmkid(String fxmkid) {
        this.fxmkid = fxmkid;
    }

    public String getJcyy() {
        return jcyy;
    }

    public void setJcyy(String jcyy) {
        this.jcyy = jcyy;
    }

    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public String getCzryMc() {
        return czryMc;
    }

    public void setCzryMc(String czryMc) {
        this.czryMc = czryMc;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    @Override
    public String toString() {
        return "FxmkReleaseDTO{" +
                "fxmkid='" + fxmkid + '\'' +
                ", jcyy='" + jcyy + '\'' +
                '}';
    }
}
