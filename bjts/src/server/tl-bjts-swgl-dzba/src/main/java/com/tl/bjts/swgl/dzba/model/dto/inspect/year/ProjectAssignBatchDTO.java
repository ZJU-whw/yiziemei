package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述:
 * @作者: likun
 * @时间: 2022/2/16 16:55
 */
public class ProjectAssignBatchDTO {
    @NotEmpty(msg="项目序号集合不能为空")
    private String ids; // 单证核查项目序号（以逗号隔开）
    @NotEmpty(msg="【审核人】不能为空")
    @MaxLength(length = 30,msg = "【审核人】最大长度不能超过30位")
    private String inspector; // 审核人

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    @Override
    public String toString() {
        return "ProjectAssignBatchDTO{" +
                "ids='" + ids + '\'' +
                ", inspector='" + inspector + '\'' +
                '}';
    }
}
