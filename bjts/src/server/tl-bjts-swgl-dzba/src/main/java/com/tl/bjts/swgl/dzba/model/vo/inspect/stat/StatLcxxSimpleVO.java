package com.tl.bjts.swgl.dzba.model.vo.inspect.stat;

import java.math.BigDecimal;

/**
 * @描述: tl_tssh.ckts_lc_sbxx表中简单统计
 * @作者: likun
 * @时间: 2022/4/13 11:07
 */
public class StatLcxxSimpleVO {
    private Integer sbpcs; // 申报批次数
    private BigDecimal sbtmse; // 申报退免税额

    public Integer getSbpcs() {
        return sbpcs;
    }

    public void setSbpcs(Integer sbpcs) {
        this.sbpcs = sbpcs;
    }

    public BigDecimal getSbtmse() {
        return sbtmse;
    }

    public void setSbtmse(BigDecimal sbtmse) {
        this.sbtmse = sbtmse;
    }
}
