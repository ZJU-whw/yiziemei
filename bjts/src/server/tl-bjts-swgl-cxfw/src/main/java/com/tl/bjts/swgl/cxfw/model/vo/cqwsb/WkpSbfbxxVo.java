package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.math.BigDecimal;

/**
 * @author : 未开票信息
 * @description :
 * @date : 2025/4/11 14:32
 */
public class WkpSbfbxxVo {

    /**
     * 未开票销售额
     */
    private BigDecimal wkjfpXse;

    /**
     * 未开票销项应纳税额
     */
    private BigDecimal wkjfpXxynse;

    public BigDecimal getWkjfpXse() {
        return wkjfpXse;
    }

    public void setWkjfpXse(BigDecimal wkjfpXse) {
        this.wkjfpXse = wkjfpXse;
    }

    public BigDecimal getWkjfpXxynse() {
        return wkjfpXxynse;
    }

    public void setWkjfpXxynse(BigDecimal wkjfpXxynse) {
        this.wkjfpXxynse = wkjfpXxynse;
    }
}
