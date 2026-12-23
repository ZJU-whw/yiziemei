package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 年度单证核查-查看文件(税务事项通知书、核查项目报告)
 * @作者: likun
 * @时间: 2022/2/23 11:46
 */
public class ProjectFileViewDTO {
    @NotNull(msg="核查项目序号不能为空")
    private Long id; // 单证核查项目序号
    @NotEmpty(msg="查看文件类型不能为空")
    private String type; // 查看文件类型001：年度单证核查税务事项通知书

    /**
     * 项目序号
     * 电子税务局特色应用传递
     */
    private Long projectId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    @Override
    public String toString() {
        return "ProjectFileViewDTO{" +
                "id=" + id +
                ", type='" + type + '\'' +
                '}';
    }
}
