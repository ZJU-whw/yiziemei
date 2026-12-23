package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 核查可用出口业务(2.0版本)
 * @作者: likun
 * @时间: 2022/2/10 11:19
 */
public class InspectBusinessAvailableDTO extends BaseListDTO {
    @NotEmpty(msg = "税号或社会信用代码不能为空")
    private String nsrsbh; // 税号
    private String sbnypc; // 申报年月批次
    private String sbnd; // 申报年度
    private String entryId; // 报关单号
    private Date ckrqq; // 出口日期起
    private Date ckrqz; // 出口日期止

    private String sbxh; // 申报序号(生产企业使用)
    private String glh; // 外贸企业使用
    private String spdm; // 出口商品代码
    private String ghfnsrsbh; // 供货方纳税人识别号

    /**
     * 退税计算方式变更字段，如果没有勾选退税计算方式变更前退税申报批次，则传值空，
     * 如果勾选了，则根据dzba/inspect/nsrxx/get接口返回的tsjsfs处理后进行传值，如果tsjsfs=1，则tsjsfsChg传值2，如果tsjsfs=2，则tsjsfsChg传值1
     */
    private String tsjsfsChg;

    /**
     * 以下为查询sql脚本的参数
     */
    private String djxh; // 登记序号

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getSbnd() {
        return sbnd;
    }

    public void setSbnd(String sbnd) {
        this.sbnd = sbnd;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Date getCkrqq() {
        return ckrqq;
    }

    public void setCkrqq(Date ckrqq) {
        this.ckrqq = ckrqq;
    }

    public Date getCkrqz() {
        return ckrqz;
    }

    public void setCkrqz(Date ckrqz) {
        this.ckrqz = ckrqz;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getGhfnsrsbh() {
        return ghfnsrsbh;
    }

    public void setGhfnsrsbh(String ghfnsrsbh) {
        this.ghfnsrsbh = ghfnsrsbh;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }

    @Override
    public String toString() {
        return "InspectBusinessAvailableDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                ", sbnd='" + sbnd + '\'' +
                ", entryId='" + entryId + '\'' +
                ", ckrqq=" + ckrqq +
                ", ckrqz=" + ckrqz +
                ", sbxh='" + sbxh + '\'' +
                ", glh='" + glh + '\'' +
                ", spdm='" + spdm + '\'' +
                ", ghfnsrsbh='" + ghfnsrsbh + '\'' +
                ", tsjsfsChg='" + tsjsfsChg + '\'' +
                ", djxh='" + djxh + '\'' +
                '}';
    }
}
