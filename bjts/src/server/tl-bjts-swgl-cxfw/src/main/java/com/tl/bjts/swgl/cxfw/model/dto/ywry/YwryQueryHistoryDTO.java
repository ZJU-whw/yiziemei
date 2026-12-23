package com.tl.bjts.swgl.cxfw.model.dto.ywry;

/**
 * 说明：备案情况查询 —— 变更历史页查询入参
 * 说明：按业务员证件号码定位该业务员的全部备案变更版本，djxh 可选用于限定单一备案企业
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryQueryHistoryDTO {

    /**
     * 业务员证件号码（必填）
     */
    private String zjhm;

    /**
     * 企业登记序号（可选），不传表示全部关联企业
     */
    private String djxh;

    /**
     * 辖区代码（由业务层按当前操作员回填，外部传入无效）
     */
    private String qxdm;

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    @Override
    public String toString() {
        return "YwryQueryHistoryDTO{" +
                "zjhm='" + zjhm + '\'' +
                ", djxh='" + djxh + '\'' +
                ", qxdm='" + qxdm + '\'' +
                '}';
    }
}
