package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_TABLE")
public class JkglPzTblModel implements Serializable {
    @Id
    @Column(name = "DS_ID")
    private String dsId;

    @Transient
    @ExcelSetting(colTitleName = "数据源标识",isFirst=true)
    private String dsIdAndName;

    @Id
    @Column(name = "TABLENAME")
    @ExcelSetting(colTitleName = "数据源表")
    private String tablename;

    @Column(name = "DS_SCHEMA")
    @ExcelSetting(colTitleName = "数据用户")
    private String dsSchema;

    @Column(name = "TABLECNAME")
    @ExcelSetting(colTitleName = "数据源表名")
    private String tablecname;

    @Column(name = "IS_DICT")
    @ExcelSetting(colTitleName = "是否代码表")
    private String isDict;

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

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDsIdAndName() {
        return dsIdAndName;
    }

    public void setDsIdAndName(String dsIdAndName) {
        this.dsIdAndName = dsIdAndName;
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
     * @return DS_SCHEMA
     */
    public String getDsSchema() {
        return dsSchema;
    }

    /**
     * @param dsSchema
     */
    public void setDsSchema(String dsSchema) {
        this.dsSchema = dsSchema == null ? null : dsSchema.trim();
    }

    /**
     * @return TABLECNAME
     */
    public String getTablecname() {
        return tablecname;
    }

    /**
     * @param tablecname
     */
    public void setTablecname(String tablecname) {
        this.tablecname = tablecname == null ? null : tablecname.trim();
    }

    /**
     * @return IS_DICT
     */
    public String getIsDict() {
        return isDict;
    }

    /**
     * @param isDict
     */
    public void setIsDict(String isDict) {
        this.isDict = isDict == null ? null : isDict.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", dsId=").append(dsId);
        sb.append(", tablename=").append(tablename);
        sb.append(", dsSchema=").append(dsSchema);
        sb.append(", tablecname=").append(tablecname);
        sb.append(", isDict=").append(isDict);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", showorder=").append(showorder);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}