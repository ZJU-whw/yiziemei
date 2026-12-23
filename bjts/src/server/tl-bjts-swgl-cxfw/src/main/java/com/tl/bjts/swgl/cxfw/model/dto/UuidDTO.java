package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : sxf
 * @description : uuid 通用dto
 * @date : 2025/10/29 16:51
 */
public class UuidDTO {

    /**
     * 主键
     */
    @NotEmpty(msg = "数据凭证不能为空")
    private String uuid;

    /**
     * 操作人员代码
     */
    private String czryDm;

    /**
     * 操作人员税务机关代码
     */
    private String czrySwjgDm;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public String getCzrySwjgDm() {
        return czrySwjgDm;
    }

    public void setCzrySwjgDm(String czrySwjgDm) {
        this.czrySwjgDm = czrySwjgDm;
    }


    @Override
    public String toString() {
        return "UuidDTO{" +
                "uuid='" + uuid + '\'' +
                ", czryDm='" + czryDm + '\'' +
                ", czrySwjgDm='" + czrySwjgDm + '\'' +
                '}';
    }
}
