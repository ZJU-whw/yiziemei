package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 获取申报年月批次dto
 * @作者: likun
 * @时间: 2022/3/10 9:15
 */
public class InspectGetSbnypcDTO {
    // 企业标识
    @NotEmpty(msg="企业标识不能为空")
    private String qybs;
    // 申报年度
    private String sbnd;

    /**
     * 退税计算方式变更字段，如果没有勾选退税计算方式变更前退税申报批次，则传值空，
     * 如果勾选了，则根据dzba/inspect/nsrxx/get接口返回的tsjsfs处理后进行传值，如果tsjsfs=1，则tsjsfsChg传值2，如果tsjsfs=2，则tsjsfsChg传值1
     */
    private String tsjsfsChg;

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getSbnd() {
        return sbnd;
    }

    public void setSbnd(String sbnd) {
        this.sbnd = sbnd;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }
}
