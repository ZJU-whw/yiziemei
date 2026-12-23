package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @描述: 来源报表统计的基类
 * @作者: likun
 * @时间: 2021/7/12 22:20
 */
public class TjbbBase {
    private BigDecimal ckeLj;
    private BigDecimal ckeLjLast;
    private BigDecimal ckeZb;
    private BigDecimal ckeTb;

    public BigDecimal getCkeLj() {
        return ckeLj;
    }

    public void setCkeLj(BigDecimal ckeLj) {
        this.ckeLj = ckeLj;
    }

    public BigDecimal getCkeLjLast() {
        return ckeLjLast;
    }

    public void setCkeLjLast(BigDecimal ckeLjLast) {
        this.ckeLjLast = ckeLjLast;
    }

    public BigDecimal getCkeZb() {
        return ckeZb;
    }

    public void setCkeZb(BigDecimal ckeZb) {
        this.ckeZb = ckeZb;
    }

    public BigDecimal getCkeTb() {
        return ckeTb;
    }

    public void setCkeTb(BigDecimal ckeTb) {
        this.ckeTb = ckeTb;
    }
}
