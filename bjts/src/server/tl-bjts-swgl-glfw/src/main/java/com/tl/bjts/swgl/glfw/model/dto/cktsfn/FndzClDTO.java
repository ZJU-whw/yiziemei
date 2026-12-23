package com.tl.bjts.swgl.glfw.model.dto.cktsfn;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 返纳对账处理标志dto
 * @作者: likun
 * @时间: 2020/11/24 16:49
 */
public class FndzClDTO {
    private Long id;
    @NotEmpty(msg = "【处理标志】为空")
    private String clbz;
    @MaxLength(length = 255,msg = "【处理意见】最长不能超过255个字符")
    private String clyj;

    private String cl_user; //处理人

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClbz() {
        return clbz;
    }

    public void setClbz(String clbz) {
        this.clbz = clbz;
    }

    public String getClyj() {
        return clyj;
    }

    public void setClyj(String clyj) {
        this.clyj = clyj;
    }

    public String getCl_user() {
        return cl_user;
    }

    public void setCl_user(String cl_user) {
        this.cl_user = cl_user;
    }
}
