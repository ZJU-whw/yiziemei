package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

/**
 * @描述: 审核人信息
 * @作者: likun
 * @时间: 2022/2/16 15:59
 */
public class InspectorVO {
    private String inspectorCode; // 审核人代码
    private String inspector; // 	审核人姓名

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getInspectorCode() {
        return inspectorCode;
    }

    public void setInspectorCode(String inspectorCode) {
        this.inspectorCode = inspectorCode;
    }

    @Override
    public String toString() {
        return "InspectorVO{" +
                "inspectorCode='" + inspectorCode + '\'' +
                ", inspector='" + inspector + '\'' +
                '}';
    }
}
