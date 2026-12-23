package com.tl.bjts.swgl.cxfw.model.vo;

import java.math.BigDecimal;

/**
 * 说明：进料加工合计vo
 * 作者：李坤
 * 时间：12/18/19
 */
public class JljgHjVO {
    private int hgdjc_no_hj;
    private BigDecimal tzmdtdje_hj;
    private BigDecimal tzbmzdkdje_hj;

    public int getHgdjc_no_hj() {
        return hgdjc_no_hj;
    }

    public void setHgdjc_no_hj(int hgdjc_no_hj) {
        this.hgdjc_no_hj = hgdjc_no_hj;
    }

    public BigDecimal getTzmdtdje_hj() {
        return tzmdtdje_hj;
    }

    public void setTzmdtdje_hj(BigDecimal tzmdtdje_hj) {
        this.tzmdtdje_hj = tzmdtdje_hj;
    }

    public BigDecimal getTzbmzdkdje_hj() {
        return tzbmzdkdje_hj;
    }

    public void setTzbmzdkdje_hj(BigDecimal tzbmzdkdje_hj) {
        this.tzbmzdkdje_hj = tzbmzdkdje_hj;
    }
}
