package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 数据表配置列表查询入参
 */
public class TblListDTO extends BaseListDTO {

    /**
     * 数据源标识
     */
    private String dsId;

    /**
     * 数据表名
     */
    private String tablename;

    /**
     * 数据表中文名
     */
    private String tablecname;


    public String getDsId() {
        return dsId;
    }

    public void setDsId(String dsId) {
        this.dsId = dsId;
    }

    public String getTablename() {
        return tablename;
    }

    public void setTablename(String tablename) {
        this.tablename = tablename;
    }

    public String getTablecname() {
        return tablecname;
    }

    public void setTablecname(String tablecname) {
        this.tablecname = tablecname;
    }
}
