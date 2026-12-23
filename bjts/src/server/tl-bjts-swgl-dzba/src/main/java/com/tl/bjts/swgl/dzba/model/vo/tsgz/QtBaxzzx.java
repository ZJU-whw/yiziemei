package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @描述: 出口退税-近6个月退税变动趋势表
 * @作者: likun
 * @时间: 2021/6/30 15:53
 */
public class QtBaxzzx {
    /**
     * 以下用于接口返回
     */
    private Integer xh; //序号，代表月份
    private String ny; //年月
    private Integer cntAdd; //新增户数
    private Integer cntDel; //注销户数

    /**
     * 以下用于查询数据库中返回
     */
    @JsonIgnore
    private Integer cnt;

    public Integer getXh() {
        return xh;
    }

    public void setXh(Integer xh) {
        this.xh = xh;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public Integer getCntAdd() {
        return cntAdd;
    }

    public void setCntAdd(Integer cntAdd) {
        this.cntAdd = cntAdd;
    }

    public Integer getCntDel() {
        return cntDel;
    }

    public void setCntDel(Integer cntDel) {
        this.cntDel = cntDel;
    }

    public Integer getCnt() {
        return cnt;
    }

    public void setCnt(Integer cnt) {
        this.cnt = cnt;
    }
}
