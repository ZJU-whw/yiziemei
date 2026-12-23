package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/13 16:14
 * @description：
 */
public class TseYcQyQueryVO {

    /**
     * 登记序号
     */
    private String cpcode;

    /**
     * 纳税人电子档案号
     */
    private Long nsrdzdah;

    /**
     * 退税预测表ID
     */
    private Long id;

    /**
     * 退税计算方式
     */
    private String tsjsfs;

    /**
     * 预测退税额
     */
    private BigDecimal tse;

    /**
     * 统计状态
     */
    private String jdtjFlag;

    public String getJdtjFlag() {
        return this.jdtjFlag;

    }

    public void setJdtjFlag(String jdtjFlag) {
        this.jdtjFlag = jdtjFlag;
    }

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }

    public Long getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(Long nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
