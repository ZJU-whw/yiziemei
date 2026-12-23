package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 11:41
 * @description：退免税办理情况（下属税局）
 */
public class CollectASwInfo extends CollectAQyInfo {

    /**
     * 备案户数
     */
    @ExcelSetting(colTitleName = "备案户数")
    private Integer bahs;

    /**
     * 申报户数
     */
    @ExcelSetting(colTitleName = "申报户数")
    private Integer sbhs;

    //@ExcelSetting(colTitleName = "本年累计已下达计划数")
    private BigDecimal tsjh;


    //@ExcelSetting(colTitleName = "剩余调库资源")
    private BigDecimal tkzy;

    public BigDecimal getTsjh() {
        return this.tsjh;

    }

    public void setTsjh(BigDecimal tsjh) {
        this.tsjh = tsjh;
    }

    public BigDecimal getTkzy() {
        return this.tkzy;

    }

    public void setTkzy(BigDecimal tkzy) {
        this.tkzy = tkzy;
    }

    public Integer getBahs() {
        return bahs;
    }

    public void setBahs(Integer bahs) {
        this.bahs = bahs;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }
}
