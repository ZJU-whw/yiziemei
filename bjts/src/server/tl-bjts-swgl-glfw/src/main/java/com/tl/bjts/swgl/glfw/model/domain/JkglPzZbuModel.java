package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JKGL_PZ_ZBU")
public class JkglPzZbuModel implements Serializable {
    @Id
    @Column(name = "ZBU_ID")
    @ExcelSetting(colTitleName = "数据元ID",isFirst=true)
    private String zbuId;

    @Column(name = "ZBU_CNAME")
    @ExcelSetting(colTitleName = "数据元名称")
    private String zbuCname;

    @Column(name = "ZBU_SNAME")
    @ExcelSetting(colTitleName = "数据元简称")
    private String zbuSname;

    @Column(name = "YWFL_DM")
    private String ywflDm;

    /**
     * 业务分类代码-翻译
     */
    @Transient
    @ExcelSetting(colTitleName = "业务分类代码")
    private String ywflDmName;

    @Column(name = "DATATYPE")
    @ExcelSetting(colTitleName = "数据类型")
    private String datatype;

    @Column(name = "SHOWFORMAT")
    @ExcelSetting(colTitleName = "显示格式")
    private String showformat;

    @ExcelSetting(colTitleName = "业务描述")
    @Column(name = "YWMS")
    private String ywms;

    @Column(name = "DS_ID")
    @ExcelSetting(colTitleName = "数据源")
    private String dsId;

    @Column(name = "TABLENAME")
    @ExcelSetting(colTitleName = "数据源表")
    private String tablename;

    @Column(name = "FIELDNAME")
    @ExcelSetting(colTitleName = "数据项")
    private String fieldname;

    @Column(name = "XZTJ")
    @ExcelSetting(colTitleName = "限制条件")
    private String xztj;

    @Column(name = "BBH")
    @ExcelSetting(colTitleName = "版本号")
    private String bbh;

    @Column(name = "YXBZ")
    @ExcelSetting(colTitleName = "有效标志")
    private String yxbz;

    private static final long serialVersionUID = 1L;

    public String getYwflDmName() {
        return ywflDmName;
    }

    public void setYwflDmName(String ywflDmName) {
        this.ywflDmName = ywflDmName;
    }

    /**
     * @return ZBU_ID
     */
    public String getZbuId() {
        return zbuId;
    }

    /**
     * @param zbuId
     */
    public void setZbuId(String zbuId) {
        this.zbuId = zbuId == null ? null : zbuId.trim();
    }

    /**
     * @return ZBU_CNAME
     */
    public String getZbuCname() {
        return zbuCname;
    }

    /**
     * @param zbuCname
     */
    public void setZbuCname(String zbuCname) {
        this.zbuCname = zbuCname == null ? null : zbuCname.trim();
    }

    /**
     * @return ZBU_SNAME
     */
    public String getZbuSname() {
        return zbuSname;
    }

    /**
     * @param zbuSname
     */
    public void setZbuSname(String zbuSname) {
        this.zbuSname = zbuSname == null ? null : zbuSname.trim();
    }

    /**
     * @return YWFL_DM
     */
    public String getYwflDm() {
        return ywflDm;
    }

    /**
     * @param ywflDm
     */
    public void setYwflDm(String ywflDm) {
        this.ywflDm = ywflDm == null ? null : ywflDm.trim();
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
     * @return YWMS
     */
    public String getYwms() {
        return ywms;
    }

    /**
     * @param ywms
     */
    public void setYwms(String ywms) {
        this.ywms = ywms == null ? null : ywms.trim();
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
     * @return XZTJ
     */
    public String getXztj() {
        return xztj;
    }

    /**
     * @param xztj
     */
    public void setXztj(String xztj) {
        this.xztj = xztj == null ? null : xztj.trim();
    }

    /**
     * @return BBH
     */
    public String getBbh() {
        return bbh;
    }

    /**
     * @param bbh
     */
    public void setBbh(String bbh) {
        this.bbh = bbh == null ? null : bbh.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zbuId=").append(zbuId);
        sb.append(", zbuCname=").append(zbuCname);
        sb.append(", zbuSname=").append(zbuSname);
        sb.append(", ywflDm=").append(ywflDm);
        sb.append(", datatype=").append(datatype);
        sb.append(", showformat=").append(showformat);
        sb.append(", ywms=").append(ywms);
        sb.append(", dsId=").append(dsId);
        sb.append(", tablename=").append(tablename);
        sb.append(", fieldname=").append(fieldname);
        sb.append(", xztj=").append(xztj);
        sb.append(", bbh=").append(bbh);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}