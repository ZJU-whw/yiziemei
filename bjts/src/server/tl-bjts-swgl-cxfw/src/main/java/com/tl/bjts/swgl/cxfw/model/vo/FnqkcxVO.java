package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-08
 * 描述：返纳情况查询
 */
public class FnqkcxVO {

    private String swjgdm;
    @ExcelSetting(colTitleName = "主管税务机关", isFirst = true, nextColName = "shxydm")
    private String swjgmc;
    @ExcelSetting(colTitleName = "社会信用代码", nextColName = "qydm")
    private String shxydm;
    @ExcelSetting(colTitleName = "企业海关代码", nextColName = "nsrmc")
    private String hgdm;
    @ExcelSetting(colTitleName = "纳税人名称", nextColName = "gllb")
    private String nsrmc;
    @ExcelSetting(colTitleName = "管理类别", nextColName = "qylx")
    @Dict("flglcd")
    private String gllb;
    @ExcelSetting(colTitleName = "企业类型", nextColName = "ckbgdh")
    @Dict("qylx_dm")
    private String qylx;
    @ExcelSetting(colTitleName = "出口报关单号", nextColName = "ckfph")
    private String ckbgdh;
    @ExcelSetting(colTitleName = "出口发票号码", nextColName = "zzsjhfzh")
    private String ckfph;
    @ExcelSetting(colTitleName = "应征凭证序号", nextColName = "yzhyy")
    private String zzsjhfzh;
    @ExcelSetting(colTitleName = "应追回原因", nextColName = "skrkbs")
    private String yzhyy;
    @ExcelSetting(colTitleName = "税款入库标识", nextColName = "lrrq")
    @Dict("sf_str")
    private String skrkbs;
    @ExcelSetting(colTitleName = "录入日期", nextColName = "skssqq")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date lrrq;
    @ExcelSetting(colTitleName = "所属日期起", nextColName = "skssqz")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date skssqq;
    @ExcelSetting(colTitleName = "所属日期止", nextColName = "zsxm_dm")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date skssqz;
    @ExcelSetting(colTitleName = "征收项目", nextColName = "rkse")
    private String zsxm_dm;
    @ExcelSetting(colTitleName = "实缴金额", nextColName = "rkrq")
    private BigDecimal rkse;
    @ExcelSetting(colTitleName = "入库日期", isLast = true)
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date rkrq;


    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getHgdm() {
        return hgdm;
    }

    public void setHgdm(String hgdm) {
        this.hgdm = hgdm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getCkfph() {
        return ckfph;
    }

    public void setCkfph(String ckfph) {
        this.ckfph = ckfph;
    }

    public String getZzsjhfzh() {
        return zzsjhfzh;
    }

    public void setZzsjhfzh(String zzsjhfzh) {
        this.zzsjhfzh = zzsjhfzh;
    }

    public String getYzhyy() {
        return yzhyy;
    }

    public void setYzhyy(String yzhyy) {
        this.yzhyy = yzhyy;
    }

    public String getSkrkbs() {
        return skrkbs;
    }

    public void setSkrkbs(String skrkbs) {
        this.skrkbs = skrkbs;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public Date getLrrq() {
        return lrrq;
    }

    public void setLrrq(Date lrrq) {
        this.lrrq = lrrq;
    }

    public Date getSkssqq() {
        return skssqq;
    }

    public void setSkssqq(Date skssqq) {
        this.skssqq = skssqq;
    }

    public Date getSkssqz() {
        return skssqz;
    }

    public void setSkssqz(Date skssqz) {
        this.skssqz = skssqz;
    }

    public String getZsxm_dm() {
        return zsxm_dm;
    }

    public void setZsxm_dm(String zsxm_dm) {
        this.zsxm_dm = zsxm_dm;
    }

    public BigDecimal getRkse() {
        return rkse;
    }

    public void setRkse(BigDecimal rkse) {
        this.rkse = rkse;
    }

    public Date getRkrq() {
        return rkrq;
    }

    public void setRkrq(Date rkrq) {
        this.rkrq = rkrq;
    }


}
