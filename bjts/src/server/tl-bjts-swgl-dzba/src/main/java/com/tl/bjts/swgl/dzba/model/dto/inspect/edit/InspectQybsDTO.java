package com.tl.bjts.swgl.dzba.model.dto.inspect.edit;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 核查新增任务-企业标识
 * @作者: likun
 * @时间: 2021/4/4 12:31
 */
public class InspectQybsDTO {
    @NotEmpty(msg = "企业标识不能为空")
    private String qybs;

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }
}
