package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-占比数据基础vo
 * @date : 2025/11/3 15:43
 */
public class AtfxJyqkZbBaseVO {

    public AtfxJyqkZbBaseVO() {
    }

    public AtfxJyqkZbBaseVO(String tjz, BigDecimal tjjg) {
        this.tjz = tjz;
        this.tjjg = tjjg;
    }

    /**
     * 统计值
     */
    private String tjz;

    /**
     * 统计结果
     */
    private BigDecimal tjjg;


    public String getTjz() {
        return tjz;
    }

    public void setTjz(String tjz) {
        this.tjz = tjz;
    }

    public BigDecimal getTjjg() {
        return tjjg;
    }

    public void setTjjg(BigDecimal tjjg) {
        this.tjjg = tjjg;
    }


    @Override
    public String toString() {
        return "AtfxJyqkZbBaseVO{" +
                "tjz='" + tjz + '\'' +
                ", tjjg=" + tjjg +
                '}';
    }
}
