package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * @Author：Mamf
 * @Date: 2019/8/12.
 * @Description:
 */
public class QyBasisInfoVo implements Serializable{
    @ExcelSetting(colTitleName = "海关代码")
    private String  qydm ;     //*海关代码*/,
    @ExcelSetting(colTitleName = "纳税人登记证号")
    private String  nsrdj_no ;     //*纳税人登记证号*/,
    @ExcelSetting(colTitleName = "社会信用代码")
    private String  shxy_no ;     //*社会信用代码*/,
    @Dict("flglcd")
   // @ExcelSetting(colTitleName = "分类管理等级")
    private String flglcd;  //*分类管理等级*/,
    @ExcelSetting(colTitleName = "企业名称")
    private String  name;     //*企业名称*/,
    @ExcelSetting(colTitleName = "登记序号")
    private String djxh;
    @ExcelSetting(colTitleName = "注册地址")
    private String  address ;     //*注册地址*/,
    @ExcelSetting(colTitleName = "生产经营地址")
    private String  jy_address ;     //*生产经营地址*/,
//    @ExcelSetting(colTitleName = "主管税务所（科、分局）代码")
    private String  zgswskfj_dm;
    @ExcelSetting(colTitleName = "主管税务所（科、分局）")
    private String  zgswskfjmc  ;     //*主管税务所（科、分局）*/,
//    @ExcelSetting(colTitleName = "退税机关代码")
    private String  swcode;
    @ExcelSetting(colTitleName = "退税机关名称")
    private String  tsswname  ;     //*退税机关代码 */,
    private String  jdxz_dm  ;
    @ExcelSetting(colTitleName = "街道乡镇")
    private String  jdxzmc  ;
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型")
    private String  qylx ;     //*企业类型*/,

    @ExcelSetting(colTitleName = "管理类别")
    @Dict("flglcd")
    private String gllb;  //信用等级管理类别

    @Dict("nsrlx_dm")
    @ExcelSetting(colTitleName = "纳税人类型")
    private String  nsrlb ;     //*纳税人类型*/,
//    @ExcelSetting(colTitleName = "企业状态代码")
    private String  nsrztcode;
    @Dict("nsrzt")
    @ExcelSetting(colTitleName = "企业状态")
    private String  nsrzt ;     //*企业状态*/,
    @ExcelSetting(colTitleName = "金三退税账号")
    private String jstszh;//退税账号金三

    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退（免）税计算方法")
    private String  js_mode ;     //*退（免）税计算方法*/,
    @ExcelSetting(colTitleName = "企业办理退（免）税人员姓名")
    private String  bsy ;     //*企业办理退（免）税人员姓名*/,
    @ExcelSetting(colTitleName = "企业办理退（免）税人员电话")
    private String  bsy_tel ;     //*企业办理退（免）税人员电话*/,
    private String  bsy_no ;     //*企业办理退（免）税人员电话*/,

    private String  bsy2 ;
    private String  bsy2_tel ;
    private String  bsy2_no ;     //*企业办理退（免）税人员电话*/,

    public String getBsy_no() {
        return bsy_no;
    }

    public void setBsy_no(String bsy_no) {
        this.bsy_no = bsy_no;
    }

    public String getBsy2() {
        return bsy2;
    }

    public void setBsy2(String bsy2) {
        this.bsy2 = bsy2;
    }

    public String getBsy2_tel() {
        return bsy2_tel;
    }

    public void setBsy2_tel(String bsy2_tel) {
        this.bsy2_tel = bsy2_tel;
    }

    public String getBsy2_no() {
        return bsy2_no;
    }

    public void setBsy2_no(String bsy2_no) {
        this.bsy2_no = bsy2_no;
    }

    @Dict("ysjccode")
    @ExcelSetting(colTitleName = "预算级次")
    private String  ysjccode ;     //*预算级次*/,

    @Dict("tkjc")
    @ExcelSetting(colTitleName = "调库级次")
    private String  tkjc ;     //*调库级次*/,
    @ExcelSetting(colTitleName = "出口退税银行")
    private String  bkname ;     //*出口退税银行*/,
    @ExcelSetting(colTitleName = "银行账号")
    private String  acc_no ;     //*银行账号*/,

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "备案时间")
    private Date  sq_date ;     //*备案时间*/,

    @ExcelSetting(colTitleName = "注销时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date zx_date ;     //*注销时间*/,

    @Dict("sf_str")
    @ExcelSetting(colTitleName = "是否提供零税率服务")
    private String  ysfw ;     //*是否提供零税率服务*/,
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "是否为外综服企业")
    private String  wzfqy ;     //*是否为外综服企业*/,
    @Dict("sf_num")
    @ExcelSetting(colTitleName = "无纸化标志")
    private String  wzhqy ;     //*无纸化标志*/,
    @Dict("sf_num")
    @ExcelSetting(colTitleName = "水电气退税标志")
    private String  sdqqy ;     //*水电气退税标志*/,
    @Dict("sf_num")
    @ExcelSetting(colTitleName = "研发机构购进国产设备标志")
    private String  yfjg ;     //*研发机构购进国产设备标志*/


    //风险提示
    @Dict("sf_num")
   // @ExcelSetting(colTitleName = "是否欠税标志")
    private String qfbz;  //是否欠税标志
  //  @Dict("sf_num")
   // @ExcelSetting(colTitleName = "评估稽查标志")
    private String pgjc_flag;  //稽查评估标志
    @Dict("sf_num")
   // @ExcelSetting(colTitleName = "下户核查标志")
    private String xhhc_flag;  //下户核查标志
    @Dict("sf_num")
//    @ExcelSetting(colTitleName = "函调标志")
    private String hd_flag;   //函调标志

    //比对信息
 //   @Dict("xydj")
    @ExcelSetting(colTitleName = "信用等级")
    private String xydj;  //信用等级

    @ExcelSetting(colTitleName = "退税账户")
    private String tszh;  //退税账户

    @ExcelSetting(colTitleName = "退税账号和金三出口退税账号一致标志")
    private String tszh_sfyz;  //退税账号和金三出口退税账号一致标志

    @ExcelSetting(colTitleName = "备案撤回标志")
    private String basfch;

    @Dict("sf_num")
    @ExcelSetting(colTitleName = "是否注销标志")
    private String jssfzx;  //是否注销标志
    @ExcelSetting(colTitleName = "金三注销和审核系统备案撤回一致标志")
    private String bzch_sfyz;  //金三注销和审核系统备案撤回一致标志

    @ExcelSetting(colTitleName = "审核系统备案和金三归类一致标志")
    private String glyz_flag;  //审核系统备案和金三归类一致标志

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }


    public String getXhhc_flag() {
        return xhhc_flag;
    }

    public void setXhhc_flag(String xhhc_flag) {
        this.xhhc_flag = xhhc_flag;
    }

    public String getHd_flag() {
        return hd_flag;
    }

    public void setHd_flag(String hd_flag) {
        this.hd_flag = hd_flag;
    }

    public String getXydj() {
        return xydj;
    }

    public void setXydj(String xydj) {
        this.xydj = xydj;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getTszh() {
        return tszh;
    }

    public void setTszh(String tszh) {
        this.tszh = tszh;
    }

    public String getBasfch() {
        return basfch;
    }

    public void setBasfch(String basfch) {
        this.basfch = basfch;
    }

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getNsrdj_no() {
        return nsrdj_no;
    }

    public void setNsrdj_no(String nsrdj_no) {
        this.nsrdj_no = nsrdj_no;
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

    public String getBsy() {
        return bsy;
    }

    public void setBsy(String bsy) {
        this.bsy = bsy;
    }

    public String getBsy_tel() {
        return bsy_tel;
    }

    public void setBsy_tel(String bsy_tel) {
        this.bsy_tel = bsy_tel;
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

    public String getBkname() {
        return bkname;
    }

    public void setBkname(String bkname) {
        this.bkname = bkname;
    }

    public String getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(String acc_no) {
        this.acc_no = acc_no;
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

    public String getQfbz() {
        return qfbz;
    }

    public void setQfbz(String qfbz) {
        this.qfbz = qfbz;
    }

    public String getPgjc_flag() {
        return pgjc_flag;
    }

    public void setPgjc_flag(String pgjc_flag) {
        this.pgjc_flag = pgjc_flag;
    }

    public String getTszh_sfyz() {
        return tszh_sfyz;
    }

    public void setTszh_sfyz(String tszh_sfyz) {
        this.tszh_sfyz = tszh_sfyz;
    }

    public String getJssfzx() {
        return jssfzx;
    }

    public void setJssfzx(String jssfzx) {
        this.jssfzx = jssfzx;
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

    public String getJstszh() {
        return jstszh;
    }

    public void setJstszh(String jstszh) {
        this.jstszh = jstszh;
    }

    public String getJdxz_dm() {
        return jdxz_dm;
    }

    public void setJdxz_dm(String jdxz_dm) {
        this.jdxz_dm = jdxz_dm;
    }

    public String getJdxzmc() {
        return jdxzmc;
    }

    public void setJdxzmc(String jdxzmc) {
        this.jdxzmc = jdxzmc;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Date getSq_date() {
        return sq_date;
    }

    public void setSq_date(Date sq_date) {
        this.sq_date = sq_date;
    }

    public Date getZx_date() {
        return zx_date;
    }

    public void setZx_date(Date zx_date) {
        this.zx_date = zx_date;
    }
}
