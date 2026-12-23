package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.common.ext.annotation.NotNull;

/**
 * @description 文件下载DTO
 * @author: Mamf
 * @date: 2026/1/9 16:12
 */
public class DocIdDTO {

    @NotNull
    private Long docid;

    private String swjgdm;

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public Long getDocid() {
        return this.docid;

    }

    public void setDocid(Long docid) {
        this.docid = docid;
    }
}
