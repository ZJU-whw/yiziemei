package com.tl.bjts.swgl.dzba.model.vo.inspect;


/**
 * @描述: 核查单证类型树节点
 * @作者: likun
 * @时间: 2021/5/10 14:09
 */
public class InspectTreeNodeVO {
    private String name; //名称
    private String value; //代码
    private String needFlag; // 是否必要(0:必备  1:市县区必备 2:非必备)

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getNeedFlag() {
        return needFlag;
    }

    public void setNeedFlag(String needFlag) {
        this.needFlag = needFlag;
    }
}
