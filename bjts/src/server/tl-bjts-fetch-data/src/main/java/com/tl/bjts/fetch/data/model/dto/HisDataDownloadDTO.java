package com.tl.bjts.fetch.data.model.dto;

/**
 * @描述: 下载历史申报数据dto
 * @作者: likun
 * @时间: 2023/7/10 10:12
 */
public class HisDataDownloadDTO {
    /**
     *  企业海关代码
     */
    private String qyhgdm;

    /**
     *  登记序号
     */
    private String djxh;

    /**
     *  申请下载的id
     */
    private Long applyId;

    /**
     *  申报日期(yyyy-MM-dd)
     */
    private String sbrq;

    /**
     *  金三流程税务事项
     */
    private String lcswsx;

    /**
     *  开始时间（yyyy-MM-dd）
     */
    private String startDate;

    /**
     *  结束时间（yyyy-MM-dd）
     */
    private String endDate;

    /**
     *  所属时期
     */
    private String sssq;

    /**
     *  申报批次
     */
    private String sbpc;

    /**
     *  随机数
     */
    private String transno;

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getLcswsx() {
        return lcswsx;
    }

    public void setLcswsx(String lcswsx) {
        this.lcswsx = lcswsx;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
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

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public Long getApplyId() {
        return applyId;
    }

    public void setApplyId(Long applyId) {
        this.applyId = applyId;
    }

    public String getSbrq() {
        return sbrq;
    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    @Override
    public String toString() {
        return "HisDataDownloadDTO{" +
                "djxh='" + djxh + '\'' +
                ", lcswsx='" + lcswsx + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", sssq='" + sssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                '}';
    }
}
