package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.bjts.swgl.cxfw.model.vo.fxgl.FxtjVo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.JclatjVo;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/7 15:07
 * @description：
 */
public class CollectChDInfo {

    /**
     * 风险应对成效（按下属税局）
     */
    private List<CollectChDFxydSwInfo> fxydSwList;

    /**
     * 风险应对成效（按下属企业）
     */
    private List<CollectChDFxydQyInfo> fxydQyList;

    /**
     * 移送稽查详细信息
     */
    private List<CollectChDYsjcInfo> ysjcList;

    /**
     * 敏感商品实时监控
     */
    private List<CollectChDMgspInfo> mgspList;

    /**
     * 异常增长实时监控
     */
    private List<CollectChDYczzInfo> yczzList;

    /**
     * 供货企业异常变动实时监控
     */
    private List<CollectChDGhqyInfo> ghqyList;

    /**
     * 出口商品异常变动实时监控
     */
    private List<CollectChDCkspInfo> ckspList;

    /**
     * 稽查立案统计
     */
    private List<JclatjVo> jclatjQyList;
    private List<JclatjVo> jclatjSwList;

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

    public List<JclatjVo> getJclatjQyList() {
        return this.jclatjQyList;

    }

    public void setJclatjQyList(List<JclatjVo> jclatjQyList) {
        this.jclatjQyList = jclatjQyList;
    }

    public List<JclatjVo> getJclatjSwList() {
        return this.jclatjSwList;

    }

    public void setJclatjSwList(List<JclatjVo> jclatjSwList) {
        this.jclatjSwList = jclatjSwList;
    }

    public List<CollectChDFxydSwInfo> getFxydSwList() {
        return fxydSwList;
    }

    public void setFxydSwList(List<CollectChDFxydSwInfo> fxydSwList) {
        this.fxydSwList = fxydSwList;
    }

    public List<CollectChDFxydQyInfo> getFxydQyList() {
        return fxydQyList;
    }

    public void setFxydQyList(List<CollectChDFxydQyInfo> fxydQyList) {
        this.fxydQyList = fxydQyList;
    }

    public List<CollectChDYsjcInfo> getYsjcList() {
        return ysjcList;
    }

    public void setYsjcList(List<CollectChDYsjcInfo> ysjcList) {
        this.ysjcList = ysjcList;
    }

    public List<CollectChDMgspInfo> getMgspList() {
        return mgspList;
    }

    public void setMgspList(List<CollectChDMgspInfo> mgspList) {
        this.mgspList = mgspList;
    }

    public List<CollectChDYczzInfo> getYczzList() {
        return yczzList;
    }

    public void setYczzList(List<CollectChDYczzInfo> yczzList) {
        this.yczzList = yczzList;
    }

    public List<CollectChDGhqyInfo> getGhqyList() {
        return ghqyList;
    }

    public void setGhqyList(List<CollectChDGhqyInfo> ghqyList) {
        this.ghqyList = ghqyList;
    }

    public List<CollectChDCkspInfo> getCkspList() {
        return ckspList;
    }

    public void setCkspList(List<CollectChDCkspInfo> ckspList) {
        this.ckspList = ckspList;
    }
}
