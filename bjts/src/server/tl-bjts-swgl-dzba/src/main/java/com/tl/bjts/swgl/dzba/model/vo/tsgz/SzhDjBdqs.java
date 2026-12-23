package com.tl.bjts.swgl.dzba.model.vo.tsgz;

/**
 * @描述: 数字化单证备案-登记户数变动趋势
 * @作者: likun
 * @时间: 2021/6/30 14:25
 */
public class SzhDjBdqs {
    private Integer xh; //序号
    private Integer djhs; //登记户数
    private Integer djhsLj;//登记户数累计
    private String ny;//年月

    public Integer getXh() {
        return xh;
    }

    public void setXh(Integer xh) {
        this.xh = xh;
    }

    public Integer getDjhs() {
        return djhs;
    }

    public void setDjhs(Integer djhs) {
        this.djhs = djhs;
    }

    public Integer getDjhsLj() {
        return djhsLj;
    }

    public void setDjhsLj(Integer djhsLj) {
        this.djhsLj = djhsLj;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }
}
