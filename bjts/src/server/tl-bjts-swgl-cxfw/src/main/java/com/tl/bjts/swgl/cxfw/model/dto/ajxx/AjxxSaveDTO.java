package com.tl.bjts.swgl.cxfw.model.dto.ajxx;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：区县局补充保存/上报入参
 * 说明：spdm/spmc 由前端现成下拉选定后原样入库，后端不自动提取
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxSaveDTO {

    /** 传递单主键 */
    @NotEmpty(msg = "【传递单ID】不能为空")
    private String jcajxxuuid;

    /** 骗税商品代码 */
    private String spdm;

    /** 商品名称 */
    private String spmc;

    /** 骗税手法 code 逗号串，如 1,2,5 */
    private String pssf;

    /** 其他手法（含 code=5 时必填） */
    private String qtsf;

    /** 修改人代码（服务端回填） */
    private String xgrDm;

    /** 权限税务机关代码前缀（服务端回填） */
    private String qxdm;

    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getPssf() {
        return pssf;
    }

    public void setPssf(String pssf) {
        this.pssf = pssf;
    }

    public String getQtsf() {
        return qtsf;
    }

    public void setQtsf(String qtsf) {
        this.qtsf = qtsf;
    }

    public String getXgrDm() {
        return xgrDm;
    }

    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }
}
