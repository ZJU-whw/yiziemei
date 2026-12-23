package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 日常审单核查、年度单证核查退回前置
 * @作者: likun
 * @时间: 2022/6/28 15:35
 */
public class InspectBackPreDTO {
    /**
     * 退回类型，日常审单为daily，年度单证核查为year
     */
    @NotEmpty(msg = "退回类型不能为空")
    private String backType;

    /**
     * 以逗号隔开,如果backType=daily,则是日常审单核查业务序号，
     * 如果backType=year，则为年度单证核查业务序号
     */
    @NotEmpty(msg = "请选择需要退回的数据")
    private String ids;

    public String getBackType() {
        return backType;
    }

    public void setBackType(String backType) {
        this.backType = backType;
    }

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }
}
