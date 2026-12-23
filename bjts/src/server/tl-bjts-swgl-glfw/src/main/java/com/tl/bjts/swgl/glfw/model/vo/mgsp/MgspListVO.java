package com.tl.bjts.swgl.glfw.model.vo.mgsp;

import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;

public class MgspListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private int id;

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst=true)
    private String swjgDm;

    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgMc;

    /**
     * 敏感商品代码
     */
    @ExcelSetting(colTitleName = "敏感商品代码")
    private String mgspDm;

    /**
     * 敏感商品名称
     */
    @ExcelSetting(colTitleName = "敏感商品名称")
    private String mgspMc;

    /**
     * 有效期起
     */
    @ExcelSetting(colTitleName = "有效期起")
    private String yxqQ;

    /**
     * 有效期止
     */
    @ExcelSetting(colTitleName = "有效期止")
    private String yxqZ;

    /**
     * 风险描述
     */
    @ExcelSetting(colTitleName = "风险描述")
    private String fxms;

    /**
     * 启用标志代码
     */
    private String qybz;

    /**
     * 启用标志名称
     */
    @ExcelSetting(colTitleName = "启用标志")
    private String qybzMc;

    /**
     * 录入人
     */
    @ExcelSetting(colTitleName = "录入人")
    private String crCzrymc;

    /**
     * 录入时间
     */
    @ExcelSetting(colTitleName = "录入时间")
    private String crTime;

    /**
     * 修改人
     */
    @ExcelSetting(colTitleName = "修改人")
    private String upCzrymc;

    /**
     * 修改时间
     */
    @ExcelSetting(colTitleName = "修改时间")
    private String upTime;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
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

    public String getQybzMc() {
        return qybzMc;
    }

    public void setQybzMc(String qybzMc) {
        this.qybzMc = qybzMc;
    }

    public String getCrCzrymc() {
        return crCzrymc;
    }

    public void setCrCzrymc(String crCzrymc) {
        this.crCzrymc = crCzrymc;
    }

    public String getCrTime() {
        return crTime;
    }

    public void setCrTime(String crTime) {
        this.crTime = crTime;
    }

    public String getUpCzrymc() {
        return upCzrymc;
    }

    public void setUpCzrymc(String upCzrymc) {
        this.upCzrymc = upCzrymc;
    }

    public String getUpTime() {
        return upTime;
    }

    public void setUpTime(String upTime) {
        this.upTime = upTime;
    }
}
