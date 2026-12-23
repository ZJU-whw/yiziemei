package com.tl.bjts.swgl.cxfw.model.dto.atfx;


import com.tl.common.ext.annotation.RegexCheck;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-进货信息-商品或服务占比详情
 * @date : 2025/11/3 15:15
 */
public class AtfxJyqkJhxxSpOrFwZbxqDTO extends AtfxJyqkXqBaseListDTO {

    /**
     * 类型(sp：商品，fw：服务)
     */
    @RegexCheck(pattern = "^(sp)|(fw)$", msg = "查询类型错误")
    private String type;

    /**
     * 供应商识别号
     */
    private String gyssbh;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getGyssbh() {
        return gyssbh;
    }

    public void setGyssbh(String gyssbh) {
        this.gyssbh = gyssbh;
    }

    @Override
    public String toString() {
        return "AtfxJyqkJhxxSpOrFwZbxqDTO{" +
                "type='" + type + '\'' +
                "gyssbh='" + gyssbh + '\'' +
                "} " + super.toString();
    }
}
