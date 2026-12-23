package com.tl.bjts.fetch.data.model.jdgl.dto;

import java.util.Date;

/**
 * 说明：撤单主线表
 * 作者：李坤
 * 时间：2/23/20
 */
public class SbCancelDto {
    private Long sbid;
    private String sjly;//数据来源
    private String sq_reason;//申请原因

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getSjly() {
        return sjly;
    }

    public void setSjly(String sjly) {
        this.sjly = sjly;
    }

    public String getSq_reason() {
        return sq_reason;
    }

    public void setSq_reason(String sq_reason) {
        this.sq_reason = sq_reason;
    }

}
