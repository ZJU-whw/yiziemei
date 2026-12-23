package com.tl.bjts.swgl.dzba.model.dto.tsgl;

/**
 * @author : likun
 * @description : 核查单证齐全标志保存对象
 * @date : 2024/6/19 11:20
 */
public class InpectDzqqbzSaveDTO {
    // 表名
    private String tableName;
    // 核查序号
    private Long inspectNo;
    // 单证齐全标志
    private String dzqqbz;

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getDzqqbz() {
        return dzqqbz;
    }

    public void setDzqqbz(String dzqqbz) {
        this.dzqqbz = dzqqbz;
    }
}
