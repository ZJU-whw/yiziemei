package com.tl.bjts.swgl.dzba.model.dto.tseyc;

/**
 * @Author whg
 * @create 2024/5/10 14:26
 * @description：
 */
public class QuerySbTseDTO {

    /**
     * 统计年度
     */
    private String tjnd;

    /**
     * 统计月份
     */
    private String tjyf;

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }
}
