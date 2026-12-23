package com.tl.bjts.fetch.data.model.dto.fwzx;

/**
 * @描述: 审批结束申报信息rpc对象
 * @作者: likun
 * @时间: 2022/6/22 13:56
 */
public class SbxxSpsjRpcDTO {
    // 流水号
    private String transno;
    // 企业海关代码
    private String qyhgdm;
    // 所属时期
    private String sssq;
    // 申报批次
    private Integer sbpc;
    // 申报业务表代码
    private String sbywbDm;
    // 金三登记序号
    private String djxh;

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public Integer getSbpc() {
        return sbpc;
    }

    public void setSbpc(Integer sbpc) {
        this.sbpc = sbpc;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSbywbDm() {
        return sbywbDm;
    }

    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm;
    }
}
