package com.tl.bjts.swgl.cxfw.model.dto.atfx;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口信息-多种类通用占比详情sql查询dto
 * @date : 2025/11/4 16:41
 */
public class AtfxJyqkCkxxMulZbxqDaoDTO extends AtfxJyqkBaseDTO {

    /**
     * 数据库字段名-编码列
     */
    private String bmCol;

    /**
     * 数据库字段名-名称列
     */
    private String mcCol;

    /**
     * 数据库字段名-表名
     */
    private String mulTable;


    public String getBmCol() {
        return bmCol;
    }

    public void setBmCol(String bmCol) {
        this.bmCol = bmCol;
    }

    public String getMcCol() {
        return mcCol;
    }

    public void setMcCol(String mcCol) {
        this.mcCol = mcCol;
    }

    public String getMulTable() {
        return mulTable;
    }

    public void setMulTable(String mulTable) {
        this.mulTable = mulTable;
    }


    @Override
    public String toString() {
        return "AtfxJyqkCkxxMulZbxqDaoDTO{" +
                "bmCol='" + bmCol + '\'' +
                ", mcCol='" + mcCol + '\'' +
                ", mulTable='" + mulTable + '\'' +
                "} " + super.toString();
    }


}
