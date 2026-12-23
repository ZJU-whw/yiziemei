package com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog;

import java.util.List;

/**
 * @author : likun
 * @description : 备案目录-单证明细对象
 * @date : 2024/6/18 14:13
 */
public class CatalogDzmxVO {
    private String edocType; // 单证类型（前端隐藏）
    private String edocTypeName; // 单证类型名称
    private String edocFlag; // 是否必备标志（前端隐藏）
    private String edocName; // 单证名称，预留
    private List<CatalogFileVO> fileList; // 单证文件列表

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

    public List<CatalogFileVO> getFileList() {
        return fileList;
    }

    public void setFileList(List<CatalogFileVO> fileList) {
        this.fileList = fileList;
    }

    @Override
    public String toString() {
        return "CatalogDzmxVO{" +
                "edocType='" + edocType + '\'' +
                ", edocTypeName='" + edocTypeName + '\'' +
                ", edocFlag='" + edocFlag + '\'' +
                ", edocName='" + edocName + '\'' +
                ", fileList=" + fileList +
                '}';
    }
}
