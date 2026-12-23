package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-基本查询条件(sql层)
 * @date : 2025/10/31 10:45
 */
public class AtfxJyqkBaseDTO {

    /**
     * 年月起
     */
    private String nyStart;

    /**
     * 年月止
     */
    private String nyEnd;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 关键字list，用于处理计算同比等
     */
    private List<String> gjzList;


    public String getNyStart() {
        return nyStart;
    }

    public void setNyStart(String nyStart) {
        this.nyStart = nyStart;
    }

    public String getNyEnd() {
        return nyEnd;
    }

    public void setNyEnd(String nyEnd) {
        this.nyEnd = nyEnd;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public List<String> getGjzList() {
        return gjzList;
    }

    public void setGjzList(List<String> gjzList) {
        this.gjzList = gjzList;
    }

    @Override
    public String toString() {
        return "AtfxJyqkBaseDTO{" +
                "nyStart='" + nyStart + '\'' +
                ", nyEnd='" + nyEnd + '\'' +
                ", djxh='" + djxh + '\'' +
                ", gjzList='" + gjzList + '\'' +
                '}';
    }
}
