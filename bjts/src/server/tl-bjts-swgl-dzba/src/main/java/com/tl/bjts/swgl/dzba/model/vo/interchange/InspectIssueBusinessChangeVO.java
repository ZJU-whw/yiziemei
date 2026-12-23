package com.tl.bjts.swgl.dzba.model.vo.interchange;

/**
 * @描述: 年度单证核查-发放结果-业务数据(交互对象)
 * @作者: likun
 * @时间: 2022/2/22 18:44
 */
public class InspectIssueBusinessChangeVO {
    private Long inspectNo; // 年度单证核查业务序号
    private String entryId; //报关单号(18位)  冗余
    private String examineResult; //审核结论 0暂未发现问题/1检查有问题
    private String examineNote; //审核意见

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getExamineResult() {
        return examineResult;
    }

    public void setExamineResult(String examineResult) {
        this.examineResult = examineResult;
    }

    public String getExamineNote() {
        return examineNote;
    }

    public void setExamineNote(String examineNote) {
        this.examineNote = examineNote;
    }
}
