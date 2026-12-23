package com.tl.bjts.fetch.data.model.bo;

/**
 * @描述: 时间区间业务对象
 * @作者: likun
 * @时间: 2023/7/7 10:57
 */
public class DateIntervalBO {
    /**
     *  开始时间（yyyy-MM-dd）
     */
    private String startDate;

    /**
     *  结束时间（yyyy-MM-dd）
     */
    private String endDate;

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
}
