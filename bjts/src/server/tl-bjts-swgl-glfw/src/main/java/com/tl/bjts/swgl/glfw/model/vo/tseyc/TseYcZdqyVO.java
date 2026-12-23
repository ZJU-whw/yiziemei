package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @author ：wanglintao
 * @date ：2024/5/16 16:01
 */
public class TseYcZdqyVO {
    /**
     * 纳税人电子档案号
     */
    @JsonIgnore
    private BigDecimal nsrdzdah;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关简称
     */
    private String swjgJc;

    /**
     * 纳税人名称
     */
    @ExcelSetting(colTitleName = "纳税人名称",isFirst=true)
    private String nsrmc;

    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    /**
     * 退税计算方式代码
     */
    private String tsjsfsDm;
    /**
     * 退税计算方式
     */
    private String tsjsfs;
    /**
     * 重点户标志
     */
    private String zdhbz;
    /**
     * 启用标记
     */
    private String qybj;
    /**
     * 启用标记中文
     */
    private String qybjZh;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgJc() {
        return swjgJc;
    }

    public void setSwjgJc(String swjgJc) {
        this.swjgJc = swjgJc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm;
    }

    public String getZdhbz() {
        return zdhbz;
    }

    public void setZdhbz(String zdhbz) {
        this.zdhbz = zdhbz;
    }

    public String getQybj() {
        return qybj;
    }

    public void setQybj(String qybj) {
        this.qybj = qybj;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getQybjZh() {
        return qybjZh;
    }

    public void setQybjZh(String qybjZh) {
        this.qybjZh = qybjZh;
    }

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public void dealTsjsfs(){
        //退税计算方式
        if (TlConst.TSJSFS_SC.equals(tsjsfsDm)){
            this.setTsjsfs(TlConst.TSJSFS_SC_NAME);
        }else if (TlConst.TSJSFS_WM.equals(tsjsfsDm)){
            this.setTsjsfs(TlConst.TSJSFS_WM_NAME);
        }
    }

    @Override
    public String toString() {
        return "TseYcZdqyVO{" +
                "swjgDm='" + swjgDm + '\'' +
                ", swjgJc='" + swjgJc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", tsjsfsDm='" + tsjsfsDm + '\'' +
                ", tsjsfs='" + tsjsfs + '\'' +
                ", zdhbz='" + zdhbz + '\'' +
                ", qybj='" + qybj + '\'' +
                ", qybjZh='" + qybjZh + '\'' +
                '}';
    }
}
