package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/2/27 17:27
 * @description：
 */
public class CockpitTitleDataVO {

    /**
     * 标题
     */
    private String title;

    /**
     * 本年数据
     */
    private BigDecimal tkCur;

    /**
     * 同比
     */
    private BigDecimal tkTblv;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getTkCur() {
        return tkCur;
    }

    public void setTkCur(BigDecimal tkCur) {
        this.tkCur = tkCur;
    }

    public BigDecimal getTkTblv() {
        return tkTblv;
    }

    public void setTkTblv(BigDecimal tkTblv) {
        this.tkTblv = tkTblv;
    }
}
