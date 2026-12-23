package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;

/**
 * @author : sxf
 * @description : 案头分析申请审批dto
 * @date : 2025/10/28 11:28
 */
public class AtfxTzShDTO {

    /**
     * uuid，主键
     */
    @NotEmpty(msg = "请选择一条数据审批")
    private String uuid;

    /**
     * 审批结果，1同意，0不同意
     */
    @NotEmpty(msg = "审批意见不能为空")
    @RegexCheck(pattern = "^1|0$")
    private String spjg;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getSpjg() {
        return spjg;
    }

    public void setSpjg(String spjg) {
        this.spjg = spjg;
    }


    @Override
    public String toString() {
        return "AtfxTzShDTO{" +
                "uuid='" + uuid + '\'' +
                "spjg='" + spjg + '\'' +
                '}';
    }
}
