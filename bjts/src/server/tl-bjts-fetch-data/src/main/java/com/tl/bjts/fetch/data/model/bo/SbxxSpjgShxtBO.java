package com.tl.bjts.fetch.data.model.bo;

import java.util.List;

/**
 * @描述: 审批结果表业务对象
 * @作者: likun
 * @时间: 2024/1/12 15:13
 */
public class SbxxSpjgShxtBO {
    private String tableName;

    private String sbrq;

    private List<SpjgInfoBO> list;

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

    public List<SpjgInfoBO> getList() {
        return list;
    }

    public void setList(List<SpjgInfoBO> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        return "SbxxSpjgShxtBO{" +
                "tableName='" + tableName + '\'' +
                ", sbrq='" + sbrq + '\'' +
                ", list=" + list +
                '}';
    }
}
