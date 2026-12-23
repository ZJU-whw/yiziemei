package com.tl.bjts.swgl.dzba.model.dto.msba;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @描述: 免税备案推送dto
 * @作者: likun
 * @时间: 2022/1/16 12:07
 */
@XmlRootElement(name = "msba")
@XmlAccessorType(XmlAccessType.FIELD)
public class MsbaPushDTO {
    /**
     * 社会信用代码
     */
    @XmlElement(name = "socialCreditCode")
    @NotEmpty(msg = "【统一社会信用代码】不能为空")
    @MaxLength(length = 20,msg = "【统一社会信用代码】最大长度不能超过20位")
    private String socialCreditCode;

    /**
     * 纳税人名称
     */
    @XmlElement(name = "taxName")
    @NotEmpty(msg = "【纳税人名称】不能为空")
    @MaxLength(length = 50,msg = "【纳税人名称】最大长度不能超过50位")
    private String taxName;

    /**
     * 海关企业代码
     */
    @XmlElement(name = "customsCompanyCode")
    @MaxLength(length = 20,msg = "【海关企业代码】最大长度不能超过20位")
    private String customsCompanyCode;

    /**
     * 对外贸易经营者备案登记表编号
     */
    @XmlElement(name = "agentCode")
    @MaxLength(length = 30,msg = "【对外贸易经营者备案登记表编号】最大长度不能超过30位")
    private String agentCode;

    /**
     * 企业类型 (01内资生产企业、02外商投资企业、03外贸企业、04个体工商户)
     */
    @XmlElement(name = "companyType")
    @NotEmpty(msg = "【企业类型】不能为空")
    private String companyType;

    /**
     * 经办人员-姓名
     */
    @XmlElement(name = "operator")
    @NotEmpty(msg = "【经办人员-姓名】不能为空")
    @MaxLength(length = 50,msg = "【经办人员-姓名】最大长度不能超过50位")
    private String operator;

    /**
     * 经办人员-身份证号
     */
    @XmlElement(name = "operatorId")
    @NotEmpty(msg = "【经办人员-身份证号】不能为空")
    @MaxLength(length = 20,msg = "【经办人员-身份证号】最大长度不能超过20位")
    private String operatorId;

    /**
     * 经办人员-电话
     */
    @XmlElement(name = "operatorPhone")
    @NotEmpty(msg = "【经办人员-电话】不能为空")
    @MaxLength(length = 30,msg = "【经办人员-电话】最大长度不能超过30位")
    private String operatorPhone;

    /**
     * 免税申报方式(01代理申报、 02自行申报)
     */
    @XmlElement(name = "declareType")
    @NotEmpty(msg = "【免税申报方式】不能为空")
    private String declareType;

    /**
     * 财务负责人
     */
    @XmlElement(name = "financeChief")
    @NotEmpty(msg = "【财务负责人】不能为空")
    @MaxLength(length = 50,msg = "【财务负责人】最大长度不能超过50位")
    private String financeChief;

    /**
     * 法定代表人
     */
    @XmlElement(name = "legalPerson")
    @NotEmpty(msg = "【法定代表人】不能为空")
    @MaxLength(length = 50,msg = "【法定代表人】最大长度不能超过50位")
    private String legalPerson;

    /**
     * 代理企业统一社会信用代码(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentCreditCode")
    @MaxLength(length = 20,msg = "【代理企业统一社会信用代码】最大长度不能超过20位")
    private String agentCreditCode;

    /**
     * 代理企业纳税人名称(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentName")
    @MaxLength(length = 50,msg = "【代理企业纳税人名称】最大长度不能超过50位")
    private String agentName;

    /**
     * 代理企业海关企业代码(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentCustomsCode")
    @MaxLength(length = 20,msg = "【代理企业海关企业代码】最大长度不能超过20位")
    private String agentCustomsCode;

    /**
     * 代理经办人员-姓名(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentOperator")
    @MaxLength(length = 50,msg = "【代理经办人员-姓名】最大长度不能超过50位")
    private String agentOperator;

    /**
     * 代理经办人员-身份证号(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentOperatorId")
    @MaxLength(length = 20,msg = "【代理经办人员-身份证号】最大长度不能超过20位")
    private String agentOperatorId;

    /**
     * 代理经办人员-电话(申报方式为代理申报必填)
     */
    @XmlElement(name = "agentOperatorPhone")
    @MaxLength(length = 30,msg = "【代理经办人员-电话】最大长度不能超过30位")
    private String agentOperatorPhone;

    /**
     * 附件
     */
    private String attachment;
    /**
     * 申报时间
     */
    @XmlElement(name = "declTime")
    @NotEmpty(msg = "【申报时间】不能为空")
    private String declTime;

    /**
     * 备案撤销标志
     * 1: 备案撤回
     * 空值: 备案
     */
    @XmlElement(name = "withdrawFlag")
    @MaxLength(length = 1,msg = "【备案撤销标志】最大长度不能超过1位")
    private String withdrawFlag;

    public String getSocialCreditCode() {
        return socialCreditCode;
    }

    public void setSocialCreditCode(String socialCreditCode) {
        this.socialCreditCode = socialCreditCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public String getCustomsCompanyCode() {
        return customsCompanyCode;
    }

    public void setCustomsCompanyCode(String customsCompanyCode) {
        this.customsCompanyCode = customsCompanyCode;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public String getCompanyType() {
        return companyType;
    }

    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public String getOperatorPhone() {
        return operatorPhone;
    }

    public void setOperatorPhone(String operatorPhone) {
        this.operatorPhone = operatorPhone;
    }

    public String getDeclareType() {
        return declareType;
    }

    public void setDeclareType(String declareType) {
        this.declareType = declareType;
    }

    public String getFinanceChief() {
        return financeChief;
    }

    public void setFinanceChief(String financeChief) {
        this.financeChief = financeChief;
    }

    public String getLegalPerson() {
        return legalPerson;
    }

    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson;
    }

    public String getAgentCreditCode() {
        return agentCreditCode;
    }

    public void setAgentCreditCode(String agentCreditCode) {
        this.agentCreditCode = agentCreditCode;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentCustomsCode() {
        return agentCustomsCode;
    }

    public void setAgentCustomsCode(String agentCustomsCode) {
        this.agentCustomsCode = agentCustomsCode;
    }

    public String getAgentOperator() {
        return agentOperator;
    }

    public void setAgentOperator(String agentOperator) {
        this.agentOperator = agentOperator;
    }

    public String getAgentOperatorId() {
        return agentOperatorId;
    }

    public void setAgentOperatorId(String agentOperatorId) {
        this.agentOperatorId = agentOperatorId;
    }

    public String getAgentOperatorPhone() {
        return agentOperatorPhone;
    }

    public void setAgentOperatorPhone(String agentOperatorPhone) {
        this.agentOperatorPhone = agentOperatorPhone;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public String getDeclTime() {
        return declTime;
    }

    public void setDeclTime(String declTime) {
        this.declTime = declTime;
    }

    public String getWithdrawFlag() {
        return withdrawFlag;
    }

    public void setWithdrawFlag(String withdrawFlag) {
        this.withdrawFlag = withdrawFlag;
    }
}
