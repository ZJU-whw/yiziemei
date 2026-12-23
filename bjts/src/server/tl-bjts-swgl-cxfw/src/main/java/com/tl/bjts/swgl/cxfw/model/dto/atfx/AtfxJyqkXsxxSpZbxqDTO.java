package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-销售信息-商品占比详情
 * @date : 2025/11/3 15:15
 */
public class AtfxJyqkXsxxSpZbxqDTO extends AtfxJyqkXqBaseListDTO {

    /**
     * 客户名称
     */
    private String khmc;


    public String getKhmc() {
        return khmc;
    }

    public void setKhmc(String khmc) {
        this.khmc = khmc;
    }


    @Override
    public String toString() {
        return "AtfxJyqkXsxxSpZbxqDTO{" +
                "khmc='" + khmc + '\'' +
                "} " + super.toString();
    }
}
