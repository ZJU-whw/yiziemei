package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @description 数据表信息
 * @author: Mamf
 * @date: 2025/11/5 11:44
 */
public class TableInfo {
    private String dsId;          // 数据源标识
    private String tableName;     // 数据表标识（表名）
    private String tableCname;    // 数据表中文名称
    private String tableSchema;   // 数据表拥有者
    private String tableType;     // 数据表类型
    private String isDict;        // 是否为代码表（Y/N）
    private String yxbz;          // 有效标志（Y/N）
    private Integer showOrder;    // 显示顺序

    private String groupId;       // 新增：分组ID
    private String groupName;     // 新增：分组名称

    public String getGroupId() {
        return this.groupId;

    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return this.groupName;

    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getDsId() {
        return this.dsId;

    }

    public void setDsId(String dsId) {
        this.dsId = dsId;
    }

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

    public String getTableSchema() {
        return this.tableSchema;

    }

    public void setTableSchema(String tableSchema) {
        this.tableSchema = tableSchema;
    }

    public String getTableType() {
        return this.tableType;

    }

    public void setTableType(String tableType) {
        this.tableType = tableType;
    }

    public String getIsDict() {
        return this.isDict;

    }

    public void setIsDict(String isDict) {
        this.isDict = isDict;
    }

    public String getYxbz() {
        return this.yxbz;

    }

    public void setYxbz(String yxbz) {
        this.yxbz = yxbz;
    }

    public Integer getShowOrder() {
        return this.showOrder;

    }

    public void setShowOrder(Integer showOrder) {
        this.showOrder = showOrder;
    }
}