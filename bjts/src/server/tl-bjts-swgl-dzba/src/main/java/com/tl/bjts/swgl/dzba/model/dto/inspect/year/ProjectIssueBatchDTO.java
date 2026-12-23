package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 年度单证核查审核-批量发放
 * @作者: likun
 * @时间: 2022/2/22 14:44
 */
public class ProjectIssueBatchDTO {
    @NotEmpty(msg="项目序号集合不能为空")
    private String ids; // 单证核查项目序号(以逗号隔开)
    @MaxLength(length = 300,msg = "【核查意见】最大长度不能超过300位")
    private String inspectNote; //核查意见

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getInspectNote() {
        return inspectNote;
    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    @Override
    public String toString() {
        return "ProjectIssueBatchDTO{" +
                "ids='" + ids + '\'' +
                ", inspectNote='" + inspectNote + '\'' +
                '}';
    }
}
