package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.math.BigDecimal;

/**
 * @描述: 备案任务总金额、总税额
 * @作者: likun
 * @时间: 2021/3/18 19:33
 */
public class RecordJeSeTotal {
    private BigDecimal jeTotal;
    private BigDecimal seTotal;

    public BigDecimal getJeTotal() {
        return jeTotal;
    }

    public void setJeTotal(BigDecimal jeTotal) {
        this.jeTotal = jeTotal;
    }

    public BigDecimal getSeTotal() {
        return seTotal;
    }

    public void setSeTotal(BigDecimal seTotal) {
        this.seTotal = seTotal;
    }
}
