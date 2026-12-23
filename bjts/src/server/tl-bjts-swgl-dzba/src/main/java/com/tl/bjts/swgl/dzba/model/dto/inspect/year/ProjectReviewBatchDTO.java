package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 单证核查复核-批量复核完成、退回
 * @作者: likun
 * @时间: 2022/2/22 16:05
 */
public class ProjectReviewBatchDTO {
    @NotEmpty(msg="项目序号集合不能为空")
    private String ids; // 单证核查项目序号(以逗号隔开)
    @MaxLength(length = 500,msg = "【复核意见】最大长度不能超过500位")
    private String reviewNote; //复核意见

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getReviewNote() {
        return reviewNote;
    }

    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
    }

    @Override
    public String toString() {
        return "ProjectReviewBatchDTO{" +
                "ids='" + ids + '\'' +
                ", reviewNote='" + reviewNote + '\'' +
                '}';
    }
}
