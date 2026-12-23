package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 年度单证核查审核-批量核查完成
 * @作者: likun
 * @时间: 2022/2/22 11:57
 */
public class ProjectExamineBatchDTO {
    @NotEmpty(msg="项目序号集合不能为空")
    private String ids;
    @NotEmpty(msg="【核查结论】不能为空")
    private String projectResult; // 核查结论(1合格2整改后合格3不合格)
    @MaxLength(length = 300,msg = "【核查意见】最大长度不能超过300位")
    private String inspectNote; // 核查意见，当核查结论为3时，不能为空

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getProjectResult() {
        return projectResult;
    }

    public void setProjectResult(String projectResult) {
        this.projectResult = projectResult;
    }

    public String getInspectNote() {
        return inspectNote;
    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    @Override
    public String toString() {
        return "ProjectExamineBatchDTO{" +
                "ids='" + ids + '\'' +
                ", projectResult='" + projectResult + '\'' +
                ", inspectNote='" + inspectNote + '\'' +
                '}';
    }
}
