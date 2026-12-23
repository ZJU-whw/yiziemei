package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 核查任务退回
 * @作者: likun
 * @时间: 2021/7/16 16:16
 */
public class InspectTaskBackDTO extends InspectNoDTO{
    @NotEmpty(msg = "【退回原因】不能为空")
    @MaxLength(length = 255,msg = "【退回原因】最大长度不能超过255位")
    private String remark;

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
