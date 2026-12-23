package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @描述: 申报数据dto
 * @作者: likun
 * @时间: 2021/5/20 14:12
 */
public class SbsjDTO extends BaseListDTO {
    private String shxyno;
    private String sssq;
    private String sbpc;
    private String djxh;//登记序号
    private Integer sbpcI; //申报批次(整形)
    private String sbywbDm; //申报业务表代码

    public String getShxyno() {
        return shxyno;
    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Integer getSbpcI() {
        return sbpcI;
    }

    public void setSbpcI(Integer sbpcI) {
        this.sbpcI = sbpcI;
    }

    public String getSbywbDm() {
        return sbywbDm;
    }

    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm;
    }
}
