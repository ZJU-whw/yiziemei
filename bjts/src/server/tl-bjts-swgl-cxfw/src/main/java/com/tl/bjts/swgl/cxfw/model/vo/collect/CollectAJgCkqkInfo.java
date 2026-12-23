package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectAJgCkqkInfo extends CollectACkqkInfo{

    /**
     * 监管方式代码
     */
    @ExcelSetting(colTitleName = "监管方式代码",isFirst = true)
    private String jgfsdm;

    /**
     * 监管方式名称
     */
    @ExcelSetting(colTitleName = "监管方式名称")
    private String jgfsmc;

    public String getJgfsdm() {
        return jgfsdm;
    }

    public void setJgfsdm(String jgfsdm) {
        this.jgfsdm = jgfsdm;
    }

    public String getJgfsmc() {
        return jgfsmc;
    }

    public void setJgfsmc(String jgfsmc) {
        this.jgfsmc = jgfsmc;
    }
}
