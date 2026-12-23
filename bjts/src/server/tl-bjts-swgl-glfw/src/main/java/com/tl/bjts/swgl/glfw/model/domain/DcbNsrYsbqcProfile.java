package com.tl.bjts.swgl.glfw.model.domain;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author ：wanglintao
 * @date ：2024/5/16 17:35
 */
public class DcbNsrYsbqcProfile {
    /**
     * 纳税人电子档案号
     */
    private BigDecimal nsrdzdah;
    /**
     * 权限类型
     */
    private String qxlx;
    /**
     * 启用标记
     */
    private String qybj;

    /**
     * 退税计算方式代码
     */
    private String tsjsfsDm;
    /**
     * 重点户标志
     */
    private String zdhbz;
    /**
     * 创建时间
     */
    private Date crtime;

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getQxlx() {
        return qxlx;
    }

    public void setQxlx(String qxlx) {
        this.qxlx = qxlx;
    }

    public String getQybj() {
        return qybj;
    }

    public void setQybj(String qybj) {
        this.qybj = qybj;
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

    public Date getCrtime() {
        return crtime;
    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    @Override
    public String toString() {
        return "DcbNsrYsbqcProfile{" +
                "nsrdzdah=" + nsrdzdah +
                ", qxlx='" + qxlx + '\'' +
                ", qybj='" + qybj + '\'' +
                ", tsjsfsDm='" + tsjsfsDm + '\'' +
                ", zdhbz='" + zdhbz + '\'' +
                ", crtime=" + crtime +
                '}';
    }
}
