package com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog;

/**
 * @author : likun
 * @description : 获取到的备案目录结果对象
 * @date : 2024/6/18 14:23
 */
public class CatalogResult {
    private Long edocId; // 单证文件id
    private String edocType; // 单证类型（前端隐藏）
    private String edocTypeName; // 单证类型名称
    private String edocFlag; // 是否必备标志（前端隐藏）
    private String edocName; // 单证名称，预留

    public Long getEdocId() {
        return edocId;
    }

    public void setEdocId(Long edocId) {
        this.edocId = edocId;
    }

    public String getEdocType() {
        return edocType;
    }

    public void setEdocType(String edocType) {
        this.edocType = edocType;
    }

    public String getEdocTypeName() {
        return edocTypeName;
    }

    public void setEdocTypeName(String edocTypeName) {
        this.edocTypeName = edocTypeName;
    }

    public String getEdocFlag() {
        return edocFlag;
    }

    public void setEdocFlag(String edocFlag) {
        this.edocFlag = edocFlag;
    }

    public String getEdocName() {
        return edocName;
    }

    public void setEdocName(String edocName) {
        this.edocName = edocName;
    }
}
