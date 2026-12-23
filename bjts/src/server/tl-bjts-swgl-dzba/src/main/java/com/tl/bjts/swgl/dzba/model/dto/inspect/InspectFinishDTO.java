package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 核查结束
 * @作者: likun
 * @时间: 2021/3/30 17:57
 */
public class InspectFinishDTO {
    @NotEmpty(msg = "核查序号不能为空")
    private Long inspectNo; //核查序号
    @NotEmpty(msg = "请选择【审核结果】")
    private String inspectResult; //审核结果
    private String processType; //处理类型
    @MaxLength(length = 500,msg = "【审核意见】最大长度不能超过500位")
    private String resultState; //审核意见

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getInspectResult() {
        return inspectResult;
    }

    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult;
    }

    public String getProcessType() {
        return processType;
    }

    public void setProcessType(String processType) {
        this.processType = processType;
    }

    public String getResultState() {
        return resultState;
    }

    public void setResultState(String resultState) {
        this.resultState = resultState;
    }
}
