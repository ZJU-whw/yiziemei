package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 只包含id的dto
 * @作者: likun
 * @时间: 2021/3/12 13:55
 */
public class IdDTO {
    @NotNull(msg = "参数id不能为空")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
