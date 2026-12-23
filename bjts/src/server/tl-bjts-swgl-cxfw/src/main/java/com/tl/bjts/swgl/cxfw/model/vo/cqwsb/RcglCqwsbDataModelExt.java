package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @description 长期未申报数据对象扩展
 * @author: Mamf
 * @date: 2025/6/5 12:02
 */
public class RcglCqwsbDataModelExt extends RcglCqwsbDataModel {

    @ExcelSetting(colTitleName = "税务机关")
    private String swjgmc;

    @ExcelSetting(colTitleName = "街道乡镇")
    private String jdxzmc;

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getJdxzmc() {
        return this.jdxzmc;

    }

    public void setJdxzmc(String jdxzmc) {
        this.jdxzmc = jdxzmc;
    }
}
