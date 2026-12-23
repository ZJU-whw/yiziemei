package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author whg
 * @create 2023/6/8 9:27
 * @description：
 */
public class TsgzFirstBVO {

    /**
     * 平均办理天数
     */
    private BigDecimal allDay;

    /**
     * 一、二类平均办理天数
     */
    private BigDecimal abDay;

    /**
     * 新办类平均天数
     */
    private BigDecimal xblDay;

    /**
     * 即将逾期业务
     */
    private Integer jjyqYw;

    /**
     * 即将逾期函调
     */
    private Integer jjyqHd;

    /**
     * 税务，即将逾期业务信息
     */
    private List<TsgzFirstBSw> swYwList;

    /**
     * 税务，即将逾期函调信息
     */
    private List<TsgzFirstBSw> swHdList;

    /**
     * 企业，即将逾期业务信息
     */
    private List<TsgzFirstBQy> qyYwList;

    /**
     * 企业，即将逾期函调信息
     */
    private List<TsgzFirstBQy> qyHdList;

    public BigDecimal getXblDay() {
        return this.xblDay;

    }

    public void setXblDay(BigDecimal xblDay) {
        this.xblDay = xblDay;
    }

    public BigDecimal getAllDay() {
        return allDay;
    }

    public void setAllDay(BigDecimal allDay) {
        this.allDay = allDay;
    }

    public BigDecimal getAbDay() {
        return abDay;
    }

    public void setAbDay(BigDecimal abDay) {
        this.abDay = abDay;
    }

    public Integer getJjyqYw() {
        return jjyqYw;
    }

    public void setJjyqYw(Integer jjyqYw) {
        this.jjyqYw = jjyqYw;
    }

    public Integer getJjyqHd() {
        return jjyqHd;
    }

    public void setJjyqHd(Integer jjyqHd) {
        this.jjyqHd = jjyqHd;
    }

    public List<TsgzFirstBSw> getSwYwList() {
        return swYwList;
    }

    public void setSwYwList(List<TsgzFirstBSw> swYwList) {
        this.swYwList = swYwList;
    }

    public List<TsgzFirstBSw> getSwHdList() {
        return swHdList;
    }

    public void setSwHdList(List<TsgzFirstBSw> swHdList) {
        this.swHdList = swHdList;
    }

    public List<TsgzFirstBQy> getQyYwList() {
        return qyYwList;
    }

    public void setQyYwList(List<TsgzFirstBQy> qyYwList) {
        this.qyYwList = qyYwList;
    }

    public List<TsgzFirstBQy> getQyHdList() {
        return qyHdList;
    }

    public void setQyHdList(List<TsgzFirstBQy> qyHdList) {
        this.qyHdList = qyHdList;
    }
}
