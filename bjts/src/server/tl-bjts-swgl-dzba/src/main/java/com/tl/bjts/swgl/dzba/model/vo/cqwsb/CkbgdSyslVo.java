package com.tl.bjts.swgl.dzba.model.vo.cqwsb;

import java.math.BigDecimal;

/**
 * @description 出口报关单查询申报剩余数量视图
 * @author: Mamf
 * @date: 2025/4/24 17:04
 */
public class CkbgdSyslVo {

    private BigDecimal tssbsl;

    private BigDecimal dlsbsl;

    private BigDecimal sysl;

    public BigDecimal getTssbsl() {
        return this.tssbsl;

    }

    public void setTssbsl(BigDecimal tssbsl) {
        this.tssbsl = tssbsl;
    }

    public BigDecimal getDlsbsl() {
        return this.dlsbsl;

    }

    public void setDlsbsl(BigDecimal dlsbsl) {
        this.dlsbsl = dlsbsl;
    }

    public BigDecimal getSysl() {
        return this.sysl;

    }

    public void setSysl(BigDecimal sysl) {
        this.sysl = sysl;
    }
}
