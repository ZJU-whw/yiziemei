package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

/**
 * @描述: 核查任务统计 数据传输对象
 * @作者: likun
 * @时间: 2021/3/30 10:27
 */
public class InspectTaskStatDTO {
    private String swjg_dm;
    @NotEmpty(msg = "核查日期起不能为空")
    private Date inspectTimeStart; //核查日期起
    @NotEmpty(msg = "核查日期止不能为空")
    private Date inspectTimeEnd; //核查日期止

    private String jsmode; //退税方式
    private String flglcd; //分类管理等级
    private String wzhbz; //无纸化标志
    private String inspectResult; //核查结论

    private String status;//核查任务状态

    // 局端tssh用户前缀
    private String dbUserTssh;

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public Date getInspectTimeStart() {
        return inspectTimeStart;
    }

    public void setInspectTimeStart(Date inspectTimeStart) {
        this.inspectTimeStart = inspectTimeStart;
    }

    public Date getInspectTimeEnd() {
        return inspectTimeEnd;
    }

    public void setInspectTimeEnd(Date inspectTimeEnd) {
        this.inspectTimeEnd = inspectTimeEnd;
    }

    public String getJsmode() {
        return jsmode;
    }

    public void setJsmode(String jsmode) {
        this.jsmode = jsmode;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }


    public String getWzhbz() {
        return wzhbz;
    }

    public void setWzhbz(String wzhbz) {
        this.wzhbz = wzhbz;
    }

    public String getInspectResult() {
        return inspectResult;
    }

    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
