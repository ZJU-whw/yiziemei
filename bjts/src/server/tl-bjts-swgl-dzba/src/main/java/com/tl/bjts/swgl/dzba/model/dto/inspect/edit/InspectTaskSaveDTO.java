package com.tl.bjts.swgl.dzba.model.dto.inspect.edit;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述:  核查任务-保存单证备案任务
 * @作者: likun
 * @时间: 2021/4/4 15:55
 */
public class InspectTaskSaveDTO {
    @NotEmpty(msg = "核查序号不能为空")
    private Long inspectNo;
    @NotEmpty(msg = "核查单证类型范围不能为空")
    private String range;
    @MaxLength(length = 255,msg = "【备注】最大长度不能超过255位")
    private String remark;

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
