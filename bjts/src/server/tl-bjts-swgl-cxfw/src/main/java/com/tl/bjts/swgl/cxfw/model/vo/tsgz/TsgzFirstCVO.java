package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author whg
 * @create 2023/6/8 10:41
 * @description：
 */
public class TsgzFirstCVO {

    /**
     * 备案户数
     */
    private Integer bahs = 0;

    /**
     * 申报户数
     */
    private Integer sbhs = 0;

    /**
     * 退免税额
     */
    private BigDecimal tmse = BigDecimal.ZERO;

    /**
     * 计划剩余数
     */
    private BigDecimal jhsys = BigDecimal.ZERO;

    /**
     * 下属税局信息集合
     */
    private List<TsgzFirstCInfo> infoList;

    public BigDecimal getJhsys() {
        return this.jhsys;

    }

    public void setJhsys(BigDecimal jhsys) {
        this.jhsys = jhsys;
    }

    public Integer getBahs() {
        return bahs;
    }

    public void setBahs(Integer bahs) {
        this.bahs = bahs;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }

    public List<TsgzFirstCInfo> getInfoList() {
        return infoList;
    }

    public void setInfoList(List<TsgzFirstCInfo> infoList) {
        this.infoList = infoList;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }
}
