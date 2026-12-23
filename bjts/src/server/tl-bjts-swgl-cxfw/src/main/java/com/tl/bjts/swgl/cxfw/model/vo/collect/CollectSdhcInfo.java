package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 10:29
 * @description：实地核查
 */
public class CollectSdhcInfo {

    /**
     * 核查时间
     */
    private String hcyear;
    /**
     * 总数量
     */
    @ExcelSetting(colTitleName = "总数量",isFirst = true)
    private Integer allhc;
    /**
     * 有问题数量
     */
    @ExcelSetting(colTitleName = "有问题数量")
    private Integer ywthc;
    /**
     * 无问题数量
     */
    @ExcelSetting(colTitleName = "无问题数量")
    private Integer wwthc;

    /**
     * 核查中数量
     */
    @ExcelSetting(colTitleName = "无问题数量")
    private Integer hcz;

    public Integer getHcz() {
        return this.hcz;

    }

    public void setHcz(Integer hcz) {
        this.hcz = hcz;
    }

    public String getHcyear() {
        return hcyear;
    }

    public void setHcyear(String hcyear) {
        this.hcyear = hcyear;
    }

    public Integer getAllhc() {
        return allhc;
    }

    public void setAllhc(Integer allhc) {
        this.allhc = allhc;
    }

    public Integer getYwthc() {
        return ywthc;
    }

    public void setYwthc(Integer ywthc) {
        this.ywthc = ywthc;
    }

    public Integer getWwthc() {
        return wwthc;
    }

    public void setWwthc(Integer wwthc) {
        this.wwthc = wwthc;
    }
}
