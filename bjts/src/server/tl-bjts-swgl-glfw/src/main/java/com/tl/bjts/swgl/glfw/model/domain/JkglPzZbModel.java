package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_ZB")
public class JkglPzZbModel implements Serializable {
    @Id
    @Column(name = "ZB_ID")
    @ExcelSetting(colTitleName = "指标标识",isFirst=true)
    private String zbId;

    @Column(name = "ZB_CNAME")
    @ExcelSetting(colTitleName = "指标名称")
    private String zbCname;

    @Column(name = "ZB_SNAME")
    @ExcelSetting(colTitleName = "指标简称")
    private String zbSname;

    /**
     * 业务分类代码-翻译
     */
    @Transient
    @ExcelSetting(colTitleName = "业务分类")
    private String ywflDmName;

    @Column(name = "APPLY_QY")
    @ExcelSetting(colTitleName = "适用企业")
    private String applyQy;

    @Column(name = "ZB_TYPE")
    @ExcelSetting(colTitleName = "指标类型")
    private String zbType;

    @Column(name = "REFRESH_CYCLE")
    @ExcelSetting(colTitleName = "刷新周期")
    private String refreshCycle;

    @Column(name = "YXBZ")
    @ExcelSetting(colTitleName = "有效标志")
    private String yxbz;

    @Column(name = "YWMS")
    @ExcelSetting(colTitleName = "业务描述")
    private String ywms;

    @Column(name = "ZB_FOMULA")
    @ExcelSetting(colTitleName = "指标公式")
    private String zbFomula;

    @Column(name = "YWFL_DM")
    private String ywflDm;

    @Column(name = "DATATYPE")
    @ExcelSetting(colTitleName = "数据类型")
    private String datatype;

    @Column(name = "SHOWFORMAT")
    @ExcelSetting(colTitleName = "显示格式")
    private String showformat;

    @Column(name = "APPLY_HY")
    private String applyHy;

    @Column(name = "BBH")
    @ExcelSetting(colTitleName = "版本号")
    private String bbh;

    @Column(name = "JS_YXJ")
    @ExcelSetting(colTitleName = "计算优先级")
    private BigDecimal jsYxj;

    /**
     * 适用行业-翻译
     */
    @Transient
    //@ExcelSetting(colTitleName = "适用行业")
    private String applyHyName;

    /**
     * 操作标识：1-新增，2-修改
     */
    @Transient
    @NotEmpty
    private String operation;



    private static final long serialVersionUID = 1L;

    /**
     * @return ZB_ID
     */
    public String getZbId() {
        return zbId;
    }

    /**
     * @param zbId
     */
    public void setZbId(String zbId) {
        this.zbId = zbId == null ? null : zbId.trim();
    }

    /**
     * @return ZB_CNAME
     */
    public String getZbCname() {
        return zbCname;
    }

    /**
     * @param zbCname
     */
    public void setZbCname(String zbCname) {
        this.zbCname = zbCname == null ? null : zbCname.trim();
    }

    /**
     * @return ZB_SNAME
     */
    public String getZbSname() {
        return zbSname;
    }

    /**
     * @param zbSname
     */
    public void setZbSname(String zbSname) {
        this.zbSname = zbSname == null ? null : zbSname.trim();
    }

    /**
     * @return ZB_TYPE
     */
    public String getZbType() {
        return zbType;
    }

    /**
     * @param zbType
     */
    public void setZbType(String zbType) {
        this.zbType = zbType == null ? null : zbType.trim();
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
     * @return APPLY_HY
     */
    public String getApplyHy() {
        return applyHy;
    }

    /**
     * @param applyHy
     */
    public void setApplyHy(String applyHy) {
        this.applyHy = applyHy == null ? null : applyHy.trim();
    }

    /**
     * @return APPLY_QY
     */
    public String getApplyQy() {
        return applyQy;
    }

    /**
     * @param applyQy
     */
    public void setApplyQy(String applyQy) {
        this.applyQy = applyQy == null ? null : applyQy.trim();
    }

    /**
     * @return ZB_FOMULA
     */
    public String getZbFomula() {
        return zbFomula;
    }

    /**
     * @param zbFomula
     */
    public void setZbFomula(String zbFomula) {
        this.zbFomula = zbFomula == null ? null : zbFomula.trim();
    }

    /**
     * @return REFRESH_CYCLE
     */
    public String getRefreshCycle() {
        return refreshCycle;
    }

    /**
     * @param refreshCycle
     */
    public void setRefreshCycle(String refreshCycle) {
        this.refreshCycle = refreshCycle == null ? null : refreshCycle.trim();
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
     * @return JS_YXJ
     */
    public BigDecimal getJsYxj() {
        return jsYxj;
    }

    /**
     * @param jsYxj
     */
    public void setJsYxj(BigDecimal jsYxj) {
        this.jsYxj = jsYxj;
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

    public String getApplyHyName() {
        return applyHyName;
    }

    public void setApplyHyName(String applyHyName) {
        this.applyHyName = applyHyName;
    }

    public String getYwflDmName() {
        return ywflDmName;
    }

    public void setYwflDmName(String ywflDmName) {
        this.ywflDmName = ywflDmName;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zbId=").append(zbId);
        sb.append(", zbCname=").append(zbCname);
        sb.append(", zbSname=").append(zbSname);
        sb.append(", zbType=").append(zbType);
        sb.append(", ywflDm=").append(ywflDm);
        sb.append(", datatype=").append(datatype);
        sb.append(", showformat=").append(showformat);
        sb.append(", applyHy=").append(applyHy);
        sb.append(", applyQy=").append(applyQy);
        sb.append(", zbFomula=").append(zbFomula);
        sb.append(", refreshCycle=").append(refreshCycle);
        sb.append(", ywms=").append(ywms);
        sb.append(", bbh=").append(bbh);
        sb.append(", jsYxj=").append(jsYxj);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", applyHyName=").append(applyHyName);
        sb.append(", ywflDmName=").append(ywflDmName);
        sb.append(", operation=").append(operation);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }


}