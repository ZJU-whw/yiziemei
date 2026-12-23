package com.tl.bjts.swgl.dzba.model.dto.tsgl;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : likun
 * @description : 核查任务报送
 * @date : 2024/6/19 20:39
 */
public class SubmitInspectDTO {
    /**
     * 核查类型 daily-日常审单  year-年度核查
     */
    @NotEmpty(msg = "核查类型不能为空")
    private String inspectType;
    /**
     *  核查业务序号
     *  当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号
     */
    @NotEmpty(msg = "核查业务序号不能为空")
    private Long inspectNo;
    /**
     *  核查项目序号
     */
    private Long projectNo;

    public String getInspectType() {
        return inspectType;
    }

    public void setInspectType(String inspectType) {
        this.inspectType = inspectType;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public Long getProjectNo() {
        return projectNo;
    }

    public void setProjectNo(Long projectNo) {
        this.projectNo = projectNo;
    }

    @Override
    public String toString() {
        return "FileDeleteCatalogDTO{" +
                "inspectType='" + inspectType + '\'' +
                ", inspectNo=" + inspectNo +
                ", projectNo=" + projectNo +
                '}';
    }
}
