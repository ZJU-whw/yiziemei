package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.math.BigDecimal;

/**
 * @author : wgc
 * @description :
 * @date : 2025/4/11 17:25
 */
public class BgdxxVo {

    /**
     * 应税销售额合计
     */
    private BigDecimal ysxse;

    /**
     * 免税销售额
     */
    private BigDecimal msxse;

    /**
     * 计提销项税额合计
     */
    private BigDecimal jtxxse;

    /**
     * 进项税额转出合计
     */
    private BigDecimal jxsezc;

    public BigDecimal getMsxse() {
        return msxse;
    }

    public void setMsxse(BigDecimal msxse) {
        this.msxse = msxse;
    }

    public BigDecimal getJxsezc() {
        return jxsezc;
    }

    public void setJxsezc(BigDecimal jxsezc) {
        this.jxsezc = jxsezc;
    }

    public BigDecimal getYsxse() {
        return ysxse;
    }

    public void setYsxse(BigDecimal ysxse) {
        this.ysxse = ysxse;
    }

    public BigDecimal getJtxxse() {
        return jtxxse;
    }

    public void setJtxxse(BigDecimal jtxxse) {
        this.jtxxse = jtxxse;
    }
}
