package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectADlCkqkInfo extends CollectACkqkInfo{

    /**
     * 商品大类
     */
    @ExcelSetting(colTitleName = "商品大类",isFirst = true)
    private String spdl;

    /**
     * 商品名称
     */
    @ExcelSetting(colTitleName = "商品名称")
    private String spmc;

    public String getSpdl() {
        return spdl;
    }

    public void setSpdl(String spdl) {
        this.spdl = spdl;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }
}
