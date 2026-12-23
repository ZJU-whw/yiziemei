package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @描述: 查询单证信息列表dto
 * @作者: likun
 * @时间: 2021/3/15 17:32
 */
public class InspectViewSecondDTO extends BaseListDTO {
    @NotEmpty(msg="核查序号不能为空")
    private Long inspectNo;
    private String mode; //模式（edit/view） 当在单证核查管理中点击查看单证时，传值为edit;在单证核查情况查询中点击查看时传值view

    // 单证备案2.0新加字段
    private String type; // 类型， 为空时代表老版，daily:日常审单核查 year:年度单证核查

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
