package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Author whg
 * @create 2023/6/7 18:25
 * @description：
 */
public class TsgzDTO {

    /**
     * 税务机关代码
     */
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgDm;

    /**
     * 态势感知，区域：
     * A-退免税办理情况
     * B-绩效管理
     * C-地图
     * D-风险管理
     * E-内控情况
     * F-一号开放工程
     */
    private String area;

    /**
     * 态势感知，屏幕层级：
     * 1-首页大屏
     * 2-子屏
     */
    private String screenLevel;

    /**
     * 表格序列号
     */
    private Integer tableSeq = 0;

    /**
     * 统计年份，格式yyyy，不传默认当前年份
     */
    private String dataDate;

    /**
     * Excel导出分类，0-企业出口及申报排名，1-生产企业办理排名，2-外贸企业办理排名
     */
    private String dclx;

    public String getDclx() {
        return this.dclx;

    }

    public void setDclx(String dclx) {
        this.dclx = dclx;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getScreenLevel() {
        return screenLevel;
    }

    public void setScreenLevel(String screenLevel) {
        this.screenLevel = screenLevel;
    }

    public Integer getTableSeq() {
        return tableSeq;
    }

    public void setTableSeq(Integer tableSeq) {
        this.tableSeq = tableSeq;
    }

    public String getDataDate() {
        return dataDate;
    }

    public void setDataDate(String dataDate) {
        this.dataDate = dataDate;
    }
}
