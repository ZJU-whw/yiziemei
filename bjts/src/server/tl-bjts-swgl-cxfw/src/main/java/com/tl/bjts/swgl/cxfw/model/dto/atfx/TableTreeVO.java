package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import java.util.List;

/**
 * @description 树形结构响应视图
 * @author: Mamf
 * @date: 2025/11/5 12:07
 */
public class TableTreeVO {

    private String tableName;         // 表名
    private String tableCname;        // 表中文名称
    private List<FieldInfo> fieldList; // 表对应的字段列表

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

    public List<FieldInfo> getFieldList() {
        return this.fieldList;

    }

    public void setFieldList(List<FieldInfo> fieldList) {
        this.fieldList = fieldList;
    }
}
