package com.tl.bjts.swgl.glfw.model.dto.fxqy;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;


public class FxqyImportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业税号
     */
    @NotEmpty(msg = "企业税号不能为空")
    @ExcelSetting(colTitleName = "企业税号")
    private String qysbh;

    /**
     * 有效期起 yyyy-MM-dd
     */
    @ExcelSetting(colTitleName = "有效期起")
    @NotEmpty(msg = "有效期起不能为空")
    private String yxqQ;

    /**
     * 有效期止 yyyy-MM-dd
     */
    @ExcelSetting(colTitleName = "有效期止")
    @NotEmpty(msg = "有效期止不能为空")
    private String yxqZ;

    /**
     * 启用标志(Y/N)
     */
    @ExcelSetting(colTitleName = "启用标志")
    private String qybz = "启用";

    /**
     * 风险描述
     */
    @ExcelSetting(colTitleName = "风险描述")
    private String fxms;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getQysbh() {
        return qysbh;
    }

    public void setQysbh(String qysbh) {
        this.qysbh = qysbh;
    }

    public String getYxqQ() {
        return yxqQ;
    }

    public void setYxqQ(String yxqQ) {
        this.yxqQ = yxqQ;
    }

    public String getYxqZ() {
        return yxqZ;
    }

    public void setYxqZ(String yxqZ) {
        this.yxqZ = yxqZ;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }
}
