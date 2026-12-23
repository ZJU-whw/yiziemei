package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 日常审单核查、年度单证核查批量审核
 * @作者: likun
 * @时间: 2022/2/14 14:41
 */
public class InspectExamineBatchDTO {
    @NotNull(msg="序号不能为空")
    private String ids; // 序号
    @NotEmpty(msg="审核结论不能为空")
    private String examineResult; // 审核结论（0-暂未发现问题、1-检查有问题）
    @MaxLength(length = 500,msg = "【审核意见】最大长度不能超过500位")
    private String examineNote; // 审核意见，当审核结论为1时，必填

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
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

    @Override
    public String toString() {
        return "InspectExamineBatchDTO{" +
                "ids='" + ids + '\'' +
                ", examineResult='" + examineResult + '\'' +
                ", examineNote='" + examineNote + '\'' +
                '}';
    }
}
