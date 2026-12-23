package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 未申报报关单返回对象
 * @作者: likun
 * @时间: 2021/5/21 19:12
 */
public class WsbbgdVO  implements Serializable{
    private static final long serialVersionUID = 2720321267907732752L;
    @ExcelSetting(colTitleName = "出口报关单号")
    private String bgd_no;
    @ExcelSetting(colTitleName = "企业代码")
    private String qydm;
    @ExcelSetting(colTitleName = "出口年月")
    private String ym;

    private String hgcodez;

    private String hgcode;

    private String xzqh;

    private String hxd_no;
    @ExcelSetting(colTitleName = "出口日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lj_date;
    //    @ExcelSetting(colTitleName = "原商品代码")
    private String cmcodez;
    @ExcelSetting(colTitleName = "商品代码")
    private String cmcode;
    @ExcelSetting(colTitleName = "商品名称")
    private String cmname;
    @ExcelSetting(colTitleName = "计量单位")
    private String cmunit;
    @ExcelSetting(colTitleName = "出口国别码")
    private String gbcode;
    @ExcelSetting(colTitleName = "货源地代码")
    private String hzdwdqdm;
    @ExcelSetting(colTitleName = "口岸代码")
    private String kacode;
    //    @ExcelSetting(colTitleName = "原贸易方式")
    private String tdcodez;
    @ExcelSetting(colTitleName = "贸易方式")
    private String tdcode;
    //    @ExcelSetting(colTitleName = "原计量单位")
    private String dwcodez;
    @ExcelSetting(colTitleName = "单位代码")
    private String dwcode;
    //    @ExcelSetting(colTitleName = "第二单位转换")
    private String dwcode2z;
    @ExcelSetting(colTitleName = "第二单位代码")
    private String dwcode2;
    @ExcelSetting(colTitleName = "出口数量")
    private BigDecimal bg_qnt;
    @ExcelSetting(colTitleName = "第二出口数量")
    private BigDecimal bg_qnt2;
    @ExcelSetting(colTitleName = "人民币离岸价")
    private BigDecimal rmb_amt;
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal usd_amt;
    private String sjzxtybh;

    private String cjbz;

    private BigDecimal cjzj;

    private String jydwmc;

    private String ysfs;

    private String tydh;

    private String zmxz;

    private String jhfs;

    private String xkzh;

    private String zyg;

    private String cjfs;

    private String yf_flag;

    private String yfbz;

    private BigDecimal yfl;

    private String bf_flag;

    private String bfbz;

    private BigDecimal bfl;

    private String zf_flag;

    private String zfbz;

    private BigDecimal zfl;

    private String htxy_no;

    private String ba_no;

    private String sbdwdm;

    private String sbdwmc;

    private String hzdwmc;

    private String spggxh;

    private String zzmdg;

    private String sbjldw;

    private BigDecimal sb_qnt;

    private BigDecimal sb_dj;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sb_date;

    private BigDecimal tsl;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date readin_date;


    private String transport_name;

    private String exp_flag;

    private String del_flag;

    private String hgcmname;


    private String dlzm_tg_flag;

    private String tzzm_tg_flag;

    private String byts_flag;

    private String bz_zl;

    private String hzdw_dm;

    private BigDecimal js;

    private BigDecimal mz;

    private BigDecimal jz;


    private BigDecimal tssb_qnt;

    private BigDecimal tssb_rmb_amt;

    private BigDecimal tssb_usd_amt;

    private BigDecimal dlsb_qnt;

    private BigDecimal dlsb_rmb_amt;

    private BigDecimal dlsb_usd_amt;

    private BigDecimal tysb_qnt;

    private BigDecimal tysb_rmb_amt;

    private BigDecimal tysb_usd_amt;

    private String hgcmname_1;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date bg_date;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date qy_date;

    public String getBgd_no() {
        return bgd_no;
    }

    public void setBgd_no(String bgd_no) {
        this.bgd_no = bgd_no;
    }

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getYm() {
        return ym;
    }

    public void setYm(String ym) {
        this.ym = ym;
    }

    public String getHgcodez() {
        return hgcodez;
    }

    public void setHgcodez(String hgcodez) {
        this.hgcodez = hgcodez;
    }

    public String getHgcode() {
        return hgcode;
    }

    public void setHgcode(String hgcode) {
        this.hgcode = hgcode;
    }

    public String getXzqh() {
        return xzqh;
    }

    public void setXzqh(String xzqh) {
        this.xzqh = xzqh;
    }

    public String getHxd_no() {
        return hxd_no;
    }

    public void setHxd_no(String hxd_no) {
        this.hxd_no = hxd_no;
    }

    public Date getLj_date() {
        return lj_date;
    }

    public void setLj_date(Date lj_date) {
        this.lj_date = lj_date;
    }

    public String getCmcodez() {
        return cmcodez;
    }

    public void setCmcodez(String cmcodez) {
        this.cmcodez = cmcodez;
    }

    public String getCmcode() {
        return cmcode;
    }

    public void setCmcode(String cmcode) {
        this.cmcode = cmcode;
    }

    public String getCmname() {
        return cmname;
    }

    public void setCmname(String cmname) {
        this.cmname = cmname;
    }

    public String getCmunit() {
        return cmunit;
    }

    public void setCmunit(String cmunit) {
        this.cmunit = cmunit;
    }

    public String getGbcode() {
        return gbcode;
    }

    public void setGbcode(String gbcode) {
        this.gbcode = gbcode;
    }

    public String getHzdwdqdm() {
        return hzdwdqdm;
    }

    public void setHzdwdqdm(String hzdwdqdm) {
        this.hzdwdqdm = hzdwdqdm;
    }

    public String getKacode() {
        return kacode;
    }

    public void setKacode(String kacode) {
        this.kacode = kacode;
    }

    public String getTdcodez() {
        return tdcodez;
    }

    public void setTdcodez(String tdcodez) {
        this.tdcodez = tdcodez;
    }

    public String getTdcode() {
        return tdcode;
    }

    public void setTdcode(String tdcode) {
        this.tdcode = tdcode;
    }

    public String getDwcodez() {
        return dwcodez;
    }

    public void setDwcodez(String dwcodez) {
        this.dwcodez = dwcodez;
    }

    public String getDwcode() {
        return dwcode;
    }

    public void setDwcode(String dwcode) {
        this.dwcode = dwcode;
    }

    public String getDwcode2z() {
        return dwcode2z;
    }

    public void setDwcode2z(String dwcode2z) {
        this.dwcode2z = dwcode2z;
    }

    public String getDwcode2() {
        return dwcode2;
    }

    public void setDwcode2(String dwcode2) {
        this.dwcode2 = dwcode2;
    }

    public BigDecimal getBg_qnt() {
        return bg_qnt;
    }

    public void setBg_qnt(BigDecimal bg_qnt) {
        this.bg_qnt = bg_qnt;
    }

    public BigDecimal getBg_qnt2() {
        return bg_qnt2;
    }

    public void setBg_qnt2(BigDecimal bg_qnt2) {
        this.bg_qnt2 = bg_qnt2;
    }

    public BigDecimal getRmb_amt() {
        return rmb_amt;
    }

    public void setRmb_amt(BigDecimal rmb_amt) {
        this.rmb_amt = rmb_amt;
    }

    public BigDecimal getUsd_amt() {
        return usd_amt;
    }

    public void setUsd_amt(BigDecimal usd_amt) {
        this.usd_amt = usd_amt;
    }

    public String getSjzxtybh() {
        return sjzxtybh;
    }

    public void setSjzxtybh(String sjzxtybh) {
        this.sjzxtybh = sjzxtybh;
    }

    public String getCjbz() {
        return cjbz;
    }

    public void setCjbz(String cjbz) {
        this.cjbz = cjbz;
    }

    public BigDecimal getCjzj() {
        return cjzj;
    }

    public void setCjzj(BigDecimal cjzj) {
        this.cjzj = cjzj;
    }

    public String getJydwmc() {
        return jydwmc;
    }

    public void setJydwmc(String jydwmc) {
        this.jydwmc = jydwmc;
    }

    public String getYsfs() {
        return ysfs;
    }

    public void setYsfs(String ysfs) {
        this.ysfs = ysfs;
    }

    public String getTydh() {
        return tydh;
    }

    public void setTydh(String tydh) {
        this.tydh = tydh;
    }

    public String getZmxz() {
        return zmxz;
    }

    public void setZmxz(String zmxz) {
        this.zmxz = zmxz;
    }

    public String getJhfs() {
        return jhfs;
    }

    public void setJhfs(String jhfs) {
        this.jhfs = jhfs;
    }

    public String getXkzh() {
        return xkzh;
    }

    public void setXkzh(String xkzh) {
        this.xkzh = xkzh;
    }

    public String getZyg() {
        return zyg;
    }

    public void setZyg(String zyg) {
        this.zyg = zyg;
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

    public String getBa_no() {
        return ba_no;
    }

    public void setBa_no(String ba_no) {
        this.ba_no = ba_no;
    }

    public String getSbdwdm() {
        return sbdwdm;
    }

    public void setSbdwdm(String sbdwdm) {
        this.sbdwdm = sbdwdm;
    }

    public String getSbdwmc() {
        return sbdwmc;
    }

    public void setSbdwmc(String sbdwmc) {
        this.sbdwmc = sbdwmc;
    }

    public String getHzdwmc() {
        return hzdwmc;
    }

    public void setHzdwmc(String hzdwmc) {
        this.hzdwmc = hzdwmc;
    }

    public String getSpggxh() {
        return spggxh;
    }

    public void setSpggxh(String spggxh) {
        this.spggxh = spggxh;
    }

    public String getZzmdg() {
        return zzmdg;
    }

    public void setZzmdg(String zzmdg) {
        this.zzmdg = zzmdg;
    }

    public String getSbjldw() {
        return sbjldw;
    }

    public void setSbjldw(String sbjldw) {
        this.sbjldw = sbjldw;
    }

    public BigDecimal getSb_qnt() {
        return sb_qnt;
    }

    public void setSb_qnt(BigDecimal sb_qnt) {
        this.sb_qnt = sb_qnt;
    }

    public BigDecimal getSb_dj() {
        return sb_dj;
    }

    public void setSb_dj(BigDecimal sb_dj) {
        this.sb_dj = sb_dj;
    }

    public Date getSb_date() {
        return sb_date;
    }

    public void setSb_date(Date sb_date) {
        this.sb_date = sb_date;
    }

    public BigDecimal getTsl() {
        return tsl;
    }

    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    public Date getReadin_date() {
        return readin_date;
    }

    public void setReadin_date(Date readin_date) {
        this.readin_date = readin_date;
    }

    public String getTransport_name() {
        return transport_name;
    }

    public void setTransport_name(String transport_name) {
        this.transport_name = transport_name;
    }

    public String getExp_flag() {
        return exp_flag;
    }

    public void setExp_flag(String exp_flag) {
        this.exp_flag = exp_flag;
    }

    public String getDel_flag() {
        return del_flag;
    }

    public void setDel_flag(String del_flag) {
        this.del_flag = del_flag;
    }

    public String getHgcmname() {
        return hgcmname;
    }

    public void setHgcmname(String hgcmname) {
        this.hgcmname = hgcmname;
    }

    public String getDlzm_tg_flag() {
        return dlzm_tg_flag;
    }

    public void setDlzm_tg_flag(String dlzm_tg_flag) {
        this.dlzm_tg_flag = dlzm_tg_flag;
    }

    public String getTzzm_tg_flag() {
        return tzzm_tg_flag;
    }

    public void setTzzm_tg_flag(String tzzm_tg_flag) {
        this.tzzm_tg_flag = tzzm_tg_flag;
    }

    public String getByts_flag() {
        return byts_flag;
    }

    public void setByts_flag(String byts_flag) {
        this.byts_flag = byts_flag;
    }

    public String getBz_zl() {
        return bz_zl;
    }

    public void setBz_zl(String bz_zl) {
        this.bz_zl = bz_zl;
    }

    public String getHzdw_dm() {
        return hzdw_dm;
    }

    public void setHzdw_dm(String hzdw_dm) {
        this.hzdw_dm = hzdw_dm;
    }

    public BigDecimal getJs() {
        return js;
    }

    public void setJs(BigDecimal js) {
        this.js = js;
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

    public BigDecimal getTssb_qnt() {
        return tssb_qnt;
    }

    public void setTssb_qnt(BigDecimal tssb_qnt) {
        this.tssb_qnt = tssb_qnt;
    }

    public BigDecimal getTssb_rmb_amt() {
        return tssb_rmb_amt;
    }

    public void setTssb_rmb_amt(BigDecimal tssb_rmb_amt) {
        this.tssb_rmb_amt = tssb_rmb_amt;
    }

    public BigDecimal getTssb_usd_amt() {
        return tssb_usd_amt;
    }

    public void setTssb_usd_amt(BigDecimal tssb_usd_amt) {
        this.tssb_usd_amt = tssb_usd_amt;
    }

    public BigDecimal getDlsb_qnt() {
        return dlsb_qnt;
    }

    public void setDlsb_qnt(BigDecimal dlsb_qnt) {
        this.dlsb_qnt = dlsb_qnt;
    }

    public BigDecimal getDlsb_rmb_amt() {
        return dlsb_rmb_amt;
    }

    public void setDlsb_rmb_amt(BigDecimal dlsb_rmb_amt) {
        this.dlsb_rmb_amt = dlsb_rmb_amt;
    }

    public BigDecimal getDlsb_usd_amt() {
        return dlsb_usd_amt;
    }

    public void setDlsb_usd_amt(BigDecimal dlsb_usd_amt) {
        this.dlsb_usd_amt = dlsb_usd_amt;
    }

    public BigDecimal getTysb_qnt() {
        return tysb_qnt;
    }

    public void setTysb_qnt(BigDecimal tysb_qnt) {
        this.tysb_qnt = tysb_qnt;
    }

    public BigDecimal getTysb_rmb_amt() {
        return tysb_rmb_amt;
    }

    public void setTysb_rmb_amt(BigDecimal tysb_rmb_amt) {
        this.tysb_rmb_amt = tysb_rmb_amt;
    }

    public BigDecimal getTysb_usd_amt() {
        return tysb_usd_amt;
    }

    public void setTysb_usd_amt(BigDecimal tysb_usd_amt) {
        this.tysb_usd_amt = tysb_usd_amt;
    }

    public String getHgcmname_1() {
        return hgcmname_1;
    }

    public void setHgcmname_1(String hgcmname_1) {
        this.hgcmname_1 = hgcmname_1;
    }

    public Date getBg_date() {
        return bg_date;
    }

    public void setBg_date(Date bg_date) {
        this.bg_date = bg_date;
    }

    public Date getQy_date() {
        return qy_date;
    }

    public void setQy_date(Date qy_date) {
        this.qy_date = qy_date;
    }
}
