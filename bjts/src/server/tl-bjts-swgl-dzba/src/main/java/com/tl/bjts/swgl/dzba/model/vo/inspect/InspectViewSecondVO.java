package com.tl.bjts.swgl.dzba.model.vo.inspect;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @描述: 查询单证信息列表 vo
 * @作者: likun
 * @时间: 2021/3/15 17:46
 */
public class InspectViewSecondVO {
    private Long edocId;
    private String edocType;
    @Dict("dzba_dzlx")
    private String edocTypeName;
    private String edocNo;
    private String edocSize;

    public String getEdocType() {
        return edocType;
    }

    public void setEdocType(String edocType) {
        this.edocType = edocType;
    }

    public String getEdocNo() {
        return edocNo;
    }

    public void setEdocNo(String edocNo) {
        this.edocNo = edocNo;
    }

    public String getEdocTypeName() {
        return edocTypeName;
    }

    public void setEdocTypeName(String edocTypeName) {
        this.edocTypeName = edocTypeName;
    }

    public Long getEdocId() {
        return edocId;
    }

    public void setEdocId(Long edocId) {
        this.edocId = edocId;
    }

    public String getEdocSize() {
        return edocSize;
    }

    public void setEdocSize(String edocSize) {
        this.edocSize = edocSize;
    }
}
