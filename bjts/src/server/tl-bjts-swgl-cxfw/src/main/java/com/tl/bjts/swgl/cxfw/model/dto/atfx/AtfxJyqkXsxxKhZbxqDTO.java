package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-销售信息-客户占比详情
 * @date : 2025/11/3 15:15
 */
public class AtfxJyqkXsxxKhZbxqDTO extends AtfxJyqkXqBaseListDTO {

    /**
     * 商品和服务税收分类合并编码
     */
    private String sphfwssflhbbm;


    public String getSphfwssflhbbm() {
        return sphfwssflhbbm;
    }

    public void setSphfwssflhbbm(String sphfwssflhbbm) {
        this.sphfwssflhbbm = sphfwssflhbbm;
    }


    @Override
    public String toString() {
        return "AtfxJyqkXsxxKhZbxqDTO{" +
                "sphfwssflhbbm='" + sphfwssflhbbm + '\'' +
                "} " + super.toString();
    }
}
