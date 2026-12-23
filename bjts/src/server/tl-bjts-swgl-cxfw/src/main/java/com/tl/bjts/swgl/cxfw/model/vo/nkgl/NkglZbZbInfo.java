package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import java.util.Objects;

/**
 * @Author whg
 * @create 2024/4/12 17:05
 * @description：
 */
public class NkglZbZbInfo {

    public NkglZbZbInfo(String zbbh, String zbmc, Integer number) {
        this.zbbh = zbbh;
        this.zbmc = zbmc;
        this.number = number;
    }

    /**
     * 指标编号
     */
    private String zbbh;

    /**
     * 指标名称
     */
    private String zbmc;

    /**
     * 数量
     */
    private Integer number = 0;

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public String getZbmc() {
        return zbmc;
    }

    public void setZbmc(String zbmc) {
        this.zbmc = zbmc;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

}
