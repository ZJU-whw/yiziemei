package com.tl.bjts.swgl.dzba.model.vo.inspect;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @描述: 日常审单核查、年度单证核查退回返回对象
 * @作者: likun
 * @时间: 2022/6/28 15:39
 */
public class InspectBackPreVO {
    private Long id;
    // 报关单号
    private String entryId;
    // 退回原因
    private String backReason;

    private String qtxgzlMsg;
    private String hwysdlclMsg; // 货物运输代理资料说明

    @JsonIgnore
    private String nsrsbh;

    public String getQtxgzlMsg() {
        return this.qtxgzlMsg;

    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg;
    }

    public String getHwysdlclMsg() {
        return this.hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
