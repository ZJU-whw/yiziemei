package com.tl.bjts.swgl.dzba.model.dto.record;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.util.Date;

/**
 * @描述: 备案任务查询dto
 * @作者: likun
 * @时间: 2021/3/12 14:31
 */
public class RecordQueryDTO extends QueryBaseDTO {

    private String bazt;
    private String sfyq;

    private Date slrqq; // 退税受理日期起
    private Date slrqz; // 退税受理日期止

    private Date sbrqq; // 申报日期起
    private Date sbrqz; // 申报日期止

    private Date barqq; // 备案日期起
    private Date barqz; // 备案日期止

    // 局端tssh用户前缀
    private String dbUserTssh;

    public Date getBarqq() {
        return this.barqq;

    }

    public void setBarqq(Date barqq) {
        this.barqq = barqq;
    }

    public Date getBarqz() {
        return this.barqz;

    }

    public void setBarqz(Date barqz) {
        this.barqz = barqz;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getSfyq() {
        return sfyq;
    }

    public void setSfyq(String sfyq) {
        this.sfyq = sfyq;
    }

    public Date getSlrqq() {
        return slrqq;
    }

    public void setSlrqq(Date slrqq) {
        this.slrqq = slrqq;
    }

    public Date getSlrqz() {
        return slrqz;
    }

    public void setSlrqz(Date slrqz) {
        this.slrqz = slrqz;
    }

    public Date getSbrqq() {
        return sbrqq;
    }

    public void setSbrqq(Date sbrqq) {
        this.sbrqq = sbrqq;
    }

    public Date getSbrqz() {
        return sbrqz;
    }

    public void setSbrqz(Date sbrqz) {
        this.sbrqz = sbrqz;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
