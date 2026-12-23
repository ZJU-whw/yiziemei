package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;


/**
 * @description 依职权处理明细项试图
 * @author: Mamf
 * @date: 2024/12/30 14:30
 */
public class YzqcItemVo extends RcglCqwsbDataModel{

    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退税计算方式")
    private String tsjsffdm;

    @Override
    public String getTsjsffdm() {
        return this.tsjsffdm;

    }

    @Override
    public void setTsjsffdm(String tsjsffdm) {
        this.tsjsffdm = tsjsffdm;
    }
}
