package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 核查任务序号
 * @作者: likun
 * @时间: 2021/3/14 14:57
 */
public class InspectNoDTO {
    @NotNull(msg="核查序号不能为空")
    private Long inspectNo;

    // 局端tssh用户前缀
    private String dbUserTssh;

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
