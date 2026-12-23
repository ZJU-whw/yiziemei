package com.tl.bjts.swgl.dzba.model.dto;

/**
 * @author : likun
 * @description : 申报文件信息业务对象，上传文件时的附件业务信息
 * @date : 2025/3/5 15:36
 */
public class SbxxFileinfoDTO{
    /**
     *  纳税人识别号
     */
    private String nsrsbh;
    /**
     *  流程实例id
     */
    private String lcslid;
    /**
     *  申报业务表代码
     */
    private String sbywDm;
    /**
     *  申报日期
     */
    private String sbrq;
    /**
     *  所属时期
     */
    private String sssq;
    /**
     *  申报批次
     */
    private String sbpc;
    /**
     *  申报状态代码
     */
    private String sbztDm;

    /**
     *  调整类型
     *  1、正式申报时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为申报成功，doc_fileinfo表中的busitype从sbxx_temp修改为sbxx
     *  2、切换更新所属期批次时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的所属期批次，同时doc_fileinfo表中的busitype修改为sbxx_temp
     *  3、申报汇总表退回时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为退回，同时doc_fileinfo表中的busitype从sbxx修改为sbxx_temp
     */
    private String adjustType;

    /**
     *  adjustType为2时有效，表示切换后的所属期批次
     */
    private String adjustSssq;
    private String adjustSbpc;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getSbywDm() {
        return sbywDm;
    }

    public void setSbywDm(String sbywDm) {
        this.sbywDm = sbywDm;
    }

    public String getSbrq() {
        return sbrq;
    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getSbztDm() {
        return sbztDm;
    }

    public void setSbztDm(String sbztDm) {
        this.sbztDm = sbztDm;
    }

    public String getAdjustType() {
        return adjustType;
    }

    public void setAdjustType(String adjustType) {
        this.adjustType = adjustType;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getAdjustSssq() {
        return adjustSssq;
    }

    public void setAdjustSssq(String adjustSssq) {
        this.adjustSssq = adjustSssq;
    }

    public String getAdjustSbpc() {
        return adjustSbpc;
    }

    public void setAdjustSbpc(String adjustSbpc) {
        this.adjustSbpc = adjustSbpc;
    }

    @Override
    public String toString() {
        return "SbxxFileinfoDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", lcslid='" + lcslid + '\'' +
                ", sbywDm='" + sbywDm + '\'' +
                ", sbrq='" + sbrq + '\'' +
                ", sssq='" + sssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", sbztDm='" + sbztDm + '\'' +
                ", adjustType='" + adjustType + '\'' +
                ", adjustSssq='" + adjustSssq + '\'' +
                ", adjustSbpc='" + adjustSbpc + '\'' +
                '}';
    }
}
