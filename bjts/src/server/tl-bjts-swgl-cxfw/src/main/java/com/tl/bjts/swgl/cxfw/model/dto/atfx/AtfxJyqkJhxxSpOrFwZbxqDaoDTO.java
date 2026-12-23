package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-进货信息-查询商品/服务占比详情sql查询dto
 * @date : 2025/11/3 16:46
 */
public class AtfxJyqkJhxxSpOrFwZbxqDaoDTO extends AtfxJyqkBaseDTO {

    /**
     * 商品和服务税收分类合并编码 开头
     */
    private String bmStart;

    /**
     * 商品和服务税收分类合并编码 开头
     */
    private String gyssbh;


    public String getBmStart() {
        return bmStart;
    }

    public void setBmStart(String bmStart) {
        this.bmStart = bmStart;
    }

    public String getGyssbh() {
        return gyssbh;
    }

    public void setGyssbh(String gyssbh) {
        this.gyssbh = gyssbh;
    }


    @Override
    public String toString() {
        return "AtfxJyqkJhxxSpOrFwZbxqDaoDTO{" +
                "bmStart='" + bmStart + '\'' +
                ", gyssbh='" + gyssbh + '\'' +
                "} " + super.toString();
    }
}
