package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 年度单证核查-核查完成前置服务dto
 * @作者: likun
 * @时间: 2022/3/7 10:09
 */
public class ProjectExaminePreDTO {
    @NotEmpty(msg="项目序号集合不能为空")
    private String ids;
    private String preType;

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getPreType() {
        return preType;
    }

    public void setPreType(String preType) {
        this.preType = preType;
    }
}
