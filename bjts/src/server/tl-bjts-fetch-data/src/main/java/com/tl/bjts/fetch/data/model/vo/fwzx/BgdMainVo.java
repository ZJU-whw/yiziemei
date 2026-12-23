package com.tl.bjts.fetch.data.model.vo.fwzx;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.regex.Pattern;

/**
 * 说明：报关单主表
 * 作者：李坤
 * 时间：12/12/18
 */
public class BgdMainVo {
    private BigDecimal nsrdzdah;//纳税人电子档案号
    private String bgd_main;//报关单号（18位）
    private String jydwmc;//收发货人
    private String hgcode; // 出口口岸
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq; //出口日期
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date bgrq; //报关日期
    private String hzdwmc;//生产销售单位
    private String ysfs;
    private String transport_name;
    private String tydh;
    private String sbdwmc;
    private String tdcode;
    private String zmxz;
    private String ba_no;
    private String gbcode;
    private String ydg;
    private String zyg;
    private String hzdwdqdm;
    private String xkzh;
    private String cjfs;
    private String yf_flag;
    private String yfbz;
    private BigDecimal yfl; //运费率
    private String bf_flag;
    private String bfbz;
    private BigDecimal bfl; //保费率
    private String zf_flag;
    private String zfbz;
    private BigDecimal zfl; //杂费率
    private String htxy_no;
    private BigDecimal js; //件数
    private String bz_zl;
    private BigDecimal mz; //毛重
    private BigDecimal jz; //净重
    private String jzxh;
    private String sfdz;
    private String bjmm;

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getBgd_main() {
        return bgd_main;
    }

    public void setBgd_main(String bgd_main) {
        this.bgd_main = bgd_main;
    }

    public String getJydwmc() {
        return jydwmc;
    }

    public void setJydwmc(String jydwmc) {
        this.jydwmc = jydwmc;
    }

    public String getHgcode() {
        return hgcode;
    }

    public void setHgcode(String hgcode) {
        this.hgcode = hgcode;
    }

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    public Date getBgrq() {
        return bgrq;
    }

    public void setBgrq(Date bgrq) {
        this.bgrq = bgrq;
    }

    public String getHzdwmc() {
        return hzdwmc;
    }

    public void setHzdwmc(String hzdwmc) {
        this.hzdwmc = hzdwmc;
    }

    public String getYsfs() {
        return ysfs;
    }

    public void setYsfs(String ysfs) {
        this.ysfs = ysfs;
    }

    public String getTransport_name() {
        return transport_name;
    }

    public void setTransport_name(String transport_name) {
        this.transport_name = transport_name;
    }

    public String getTydh() {
        return tydh;
    }

    public void setTydh(String tydh) {
        this.tydh = tydh;
    }

    public String getSbdwmc() {
        return sbdwmc;
    }

    public void setSbdwmc(String sbdwmc) {
        this.sbdwmc = sbdwmc;
    }

    public String getTdcode() {
        return tdcode;
    }

    public void setTdcode(String tdcode) {
        this.tdcode = tdcode;
    }

    public String getZmxz() {
        return zmxz;
    }

    public void setZmxz(String zmxz) {
        this.zmxz = zmxz;
    }

    public String getBa_no() {
        return ba_no;
    }

    public void setBa_no(String ba_no) {
        this.ba_no = ba_no;
    }

    public String getGbcode() {
        return gbcode;
    }

    public void setGbcode(String gbcode) {
        this.gbcode = gbcode;
    }

    public String getYdg() {
        return ydg;
    }

    public void setYdg(String ydg) {
        this.ydg = ydg;
    }

    public String getZyg() {
        return zyg;
    }

    public void setZyg(String zyg) {
        this.zyg = zyg;
    }

    public String getHzdwdqdm() {
        return hzdwdqdm;
    }

    public void setHzdwdqdm(String hzdwdqdm) {
        this.hzdwdqdm = hzdwdqdm;
    }

    public String getXkzh() {
        return xkzh;
    }

    public void setXkzh(String xkzh) {
        this.xkzh = xkzh;
    }

    public String getCjfs() {
        return cjfs;
    }

    public void setCjfs(String cjfs) {
        this.cjfs = cjfs;
    }

    public String getYf_flag() {
        return yf_flag;
    }

    public void setYf_flag(String yf_flag) {
        this.yf_flag = yf_flag;
    }

    public String getYfbz() {
        return yfbz;
    }

    public void setYfbz(String yfbz) {
        this.yfbz = yfbz;
    }

    public BigDecimal getYfl() {
        return yfl;
    }

    public void setYfl(BigDecimal yfl) {
        this.yfl = yfl;
    }

    public String getBf_flag() {
        return bf_flag;
    }

    public void setBf_flag(String bf_flag) {
        this.bf_flag = bf_flag;
    }

    public String getBfbz() {
        return bfbz;
    }

    public void setBfbz(String bfbz) {
        this.bfbz = bfbz;
    }

    public BigDecimal getBfl() {
        return bfl;
    }

    public void setBfl(BigDecimal bfl) {
        this.bfl = bfl;
    }

    public String getZf_flag() {
        return zf_flag;
    }

    public void setZf_flag(String zf_flag) {
        this.zf_flag = zf_flag;
    }

    public String getZfbz() {
        return zfbz;
    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }

    public BigDecimal getZfl() {
        return zfl;
    }

    public void setZfl(BigDecimal zfl) {
        this.zfl = zfl;
    }

    public String getHtxy_no() {
        return htxy_no;
    }

    public void setHtxy_no(String htxy_no) {
        this.htxy_no = htxy_no;
    }

    public BigDecimal getJs() {
        return js;
    }

    public void setJs(BigDecimal js) {
        this.js = js;
    }

    public String getBz_zl() {
        return bz_zl;
    }

    public void setBz_zl(String bz_zl) {
        this.bz_zl = bz_zl;
    }

    public BigDecimal getMz() {
        return mz;
    }

    public void setMz(BigDecimal mz) {
        this.mz = mz;
    }

    public BigDecimal getJz() {
        return jz;
    }

    public void setJz(BigDecimal jz) {
        this.jz = jz;
    }

    public String getJzxh() {
        return jzxh;
    }

    public void setJzxh(String jzxh) {
        this.jzxh = jzxh;
    }

    public String getSfdz() {
        return sfdz;
    }

    public void setSfdz(String sfdz) {
        this.sfdz = sfdz;
    }

    public String getBjmm() {
        return bjmm;
    }

    public void setBjmm(String bjmm) {
        this.bjmm = bjmm;
    }
}
