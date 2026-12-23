package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_DS")
public class JkglPzDsModel implements Serializable {
    @Id
    @Column(name = "DS_ID")
    @ExcelSetting(colTitleName = "数据源",isFirst=true)
    private String dsId;

    @Column(name = "DS_NAME")
    @ExcelSetting(colTitleName = "数据源名")
    private String dsName;

    @Column(name = "DS_TYPE")
    @ExcelSetting(colTitleName = "数据源类型")
    private String dsType;

    @Column(name = "YXBZ")
    @ExcelSetting(colTitleName = "有效标志")
    private String yxbz;

    @Column(name = "SHOWORDER")
    private BigDecimal showorder;

    private static final long serialVersionUID = 1L;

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
     * @return DS_NAME
     */
    public String getDsName() {
        return dsName;
    }

    /**
     * @param dsName
     */
    public void setDsName(String dsName) {
        this.dsName = dsName == null ? null : dsName.trim();
    }

    /**
     * @return DS_TYPE
     */
    public String getDsType() {
        return dsType;
    }

    /**
     * @param dsType
     */
    public void setDsType(String dsType) {
        this.dsType = dsType == null ? null : dsType.trim();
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
        sb.append(", dsName=").append(dsName);
        sb.append(", dsType=").append(dsType);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", showorder=").append(showorder);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}