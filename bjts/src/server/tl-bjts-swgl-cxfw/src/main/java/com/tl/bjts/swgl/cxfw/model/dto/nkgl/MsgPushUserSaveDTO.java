package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.annotation.NotEmpty;

import java.math.BigDecimal;

public class MsgPushUserSaveDTO {

    /**
     * 主键ID，修改时必填
     */
    private BigDecimal id;

    /**
     * 税务机关代码
     */
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgDm;

    /**
     * 税务机关名称
     */
    @NotEmpty(msg = "税务机关名称不能为空")
    private String swjgMc;

    /**
     * 用户名
     */
    @NotEmpty(msg = "用户名不能为空")
    private String username;

    /**
     * 职务类别
     */
    @NotEmpty(msg = "职务类别不能为空")
    private String jobType;

    /**
     * 手机号码
     */
    @NotEmpty(msg = "手机号码不能为空")
    private String phone;

    /**
     * （即将逾期）退税业务短信：N-否、Y-是
     */
    private String jjyqTssb;

    /**
     * （即将逾期）函调复函短信：N-否、Y-是
     */
    private String jjyqFuh;

    /**
     * （即将逾期）实地核查短信：N-否、Y-是
     */
    private String jjyqSdhc;

    /**
     * 风险出口短信：N-否、Y-是
     */
    private String fxck;

    private String fxcksb;

    private String fxgh;

    private String fxghsb;

    /**
     * 内控事前提醒短信：N-否、Y-是
     */
    private String nksqtx;

    /**
     * 内控事后监督短信：N-否、Y-是
     */
    private String nkshjd;

    /**
     * 启用标志：Y-启用、N-不启用
     */
    private String qybz;

    /**
     * （即将逾期）函调处理短信：N-否、Y-是
     */
    private String jjyqFuhcl;

    /**
     * 节假日提醒标志：N-否、Y-是
     */
    private String jjrtxbz;

    public String getFxcksb() {
        return this.fxcksb;

    }

    public void setFxcksb(String fxcksb) {
        this.fxcksb = fxcksb;
    }

    public String getFxgh() {
        return this.fxgh;

    }

    public void setFxgh(String fxgh) {
        this.fxgh = fxgh;
    }

    public String getFxghsb() {
        return this.fxghsb;

    }

    public void setFxghsb(String fxghsb) {
        this.fxghsb = fxghsb;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getJjyqTssb() {
        return jjyqTssb;
    }

    public void setJjyqTssb(String jjyqTssb) {
        this.jjyqTssb = jjyqTssb;
    }

    public String getJjyqFuh() {
        return jjyqFuh;
    }

    public void setJjyqFuh(String jjyqFuh) {
        this.jjyqFuh = jjyqFuh;
    }

    public String getJjyqSdhc() {
        return jjyqSdhc;
    }

    public void setJjyqSdhc(String jjyqSdhc) {
        this.jjyqSdhc = jjyqSdhc;
    }

    public String getFxck() {
        return fxck;
    }

    public void setFxck(String fxck) {
        this.fxck = fxck;
    }

    public String getNksqtx() {
        return nksqtx;
    }

    public void setNksqtx(String nksqtx) {
        this.nksqtx = nksqtx;
    }

    public String getNkshjd() {
        return nkshjd;
    }

    public void setNkshjd(String nkshjd) {
        this.nkshjd = nkshjd;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }

    public String getJjyqFuhcl() {
        return jjyqFuhcl;
    }

    public void setJjyqFuhcl(String jjyqFuhcl) {
        this.jjyqFuhcl = jjyqFuhcl;
    }

    public String getJjrtxbz() {
        return jjrtxbz;
    }

    public void setJjrtxbz(String jjrtxbz) {
        this.jjrtxbz = jjrtxbz;
    }
}