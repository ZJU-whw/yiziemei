package com.tl.bjts.swgl.dzba.model.vo.record;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @描述: 备案任务查询显示vo
 * @作者: likun
 * @时间: 2021/3/12 14:32
 */
public class RecordQueryVO {
    private Long id; //主键
    // 备案序号
    private String baxh;
    @ExcelSetting(colTitleName = "税务机关")
    private String swjgmc; //税务机关
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh; //纳税人识别号
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;  //企业名称,
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm; //企业海关代码
    @Dict("dzlx")
    @ExcelSetting(colTitleName = "申报业务种类")
    private String sbywzl; //申报业务种类
    @ExcelSetting(colTitleName = "申报年月批次")
    private String sbnypc; //申报年月批次
    private String bazt;   //备案状态
    @ExcelSetting(colTitleName = "备案状态")
    @Dict("record_bazt")
    private String baztName; //备案状态
    @ExcelSetting(colTitleName = "申报日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq;  //申报日期
    @ExcelSetting(colTitleName = "受理日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date slrq;  //受理日期
    @ExcelSetting(colTitleName = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date basj; //备案时间
    @ExcelSetting(colTitleName = "备案期限")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date baqx;  //备案期限
    @ExcelSetting(colTitleName = "出口业务笔数")
    private Integer ckywbs; // 出口业务笔数
    @ExcelSetting(colTitleName = "单证份数")
    private Integer dzfs; // 单证份数
    @ExcelSetting(colTitleName = "联系人")
    private String concacts;// 联系人
    @ExcelSetting(colTitleName = "联系电话",isLast = true)
    private String tel; // 联系电话

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getBaztName() {
        return baztName;
    }

    public void setBaztName(String baztName) {
        this.baztName = baztName;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Date getSlrq() {
        return slrq;
    }

    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    public Date getBaqx() {
        return baqx;
    }

    public void setBaqx(Date baqx) {
        this.baqx = baqx;
    }

    public Date getBasj() {
        return basj;
    }

    public void setBasj(Date basj) {
        this.basj = basj;
    }

    public Integer getCkywbs() {
        return ckywbs;
    }

    public void setCkywbs(Integer ckywbs) {
        this.ckywbs = ckywbs;
    }

    public Integer getDzfs() {
        return dzfs;
    }

    public void setDzfs(Integer dzfs) {
        this.dzfs = dzfs;
    }

    public String getConcacts() {
        return concacts;
    }

    public void setConcacts(String concacts) {
        this.concacts = concacts;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getBaxh() {
        return baxh;
    }

    public void setBaxh(String baxh) {
        this.baxh = baxh;
    }
}
