package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

/**
 * @描述: 日常审单核查、年度单证核查单笔审核
 * @作者: likun
 * @时间: 2022/2/14 14:41
 */
public class InspectExamineSingleDTO {
    @NotEmpty(msg="序号不能为空")
    private Long id; // 序号
    @NotEmpty(msg="审核结论不能为空")
    private String examineResult; // 审核结论（0-暂未发现问题、1-检查有问题）
    @MaxLength(length = 500,msg = "【审核意见】最大长度不能超过500位")
    private String examineNote; // 审核意见，当审核结论为1时，必填

    private Date examineTime; // 审核时间
    private String examiner; // 审核人

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Date getExamineTime() {
        return examineTime;
    }

    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    public String getExaminer() {
        return examiner;
    }

    public void setExaminer(String examiner) {
        this.examiner = examiner;
    }

    @Override
    public String toString() {
        return "InspectExamineSingleDTO{" +
                "id=" + id +
                ", examineResult='" + examineResult + '\'' +
                ", examineNote='" + examineNote + '\'' +
                '}';
    }
}
