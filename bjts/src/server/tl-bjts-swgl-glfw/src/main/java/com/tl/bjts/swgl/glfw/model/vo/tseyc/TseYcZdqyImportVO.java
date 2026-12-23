package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.ExcelSheet;

/**
 * @author ：wanglintao
 * @date ：2024/5/17 10:51
 */
@ExcelSheet(name="重点企业导入")
public class TseYcZdqyImportVO {
    /**
     * 纳税人名称
     */
    @ExcelSetting(colTitleName = "纳税人名称",notEmpty = true)
    private String nsrmc;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号",notEmpty = true)
    private String nsrsbh;

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    @Override
    public String toString() {
        return "TseYcZdqyImportVO{" +
                "nsrmc='" + nsrmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                '}';
    }
}
