package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class LcslidDTO extends BaseListDTO{
    @NotNull
    private String lcslid;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }
}
