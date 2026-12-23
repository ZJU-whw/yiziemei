package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;

/**
 * @Author whg
 * @create 2024/5/10 16:19
 * @description：
 */
public class TseYcQyBsjgExecuteDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    private String qrFlag;

    /**
     * 年月：yyyyMM
     */
    @NotEmpty(msg = "统计年月不能为空")
    @RegexCheck(pattern = "^(\\d{4})(\\d{2})$")
    private String tjny;

    public String getQrFlag() {
        return this.qrFlag;

    }

    public void setQrFlag(String qrFlag) {
        this.qrFlag = qrFlag;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
