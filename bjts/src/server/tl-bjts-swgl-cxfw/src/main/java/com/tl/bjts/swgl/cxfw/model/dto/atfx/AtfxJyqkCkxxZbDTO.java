package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口信息-分类占比查询dto
 * @date : 2025/11/4 16:17
 */
public class AtfxJyqkCkxxZbDTO extends AtfxJyqkXqBaseDTO {

    /**
     * 类型集合(myg,mdg,ckka,jgfs,cjfs,ysfs,cksp,ckkh)
     */
    @NotEmpty(msg = "类型参数不能为空")
    private List<String> typeList;


    public List<String> getTypeList() {
        return typeList;
    }

    public void setTypeList(List<String> typeList) {
        this.typeList = typeList;
    }


    @Override
    public String toString() {
        return "AtfxJyqkCkxxZbDTO{" +
                "typeList=" + typeList +
                "} " + super.toString();
    }
}
