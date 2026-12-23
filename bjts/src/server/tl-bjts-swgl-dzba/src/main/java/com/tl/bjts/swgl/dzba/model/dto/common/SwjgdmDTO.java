package com.tl.bjts.swgl.dzba.model.dto.common;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 税务机关代码dto
 * @作者: likun
 * @时间: 2022/2/16 15:56
 */
public class SwjgdmDTO {
    @NotEmpty(msg = "【税务机关代码】不能为空")
    private String swjgdm; // 税务机关代码

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
