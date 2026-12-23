package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-进货信息-供应商占比详情sql查询dto
 * @date : 2025/11/3 16:46
 */
public class AtfxJyqkJhxxGysZbxqDaoDTO extends AtfxJyqkBaseDTO {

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
        return "AtfxJyqkJhxxGysZbxqDaoDTO{" +
                "sphfwssflhbbm='" + sphfwssflhbbm + '\'' +
                "} " + super.toString();
    }
}
