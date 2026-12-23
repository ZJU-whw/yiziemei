package com.tl.bjts.swgl.glfw.model.vo.ywyba;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author: Mamf
 * @date: 2022/6/7
 * @description 业务员备案数据对象
 */
public class YwybaVo{

    @ExcelSetting(colTitleName = "企业海关代码" ,isFirst = true)
    private String qyhgdm;

    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;

    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;

    @ExcelSetting(colTitleName = "业务员姓名")
    private String xm;

    @ExcelSetting(colTitleName = "业务员性别")
    private String sex;

    @ExcelSetting(colTitleName = "身份证号码")
    private String zjhm;

    @ExcelSetting(colTitleName = "手机号码")
    private String phone;

    @ExcelSetting(colTitleName = "业务员状态")
    private String status;

    @ExcelSetting(colTitleName = "工作日期起")
    //@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String gzrqQ;

    @ExcelSetting(colTitleName = "工作日期止")
    private String gzrqZ;

    @ExcelSetting(colTitleName = "出口产品范围")
    private String ckcpfw;

    @ExcelSetting(colTitleName = "是否签订劳动合同")
    private String sfqdldht;

    @ExcelSetting(colTitleName = "是否代缴社保")
    private String sfdjsb;

    @ExcelSetting(colTitleName = "业务员来源")
    private String ywyly;

    @ExcelSetting(colTitleName = "涉及企业户数")
    private String sjqyhs;

    @ExcelSetting(colTitleName = "是否风险业务员")
    private String sffxywy;

    @ExcelSetting(colTitleName = "作废标志")
    private String zfbz;

    @ExcelSetting(colTitleName = "备案状态")
    private String bazt;

    @ExcelSetting(colTitleName = "退回原因")
    private String thyy;

    @ExcelSetting(colTitleName = "退回时间")
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String thsj;

    @ExcelSetting(colTitleName = "作废时间")
    private String zfsj;

    @ExcelSetting(colTitleName = "提交时间")
    private String tjsj;

    @ExcelSetting(colTitleName = "备案时间")
    private String basj;







    private BigDecimal id;

    private BigDecimal djxh;

    private String zjlx;

    private String qtlyms;

    private String zjHash;

    private Date crTime;

    private Date upTime;

    private String qrbz;

    private String qrrDm;

    private Date qrsj;

    private String txgs;

    private byte[] sfzjnr;

    private String sfzjnr64;

    public String getSffxywy() {
        return sffxywy;
    }

    public void setSffxywy(String sffxywy) {
        this.sffxywy = sffxywy;
    }

    public BigDecimal getId() {
        return this.id;

    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getDjxh() {
        return this.djxh;

    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    public String getZjlx() {
        return this.zjlx;

    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getXm() {
        return this.xm;

    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getSex() {
        return this.sex;

    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPhone() {
        return this.phone;

    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return this.status;

    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGzrqQ() {
        return gzrqQ;
    }

    public String getGzrqZ() {
        return gzrqZ;
    }

    public String getCkcpfw() {
        return this.ckcpfw;

    }

    public void setCkcpfw(String ckcpfw) {
        this.ckcpfw = ckcpfw;
    }

    public String getSfqdldht() {
        return this.sfqdldht;

    }

    public void setSfqdldht(String sfqdldht) {
        this.sfqdldht = sfqdldht;
    }

    public String getSfdjsb() {
        return this.sfdjsb;

    }

    public void setSfdjsb(String sfdjsb) {
        this.sfdjsb = sfdjsb;
    }

    public String getYwyly() {
        return this.ywyly;

    }

    public void setYwyly(String ywyly) {
        this.ywyly = ywyly;
    }

    public String getQtlyms() {
        return this.qtlyms;

    }

    public void setQtlyms(String qtlyms) {
        this.qtlyms = qtlyms;
    }

    public String getZjHash() {
        return this.zjHash;

    }

    public void setZjHash(String zjHash) {
        this.zjHash = zjHash;
    }

    public String getZfbz() {
        return this.zfbz;

    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }


    public Date getCrTime() {
        return this.crTime;

    }

    public void setCrTime(Date crTime) {
        this.crTime = crTime;
    }

    public Date getUpTime() {
        return this.upTime;

    }

    public void setUpTime(Date upTime) {
        this.upTime = upTime;
    }

    public String getQrbz() {
        return this.qrbz;

    }

    public void setQrbz(String qrbz) {
        this.qrbz = qrbz;
    }

    public String getBazt() {
        return this.bazt;

    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public void setGzrqQ(String gzrqQ) {
        this.gzrqQ = gzrqQ;
    }

    public void setGzrqZ(String gzrqZ) {
        this.gzrqZ = gzrqZ;
    }

    public String getZfsj() {
        return zfsj;
    }

    public void setZfsj(String zfsj) {
        this.zfsj = zfsj;
    }

    public String getTjsj() {
        return tjsj;
    }

    public void setTjsj(String tjsj) {
        this.tjsj = tjsj;
    }

    public String getBasj() {
        return basj;
    }

    public void setBasj(String basj) {
        this.basj = basj;
    }

    public String getThsj() {
        return thsj;
    }

    public void setThsj(String thsj) {
        this.thsj = thsj;
    }

    public String getThyy() {
        return this.thyy;

    }

    public void setThyy(String thyy) {
        this.thyy = thyy;
    }

    public String getQrrDm() {
        return this.qrrDm;

    }

    public void setQrrDm(String qrrDm) {
        this.qrrDm = qrrDm;
    }

    public Date getQrsj() {
        return this.qrsj;

    }

    public void setQrsj(Date qrsj) {
        this.qrsj = qrsj;
    }

    public String getSfzjnr64() {
        return sfzjnr64;
    }

    public void setSfzjnr64(String sfzjnr64) {
        this.sfzjnr64 = sfzjnr64;
    }

    public byte[] getSfzjnr() {
        return this.sfzjnr;

    }

    public void setSfzjnr(byte[] sfzjnr) {
        this.sfzjnr = sfzjnr;
    }

    public String getQyhgdm() {
        return this.qyhgdm;

    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getSjqyhs() {
        return this.sjqyhs;

    }

    public void setSjqyhs(String sjqyhs) {
        this.sjqyhs = sjqyhs;
    }

    public String getTxgs() {
        return this.txgs;

    }

    public void setTxgs(String txgs) {
        this.txgs = txgs;
    }


}
