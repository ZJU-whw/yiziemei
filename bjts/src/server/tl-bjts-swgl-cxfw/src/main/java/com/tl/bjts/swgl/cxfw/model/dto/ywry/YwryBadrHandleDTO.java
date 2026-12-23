package com.tl.bjts.swgl.cxfw.model.dto.ywry;

import java.math.BigDecimal;
import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：备案确认管理（税务端）办理动作入参
 * 说明：确认、税务主动回退、受理回退申请、驳回共用本入参
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrHandleDTO {

    /**
     * 备案ID集合
     */
    @NotEmpty(msg = "【备案ID】不能为空")
    private List<BigDecimal> baIds;

    /**
     * 回退原因（税务主动回退、受理企业回退申请时必填）
     */
    private String htyy;

    /**
     * 驳回原因（驳回回退申请时必填）
     */
    private String bhyy;

    /**
     * 辖区代码（由业务层按当前操作员回填，外部传入无效）
     */
    private String qxdm;

    /**
     * 操作人代码（由业务层按当前操作员回填，外部传入无效）
     */
    private String czryDm;

    /**
     * 操作人名称（由业务层按当前操作员回填，外部传入无效）
     */
    private String czryMc;

    /**
     * 操作人所属主管退税机关（由业务层按当前操作员回填，外部传入无效）
     */
    private String swjgDm;

    public List<BigDecimal> getBaIds() {
        return baIds;
    }

    public void setBaIds(List<BigDecimal> baIds) {
        this.baIds = baIds;
    }

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    public String getBhyy() {
        return bhyy;
    }

    public void setBhyy(String bhyy) {
        this.bhyy = bhyy;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public String getCzryMc() {
        return czryMc;
    }

    public void setCzryMc(String czryMc) {
        this.czryMc = czryMc;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }
}
