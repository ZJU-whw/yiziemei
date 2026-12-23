package com.tl.bjts.swgl.dzba.model.bo;

import java.util.List;

/**
 * @author : likun
 * @description : 拷贝自tl-common-ext（2.2.0-SANPSHOT）中的SqlParam
 * @date : 2026/5/7 17:11
 */
public class SqlParam {
    private String key;
    private String relator;
    private String value;
    private String type;
    private String format;
    private List<String> values;

    public SqlParam() {
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getRelator() {
        return this.relator;
    }

    public void setRelator(String relator) {
        this.relator = relator;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getFormat() {
        return this.format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public List<String> getValues() {
        return this.values;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String toString() {
        return "SqlParam{key='" + this.key + '\'' + ", relator='" + this.relator + '\'' + ", value='" + this.value + '\'' + ", type='" + this.type + '\'' + ", format='" + this.format + '\'' + ", values=" + this.values + '}';
    }
}
