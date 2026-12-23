package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/13 18:01
 * @description：
 */
public class TseYcQyTjVO {

    /**
     * 退税额
     */
    private BigDecimal tse;

    /**
     * 免抵额
     */
    private BigDecimal mde;

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getMde() {
        return mde;
    }

    public void setMde(BigDecimal mde) {
        this.mde = mde;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
