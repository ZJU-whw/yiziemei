package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

/**
 * @描述: 核查任务批量下达dto
 * @作者: likun
 * @时间: 2021/3/14 14:56
 */
public class InspectReleaseBatchDTO {
    @NotEmpty(msg="核查序号不能为空")
    private String inspectNos;

    @NotEmpty(msg="资料报送期限")
    private Date deadline;

    public String getInspectNos() {
        return inspectNos;
    }

    public void setInspectNos(String inspectNos) {
        this.inspectNos = inspectNos;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}
