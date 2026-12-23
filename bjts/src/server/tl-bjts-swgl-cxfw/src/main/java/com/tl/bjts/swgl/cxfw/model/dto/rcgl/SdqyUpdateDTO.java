package com.tl.bjts.swgl.cxfw.model.dto.rcgl;

import java.util.List;

/**
 * @description
 * @author: Mamf
 * @date: 2024/10/17 12:59
 */
public class SdqyUpdateDTO {

    private List<Long> ids;

    private String swjgdm;

    private String qybj;

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public List<Long> getIds() {
        return this.ids;

    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }

    public String getQybj() {
        return this.qybj;

    }

    public void setQybj(String qybj) {
        this.qybj = qybj;
    }
}
