package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.annotation.NotNull;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-02-18
 * 描述：     适用于传递参数只有一个ID  如根据主键删除 查询某条记录
 */
public class BaseIdDTO {
    @NotNull(
            msg = "主键不能为空"
    )
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
