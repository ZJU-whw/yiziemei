package com.tl.bjts.swgl.cxfw.model.vo;

import java.math.BigDecimal;

/**
 * @description 纳税人登记序号Vo对象
 * @author: Mamf
 * @date: 2024/10/18 15:22
 */
public class NsrmcDjxhVo {

    private String nsrmc;

    private BigDecimal djxh;

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getDjxh() {
        return this.djxh;

    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }
}
