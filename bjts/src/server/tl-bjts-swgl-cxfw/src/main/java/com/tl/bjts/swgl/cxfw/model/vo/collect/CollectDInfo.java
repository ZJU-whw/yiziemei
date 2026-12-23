package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.bjts.swgl.cxfw.model.vo.fxgl.FxtjVo;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author whg
 * @create 2023/6/7 10:33
 * @description：
 */
public class CollectDInfo {

    /**
     * 不予退税
     */
    private BigDecimal byts;

    /**
     * 追回已退税款
     */
    private BigDecimal zhts;

    /**
     * 补交税额
     */
    private BigDecimal bjse;

    /**
     * 移送稽查户数
     */
    private Integer ysjchs;

    /**
     * 三三智检
     */
    private List<CollectSszjInfo> sszjList;

    /**
     * 数字化单证备案
     */
    private List<CollectDzbaInfo> dzbaList;

    /**
     * 函调
     */
    private CollectDHdInfo hdInfo;

    /**
     * 实地核查
     */
    private List<CollectSdhcInfo> sdhcList;


    /**
     * 风险统计
     */
    private List<FxtjVo> fxtjQyList;
    private List<FxtjVo> fxtjSwList;

    public List<FxtjVo> getFxtjQyList() {
        return this.fxtjQyList;

    }

    public void setFxtjQyList(List<FxtjVo> fxtjQyList) {
        this.fxtjQyList = fxtjQyList;
    }

    public List<FxtjVo> getFxtjSwList() {
        return this.fxtjSwList;

    }

    public void setFxtjSwList(List<FxtjVo> fxtjSwList) {
        this.fxtjSwList = fxtjSwList;
    }

    public BigDecimal getBjse() {
        return this.bjse;

    }

    public void setBjse(BigDecimal bjse) {
        this.bjse = bjse;
    }

    public BigDecimal getByts() {
        return byts;
    }

    public void setByts(BigDecimal byts) {
        this.byts = byts;
    }

    public BigDecimal getZhts() {
        return zhts;
    }

    public void setZhts(BigDecimal zhts) {
        this.zhts = zhts;
    }

    public Integer getYsjchs() {
        return ysjchs;
    }

    public void setYsjchs(Integer ysjchs) {
        this.ysjchs = ysjchs;
    }

    public List<CollectSszjInfo> getSszjList() {
        return sszjList;
    }

    public void setSszjList(List<CollectSszjInfo> sszjList) {
        this.sszjList = sszjList;
    }

    public List<CollectDzbaInfo> getDzbaList() {
        return dzbaList;
    }

    public void setDzbaList(List<CollectDzbaInfo> dzbaList) {
        this.dzbaList = dzbaList;
    }

    public CollectDHdInfo getHdInfo() {
        return hdInfo;
    }

    public void setHdInfo(CollectDHdInfo hdInfo) {
        this.hdInfo = hdInfo;
    }

    public List<CollectSdhcInfo> getSdhcList() {
        return sdhcList;
    }

    public void setSdhcList(List<CollectSdhcInfo> sdhcList) {
        this.sdhcList = sdhcList;
    }
}
