package com.tl.bjts.fetch.data.model.vo;

import java.math.BigDecimal;

/**
 * @Author：Mamf
 * @Date: 2019/8/22.
 * @Description:
 */
public class QysbDsbdVo {

    private String sb_ym;
    private String dataType;

    private BigDecimal rmb_amt;
    private BigDecimal rmb_ce;

    private BigDecimal tzbmzdkse;
    private BigDecimal bmzdkdje;
    private BigDecimal bmzdkse;
    private BigDecimal bmzdkse_ce;
    private BigDecimal jzbmzdkdje;

    private BigDecimal tzmdtse;
    private BigDecimal mdtdje;
    private BigDecimal mdtse;
    private BigDecimal jzmdtdje;

    public String getSb_ym() {
        return sb_ym;
    }

    public void setSb_ym(String sb_ym) {
        this.sb_ym = sb_ym;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public BigDecimal getRmb_amt() {
        return rmb_amt;
    }

    public void setRmb_amt(BigDecimal rmb_amt) {
        this.rmb_amt = rmb_amt;
    }

    public BigDecimal getRmb_ce() {
        return rmb_ce;
    }

    public void setRmb_ce(BigDecimal rmb_ce) {
        this.rmb_ce = rmb_ce;
    }

    public BigDecimal getTzbmzdkse() {
        return tzbmzdkse;
    }

    public void setTzbmzdkse(BigDecimal tzbmzdkse) {
        this.tzbmzdkse = tzbmzdkse;
    }

    public BigDecimal getBmzdkdje() {
        return bmzdkdje;
    }

    public void setBmzdkdje(BigDecimal bmzdkdje) {
        this.bmzdkdje = bmzdkdje;
    }

    public BigDecimal getBmzdkse() {
        return bmzdkse;
    }

    public void setBmzdkse(BigDecimal bmzdkse) {
        this.bmzdkse = bmzdkse;
    }

    public BigDecimal getBmzdkse_ce() {
        return bmzdkse_ce;
    }

    public void setBmzdkse_ce(BigDecimal bmzdkse_ce) {
        this.bmzdkse_ce = bmzdkse_ce;
    }

    public BigDecimal getJzbmzdkdje() {
        return jzbmzdkdje;
    }

    public void setJzbmzdkdje(BigDecimal jzbmzdkdje) {
        this.jzbmzdkdje = jzbmzdkdje;
    }

    public BigDecimal getTzmdtse() {
        return tzmdtse;
    }

    public void setTzmdtse(BigDecimal tzmdtse) {
        this.tzmdtse = tzmdtse;
    }

    public BigDecimal getMdtdje() {
        return mdtdje;
    }

    public void setMdtdje(BigDecimal mdtdje) {
        this.mdtdje = mdtdje;
    }

    public BigDecimal getMdtse() {
        return mdtse;
    }

    public void setMdtse(BigDecimal mdtse) {
        this.mdtse = mdtse;
    }

    public BigDecimal getJzmdtdje() {
        return jzmdtdje;
    }

    public void setJzmdtdje(BigDecimal jzmdtdje) {
        this.jzmdtdje = jzmdtdje;
    }
}
