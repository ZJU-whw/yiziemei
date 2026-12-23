package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 单证备案2.0-查询统计(统计条件含有统计年度)
 * @作者: likun
 * @时间: 2022/3/3 13:43
 */
public class InspectTjndV2DTO {
    // 税务机关代码
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgdm;
    // 统计年度
    @NotEmpty(msg = "统计年度不能为空")
    private String tjnd;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }
}
