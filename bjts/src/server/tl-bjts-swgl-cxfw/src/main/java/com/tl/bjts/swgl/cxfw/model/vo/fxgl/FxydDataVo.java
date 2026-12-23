package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

import java.math.BigDecimal;

/**
 * @description 风险应对大屏展示数据
 * @author: Mamf
 * @date: 2024/8/16 10:47
 */
public class FxydDataVo {

    private BigDecimal byts;

    private BigDecimal zhts;

    private BigDecimal bjse;

    public BigDecimal getByts() {
        return this.byts;

    }

    public void setByts(BigDecimal byts) {
        this.byts = byts;
    }

    public BigDecimal getZhts() {
        return this.zhts;

    }

    public void setZhts(BigDecimal zhts) {
        this.zhts = zhts;
    }

    public BigDecimal getBjse() {
        return this.bjse;

    }

    public void setBjse(BigDecimal bjse) {
        this.bjse = bjse;
    }
}
