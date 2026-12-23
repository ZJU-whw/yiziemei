package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectAKaCkqkInfo extends CollectACkqkInfo{

    /**
     * 海关代码
     */
    @ExcelSetting(colTitleName = "海关代码",isFirst = true)
    private String hgdm;

    /**
     * 海关名称
     */
    @ExcelSetting(colTitleName = "海关名称")
    private String hgmc;

    public String getHgdm() {
        return hgdm;
    }

    public void setHgdm(String hgdm) {
        this.hgdm = hgdm;
    }

    public String getHgmc() {
        return hgmc;
    }

    public void setHgmc(String hgmc) {
        this.hgmc = hgmc;
    }
}
