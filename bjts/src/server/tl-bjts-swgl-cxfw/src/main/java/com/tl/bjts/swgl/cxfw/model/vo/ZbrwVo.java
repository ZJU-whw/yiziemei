package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author: Mamf
 * @date: 2022/6/28
 * @description 在办任务查询
 */
public class ZbrwVo {

    @ExcelSetting(colTitleName = "税务机关代码" ,isFirst = true)
    private String swjg_dm;

    @ExcelSetting(colTitleName = "税务机关" )
    private String swjg_mc;

    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;

    @ExcelSetting(colTitleName = "管理类别")
    private String ckqygllb_dm;

    @ExcelSetting(colTitleName = "业务代码")
    private String lcswsx_dm;

    @ExcelSetting(colTitleName = "业务名称")
    private String lcswsxmc;

    @ExcelSetting(colTitleName = "所属期")
    private String ssq;

    @ExcelSetting(colTitleName = "批次")
    private String sbpc;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date qdsj;      //启动时间

    @ExcelSetting(colTitleName = "受理时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dysltzsj;  //受理时间


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date fssj;      //复审时间


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date ywhzsj;  //业务核准时间

    @ExcelSetting(colTitleName = "已办理工作日")
    private BigDecimal workingdays;

    @ExcelSetting(colTitleName = "待办人（岗）")
    private String xndbrdm;

    @ExcelSetting(colTitleName = "经办人")
    private String rysfmc;

    @ExcelSetting(colTitleName = "任务状态")
    private String rwzt;


    private BigDecimal txMidDay;


    private String lcslid;
    private String fszzstse;
    private String fsxfstse;
    private String fsmdse;
    private String sehzzzstse;
    private String sehzrq;
    private String zzssssrthsbh;
    private String kprq;
    private String gwmc;
    private String khjzsj;


    private String qdsjStr;

    private String dysltzsjStr;

    private String fssjStr;

    private String ywhzsjStr;


    public String getQdsjStr() {
        return this.qdsjStr;

    }

    public void setQdsjStr(String qdsjStr) {
        this.qdsjStr = qdsjStr;
    }

    public String getDysltzsjStr() {
        return this.dysltzsjStr;

    }

    public void setDysltzsjStr(String dysltzsjStr) {
        this.dysltzsjStr = dysltzsjStr;
    }

    public String getFssjStr() {
        return this.fssjStr;

    }

    public void setFssjStr(String fssjStr) {
        this.fssjStr = fssjStr;
    }

    public String getYwhzsjStr() {
        return this.ywhzsjStr;

    }

    public void setYwhzsjStr(String ywhzsjStr) {
        this.ywhzsjStr = ywhzsjStr;
    }

    public BigDecimal getTxMidDay() {
        return this.txMidDay;

    }

    public void setTxMidDay(BigDecimal txMidDay) {
        this.txMidDay = txMidDay;
    }

    public String getLcslid() {
        return this.lcslid;

    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getFszzstse() {
        return this.fszzstse;

    }

    public void setFszzstse(String fszzstse) {
        this.fszzstse = fszzstse;
    }

    public String getFsxfstse() {
        return this.fsxfstse;

    }

    public void setFsxfstse(String fsxfstse) {
        this.fsxfstse = fsxfstse;
    }

    public String getFsmdse() {
        return this.fsmdse;

    }

    public void setFsmdse(String fsmdse) {
        this.fsmdse = fsmdse;
    }

    public String getSehzzzstse() {
        return this.sehzzzstse;

    }

    public void setSehzzzstse(String sehzzzstse) {
        this.sehzzzstse = sehzzzstse;
    }

    public String getSehzrq() {
        return this.sehzrq;

    }

    public void setSehzrq(String sehzrq) {
        this.sehzrq = sehzrq;
    }

    public String getZzssssrthsbh() {
        return this.zzssssrthsbh;

    }

    public void setZzssssrthsbh(String zzssssrthsbh) {
        this.zzssssrthsbh = zzssssrthsbh;
    }

    public String getKprq() {
        return this.kprq;

    }

    public void setKprq(String kprq) {
        this.kprq = kprq;
    }

    public String getGwmc() {
        return this.gwmc;

    }

    public void setGwmc(String gwmc) {
        this.gwmc = gwmc;
    }

    public String getKhjzsj() {
        return this.khjzsj;

    }

    public void setKhjzsj(String khjzsj) {
        this.khjzsj = khjzsj;
    }

    public String getSwjg_dm() {
        return this.swjg_dm;

    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getSwjg_mc() {
        return this.swjg_mc;

    }

    public void setSwjg_mc(String swjg_mc) {
        this.swjg_mc = swjg_mc;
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

    public String getCkqygllb_dm() {
        return this.ckqygllb_dm;

    }

    public void setCkqygllb_dm(String ckqygllb_dm) {
        this.ckqygllb_dm = ckqygllb_dm;
    }

    public String getLcswsx_dm() {
        return this.lcswsx_dm;

    }

    public void setLcswsx_dm(String lcswsx_dm) {
        this.lcswsx_dm = lcswsx_dm;
    }

    public String getLcswsxmc() {
        return this.lcswsxmc;

    }

    public void setLcswsxmc(String lcswsxmc) {
        this.lcswsxmc = lcswsxmc;
    }

    public String getSsq() {
        return this.ssq;

    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return this.sbpc;

    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }


    public Date getQdsj() {

        if(!StringUtils.isEmpty(this.qdsjStr)){
            return TlDateUtils.parseString2Date(this.qdsjStr,"yyyy-MM-dd HH:mm:ss");
        }

        return null;

    }

    public void setQdsj(Date qdsj) {
        this.qdsj = qdsj;
    }

    public Date getDysltzsj() {

        if(!StringUtils.isEmpty(this.dysltzsjStr)) {
            return TlDateUtils.parseString2Date(this.dysltzsjStr, "yyyy-MM-dd HH:mm:ss");
        }

        return null;
    }

    public void setDysltzsj(Date dysltzsj) {
        this.dysltzsj = dysltzsj;
    }

    public Date getFssj() {
        if(!StringUtils.isEmpty(this.fssjStr)) {
            return TlDateUtils.parseString2Date(this.fssjStr, "yyyy-MM-dd HH:mm:ss");
        }

        return null;
    }

    public void setFssj(Date fssj) {
        this.fssj = fssj;
    }

    public Date getYwhzsj() {

        if(!StringUtils.isEmpty(this.ywhzsjStr)) {
            return TlDateUtils.parseString2Date(this.ywhzsjStr, "yyyy-MM-dd HH:mm:ss");
        }

        return null;

    }

    public void setYwhzsj(Date ywhzsj) {
        this.ywhzsj = ywhzsj;
    }

    public BigDecimal getWorkingdays() {
        return this.workingdays;

    }

    public void setWorkingdays(BigDecimal workingdays) {
        this.workingdays = workingdays;
    }

    public String getXndbrdm() {
        return this.xndbrdm;

    }

    public void setXndbrdm(String xndbrdm) {
        this.xndbrdm = xndbrdm;
    }

    public String getRysfmc() {
        return this.rysfmc;

    }

    public void setRysfmc(String rysfmc) {
        this.rysfmc = rysfmc;
    }

    public String getRwzt() {
        return this.rwzt;

    }

    public void setRwzt(String rwzt) {
        this.rwzt = rwzt;
    }
}
