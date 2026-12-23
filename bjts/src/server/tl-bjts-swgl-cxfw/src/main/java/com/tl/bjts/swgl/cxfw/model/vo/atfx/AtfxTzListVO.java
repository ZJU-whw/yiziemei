package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzSpjgEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzTzztEnum;
import com.tl.bjts.swgl.general.annotation.Dict;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;

/**
 * @author : sxf
 * @description : 案头分析台账列表查询vo
 * @date : 2025/10/28 11:36
 */
public class AtfxTzListVO {

    /**
     * UUID，主键
     */
    private String uuid;

    /**
     * 操作人员所属税务机关代码
     */
    private String czrySwjgDm;

    /**
     * 企业所属税务机关代码
     */
    private String qySwjgDm;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 出口货物退(免)税计算方法代码
     */
    private String ckhwtmsjsffDm;

    /**
     * 出口货物退(免)税计算方法代码
     */
    @Dict("js_mode")
    private String ckhwtmsjsffMc;

    /**
     * 案头分析期起
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date fxqq;

    /**
     * 案头分析期止
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date fxqz;

    /**
     * 申请人代码
     */
    private String sqrDm;

    /**
     * 申请人名称
     */
    private String sqrMc;

    /**
     * 申请日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sqrq;

    /**
     * 共同分析人员代码
     */
    private String fxr2Dm;

    /**
     * 共同分析人员名称
     */
    private String fxr2Mc;

    /**
     * 审批结果（1：同意；0：不同意）
     */
    private String spjg;

    /**
     * 审批结果（1：同意；0：不同意）
     */
    private String spjgStr;


    /**
     * 审批意见（同意/不同意）
     */
    private String spyj;

    /**
     * 审批人代码
     */
    private String sprDm;

    /**
     * 审批人名称
     */
    private String sprMc;

    /**
     * 审批日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sprq;

    /**
     * 台账状态(110待审批、120数据准备、130案头分析、140出具报告、150已发放)
     */
    private String tzzt;

    /**
     * 台账状态(110待审批、120数据准备、130案头分析、140出具报告、150已发放)
     */
    private String tzztStr;

    /**
     * 完成日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date wcrq;

    /**
     * 创建人代码
     */
    private String cjrDm;

    /**
     * 创建人名称
     */
    private String cjrMc;

    /**
     * 备注
     */
    private String note;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date crtime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date uptime;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCzrySwjgDm() {
        return czrySwjgDm;
    }

    public void setCzrySwjgDm(String czrySwjgDm) {
        this.czrySwjgDm = czrySwjgDm;
    }

    public String getQySwjgDm() {
        return qySwjgDm;
    }

    public void setQySwjgDm(String qySwjgDm) {
        this.qySwjgDm = qySwjgDm;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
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

    public String getCkhwtmsjsffDm() {
        return ckhwtmsjsffDm;
    }

    public void setCkhwtmsjsffDm(String ckhwtmsjsffDm) {
        this.ckhwtmsjsffDm = ckhwtmsjsffDm;
    }

    public String getCkhwtmsjsffMc() {
        return ckhwtmsjsffMc;
    }

    public void setCkhwtmsjsffMc(String ckhwtmsjsffMc) {
        this.ckhwtmsjsffMc = ckhwtmsjsffMc;
    }

    public Date getFxqq() {
        return fxqq;
    }

    public void setFxqq(Date fxqq) {
        this.fxqq = fxqq;
    }

    public Date getFxqz() {
        return fxqz;
    }

    public void setFxqz(Date fxqz) {
        this.fxqz = fxqz;
    }

    public String getSqrDm() {
        return sqrDm;
    }

    public void setSqrDm(String sqrDm) {
        this.sqrDm = sqrDm;
    }

    public String getSqrMc() {
        return sqrMc;
    }

    public void setSqrMc(String sqrMc) {
        this.sqrMc = sqrMc;
    }

    public Date getSqrq() {
        return sqrq;
    }

    public void setSqrq(Date sqrq) {
        this.sqrq = sqrq;
    }

    public String getFxr2Dm() {
        return fxr2Dm;
    }

    public void setFxr2Dm(String fxr2Dm) {
        this.fxr2Dm = fxr2Dm;
    }

    public String getFxr2Mc() {
        return fxr2Mc;
    }

    public void setFxr2Mc(String fxr2Mc) {
        this.fxr2Mc = fxr2Mc;
    }

    public String getSpjg() {
        return spjg;
    }

    public void setSpjg(String spjg) {
        this.spjg = spjg;
    }

    public String getSpjgStr() {
        if (StringUtils.isNotBlank(spjg)) {
            AtfxGlsjDataTzSpjgEnum enu = AtfxGlsjDataTzSpjgEnum.getByCode(spjg);
            if (null != enu) {
                return enu.getMsg();
            }
        }
        return spjgStr;
    }

    public void setSpjgStr(String spjgStr) {
        this.spjgStr = spjgStr;
    }

    public String getSpyj() {
        return spyj;
    }

    public void setSpyj(String spyj) {
        this.spyj = spyj;
    }

    public String getSprDm() {
        return sprDm;
    }

    public void setSprDm(String sprDm) {
        this.sprDm = sprDm;
    }

    public String getSprMc() {
        return sprMc;
    }

    public void setSprMc(String sprMc) {
        this.sprMc = sprMc;
    }

    public Date getSprq() {
        return sprq;
    }

    public void setSprq(Date sprq) {
        this.sprq = sprq;
    }

    public String getTzzt() {
        return tzzt;
    }

    public void setTzzt(String tzzt) {
        this.tzzt = tzzt;
    }

    public Date getWcrq() {
        return wcrq;
    }

    public String getTzztStr() {
        if (StringUtils.isNotBlank(tzzt)) {
            AtfxGlsjDataTzTzztEnum enu = AtfxGlsjDataTzTzztEnum.getByCode(tzzt);
            if (null != enu) {
                return enu.getMsg();
            }
        }
        return tzztStr;
    }

    public void setTzztStr(String tzztStr) {
        this.tzztStr = tzztStr;
    }

    public void setWcrq(Date wcrq) {
        this.wcrq = wcrq;
    }

    public String getCjrDm() {
        return cjrDm;
    }

    public void setCjrDm(String cjrDm) {
        this.cjrDm = cjrDm;
    }

    public String getCjrMc() {
        return cjrMc;
    }

    public void setCjrMc(String cjrMc) {
        this.cjrMc = cjrMc;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Date getCrtime() {
        return crtime;
    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    public Date getUptime() {
        return uptime;
    }

    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }


    @Override
    public String toString() {
        return "AtfxTzListVO{" +
                "uuid='" + uuid + '\'' +
                ", czrySwjgDm='" + czrySwjgDm + '\'' +
                ", qySwjgDm='" + qySwjgDm + '\'' +
                ", djxh='" + djxh + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", ckhwtmsjsffDm='" + ckhwtmsjsffDm + '\'' +
                ", ckhwtmsjsffMc='" + ckhwtmsjsffMc + '\'' +
                ", fxqq=" + fxqq +
                ", fxqz=" + fxqz +
                ", sqrDm='" + sqrDm + '\'' +
                ", sqrMc='" + sqrMc + '\'' +
                ", sqrq=" + sqrq +
                ", fxr2Dm='" + fxr2Dm + '\'' +
                ", fxr2Mc='" + fxr2Mc + '\'' +
                ", spjg='" + spjg + '\'' +
                ", spjgStr='" + spjgStr + '\'' +
                ", spyj='" + spyj + '\'' +
                ", sprDm='" + sprDm + '\'' +
                ", sprMc='" + sprMc + '\'' +
                ", sprq=" + sprq +
                ", tzzt='" + tzzt + '\'' +
                ", wcrq=" + wcrq +
                ", cjrDm='" + cjrDm + '\'' +
                ", cjrMc='" + cjrMc + '\'' +
                ", note='" + note + '\'' +
                ", crtime=" + crtime +
                ", uptime=" + uptime +
                '}';
    }
}
