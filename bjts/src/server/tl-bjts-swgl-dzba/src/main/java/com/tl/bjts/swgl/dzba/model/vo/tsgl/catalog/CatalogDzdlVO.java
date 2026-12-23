package com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog;

import java.util.List;

/**
 * @author : likun
 * @description : 备案目录-单证大类对象
 * @date : 2024/6/18 14:12
 */
public class CatalogDzdlVO {
    // 单证大类
    private String dzdl;
    // 单证大类名称
    private String dzdlName;
    // 单证明细列表
    private List<CatalogDzmxVO> detailList;

    public String getDzdl() {
        return dzdl;
    }

    public void setDzdl(String dzdl) {
        this.dzdl = dzdl;
    }

    public String getDzdlName() {
        return dzdlName;
    }

    public void setDzdlName(String dzdlName) {
        this.dzdlName = dzdlName;
    }

    public List<CatalogDzmxVO> getDetailList() {
        return detailList;
    }

    public void setDetailList(List<CatalogDzmxVO> detailList) {
        this.detailList = detailList;
    }

    @Override
    public String toString() {
        return "CatalogDzdlVO{" +
                "dzdl='" + dzdl + '\'' +
                ", dzdlName='" + dzdlName + '\'' +
                ", detailList=" + detailList +
                '}';
    }
}
