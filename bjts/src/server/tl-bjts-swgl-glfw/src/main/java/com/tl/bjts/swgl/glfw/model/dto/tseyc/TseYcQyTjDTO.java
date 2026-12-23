package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author whg
 * @create 2024/5/14 9:19
 * @description：
 */
public class TseYcQyTjDTO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 纳税人电子档案号
     */
    private Long nsrdzdah;

    /**
     * 统计年度
     */
    private String tjnd;

    /**
     * 统计月份
     */
    private String tjyf;

    /**
     * 统计免抵额
     */
    private BigDecimal tjMde;

    /**
     * 统计退税额
     */
    private BigDecimal tjTse;

    /**
     * 统计时间
     */
    private Date tjTime;

    /**
     * 误差额
     */
    private BigDecimal wce;

    /**
     * 误差率
     */
    private BigDecimal wclv;

    /**
     * 统计标志：0-待统计、1-统计完成、2-统计失败
     */
    private String tjFlag;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(Long nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getTjMde() {
        return tjMde;
    }

    public void setTjMde(BigDecimal tjMde) {
        this.tjMde = tjMde;
    }

    public BigDecimal getTjTse() {
        return tjTse;
    }

    public void setTjTse(BigDecimal tjTse) {
        this.tjTse = tjTse;
    }

    public Date getTjTime() {
        return tjTime;
    }

    public void setTjTime(Date tjTime) {
        this.tjTime = tjTime;
    }

    public BigDecimal getWce() {
        return wce;
    }

    public void setWce(BigDecimal wce) {
        this.wce = wce;
    }

    public BigDecimal getWclv() {
        return wclv;
    }

    public void setWclv(BigDecimal wclv) {
        this.wclv = wclv;
    }

    public String getTjFlag() {
        return tjFlag;
    }

    public void setTjFlag(String tjFlag) {
        this.tjFlag = tjFlag;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
