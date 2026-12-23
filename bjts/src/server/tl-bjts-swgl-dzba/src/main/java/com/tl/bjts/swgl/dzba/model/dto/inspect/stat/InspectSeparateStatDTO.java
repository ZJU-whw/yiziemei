package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.util.Date;

/**
 * @描述: 分户核查统计
 * @作者: likun
 * @时间: 2021/3/30 13:56
 */
public class InspectSeparateStatDTO extends QueryBaseDTO{
    private Date examineTimeStart;
    private Date examineTimeEnd;

    private String status; //核查任务状态

    // 局端tssh用户前缀
    private String dbUserTssh;

    public Date getExamineTimeStart() {
        return examineTimeStart;
    }

    public void setExamineTimeStart(Date examineTimeStart) {
        this.examineTimeStart = examineTimeStart;
    }

    public Date getExamineTimeEnd() {
        return examineTimeEnd;
    }

    public void setExamineTimeEnd(Date examineTimeEnd) {
        this.examineTimeEnd = examineTimeEnd;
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
