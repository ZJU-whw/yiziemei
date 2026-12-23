package com.tl.bjts.fetch.data.model.bo;

import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtHzbProfile;

import java.util.List;

/**
 * @描述: 免抵退税汇总表
 * @作者: likun
 * @时间: 2024/1/12 15:03
 */
public class SbMdtsHzbShxtBO {
    private String tableName;

    private String sbrq;

    private List<CktsSbMdtHzbProfile> list;

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getSbrq() {
        return sbrq;
    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public List<CktsSbMdtHzbProfile> getList() {
        return list;
    }

    public void setList(List<CktsSbMdtHzbProfile> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        return "SbMdtsHzbShxtBO{" +
                "tableName='" + tableName + '\'' +
                ", sbrq='" + sbrq + '\'' +
                ", list=" + list +
                '}';
    }
}
