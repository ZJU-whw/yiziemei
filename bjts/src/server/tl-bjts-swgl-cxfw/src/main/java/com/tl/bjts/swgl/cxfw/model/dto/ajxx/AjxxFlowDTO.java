package com.tl.bjts.swgl.cxfw.model.dto.ajxx;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：状态流转入参（地市局审核/省局复核通用）
 * 说明：目标状态由后端按接口功能赋值，前端不提交状态
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxFlowDTO {

    /** 传递单主键 */
    @NotEmpty(msg = "【传递单ID】不能为空")
    private String jcajxxuuid;

    /** 审核意见（地市局环节） */
    private String shyj;

    /** 复核意见（省局环节） */
    private String fhyj;

    /** 操作人代码（服务端回填） */
    private String czrDm;

    /** 权限税务机关代码前缀（服务端回填） */
    private String qxdm;

    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
    }

    public String getShyj() {
        return shyj;
    }

    public void setShyj(String shyj) {
        this.shyj = shyj;
    }

    public String getFhyj() {
        return fhyj;
    }

    public void setFhyj(String fhyj) {
        this.fhyj = fhyj;
    }

    public String getCzrDm() {
        return czrDm;
    }

    public void setCzrDm(String czrDm) {
        this.czrDm = czrDm;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }
}
