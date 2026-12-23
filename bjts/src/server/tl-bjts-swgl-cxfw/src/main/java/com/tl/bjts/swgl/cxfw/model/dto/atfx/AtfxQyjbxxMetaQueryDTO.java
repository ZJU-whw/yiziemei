package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-元数据查询dto
 * @date : 2025/10/29 16:53
 */
public class AtfxQyjbxxMetaQueryDTO extends UuidDTO {

    /**
     * 是否查询属性变更数量；
     */
    private String selAttrCount;


    public String getSelAttrCount() {
        return selAttrCount;
    }

    public void setSelAttrCount(String selAttrCount) {
        this.selAttrCount = selAttrCount;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxMetaQueryDTO{" +
                "selAttrCount='" + selAttrCount + '\'' +
                "} " + super.toString();
    }
}
