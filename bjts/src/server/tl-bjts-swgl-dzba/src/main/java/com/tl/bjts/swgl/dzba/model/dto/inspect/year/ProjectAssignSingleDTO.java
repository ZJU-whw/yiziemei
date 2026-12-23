package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 年度单证核查立项-单笔分配dto
 * @作者: likun
 * @时间: 2022/2/16 16:30
 */
public class ProjectAssignSingleDTO {
    @NotNull(msg="项目序号不能为空")
    private Long id;
    @NotEmpty(msg="【审核人】不能为空")
    @MaxLength(length = 30,msg = "【审核人】最大长度不能超过30位")
    private String inspector; // 审核人

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    @Override
    public String toString() {
        return "ProjectAssignSingleDTO{" +
                "id=" + id +
                ", inspector='" + inspector + '\'' +
                '}';
    }
}
