package com.tl.bjts.swgl.dzba.model.dto.inspect.back;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 查询核查任务退回记录请求对象
 * @作者: likun
 * @时间: 2022/12/14 15:22
 */
public class QueryInsepctBackDTO {
    /**
     *  核查类型（日常审单:1 年度核查:2）
     */
    @NotEmpty(msg = "核查类型不能为空")
    private String hclx;
    /**
     *  核查序号
     */
    @NotEmpty(msg = "核查序号不能为空")
    private Long inspectNo;

    public String getHclx() {
        return hclx;
    }

    public void setHclx(String hclx) {
        this.hclx = hclx;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    @Override
    public String toString() {
        return "QueryInsepctBackDTO{" +
                "hclx='" + hclx + '\'' +
                ", inspectNo=" + inspectNo +
                '}';
    }
}
