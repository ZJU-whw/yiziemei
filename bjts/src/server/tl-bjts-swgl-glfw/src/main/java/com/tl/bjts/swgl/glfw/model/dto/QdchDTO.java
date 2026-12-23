package com.tl.bjts.swgl.glfw.model.dto;

import java.util.List;

/**
 * @描述: 清单撤回的dto
 * @作者: likun
 * @时间: 2021/1/20 14:40
 */
public class QdchDTO {
    private List<String> noArr;
    private List<String> qdnoArr;

    public List<String> getNoArr() {
        return noArr;
    }

    public void setNoArr(List<String> noArr) {
        this.noArr = noArr;
    }

    public List<String> getQdnoArr() {
        return qdnoArr;
    }

    public void setQdnoArr(List<String> qdnoArr) {
        this.qdnoArr = qdnoArr;
    }
}
