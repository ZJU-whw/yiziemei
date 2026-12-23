package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @description 字段信息
 * @author: Mamf
 * @date: 2025/11/5 12:07
 */
public class FieldInfo {

    private String dsId;          // 数据源标识
    private String tableName;     // 所属表名
    private String fieldName;     // 字段标识
    private String fieldCname;    // 字段中文名称
    private Integer dataType;     // 数据类型（1字符型/2数值型/3日期型/4逻辑型）
    private Integer showFormat;   // 显示格式（0默认/1金额/2整数/3百分比）
    private Integer showLength;   // 显示长度
    private String codeTable;     // 关联代码表
    private String codeField;     // 关联代码字段
    private String nameField;     // 中文翻译字段
    private String defVal;        // 缺省值
    private String ywms;          // 业务描述
    private String yxbz;          // 有效标志（Y/N）
    private Integer showOrder;    // 显示顺序

    private String typeField;    //字典类型字段
    private String typeValue;    //字典类型值

    public String getTypeField() {
        return this.typeField;

    }

    public void setTypeField(String typeField) {
        this.typeField = typeField;
    }

    public String getTypeValue() {
        return this.typeValue;

    }

    public void setTypeValue(String typeValue) {
        this.typeValue = typeValue;
    }

    public String getNameField() {
        return this.nameField;

    }

    public void setNameField(String nameField) {
        this.nameField = nameField;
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

    public String getFieldName() {
        return this.fieldName;

    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldCname() {
        return this.fieldCname;

    }

    public void setFieldCname(String fieldCname) {
        this.fieldCname = fieldCname;
    }

    public Integer getDataType() {
        return this.dataType;

    }

    public void setDataType(Integer dataType) {
        this.dataType = dataType;
    }

    public Integer getShowFormat() {
        return this.showFormat;

    }

    public void setShowFormat(Integer showFormat) {
        this.showFormat = showFormat;
    }

    public Integer getShowLength() {
        return this.showLength;

    }

    public void setShowLength(Integer showLength) {
        this.showLength = showLength;
    }

    public String getCodeTable() {
        return this.codeTable;

    }

    public void setCodeTable(String codeTable) {
        this.codeTable = codeTable;
    }

    public String getCodeField() {
        return this.codeField;

    }

    public void setCodeField(String codeField) {
        this.codeField = codeField;
    }

    public String getDefVal() {
        return this.defVal;

    }

    public void setDefVal(String defVal) {
        this.defVal = defVal;
    }

    public String getYwms() {
        return this.ywms;

    }

    public void setYwms(String ywms) {
        this.ywms = ywms;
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
