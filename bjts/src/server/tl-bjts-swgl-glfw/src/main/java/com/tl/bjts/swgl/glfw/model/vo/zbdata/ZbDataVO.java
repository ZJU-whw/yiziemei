package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 数据标识
     */
    private String dataId;

    /**
     * 数据名称
     */
    private String dataName;

    /**
     * 报告期值
     */
    private Object bgqValue;

    /**
     * 基期值
     */
    private Object jqValue;

    public String getDataId() {
        return dataId;
    }

    public void setDataId(String dataId) {
        this.dataId = dataId;
    }

    public String getDataName() {
        return dataName;
    }

    public void setDataName(String dataName) {
        this.dataName = dataName;
    }

    public Object getBgqValue() {
        return bgqValue;
    }

    public void setBgqValue(Object bgqValue) {
        this.bgqValue = bgqValue;
    }

    public Object getJqValue() {
        return jqValue;
    }

    public void setJqValue(Object jqValue) {
        this.jqValue = jqValue;
    }
}
