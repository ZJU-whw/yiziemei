package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectAJjCkqkInfo extends CollectACkqkInfo{

    /**
     * 地区代码
     */
    @ExcelSetting(colTitleName = "地区代码",isFirst = true)
    private String dqCode;

    /**
     * 地区名称
     */
    @ExcelSetting(colTitleName = "地区名称")
    private String dqName;

    public String getDqCode() {
        return dqCode;
    }

    public void setDqCode(String dqCode) {
        this.dqCode = dqCode;
    }

    public String getDqName() {
        return dqName;
    }

    public void setDqName(String dqName) {
        this.dqName = dqName;
    }
}
