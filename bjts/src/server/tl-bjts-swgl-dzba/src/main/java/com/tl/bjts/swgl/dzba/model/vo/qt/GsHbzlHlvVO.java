package com.tl.bjts.swgl.dzba.model.vo.qt;

import java.math.BigDecimal;

/**
 * @描述: 税务端汇率返回对象
 * @作者: likun
 * @时间: 2022/11/10 14:55
 */
public class GsHbzlHlvVO {
    private String hlYm; // 汇率年月
    private String code; // 汇率代码
    private BigDecimal hlRmb; // 人民币汇率
    private BigDecimal hlUsd; // 美元汇率
    private BigDecimal hlRange; // 浮动范围

    public String getHlYm() {
        return hlYm;
    }

    public void setHlYm(String hlYm) {
        this.hlYm = hlYm;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public BigDecimal getHlRmb() {
        return hlRmb;
    }

    public void setHlRmb(BigDecimal hlRmb) {
        this.hlRmb = hlRmb;
    }

    public BigDecimal getHlUsd() {
        return hlUsd;
    }

    public void setHlUsd(BigDecimal hlUsd) {
        this.hlUsd = hlUsd;
    }

    public BigDecimal getHlRange() {
        return hlRange;
    }

    public void setHlRange(BigDecimal hlRange) {
        this.hlRange = hlRange;
    }

    @Override
    public String toString() {
        return "GsHbzlHlvVO{" +
                "hlYm='" + hlYm + '\'' +
                ", code='" + code + '\'' +
                ", hlRmb=" + hlRmb +
                ", hlUsd=" + hlUsd +
                ", hlRange=" + hlRange +
                '}';
    }
}
