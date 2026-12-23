package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_METADATA")
public class JkglPzMetaModel implements Serializable {
    @Id
    @Column(name = "DS_ID")
    private String dsId;

    @Transient
    @ExcelSetting(colTitleName = "数据源标识",isFirst=true)
    private String dsIdAndName;

    @Id
    @Column(name = "TABLENAME")
    private String tablename;

    @Transient
    @ExcelSetting(colTitleName = "数据表名")
    private String tablenameAndCname;

    @Id
    @Column(name = "FIELDNAME")
    @ExcelSetting(colTitleName = "数据项")
    private String fieldname;

    @Column(name = "FIELDCNAME")
    @ExcelSetting(colTitleName = "数据源名")
    private String fieldcname;

    @Column(name = "DATATYPE")
    @ExcelSetting(colTitleName = "数据源类型")
    private String datatype;

    @Column(name = "SHOWFORMAT")
    @ExcelSetting(colTitleName = "显示格式")
    private String showformat;

    @Column(name = "SHOWLENGTH")
    @ExcelSetting(colTitleName = "显示长度")
    private BigDecimal showlength;

    @Column(name = "CODETABLE")
    @ExcelSetting(colTitleName = "代码表")
    private String codetable;

    @Column(name = "CODEFIELD")
    @ExcelSetting(colTitleName = "代码表字段")
    private String codefield;

    @Column(name = "DEFVAL")
    @ExcelSetting(colTitleName = "默认值")
    private String defval;

    @Column(name = "YXBZ")
    @ExcelSetting(colTitleName = "有效标志")
    private String yxbz;

    @Column(name = "SHOWORDER")
    private BigDecimal showorder;

    /**
     * 新增-1，修改-2
     */
    @Transient
    @NotEmpty(msg = "操作类型不能为空")
    private String action;

    private static final long serialVersionUID = 1L;

    public String getDsIdAndName() {
        return dsIdAndName;
    }

    public void setDsIdAndName(String dsIdAndName) {
        this.dsIdAndName = dsIdAndName;
    }

    public String getTablenameAndCname() {
        return tablenameAndCname;
    }

    public void setTablenameAndCname(String tablenameAndCname) {
        this.tablenameAndCname = tablenameAndCname;
    }

    /**
     * @return DS_ID
     */
    public String getDsId() {
        return dsId;
    }

    /**
     * @param dsId
     */
    public void setDsId(String dsId) {
        this.dsId = dsId == null ? null : dsId.trim();
    }

    /**
     * @return TABLENAME
     */
    public String getTablename() {
        return tablename;
    }

    /**
     * @param tablename
     */
    public void setTablename(String tablename) {
        this.tablename = tablename == null ? null : tablename.trim();
    }

    /**
     * @return FIELDNAME
     */
    public String getFieldname() {
        return fieldname;
    }

    /**
     * @param fieldname
     */
    public void setFieldname(String fieldname) {
        this.fieldname = fieldname == null ? null : fieldname.trim();
    }

    /**
     * @return FIELDCNAME
     */
    public String getFieldcname() {
        return fieldcname;
    }

    /**
     * @param fieldcname
     */
    public void setFieldcname(String fieldcname) {
        this.fieldcname = fieldcname == null ? null : fieldcname.trim();
    }

    /**
     * @return DATATYPE
     */
    public String getDatatype() {
        return datatype;
    }

    /**
     * @param datatype
     */
    public void setDatatype(String datatype) {
        this.datatype = datatype == null ? null : datatype.trim();
    }

    /**
     * @return SHOWFORMAT
     */
    public String getShowformat() {
        return showformat;
    }

    /**
     * @param showformat
     */
    public void setShowformat(String showformat) {
        this.showformat = showformat == null ? null : showformat.trim();
    }

    /**
     * @return SHOWLENGTH
     */
    public BigDecimal getShowlength() {
        return showlength;
    }

    /**
     * @param showlength
     */
    public void setShowlength(BigDecimal showlength) {
        this.showlength = showlength;
    }

    /**
     * @return CODETABLE
     */
    public String getCodetable() {
        return codetable;
    }

    /**
     * @param codetable
     */
    public void setCodetable(String codetable) {
        this.codetable = codetable == null ? null : codetable.trim();
    }

    /**
     * @return CODEFIELD
     */
    public String getCodefield() {
        return codefield;
    }

    /**
     * @param codefield
     */
    public void setCodefield(String codefield) {
        this.codefield = codefield == null ? null : codefield.trim();
    }

    /**
     * @return DEFVAL
     */
    public String getDefval() {
        return defval;
    }

    /**
     * @param defval
     */
    public void setDefval(String defval) {
        this.defval = defval == null ? null : defval.trim();
    }

    /**
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
    }

    /**
     * @return SHOWORDER
     */
    public BigDecimal getShoworder() {
        return showorder;
    }

    /**
     * @param showorder
     */
    public void setShoworder(BigDecimal showorder) {
        this.showorder = showorder;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", dsId=").append(dsId);
        sb.append(", tablename=").append(tablename);
        sb.append(", fieldname=").append(fieldname);
        sb.append(", fieldcname=").append(fieldcname);
        sb.append(", datatype=").append(datatype);
        sb.append(", showformat=").append(showformat);
        sb.append(", showlength=").append(showlength);
        sb.append(", codetable=").append(codetable);
        sb.append(", codefield=").append(codefield);
        sb.append(", defval=").append(defval);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", showorder=").append(showorder);
        sb.append(", action=").append(action);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}