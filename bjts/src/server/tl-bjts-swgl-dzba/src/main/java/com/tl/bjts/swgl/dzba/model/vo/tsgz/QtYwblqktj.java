package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @描述: 出口退税-业务办理情况列表
 * @作者: likun
 * @时间: 2021/6/30 14:43
 */
public class QtYwblqktj {
    /**
     * 以下用于接口返回
     */
    private String sbzlDm; //业务种类代码
    private Integer cntSbDy; //当月申报笔数
    private Integer cntBlDy; //当月办理笔数
    private Integer cntSblj; //累计申报笔数
    private Integer cntBllj; //累计办理笔数

    /**
     * 以下用于查询数据库中返回
     */
    @JsonIgnore
    private Integer cntSb;
    @JsonIgnore
    private Integer cntBl;

    public String getSbzlDm() {
        return sbzlDm;
    }

    public void setSbzlDm(String sbzlDm) {
        this.sbzlDm = sbzlDm;
    }

    public Integer getCntSbDy() {
        return cntSbDy;
    }

    public void setCntSbDy(Integer cntSbDy) {
        this.cntSbDy = cntSbDy;
    }

    public Integer getCntBlDy() {
        return cntBlDy;
    }

    public void setCntBlDy(Integer cntBlDy) {
        this.cntBlDy = cntBlDy;
    }

    public Integer getCntSblj() {
        return cntSblj;
    }

    public void setCntSblj(Integer cntSblj) {
        this.cntSblj = cntSblj;
    }

    public Integer getCntBllj() {
        return cntBllj;
    }

    public void setCntBllj(Integer cntBllj) {
        this.cntBllj = cntBllj;
    }

    public Integer getCntSb() {
        return cntSb;
    }

    public void setCntSb(Integer cntSb) {
        this.cntSb = cntSb;
    }

    public Integer getCntBl() {
        return cntBl;
    }

    public void setCntBl(Integer cntBl) {
        this.cntBl = cntBl;
    }
}
