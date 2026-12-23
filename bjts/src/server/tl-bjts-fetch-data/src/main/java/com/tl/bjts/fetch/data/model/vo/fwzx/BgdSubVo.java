package com.tl.bjts.fetch.data.model.vo.fwzx;

import java.math.BigDecimal;

/**
 * 说明：报关单明细
 * 作者：李坤
 * 时间：12/12/18
 */
public class BgdSubVo {
    private BigDecimal nsrdzdah;
    private String bgd_no;
    private String bgd_main;
    private String item_no;
    private String spdm;
    private String spmc;
    private String spggxh;
    private String unit_fd;
    private BigDecimal qnt_fd; //法定第一单位数量
    private String unit_snd;
    private BigDecimal qnt_snd; //法定第二单位数量
    private String unit_cj;
    private BigDecimal qnt_cj; //成交数量
    private String zzmdg;
    private BigDecimal cjdj; //成交单价
    private BigDecimal cjzj; //成交总价
    private String cjbz;
    private BigDecimal rmbamt; //人民币离岸价
    private BigDecimal usdamt; //美元离岸价
    private String zmxz;
    private BigDecimal tssbqnt; //退税申报数量
    private BigDecimal tssbrmbamt;
    private BigDecimal tssbusdamt;
    private BigDecimal dlsbqnt;
    private BigDecimal dlsbrmbamt;
    private BigDecimal dlsbusdamt;
    private BigDecimal tysbqnt;
    private BigDecimal tysbrmbamt;
    private BigDecimal tysbusdamt;

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getBgd_no() {
        return bgd_no;
    }

    public void setBgd_no(String bgd_no) {
        this.bgd_no = bgd_no;
    }

    public String getBgd_main() {
        return bgd_main;
    }

    public void setBgd_main(String bgd_main) {
        this.bgd_main = bgd_main;
    }

    public String getItem_no() {
        return item_no;
    }

    public void setItem_no(String item_no) {
        this.item_no = item_no;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getSpggxh() {
        return spggxh;
    }

    public void setSpggxh(String spggxh) {
        this.spggxh = spggxh;
    }

    public String getUnit_fd() {
        return unit_fd;
    }

    public void setUnit_fd(String unit_fd) {
        this.unit_fd = unit_fd;
    }

    public BigDecimal getQnt_fd() {
        return qnt_fd;
    }

    public void setQnt_fd(BigDecimal qnt_fd) {
        this.qnt_fd = qnt_fd;
    }

    public String getUnit_snd() {
        return unit_snd;
    }

    public void setUnit_snd(String unit_snd) {
        this.unit_snd = unit_snd;
    }

    public BigDecimal getQnt_snd() {
        return qnt_snd;
    }

    public void setQnt_snd(BigDecimal qnt_snd) {
        this.qnt_snd = qnt_snd;
    }

    public String getUnit_cj() {
        return unit_cj;
    }

    public void setUnit_cj(String unit_cj) {
        this.unit_cj = unit_cj;
    }

    public BigDecimal getQnt_cj() {
        return qnt_cj;
    }

    public void setQnt_cj(BigDecimal qnt_cj) {
        this.qnt_cj = qnt_cj;
    }

    public String getZzmdg() {
        return zzmdg;
    }

    public void setZzmdg(String zzmdg) {
        this.zzmdg = zzmdg;
    }

    public BigDecimal getCjdj() {
        return cjdj;
    }

    public void setCjdj(BigDecimal cjdj) {
        this.cjdj = cjdj;
    }

    public BigDecimal getCjzj() {
        return cjzj;
    }

    public void setCjzj(BigDecimal cjzj) {
        this.cjzj = cjzj;
    }

    public String getCjbz() {
        return cjbz;
    }

    public void setCjbz(String cjbz) {
        this.cjbz = cjbz;
    }

    public BigDecimal getRmbamt() {
        return rmbamt;
    }

    public void setRmbamt(BigDecimal rmbamt) {
        this.rmbamt = rmbamt;
    }

    public BigDecimal getUsdamt() {
        return usdamt;
    }

    public void setUsdamt(BigDecimal usdamt) {
        this.usdamt = usdamt;
    }

    public String getZmxz() {
        return zmxz;
    }

    public void setZmxz(String zmxz) {
        this.zmxz = zmxz;
    }

    public BigDecimal getTssbqnt() {
        return tssbqnt;
    }

    public void setTssbqnt(BigDecimal tssbqnt) {
        this.tssbqnt = tssbqnt;
    }

    public BigDecimal getTssbrmbamt() {
        return tssbrmbamt;
    }

    public void setTssbrmbamt(BigDecimal tssbrmbamt) {
        this.tssbrmbamt = tssbrmbamt;
    }

    public BigDecimal getTssbusdamt() {
        return tssbusdamt;
    }

    public void setTssbusdamt(BigDecimal tssbusdamt) {
        this.tssbusdamt = tssbusdamt;
    }

    public BigDecimal getDlsbqnt() {
        return dlsbqnt;
    }

    public void setDlsbqnt(BigDecimal dlsbqnt) {
        this.dlsbqnt = dlsbqnt;
    }

    public BigDecimal getDlsbrmbamt() {
        return dlsbrmbamt;
    }

    public void setDlsbrmbamt(BigDecimal dlsbrmbamt) {
        this.dlsbrmbamt = dlsbrmbamt;
    }

    public BigDecimal getDlsbusdamt() {
        return dlsbusdamt;
    }

    public void setDlsbusdamt(BigDecimal dlsbusdamt) {
        this.dlsbusdamt = dlsbusdamt;
    }

    public BigDecimal getTysbqnt() {
        return tysbqnt;
    }

    public void setTysbqnt(BigDecimal tysbqnt) {
        this.tysbqnt = tysbqnt;
    }

    public BigDecimal getTysbrmbamt() {
        return tysbrmbamt;
    }

    public void setTysbrmbamt(BigDecimal tysbrmbamt) {
        this.tysbrmbamt = tysbrmbamt;
    }

    public BigDecimal getTysbusdamt() {
        return tysbusdamt;
    }

    public void setTysbusdamt(BigDecimal tysbusdamt) {
        this.tysbusdamt = tysbusdamt;
    }
}
