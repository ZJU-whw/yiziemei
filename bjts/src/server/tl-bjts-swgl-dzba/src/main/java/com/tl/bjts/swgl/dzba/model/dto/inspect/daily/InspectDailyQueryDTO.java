package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectQueryDTO;

import java.util.Date;

/**
 * @描述: 日常审单核查查询
 * @作者: likun
 * @时间: 2022/1/28 9:29
 */
public class InspectDailyQueryDTO extends InspectQueryDTO {
    // 审核日期起
    private Date examineStart;
    // 审核日期止
    private Date examineEnd;

    /**
     * 状态模式(1：任务模式 2：核查模式)
     * 当statusMode=1时，status取值：在办10，办结20；
     * 当statusMode=2时，status取值：0-未下达 1-已下达 1A-已退回，2，已收讫， 3-已上报，4-已审核
     */
    private String statusMode;

    public Date getExamineStart() {
        return examineStart;
    }

    public void setExamineStart(Date examineStart) {
        this.examineStart = examineStart;
    }

    public Date getExamineEnd() {
        return examineEnd;
    }

    public void setExamineEnd(Date examineEnd) {
        this.examineEnd = examineEnd;
    }

    public String getStatusMode() {
        return statusMode;
    }

    public void setStatusMode(String statusMode) {
        this.statusMode = statusMode;
    }

}
