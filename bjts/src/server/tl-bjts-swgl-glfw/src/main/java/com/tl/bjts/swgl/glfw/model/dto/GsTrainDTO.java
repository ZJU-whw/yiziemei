package com.tl.bjts.swgl.glfw.model.dto;


import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

public class GsTrainDTO {
    private Long id;

    @MaxLength(length = 255,msg = "【发布人】最长不能超过255个字符")
    @NotEmpty(msg = "发布人不能为空")
    private String originator;
    private String swjgdm;//发布人税务机关代码
    @MaxLength(length = 255,msg = "【主题】最长不能超过255个字符")
    @NotEmpty(msg = "主题不能为空")
    private String topic;
    @MaxLength(length = 500,msg = "【简介】最长不能超过500个字符")
    @NotEmpty(msg = "简介不能为空")
    private String synopsis;
    @NotEmpty(msg = "起始时间不能为空")
    private Date validDateStart;
    @NotEmpty(msg = "截止时间不能为空")
    private Date validDateEnd;
    @NotNull(msg = "人数限制不能为空")
    private Integer personLimit;

    private Integer remain;
    @MaxLength(length = 500,msg = "【培训地址】最长不能超过500个字符")
    @NotEmpty(msg = "培训地址不能为空")
    private String address;
    @MaxLength(length = 50,msg = "【联系人】最长不能超过50个字符")
    @NotEmpty(msg = "联系人不能为空")
    private String contact;
    @MaxLength(length = 20,msg = "【联系】最长不能超过20个字符")
    @NotEmpty(msg = "联系电话不能为空")
    private String contactTel;

    private String operator;

    private String isvalid;

    private Date crtime;

    private Date uptime;

    private String ticket;

    private Date tssjq;//安全助手推送時間起

    private Date tssjz;//推送時間止


    public Date getTssjq() {
        return tssjq;
    }

    public void setTssjq(Date tssjq) {
        this.tssjq = tssjq;
    }

    public Date getTssjz() {
        return tssjz;
    }

    public void setTssjz(Date tssjz) {
        this.tssjz = tssjz;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginator() {
        return originator;
    }

    public void setOriginator(String originator) {
        this.originator = originator;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public Date getValidDateStart() {
        return validDateStart;
    }

    public void setValidDateStart(Date validDateStart) {
        this.validDateStart = validDateStart;
    }

    public Date getValidDateEnd() {
        return validDateEnd;
    }

    public void setValidDateEnd(Date validDateEnd) {
        this.validDateEnd = validDateEnd;
    }

    public Integer getPersonLimit() {
        return personLimit;
    }

    public void setPersonLimit(Integer personLimit) {
        this.personLimit = personLimit;
    }

    public Integer getRemain() {
        return remain;
    }

    public void setRemain(Integer remain) {
        this.remain = remain;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getIsvalid() {
        return isvalid;
    }

    public void setIsvalid(String isvalid) {
        this.isvalid = isvalid;
    }

    public Date getCrtime() {
        return crtime;
    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    public Date getUptime() {
        return uptime;
    }

    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }
}
