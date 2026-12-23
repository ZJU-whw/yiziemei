package com.tl.bjts.swgl.glfw.model.vo.xtrz;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * 说明：系统同步日志
 * 作者：李坤
 * 时间：2/10/20
 */
public class XttbrzVO {
    private Long id;
    @ExcelSetting(colTitleName = "操作时间",nextColName = "loguser",isFirst = true)
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date logtime;
    @ExcelSetting(colTitleName = "操作人员",nextColName = "lognr")
    private String loguser;
    @ExcelSetting(colTitleName = "日志描述",nextColName = "loglevel",width = 100)
    private String lognr;
    @ExcelSetting(colTitleName = "日志级别",nextColName = "sync_type")
    @Dict("loglevel")
    private String loglevel;
    @ExcelSetting(colTitleName = "同步类型",nextColName = "sync_obj")
    private String sync_type;
    @ExcelSetting(colTitleName = "同步对象",isLast = true)
    private String sync_obj;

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

    public String getSync_type() {
        return sync_type;
    }

    public void setSync_type(String sync_type) {
        this.sync_type = sync_type;
    }

    public String getSync_obj() {
        return sync_obj;
    }

    public void setSync_obj(String sync_obj) {
        this.sync_obj = sync_obj;
    }
}
