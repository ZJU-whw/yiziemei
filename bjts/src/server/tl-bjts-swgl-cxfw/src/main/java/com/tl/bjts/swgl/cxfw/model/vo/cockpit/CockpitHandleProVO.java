package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2022/12/16 15:07
 * @description：
 */
public class CockpitHandleProVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关简称
     */
    private String swjgJc;

    /**
     * 地区
     */
    private String area;

    /**
     * 任务笔数
     */
    private String taskNum;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgJc() {
        return swjgJc;
    }

    public void setSwjgJc(String swjgJc) {
        this.swjgJc = swjgJc;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTaskNum() {
        return taskNum;
    }

    public void setTaskNum(String taskNum) {
        this.taskNum = taskNum;
    }
}
