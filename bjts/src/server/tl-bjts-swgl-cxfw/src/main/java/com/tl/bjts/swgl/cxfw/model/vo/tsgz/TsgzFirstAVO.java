package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 11:41
 * @description：
 */
public class TsgzFirstAVO {

    /**
     * 地区或企业名称
     */
    private String areaOrMc;

    /**
     * 退免税额
     */
    private BigDecimal tmse;

    /**
     * 退免税额同比
     */
    private BigDecimal tmseTb;

    /**
     * 退税计划完成率
     */
    private BigDecimal tsjhlv;

    public BigDecimal getTsjhlv() {
        return this.tsjhlv;

    }

    public void setTsjhlv(BigDecimal tsjhlv) {
        this.tsjhlv = tsjhlv;
    }

    public String getAreaOrMc() {
        return areaOrMc;
    }

    public void setAreaOrMc(String areaOrMc) {
        this.areaOrMc = areaOrMc;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getTmseTb() {
        return tmseTb;
    }

    public void setTmseTb(BigDecimal tmseTb) {
        this.tmseTb = tmseTb;
    }
}
