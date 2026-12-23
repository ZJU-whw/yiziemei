package com.tl.bjts.swgl.dzba.model.dto.apply;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.util.Date;

/**
 * @描述: 资格查询dto
 * @作者: likun
 * @时间: 2021/3/12 10:31
 */
public class ApplyQueryDTO extends QueryBaseDTO{
    //审核结果
    private String result;
    private Date applyTimeStart;
    private Date applyTimeEnd;
    // 局端tssh用户前缀
    private String dbUserTssh;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Date getApplyTimeStart() {
        return applyTimeStart;
    }

    public void setApplyTimeStart(Date applyTimeStart) {
        this.applyTimeStart = applyTimeStart;
    }

    public Date getApplyTimeEnd() {
        return applyTimeEnd;
    }

    public void setApplyTimeEnd(Date applyTimeEnd) {
        this.applyTimeEnd = applyTimeEnd;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
