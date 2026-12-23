package com.tl.bjts.swgl.glfw.model.dto.zbdata;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;

public class ZbDataDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 纳税人登记序号
     */
    @NotEmpty(msg = "纳税人登记序号不能为空")
    private String djxh;

    /**
     * 报告期ID
     */
    @NotEmpty(msg = "报告期ID不能为空")
    private String bgqId;

    /**
     * 报告期基期ID
     */
    private String bgqIdJq;

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getBgqId() {
        return bgqId;
    }

    public void setBgqId(String bgqId) {
        this.bgqId = bgqId;
    }

    public String getBgqIdJq() {
        return bgqIdJq;
    }

    public void setBgqIdJq(String bgqIdJq) {
        this.bgqIdJq = bgqIdJq;
    }
}
