package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 年度单证核查审核-单笔核查完成
 * @作者: likun
 * @时间: 2022/2/22 11:25
 */
public class ProjectExamineSingleDTO {
    @NotNull(msg="项目序号不能为空")
    private Long id; // 单证核查项目序号
    @NotEmpty(msg="【核查结论】不能为空")
    private String projectResult; // 核查结论(1合格2整改后合格3不合格)
    @MaxLength(length = 300,msg = "【核查意见】最大长度不能超过300位")
    private String inspectNote; // 核查意见，当核查结论为3时，不能为空

    private Date inspectTime; // 核查完成时间

    /**
     * 备案类型
     * 1、数字话备案时，项目状态修改为"复核"
     * 2、纸质备案时，项目状态修改为"结案"
     */
    private String balx;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Date getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    public String getBalx() {
        return balx;
    }

    public void setBalx(String balx) {
        this.balx = balx;
    }

    @Override
    public String toString() {
        return "ProjectExamineSingleDTO{" +
                "id=" + id +
                ", projectResult='" + projectResult + '\'' +
                ", inspectNote='" + inspectNote + '\'' +
                '}';
    }
}
