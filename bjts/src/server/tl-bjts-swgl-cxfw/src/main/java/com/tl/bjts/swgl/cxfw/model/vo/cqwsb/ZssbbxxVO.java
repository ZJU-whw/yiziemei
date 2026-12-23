package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.math.BigDecimal;

/**
 * @author : wgc
 * @description : 增值税报表信息
 * @date : 2025/7/8 14:03
 */
public class ZssbbxxVO {

    /**
     * 增值税报表12栏“进项税额”
     */
    private BigDecimal wfhfjxse;

    /**
     * 增值税报表栏次1+5+7+8
     */
    private BigDecimal xseyye;

    public BigDecimal getWfhfjxse() {
        return wfhfjxse;
    }

    public void setWfhfjxse(BigDecimal wfhfjxse) {
        this.wfhfjxse = wfhfjxse;
    }

    public BigDecimal getXseyye() {
        return xseyye;
    }

    public void setXseyye(BigDecimal xseyye) {
        this.xseyye = xseyye;
    }
}
