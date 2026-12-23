package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @description 审单核查退回参数
 * @author: Mamf
 * @date: 2026/3/11 14:28
 */
public class RcSdhcthDTO {

    @NotEmpty(msg="退回原因不能为空")
    @MaxLength(length = 500,msg = "【退回原因】最大长度不能超过500字符")
    private String backReason;

    @NotNull(msg = "出口业务ID不能为空")
    private Long id;


    private String swjgdm;

    public Long getId() {
        return this.id;

    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBackReason() {
        return this.backReason;

    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }


    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgdm() {
        return swjgdm;
    }
}
