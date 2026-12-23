package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author：Mamf
 * @Date: 2019/8/13.
 * @Description:
 */
public class QyxxDTO extends BaseListDTO {
    private String qxdm;

    private String  qydm ;     //*海关代码*/,
    private String  shxy_no ;     //*社会信用代码*/,
    private String  name;     //*企业名称*/,
    private String  address ;     //*注册地址*/,
    private String  jy_address ;     //*生产经营地址*/,
    private String  zgswskfj_dm;
    private String  zgswskfjmc  ;     //*主管税务所（科、分局）*/,
    private String  swcode;
    private String  tsswname  ;     //*退税机关代码 */,
    private String  qylx ;     //*企业类型*/,
    private String  nsrlb ;     //*纳税人类型*/,
    private String  nsrztcode;
    private String  nsrzt ;     //*企业状态*/,
    private String  js_mode ;     //*退（免）税计算方法*/,

    private String  ysjccode ;     //*预算级次*/,
    private String  tkjc ;     //*调库级次*/,

    private String  sq_dateq ;     //*备案时间*/,
    private String  sq_datez ;     //*备案时间*/,
    private String  ysfw ;     //*是否提供零税率服务*/,
    private String  wzfqy ;     //*是否为外综服企业*/,
    private String  wzhqy ;     //*无纸化标志*/,
    private String  sdqqy ;     //*水电气退税标志*/,
    private String  yfjg ;     //*研发机构购进国产设备标志*/

    private String gllb; //*管理类别*/

    private String tszh_sfyz;

    private String bzch_sfyz;
    private String glyz_flag;
    private String jdxz_dm;//街道乡镇代码

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getShxy_no() {
        return shxy_no;
    }

    public void setShxy_no(String shxy_no) {
        this.shxy_no = shxy_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getJy_address() {
        return jy_address;
    }

    public void setJy_address(String jy_address) {
        this.jy_address = jy_address;
    }

    public String getZgswskfj_dm() {
        return zgswskfj_dm;
    }

    public void setZgswskfj_dm(String zgswskfj_dm) {
        this.zgswskfj_dm = zgswskfj_dm;
    }

    public String getZgswskfjmc() {
        return zgswskfjmc;
    }

    public void setZgswskfjmc(String zgswskfjmc) {
        this.zgswskfjmc = zgswskfjmc;
    }

    public String getSwcode() {
        return swcode;
    }

    public void setSwcode(String swcode) {
        this.swcode = swcode;
    }

    public String getTsswname() {
        return tsswname;
    }

    public void setTsswname(String tsswname) {
        this.tsswname = tsswname;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getNsrlb() {
        return nsrlb;
    }

    public void setNsrlb(String nsrlb) {
        this.nsrlb = nsrlb;
    }

    public String getNsrztcode() {
        return nsrztcode;
    }

    public void setNsrztcode(String nsrztcode) {
        this.nsrztcode = nsrztcode;
    }

    public String getNsrzt() {
        return nsrzt;
    }

    public void setNsrzt(String nsrzt) {
        this.nsrzt = nsrzt;
    }

    public String getJs_mode() {
        return js_mode;
    }

    public void setJs_mode(String js_mode) {
        this.js_mode = js_mode;
    }

    public String getYsjccode() {
        return ysjccode;
    }

    public void setYsjccode(String ysjccode) {
        this.ysjccode = ysjccode;
    }

    public String getTkjc() {
        return tkjc;
    }

    public void setTkjc(String tkjc) {
        this.tkjc = tkjc;
    }

    public String getSq_dateq() {
        return sq_dateq;
    }

    public void setSq_dateq(String sq_dateq) {
        this.sq_dateq = sq_dateq;
    }

    public String getSq_datez() {
        return sq_datez;
    }

    public void setSq_datez(String sq_datez) {
        this.sq_datez = sq_datez;
    }

    public String getYsfw() {
        return ysfw;
    }

    public void setYsfw(String ysfw) {
        this.ysfw = ysfw;
    }

    public String getWzfqy() {
        return wzfqy;
    }

    public void setWzfqy(String wzfqy) {
        this.wzfqy = wzfqy;
    }

    public String getWzhqy() {
        return wzhqy;
    }

    public void setWzhqy(String wzhqy) {
        this.wzhqy = wzhqy;
    }

    public String getSdqqy() {
        return sdqqy;
    }

    public void setSdqqy(String sdqqy) {
        this.sdqqy = sdqqy;
    }

    public String getYfjg() {
        return yfjg;
    }

    public void setYfjg(String yfjg) {
        this.yfjg = yfjg;
    }

    public String getTszh_sfyz() {
        return tszh_sfyz;
    }

    public void setTszh_sfyz(String tszh_sfyz) {
        this.tszh_sfyz = tszh_sfyz;
    }

    public String getBzch_sfyz() {
        return bzch_sfyz;
    }

    public void setBzch_sfyz(String bzch_sfyz) {
        this.bzch_sfyz = bzch_sfyz;
    }

    public String getGlyz_flag() {
        return glyz_flag;
    }

    public void setGlyz_flag(String glyz_flag) {
        this.glyz_flag = glyz_flag;
    }

    public String getJdxz_dm() {
        return jdxz_dm;
    }

    public void setJdxz_dm(String jdxz_dm) {
        this.jdxz_dm = jdxz_dm;
    }
}
