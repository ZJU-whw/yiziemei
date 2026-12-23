package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.math.BigDecimal;

/**
 * @描述: 18位的报关单或者代理证明号对应的申报明细
 * @作者: likun
 * @时间: 2021/3/19 14:51
 */
public class EntryIdDeclareInfo {
    private String ckfpNo; //出口发票，以逗号隔开
    private String jhfpNo; //进货发票(进货凭证号)，以逗号隔开
    private BigDecimal je;//金额
    private BigDecimal se;//税额
    private String ywlxCode;//业务类型代码
    private String ywlxName;//业务类型名称
    private String sbxh; //申报序号（8位）

    public String getCkfpNo() {
        return ckfpNo;
    }

    public void setCkfpNo(String ckfpNo) {
        this.ckfpNo = ckfpNo;
    }

    public String getJhfpNo() {
        return jhfpNo;
    }

    public void setJhfpNo(String jhfpNo) {
        this.jhfpNo = jhfpNo;
    }

    public BigDecimal getJe() {
        return je;
    }

    public void setJe(BigDecimal je) {
        this.je = je;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public String getYwlxName() {
        return ywlxName;
    }

    public void setYwlxName(String ywlxName) {
        this.ywlxName = ywlxName;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }
}
