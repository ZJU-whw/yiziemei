package com.tl.bjts.swgl.dzba.model.vo.inspect;

import java.io.Serializable;

/**
 * @描述: 单证类型范围拆分结果VO
 * @描述: 用于将包含0306物流信息的ranges拆分为range和noFileRanges两部分
 * @作者: likun
 * @时间: 2026/9/22
 */
public class RangeSplitVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 单证类型范围（不含0306物流信息） */
    private String range;

    /** 无文件调阅单证类型范围（如0306物流信息） */
    private String noFileRanges;

    public RangeSplitVO() {
    }

    public RangeSplitVO(String range, String noFileRanges) {
        this.range = range;
        this.noFileRanges = noFileRanges;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getNoFileRanges() {
        return noFileRanges;
    }

    public void setNoFileRanges(String noFileRanges) {
        this.noFileRanges = noFileRanges;
    }
}
