package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 单证核查复核-单笔复核完成、退回
 * @作者: likun
 * @时间: 2022/2/22 16:03
 */
public class ProjectReviewSingleDTO {
    @NotNull(msg="项目序号不能为空")
    private Long id; // 	单证核查项目序号
    @MaxLength(length = 500,msg = "【复核意见】最大长度不能超过500位")
    private String reviewNote; // 复核意见

    private Date reviewTime; // 复核时间
    private String reviewer; // 复核人

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReviewNote() {
        return reviewNote;
    }

    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
    }

    public Date getReviewTime() {
        return reviewTime;
    }

    public void setReviewTime(Date reviewTime) {
        this.reviewTime = reviewTime;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    @Override
    public String toString() {
        return "ProjectReviewSingleDTO{" +
                "id=" + id +
                ", reviewNote='" + reviewNote + '\'' +
                '}';
    }
}
