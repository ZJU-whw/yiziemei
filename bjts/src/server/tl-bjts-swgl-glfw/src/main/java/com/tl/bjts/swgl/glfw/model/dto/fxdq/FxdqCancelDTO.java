package com.tl.bjts.swgl.glfw.model.dto.fxdq;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;


public class FxdqCancelDTO implements Serializable {

    /**
     * 主键集合
     */
    @NotEmpty(msg = "主键不能为空")
    private String ids;


    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }
}
