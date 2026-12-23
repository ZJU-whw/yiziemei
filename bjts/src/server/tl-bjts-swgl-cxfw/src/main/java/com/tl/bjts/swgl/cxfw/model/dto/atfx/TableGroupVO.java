package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import java.util.List;

/**
 * @description 数据表分组 VO 类
 * @author: Mamf
 * @date: 2025/11/5 16:00
 */
public class TableGroupVO {

    private String tableName;
    private String tableCname;
    private List<TableTreeVO> items;

    public String getTableName() {
        return this.tableName;

    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getTableCname() {
        return this.tableCname;

    }

    public void setTableCname(String tableCname) {
        this.tableCname = tableCname;
    }

    public List<TableTreeVO> getItems() {
        return this.items;

    }

    public void setItems(List<TableTreeVO> items) {
        this.items = items;
    }
}
