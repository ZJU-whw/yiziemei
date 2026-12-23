package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @描述: 出口退税-按分类管理统计
 * @作者: likun
 * @时间: 2021/6/30 14:42
 */
public class CktsFlgltj {
    private String gllb; //管理类别
    private BigDecimal tse; //退税额

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }
}
