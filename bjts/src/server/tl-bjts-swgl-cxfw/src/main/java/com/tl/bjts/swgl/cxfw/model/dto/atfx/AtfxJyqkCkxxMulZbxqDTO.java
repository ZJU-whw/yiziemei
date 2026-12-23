package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;


/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口信息-多分类占比详情查询dto
 * @date : 2025/11/4 16:17
 */
public class AtfxJyqkCkxxMulZbxqDTO extends AtfxJyqkXqBaseListDTO {

    /**
     * 类型(myg,mdg,ckka,jgfs,cjfs,ysfs)
     */
    @NotEmpty(msg = "类型参数不能为空")
    @RegexCheck(pattern = "^(myg)|(mdg)|(hyd)|(ckka)|(jgfs)|(cjfs)|(ysfs)$", msg = "类型参数错误")
    private String type;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    @Override
    public String toString() {
        return "AtfxJyqkCkxxMulZbxqDTO{" +
                "type='" + type + '\'' +
                "} " + super.toString();
    }
}
