package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-趋势数据
 * @date : 2025/10/31 15:47
 */
public class AtfxJyqkGyxxQssjVO {

    /**
     * 年度
     */
    private String nd;

    /**
     * 季度
     */
    private String jd;

    /**
     * 年月
     */
    private String ny;

    /**
     * 统计结果
     */
    private BigDecimal tjjg;


    public String getNd() {
        return nd;
    }

    public void setNd(String nd) {
        this.nd = nd;
    }

    public String getJd() {
        return jd;
    }

    public void setJd(String jd) {
        this.jd = jd;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public BigDecimal getTjjg() {
        return tjjg;
    }

    public void setTjjg(BigDecimal tjjg) {
        this.tjjg = tjjg;
    }


    @Override
    public String toString() {
        return "AtfxJyqkGyxxQssjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", tjjg=" + tjjg +
                '}';
    }
}
