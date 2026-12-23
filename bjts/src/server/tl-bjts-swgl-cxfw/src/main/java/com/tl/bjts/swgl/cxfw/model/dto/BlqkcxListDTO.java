package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;


/**
 * @描述:办理情况查询列表
 * @作者: likun
 * @时间: 2020/11/10 9:56
 */
public class BlqkcxListDTO extends BaseListDTO {
    @NotEmpty(msg = "税务局机关代码不能为空")
    private String swjgdm;
    @NotEmpty(msg = "退税办理年月不能为空")
    private String ny;


    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }
}
