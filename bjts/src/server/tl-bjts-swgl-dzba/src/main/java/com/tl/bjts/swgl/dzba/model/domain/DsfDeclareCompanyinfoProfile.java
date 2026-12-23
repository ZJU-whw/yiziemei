package com.tl.bjts.swgl.dzba.model.domain;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Date;

@Table(name = "DSF_DECLARE_COMPANYINFO")
public class DsfDeclareCompanyinfoProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "SOCIAL_CREDIT_CODE")
    private String socialCreditCode;

    @Column(name = "TAX_NAME")
    private String taxName;

    @Column(name = "CUSTOMS_COMPANY_CODE")
    private String customsCompanyCode;

    @Column(name = "AGENT_CODE")
    private String agentCode;

    @Column(name = "COMPANY_TYPE")
    private String companyType;

    @Column(name = "OPERATOR")
    private String operator;

    @Column(name = "OPERATOR_ID")
    private String operatorId;

    @Column(name = "OPERATOR_PHONE")
    private String operatorPhone;

    @Column(name = "DECLARE_TYPE")
    private String declareType;

    @Column(name = "FINANCE_CHIEF")
    private String financeChief;

    @Column(name = "LEGAL_PERSON")
    private String legalPerson;

    @Column(name = "AGENT_CREDIT_CODE")
    private String agentCreditCode;

    @Column(name = "AGENT_NAME")
    private String agentName;

    @Column(name = "AGENT_CUSTOMS_CODE")
    private String agentCustomsCode;

    @Column(name = "AGENT_OPERATOR")
    private String agentOperator;

    @Column(name = "AGENT_OPERATOR_ID")
    private String agentOperatorId;

    @Column(name = "AGENT_OPERATOR_PHONE")
    private String agentOperatorPhone;

    @Column(name = "DECL_TIME")
    private Date declTime;

    @Column(name = "TAX_ORG_CODE")
    private String taxOrgCode;

    @Column(name = "TAX_ORG_NAME")
    private String taxOrgName;

    @Column(name = "TAX_ORG_OPERATOR")
    private String taxOrgOperator;

    @Column(name = "APPROVE_STATE")
    private String approveState;

    @Column(name = "APPROVE_MESSAGE")
    private String approveMessage;

    @Column(name = "CREATE_TIME")
    private Date createTime;

    @Column(name = "UPDATE_TIME")
    private Date updateTime;

    @Column(name = "WITHDRAW_FLAG")
    private String withdrawFlag;

    @Column(name = "ATTACHMENT")
    private String attachment;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return SOCIAL_CREDIT_CODE
     */
    public String getSocialCreditCode() {
        return socialCreditCode;
    }

    /**
     * @param socialCreditCode
     */
    public void setSocialCreditCode(String socialCreditCode) {
        this.socialCreditCode = socialCreditCode == null ? null : socialCreditCode.trim();
    }

    /**
     * @return TAX_NAME
     */
    public String getTaxName() {
        return taxName;
    }

    /**
     * @param taxName
     */
    public void setTaxName(String taxName) {
        this.taxName = taxName == null ? null : taxName.trim();
    }

    /**
     * @return CUSTOMS_COMPANY_CODE
     */
    public String getCustomsCompanyCode() {
        return customsCompanyCode;
    }

    /**
     * @param customsCompanyCode
     */
    public void setCustomsCompanyCode(String customsCompanyCode) {
        this.customsCompanyCode = customsCompanyCode == null ? null : customsCompanyCode.trim();
    }

    /**
     * @return AGENT_CODE
     */
    public String getAgentCode() {
        return agentCode;
    }

    /**
     * @param agentCode
     */
    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode == null ? null : agentCode.trim();
    }

    /**
     * @return COMPANY_TYPE
     */
    public String getCompanyType() {
        return companyType;
    }

    /**
     * @param companyType
     */
    public void setCompanyType(String companyType) {
        this.companyType = companyType == null ? null : companyType.trim();
    }

    /**
     * @return OPERATOR
     */
    public String getOperator() {
        return operator;
    }

    /**
     * @param operator
     */
    public void setOperator(String operator) {
        this.operator = operator == null ? null : operator.trim();
    }

    /**
     * @return OPERATOR_ID
     */
    public String getOperatorId() {
        return operatorId;
    }

    /**
     * @param operatorId
     */
    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId == null ? null : operatorId.trim();
    }

    /**
     * @return OPERATOR_PHONE
     */
    public String getOperatorPhone() {
        return operatorPhone;
    }

    /**
     * @param operatorPhone
     */
    public void setOperatorPhone(String operatorPhone) {
        this.operatorPhone = operatorPhone == null ? null : operatorPhone.trim();
    }

    /**
     * @return DECLARE_TYPE
     */
    public String getDeclareType() {
        return declareType;
    }

    /**
     * @param declareType
     */
    public void setDeclareType(String declareType) {
        this.declareType = declareType == null ? null : declareType.trim();
    }

    /**
     * @return FINANCE_CHIEF
     */
    public String getFinanceChief() {
        return financeChief;
    }

    /**
     * @param financeChief
     */
    public void setFinanceChief(String financeChief) {
        this.financeChief = financeChief == null ? null : financeChief.trim();
    }

    /**
     * @return LEGAL_PERSON
     */
    public String getLegalPerson() {
        return legalPerson;
    }

    /**
     * @param legalPerson
     */
    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson == null ? null : legalPerson.trim();
    }

    /**
     * @return AGENT_CREDIT_CODE
     */
    public String getAgentCreditCode() {
        return agentCreditCode;
    }

    /**
     * @param agentCreditCode
     */
    public void setAgentCreditCode(String agentCreditCode) {
        this.agentCreditCode = agentCreditCode == null ? null : agentCreditCode.trim();
    }

    /**
     * @return AGENT_NAME
     */
    public String getAgentName() {
        return agentName;
    }

    /**
     * @param agentName
     */
    public void setAgentName(String agentName) {
        this.agentName = agentName == null ? null : agentName.trim();
    }

    /**
     * @return AGENT_CUSTOMS_CODE
     */
    public String getAgentCustomsCode() {
        return agentCustomsCode;
    }

    /**
     * @param agentCustomsCode
     */
    public void setAgentCustomsCode(String agentCustomsCode) {
        this.agentCustomsCode = agentCustomsCode == null ? null : agentCustomsCode.trim();
    }

    /**
     * @return AGENT_OPERATOR
     */
    public String getAgentOperator() {
        return agentOperator;
    }

    /**
     * @param agentOperator
     */
    public void setAgentOperator(String agentOperator) {
        this.agentOperator = agentOperator == null ? null : agentOperator.trim();
    }

    /**
     * @return AGENT_OPERATOR_ID
     */
    public String getAgentOperatorId() {
        return agentOperatorId;
    }

    /**
     * @param agentOperatorId
     */
    public void setAgentOperatorId(String agentOperatorId) {
        this.agentOperatorId = agentOperatorId == null ? null : agentOperatorId.trim();
    }

    /**
     * @return AGENT_OPERATOR_PHONE
     */
    public String getAgentOperatorPhone() {
        return agentOperatorPhone;
    }

    /**
     * @param agentOperatorPhone
     */
    public void setAgentOperatorPhone(String agentOperatorPhone) {
        this.agentOperatorPhone = agentOperatorPhone == null ? null : agentOperatorPhone.trim();
    }

    /**
     * @return DECL_TIME
     */
    public Date getDeclTime() {
        return declTime;
    }

    /**
     * @param declTime
     */
    public void setDeclTime(Date declTime) {
        this.declTime = declTime;
    }

    /**
     * @return TAX_ORG_CODE
     */
    public String getTaxOrgCode() {
        return taxOrgCode;
    }

    /**
     * @param taxOrgCode
     */
    public void setTaxOrgCode(String taxOrgCode) {
        this.taxOrgCode = taxOrgCode == null ? null : taxOrgCode.trim();
    }

    /**
     * @return TAX_ORG_NAME
     */
    public String getTaxOrgName() {
        return taxOrgName;
    }

    /**
     * @param taxOrgName
     */
    public void setTaxOrgName(String taxOrgName) {
        this.taxOrgName = taxOrgName == null ? null : taxOrgName.trim();
    }

    /**
     * @return TAX_ORG_OPERATOR
     */
    public String getTaxOrgOperator() {
        return taxOrgOperator;
    }

    /**
     * @param taxOrgOperator
     */
    public void setTaxOrgOperator(String taxOrgOperator) {
        this.taxOrgOperator = taxOrgOperator == null ? null : taxOrgOperator.trim();
    }

    /**
     * @return APPROVE_STATE
     */
    public String getApproveState() {
        return approveState;
    }

    /**
     * @param approveState
     */
    public void setApproveState(String approveState) {
        this.approveState = approveState == null ? null : approveState.trim();
    }

    /**
     * @return APPROVE_MESSAGE
     */
    public String getApproveMessage() {
        return approveMessage;
    }

    /**
     * @param approveMessage
     */
    public void setApproveMessage(String approveMessage) {
        this.approveMessage = approveMessage == null ? null : approveMessage.trim();
    }

    /**
     * @return CREATE_TIME
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * @param createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * @return UPDATE_TIME
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * @param updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * @return WITHDRAW_FLAG
     */
    public String getWithdrawFlag() {
        return withdrawFlag;
    }

    /**
     * @param withdrawFlag
     */
    public void setWithdrawFlag(String withdrawFlag) {
        this.withdrawFlag = withdrawFlag == null ? null : withdrawFlag.trim();
    }

    /**
     * @return ATTACHMENT
     */
    public String getAttachment() {
        return attachment;
    }

    /**
     * @param attachment
     */
    public void setAttachment(String attachment) {
        this.attachment = attachment == null ? null : attachment.trim();
    }

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", id=" + id +
                ", socialCreditCode=" + socialCreditCode +
                ", taxName=" + taxName +
                ", customsCompanyCode=" + customsCompanyCode +
                ", agentCode=" + agentCode +
                ", companyType=" + companyType +
                ", operator=" + operator +
                ", operatorId=" + operatorId +
                ", operatorPhone=" + operatorPhone +
                ", declareType=" + declareType +
                ", financeChief=" + financeChief +
                ", legalPerson=" + legalPerson +
                ", agentCreditCode=" + agentCreditCode +
                ", agentName=" + agentName +
                ", agentCustomsCode=" + agentCustomsCode +
                ", agentOperator=" + agentOperator +
                ", agentOperatorId=" + agentOperatorId +
                ", agentOperatorPhone=" + agentOperatorPhone +
                ", declTime=" + declTime +
                ", taxOrgCode=" + taxOrgCode +
                ", taxOrgName=" + taxOrgName +
                ", taxOrgOperator=" + taxOrgOperator +
                ", approveState=" + approveState +
                ", approveMessage=" + approveMessage +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", withdrawFlag=" + withdrawFlag +
                ", attachment=" + attachment +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}