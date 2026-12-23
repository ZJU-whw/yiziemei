package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 14:42
 * @description：供货企业异常变动实时监控
 */
public class CollectChDGhqyInfo {

    /**
     * 排名
     */
    @ExcelSetting(colTitleName = "排名",isFirst = true)
    private Integer pm;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;
    /**
     * 新增供货商
     */
    @ExcelSetting(colTitleName = "新增供货商")
    private Integer xzghs;
    /**
     * 所有的供货商
     */
    @ExcelSetting(colTitleName = "所有的供货商")
    private Integer allghs;

    public Integer getPm() {
        return pm;
    }

    public void setPm(Integer pm) {
        this.pm = pm;
    }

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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getXzghs() {
        return xzghs;
    }

    public void setXzghs(Integer xzghs) {
        this.xzghs = xzghs;
    }

    public Integer getAllghs() {
        return allghs;
    }

    public void setAllghs(Integer allghs) {
        this.allghs = allghs;
    }
}
