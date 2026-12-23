package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-销售信息-商品占比详情sql查询dto
 * @date : 2025/11/3 16:46
 */
public class AtfxJyqkXsxxSpZbxqDaoDTO extends AtfxJyqkBaseDTO {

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
        return "AtfxJyqkXsxxSpZbxqDaoDTO{" +
                "khmc='" + khmc + '\'' +
                "} " + super.toString();
    }
}
