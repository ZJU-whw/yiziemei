package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @description 备案单证核查情况-审单核查统计（日常EDOC_EXAMINE_BUSINESS / 年度EDOC_INSPECT_*通用）
 * @author: mamf
 * @date: 2026/10/20
 */
public class BzdHcStatVO {

    /** 核查业务笔数 */
    private Long hcYwbs;
    /** 核查涉及出口额 */
    private BigDecimal hcCke;
    /** 核查涉及退税额 */
    private BigDecimal hcTmse;
    /** 发现问题业务笔数 */
    private Long wtYwbs;
    /** 问题业务出口额 */
    private BigDecimal wtCke;
    /** 问题业务退税额 */
    private BigDecimal wtTmse;

    public Long getHcYwbs() {
        return hcYwbs;
    }

    public void setHcYwbs(Long hcYwbs) {
        this.hcYwbs = hcYwbs;
    }

    public BigDecimal getHcCke() {
        return hcCke;
    }

    public void setHcCke(BigDecimal hcCke) {
        this.hcCke = hcCke;
    }

    public BigDecimal getHcTmse() {
        return hcTmse;
    }

    public void setHcTmse(BigDecimal hcTmse) {
        this.hcTmse = hcTmse;
    }

    public Long getWtYwbs() {
        return wtYwbs;
    }

    public void setWtYwbs(Long wtYwbs) {
        this.wtYwbs = wtYwbs;
    }

    public BigDecimal getWtCke() {
        return wtCke;
    }

    public void setWtCke(BigDecimal wtCke) {
        this.wtCke = wtCke;
    }

    public BigDecimal getWtTmse() {
        return wtTmse;
    }

    public void setWtTmse(BigDecimal wtTmse) {
        this.wtTmse = wtTmse;
    }
}
