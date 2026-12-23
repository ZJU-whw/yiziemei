package com.tl.bjts.swgl.dzba.model.vo.inspect.stat;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @描述: 各地区单证备案情况统计返回对象
 * @作者: likun
 * @时间: 2021/8/23 10:45
 */
public class InspectDistrictStatVO {
    private String swjgDm; //税务机关代码
    @ExcelSetting(colTitleName = "地区",isFirst = true)
    private String district; //地区
    @ExcelSetting(colTitleName = "出口企业户数")
    private Long ckqyhs; //出口企业户数
    @ExcelSetting(colTitleName = "数字化备案户数")
    private Long djhs; //数字化备案户数
    @ExcelSetting(colTitleName = "已备案申报批次")
    private Long ybaSbpc; //已备案申报批次
    @ExcelSetting(colTitleName = "已核查业务笔数",isLast = true)
    private Long yhcYwbs; //已核查业务笔数

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Long getCkqyhs() {
        return ckqyhs;
    }

    public void setCkqyhs(Long ckqyhs) {
        this.ckqyhs = ckqyhs;
    }

    public Long getDjhs() {
        return djhs;
    }

    public void setDjhs(Long djhs) {
        this.djhs = djhs;
    }

    public Long getYbaSbpc() {
        return ybaSbpc;
    }

    public void setYbaSbpc(Long ybaSbpc) {
        this.ybaSbpc = ybaSbpc;
    }

    public Long getYhcYwbs() {
        return yhcYwbs;
    }

    public void setYhcYwbs(Long yhcYwbs) {
        this.yhcYwbs = yhcYwbs;
    }
}
