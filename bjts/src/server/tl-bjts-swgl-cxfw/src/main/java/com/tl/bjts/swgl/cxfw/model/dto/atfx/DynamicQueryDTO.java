package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @description 查询数据对象
 * @author: Mamf
 * @date: 2025/11/5 12:38
 */
public class DynamicQueryDTO extends BaseListDTO {

    private String djxh;

    private String tableName;

    /**
     * 企业类型码（query/tables 菜单过滤用）：1=生产，2=外贸，空=不过滤
     */
    private String qylx;

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getTableName() {
        return this.tableName;

    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }
}
