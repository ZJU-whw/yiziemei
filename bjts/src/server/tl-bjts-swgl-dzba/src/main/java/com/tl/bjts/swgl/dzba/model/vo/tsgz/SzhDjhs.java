package com.tl.bjts.swgl.dzba.model.vo.tsgz;

/**
 * @描述: 数字化单证备案-登记户数
 * @作者: likun
 * @时间: 2021/6/30 14:23
 */
public class SzhDjhs {
    private Integer djhsWm; //登记户数(外贸)
    private Integer djhsSc; //登记户数(生产)

    public Integer getDjhsWm() {
        return djhsWm;
    }

    public void setDjhsWm(Integer djhsWm) {
        this.djhsWm = djhsWm;
    }

    public Integer getDjhsSc() {
        return djhsSc;
    }

    public void setDjhsSc(Integer djhsSc) {
        this.djhsSc = djhsSc;
    }
}
