package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectAGbCkqkInfo extends CollectACkqkInfo{

    /**
     * 国别代码
     */
    @ExcelSetting(colTitleName = "国别代码",isFirst = true)
    private String gbdm;

    /**
     * 国别名称
     */
    @ExcelSetting(colTitleName = "国别名称")
    private String gbmc;

    public String getGbdm() {
        return gbdm;
    }

    public void setGbdm(String gbdm) {
        this.gbdm = gbdm;
    }

    public String getGbmc() {
        return gbmc;
    }

    public void setGbmc(String gbmc) {
        this.gbmc = gbmc;
    }
}
