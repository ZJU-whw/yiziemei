package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @描述: 传值id，带分页效果的dto
 * @作者: likun
 * @时间: 2022/3/10 10:47
 */
public class IdPageDTO extends BaseListDTO {
    @NotNull(msg = "参数id不能为空")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
