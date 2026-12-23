package com.tl.bjts.swgl.cxfw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

/**
 * 描述:街道乡镇节点对象
 * 作者 likun
 * 时间 2020-06-10 12:33
 */
public class StreetTreeNode {
    private String id;
    private String text;
    @JsonIgnore
    private String sjDm; //上级代码
    private List<StreetTreeNode> item = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<StreetTreeNode> getItem() {
        return item;
    }

    public void setItem(List<StreetTreeNode> item) {
        this.item = item;
    }

    public String getSjDm() {
        return sjDm;
    }

    public void setSjDm(String sjDm) {
        this.sjDm = sjDm;
    }
}
