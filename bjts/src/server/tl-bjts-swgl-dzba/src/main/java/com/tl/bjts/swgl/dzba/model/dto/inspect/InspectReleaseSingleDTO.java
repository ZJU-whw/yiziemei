package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 核查任务单笔下达 dto
 * @作者: likun
 * @时间: 2021/3/28 15:17
 */
public class InspectReleaseSingleDTO {
    @NotNull(msg="核查序号不能为空")
    private Long inspectNo;
    @NotEmpty(msg="资料报送期限")
    private Date deadline;

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}
