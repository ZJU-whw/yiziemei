package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

import java.math.BigDecimal;

/**
 * @描述: 业务抽查比例
 * @作者: likun
 * @时间: 2022/3/1 10:15
 */
public class YwccblVO {
    private Integer xh; //序号
    // 业务笔数范围（1-100:15；100-500:10；500-1000:5；1000-5000:3；5000以上：1）
    private String range;
    // 业务抽查比例
    private BigDecimal ywccbl;

    public Integer getXh() {
        return xh;
    }

    public void setXh(Integer xh) {
        this.xh = xh;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public BigDecimal getYwccbl() {
        return ywccbl;
    }

    public void setYwccbl(BigDecimal ywccbl) {
        this.ywccbl = ywccbl;
    }
}
