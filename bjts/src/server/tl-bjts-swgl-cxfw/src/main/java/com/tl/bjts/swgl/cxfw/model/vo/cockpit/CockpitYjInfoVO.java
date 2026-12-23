package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;

/**
 * @Author whg
 * @create 2022/12/16 15:40
 * @description：
 */
public class CockpitYjInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 绿码数量
     */
    private Long greenNum;

    /**
     * 黄码数量
     */
    private Long yellowNum;

    /**
     * 红码数量
     */
    private Long redNum;

    /**
     * 风险出口预警
     */
    private Long fxCkYjNum;

    /**
     * 风险供货预警
     */
    private Long fxGhYjNum;

    /**
     * 风险业务员预警
     */
    private Long fxYwyYjNum;

    /**
     * 综合筛选项目
     */
    private Long zhSxXmNum;

    /**
     * 共享筛选方案
     */
    private Long gxSxFaNum;

    /**
     * 企业画像报告
     */
    private Long qyHxBgNum;

    public Long getGreenNum() {
        return greenNum;
    }

    public void setGreenNum(Long greenNum) {
        this.greenNum = greenNum;
    }

    public Long getYellowNum() {
        return yellowNum;
    }

    public void setYellowNum(Long yellowNum) {
        this.yellowNum = yellowNum;
    }

    public Long getRedNum() {
        return redNum;
    }

    public void setRedNum(Long redNum) {
        this.redNum = redNum;
    }

    public Long getFxCkYjNum() {
        return fxCkYjNum;
    }

    public void setFxCkYjNum(Long fxCkYjNum) {
        this.fxCkYjNum = fxCkYjNum;
    }

    public Long getFxGhYjNum() {
        return fxGhYjNum;
    }

    public void setFxGhYjNum(Long fxGhYjNum) {
        this.fxGhYjNum = fxGhYjNum;
    }

    public Long getFxYwyYjNum() {
        return fxYwyYjNum;
    }

    public void setFxYwyYjNum(Long fxYwyYjNum) {
        this.fxYwyYjNum = fxYwyYjNum;
    }

    public Long getZhSxXmNum() {
        return zhSxXmNum;
    }

    public void setZhSxXmNum(Long zhSxXmNum) {
        this.zhSxXmNum = zhSxXmNum;
    }

    public Long getGxSxFaNum() {
        return gxSxFaNum;
    }

    public void setGxSxFaNum(Long gxSxFaNum) {
        this.gxSxFaNum = gxSxFaNum;
    }

    public Long getQyHxBgNum() {
        return qyHxBgNum;
    }

    public void setQyHxBgNum(Long qyHxBgNum) {
        this.qyHxBgNum = qyHxBgNum;
    }
}
