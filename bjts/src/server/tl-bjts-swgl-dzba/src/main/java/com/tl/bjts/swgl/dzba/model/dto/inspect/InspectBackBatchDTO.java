package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 日常审单核查、年度单证核查批量退回
 * @作者: likun
 * @时间: 2022/2/14 14:27
 */
public class InspectBackBatchDTO {
    @NotEmpty(msg="序号不能为空")
    private String ids;
    @NotEmpty(msg="退回原因不能为空")
    @MaxLength(length = 500,msg = "【退回原因】最大长度不能超过500位")
    private String backReason; // 退回原因

    private String nsrsbh; // 税号

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    @Override
    public String toString() {
        return "InspectBackBatchDTO{" +
                "ids='" + ids + '\'' +
                ", backReason='" + backReason + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                '}';
    }
}
