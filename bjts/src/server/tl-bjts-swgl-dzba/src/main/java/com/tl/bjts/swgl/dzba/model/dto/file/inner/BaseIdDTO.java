package com.tl.bjts.swgl.dzba.model.dto.file.inner;

import com.tl.common.ext.annotation.NotNull;

/**
 * @author :wanglintao
 * @description :
 * @date :2025/1/15 18:40
 */
public class BaseIdDTO {

    @NotNull(msg = "id不能为空")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "BaseIdDTO{" +
                "id=" + id +
                '}';
    }
}
