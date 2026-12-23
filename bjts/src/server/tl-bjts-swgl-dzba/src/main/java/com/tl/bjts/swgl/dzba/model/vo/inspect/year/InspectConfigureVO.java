package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

/**
 * @描述: 年度单证核查参数配置对象
 * @作者: likun
 * @时间: 2022/3/1 10:10
 */
public class InspectConfigureVO {
    private Long id;
    private String configType;
    private String configTypeName;
    private Object configValue;
    private Object configExtend;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getConfigType() {
        return configType;
    }

    public void setConfigType(String configType) {
        this.configType = configType;
    }

    public String getConfigTypeName() {
        return configTypeName;
    }

    public void setConfigTypeName(String configTypeName) {
        this.configTypeName = configTypeName;
    }

    public Object getConfigValue() {
        return configValue;
    }

    public void setConfigValue(Object configValue) {
        this.configValue = configValue;
    }

    public Object getConfigExtend() {
        return configExtend;
    }

    public void setConfigExtend(Object configExtend) {
        this.configExtend = configExtend;
    }
}
