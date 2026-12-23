package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.Date;

/**
 * @描述: 资格申请结果(交互)
 * @作者: likun
 * @时间: 2021/3/18 10:53
 */
public class ApplyChangeVO {
    private String nsrsbh;
    private String result;
    private Date auditTime;
    private String remark;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
