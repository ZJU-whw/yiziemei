package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import java.math.BigDecimal;

/**
 * @描述: 年度单证核查业务校正类型范围dto
 * @作者: likun
 * @时间: 2022/5/23 10:44
 */
public class ProjectBusinessRangeDTO {
    private BigDecimal id; // 业务id
    private String rangeSource; // 原核查类型范围
    private String rangeTarget; // 校正后的核查类型范围

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getRangeSource() {
        return rangeSource;
    }

    public void setRangeSource(String rangeSource) {
        this.rangeSource = rangeSource;
    }

    public String getRangeTarget() {
        return rangeTarget;
    }

    public void setRangeTarget(String rangeTarget) {
        this.rangeTarget = rangeTarget;
    }
}
