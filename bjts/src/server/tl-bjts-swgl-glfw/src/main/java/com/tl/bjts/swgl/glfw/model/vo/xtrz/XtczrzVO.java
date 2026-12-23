package com.tl.bjts.swgl.glfw.model.vo.xtrz;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * 说明：系统操作日志
 * 作者：李坤
 * 时间：2/10/20
 */
public class XtczrzVO {
    private Long id;
    @ExcelSetting(colTitleName = "操作时间",nextColName = "loguser",isFirst = true)
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date logtime;
    @ExcelSetting(colTitleName = "操作人员",nextColName = "lognr")
    private String loguser;
    @ExcelSetting(colTitleName = "日志描述",nextColName = "loglevel",width = 100)
    private String lognr;
    @ExcelSetting(colTitleName = "日志级别",nextColName = "funcno")
    @Dict("loglevel")
    private String loglevel;
    @ExcelSetting(colTitleName = "功能名",nextColName = "actno")
    private String funcno;
    @ExcelSetting(colTitleName = "操作名",nextColName = "ip")
    private String actno;
    @ExcelSetting(colTitleName = "工作电脑IP",nextColName = "mac")
    private String ip;
    @ExcelSetting(colTitleName = "网卡地址",isLast = true)
    private String mac;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLoguser() {
        return loguser;
    }

    public void setLoguser(String loguser) {
        this.loguser = loguser;
    }

    public Date getLogtime() {
        return logtime;
    }

    public void setLogtime(Date logtime) {
        this.logtime = logtime;
    }

    public String getLognr() {
        return lognr;
    }

    public void setLognr(String lognr) {
        this.lognr = lognr;
    }

    public String getLoglevel() {
        return loglevel;
    }

    public void setLoglevel(String loglevel) {
        this.loglevel = loglevel;
    }

    public String getFuncno() {
        return funcno;
    }

    public void setFuncno(String funcno) {
        this.funcno = funcno;
    }

    public String getActno() {
        return actno;
    }

    public void setActno(String actno) {
        this.actno = actno;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getMac() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }
}
