package com.tl.bjts.swgl.dzba.model.vo.tseyc;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 生产企业申报退税额和免抵额
 * @date : 2025/2/24 15:12
 */
public class TseycSbTseAndMdeOfScVO {

    /**
     * 退税额
     */
    private BigDecimal sbTse;

    /**
     * 免抵额
     */
    private BigDecimal sbMde;


    public BigDecimal getSbTse() {
        return sbTse;
    }

    public void setSbTse(BigDecimal sbTse) {
        this.sbTse = sbTse;
    }

    public BigDecimal getSbMde() {
        return sbMde;
    }

    public void setSbMde(BigDecimal sbMde) {
        this.sbMde = sbMde;
    }


    @Override
    public String toString() {
        return "TseycSbTseAndMdeOfScVO{" +
                "sbTse=" + sbTse +
                ", sbMde=" + sbMde +
                '}';
    }
}
