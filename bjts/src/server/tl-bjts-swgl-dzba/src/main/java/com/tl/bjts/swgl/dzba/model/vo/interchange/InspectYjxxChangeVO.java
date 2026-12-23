package com.tl.bjts.swgl.dzba.model.vo.interchange;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * @描述: 预警信息vo（交互对象）
 * @作者: likun
 * @时间: 2022/2/23 10:17
 */
public class InspectYjxxChangeVO {
    @Dict("yjcode")
    private String yjcode; //预警代码
    @Dict("zbcode")
    private String zbcode; //预警指标
    private String yjObject; //预警对象值
    private Integer yjCount; //预警笔数
    private BigDecimal yjAmt; //预警金额
    private BigDecimal yjTax; //预警税额
    private String yjRecord; //关联号
    private String yjMsg; //预警描述

    public String getYjcode() {
        return yjcode;
    }

    public void setYjcode(String yjcode) {
        this.yjcode = yjcode;
    }

    public String getZbcode() {
        return zbcode;
    }

    public void setZbcode(String zbcode) {
        this.zbcode = zbcode;
    }

    public String getYjObject() {
        return yjObject;
    }

    public void setYjObject(String yjObject) {
        this.yjObject = yjObject;
    }

    public Integer getYjCount() {
        return yjCount;
    }

    public void setYjCount(Integer yjCount) {
        this.yjCount = yjCount;
    }

    public BigDecimal getYjAmt() {
        return yjAmt;
    }

    public void setYjAmt(BigDecimal yjAmt) {
        this.yjAmt = yjAmt;
    }

    public BigDecimal getYjTax() {
        return yjTax;
    }

    public void setYjTax(BigDecimal yjTax) {
        this.yjTax = yjTax;
    }

    public String getYjRecord() {
        return yjRecord;
    }

    public void setYjRecord(String yjRecord) {
        this.yjRecord = yjRecord;
    }

    public String getYjMsg() {
        return yjMsg;
    }

    public void setYjMsg(String yjMsg) {
        this.yjMsg = yjMsg;
    }

    @Override
    public String toString() {
        return "InspectYjxxChangeVO{" +
                "yjcode='" + yjcode + '\'' +
                ", zbcode='" + zbcode + '\'' +
                ", yjObject='" + yjObject + '\'' +
                ", yjCount=" + yjCount +
                ", yjAmt=" + yjAmt +
                ", yjTax=" + yjTax +
                ", yjRecord='" + yjRecord + '\'' +
                ", yjMsg='" + yjMsg + '\'' +
                '}';
    }
}
