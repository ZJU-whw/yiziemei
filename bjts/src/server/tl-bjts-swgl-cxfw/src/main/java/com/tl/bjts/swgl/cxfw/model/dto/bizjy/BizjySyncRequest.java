package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;

/**
 * @description 便捷退税系统触发AI比对请求DTO
 * @author: auto-generated
 * @date: 2026-04-20
 **/
public class BizjySyncRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 纳税人识别号，建议传入
     */
    private String taxpayerId;

    /**
     * 触发来源标签，建议固定传 ai_compare
     */
    private String triggerLabel = "ai_compare";

    /**
     * 本次请求的唯一流水号，用于幂等控制
     */
    private String externalRequestId;

    public String getTaxpayerId() {
        return taxpayerId;
    }

    public void setTaxpayerId(String taxpayerId) {
        this.taxpayerId = taxpayerId;
    }

    public String getTriggerLabel() {
        return triggerLabel;
    }

    public void setTriggerLabel(String triggerLabel) {
        this.triggerLabel = triggerLabel;
    }

    public String getExternalRequestId() {
        return externalRequestId;
    }

    public void setExternalRequestId(String externalRequestId) {
        this.externalRequestId = externalRequestId;
    }

    @Override
    public String toString() {
        return "BizjySyncRequest{" +
                "taxpayerId='" + taxpayerId + '\'' +
                ", triggerLabel='" + triggerLabel + '\'' +
                ", externalRequestId='" + externalRequestId + '\'' +
                '}';
    }
}
