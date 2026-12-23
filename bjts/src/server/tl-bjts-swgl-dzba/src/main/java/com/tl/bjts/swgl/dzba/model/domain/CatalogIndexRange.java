package com.tl.bjts.swgl.dzba.model.domain;

/**
 * @描述: 单证类型索引范围
 * @作者: likun
 * @时间: 2021/3/19 18:00
 */
public class CatalogIndexRange {
    private String dzdl;
    private String edocType;
    private String edocFlag;

    public String getDzdl() {
        return dzdl;
    }

    public void setDzdl(String dzdl) {
        this.dzdl = dzdl;
    }

    public String getEdocType() {
        return edocType;
    }

    public void setEdocType(String edocType) {
        this.edocType = edocType;
    }

    public String getEdocFlag() {
        return edocFlag;
    }

    public void setEdocFlag(String edocFlag) {
        this.edocFlag = edocFlag;
    }
}
