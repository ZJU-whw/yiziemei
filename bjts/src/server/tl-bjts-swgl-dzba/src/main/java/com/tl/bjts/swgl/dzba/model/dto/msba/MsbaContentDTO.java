package com.tl.bjts.swgl.dzba.model.dto.msba;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : likun
 * @description : 无票免税备案内容
 * @date : 2024/6/16 17:38
 */
public class MsbaContentDTO {
    /**
     * 标记 空-电子税务局特色应用（message为xml格式）
     *
     */
    private String flag;

    /**
     *  base64编码的数据
     */
    @NotEmpty(msg = "数据不能为空")
    private String message;

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
