package com.tl.bjts.swgl.cxfw.model.vo;

import java.math.BigDecimal;

/**
 * @author: Mamf
 * @date: 2022/7/6
 * @description 在办任务用户信息
 */
public class ZbrwUserVo {

    private BigDecimal id;

    private String username;

    private String job_type;

    private String phone;

    private String swjg_dm;

    private String swjg_jc;


    public BigDecimal getId() {
        return this.id;

    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getUsername() {
        return this.username;

    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getJob_type() {
        return this.job_type;

    }

    public void setJob_type(String job_type) {
        this.job_type = job_type;
    }

    public String getPhone() {
        return this.phone;

    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSwjg_dm() {
        return this.swjg_dm;

    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getSwjg_jc() {
        return this.swjg_jc;

    }

    public void setSwjg_jc(String swjg_jc) {
        this.swjg_jc = swjg_jc;
    }
}
