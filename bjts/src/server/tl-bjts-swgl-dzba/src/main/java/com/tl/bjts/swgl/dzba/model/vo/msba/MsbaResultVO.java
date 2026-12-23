package com.tl.bjts.swgl.dzba.model.vo.msba;

/**
 * @描述: 免税备案返回信息
 * @作者: likun
 * @时间: 2022/1/16 13:34
 */
public class MsbaResultVO {
    private String socialCreditCode; //社会信用代码
    private String taxOrgCode; // 主管税务机关代码
    private String taxOrgName; // 主管税务机关名称
    private String taxOrgOperator; // 主管税务机关经办人
    private String approveState ; // 审核状态 01：审核中 02 审核通过  03 审核不通过
    private String approveMessage; // 审批信息
    private String approveTime; // 审核时间
    private String withdrawFlag; // 备案撤销标志

    public String getSocialCreditCode() {
        return socialCreditCode;
    }

    public void setSocialCreditCode(String socialCreditCode) {
        this.socialCreditCode = socialCreditCode;
    }

    public String getTaxOrgCode() {
        return taxOrgCode;
    }

    public void setTaxOrgCode(String taxOrgCode) {
        this.taxOrgCode = taxOrgCode;
    }

    public String getTaxOrgName() {
        return taxOrgName;
    }

    public void setTaxOrgName(String taxOrgName) {
        this.taxOrgName = taxOrgName;
    }

    public String getTaxOrgOperator() {
        return taxOrgOperator;
    }

    public void setTaxOrgOperator(String taxOrgOperator) {
        this.taxOrgOperator = taxOrgOperator;
    }

    public String getApproveState() {
        return approveState;
    }

    public void setApproveState(String approveState) {
        this.approveState = approveState;
    }

    public String getApproveMessage() {
        return approveMessage;
    }

    public void setApproveMessage(String approveMessage) {
        this.approveMessage = approveMessage;
    }

    public String getApproveTime() {
        return approveTime;
    }

    public void setApproveTime(String approveTime) {
        this.approveTime = approveTime;
    }

    public String getWithdrawFlag() {
        return withdrawFlag;
    }

    public void setWithdrawFlag(String withdrawFlag) {
        this.withdrawFlag = withdrawFlag;
    }

    @Override
    public String toString() {
        return "MsbaResultVO{" +
                "socialCreditCode='" + socialCreditCode + '\'' +
                ", taxOrgCode='" + taxOrgCode + '\'' +
                ", taxOrgName='" + taxOrgName + '\'' +
                ", taxOrgOperator='" + taxOrgOperator + '\'' +
                ", approveState='" + approveState + '\'' +
                ", approveMessage='" + approveMessage + '\'' +
                ", approveTime='" + approveTime + '\'' +
                '}';
    }
}
