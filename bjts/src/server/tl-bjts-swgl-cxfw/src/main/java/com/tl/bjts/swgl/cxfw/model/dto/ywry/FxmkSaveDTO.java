package com.tl.bjts.swgl.cxfw.model.dto.ywry;

/**
 * 说明：风险名库录入／修改入参
 * 说明：fxmkid 为空表示新增，非空表示修改；录入即生效，不设审核层级
 * 说明：业务员姓名/证件类型/备案企业/主管退税机关以证件号码从备案库权威带出，前端所传仅作参考
 * 说明：新增时 nsrsbh 必传，从 F2 带出的企业清单中选定单一企业；修改时企业不随变动，无需传
 * 作者：Mamf
 * 日期：2026-11-12
 */
public class FxmkSaveDTO {

    /**
     * 风险记录ID，新增为空，修改必填
     */
    private String fxmkid;

    /**
     * 证件号码，必填
     */
    private String zjhm;

    /**
     * 备案企业纳税人识别号，新增必填（单一企业，须为本辖区已备案企业之一）
     */
    private String nsrsbh;

    /**
     * 风险类型（字典 YWY_FXLX），必填
     */
    private String fxlx;

    /**
     * 风险情况描述，风险类型为「其他」时必填
     */
    private String fxms;

    /**
     * 标注期限（月），默认 12
     */
    private Integer bzqx;

    /**
     * 标注期限起 yyyy-MM-dd，必填
     */
    private String fxksrq;

    /**
     * 标注期限止 yyyy-MM-dd，必填
     */
    private String fxjsrq;

    /**
     * 业务员姓名（带出字段，可空，后端重取）
     */
    private String ywyxm;

    /**
     * 证件类型（带出字段，可空，后端重取）
     */
    private String zjlx;

    /**
     * 操作人代码（控制器按当前登录人回填）
     */
    private String czryDm;

    /**
     * 操作人名称（控制器按当前登录人回填）
     */
    private String czryMc;

    /**
     * 操作人主管退税机关代码（控制器按当前登录人回填，落 SWJGDM）
     */
    private String swjgDm;

    /**
     * 当前操作员辖区代码（控制器回填，用于「本辖区已备案」校验）
     */
    private String qxdm;

    public String getFxmkid() {
        return fxmkid;
    }

    public void setFxmkid(String fxmkid) {
        this.fxmkid = fxmkid;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getFxlx() {
        return fxlx;
    }

    public void setFxlx(String fxlx) {
        this.fxlx = fxlx;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }

    public Integer getBzqx() {
        return bzqx;
    }

    public void setBzqx(Integer bzqx) {
        this.bzqx = bzqx;
    }

    public String getFxksrq() {
        return fxksrq;
    }

    public void setFxksrq(String fxksrq) {
        this.fxksrq = fxksrq;
    }

    public String getFxjsrq() {
        return fxjsrq;
    }

    public void setFxjsrq(String fxjsrq) {
        this.fxjsrq = fxjsrq;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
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
        return "FxmkSaveDTO{" +
                "fxmkid='" + fxmkid + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", fxlx='" + fxlx + '\'' +
                ", bzqx=" + bzqx +
                ", fxksrq='" + fxksrq + '\'' +
                ", fxjsrq='" + fxjsrq + '\'' +
                '}';
    }
}
