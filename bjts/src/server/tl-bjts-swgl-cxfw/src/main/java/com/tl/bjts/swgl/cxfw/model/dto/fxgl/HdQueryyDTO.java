package com.tl.bjts.swgl.cxfw.model.dto.fxgl;

import com.tl.common.ext.model.BaseListDTO;


/**
 * @description 函调统计查询参数对象
 * @author: Mamf
 * @date: 2024/7/16 15:33
 */
public class HdQueryyDTO extends BaseListDTO{

    private String qxdm;

    private String swjgdm;

    private String rqlx; //日期类型

    private String startDate;

    private String endDate;

    private String selectType;

    public String getSelectType() {
        return this.selectType;

    }

    public void setSelectType(String selectType) {
        this.selectType = selectType;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getStartDate() {
        return this.startDate;

    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return this.endDate;

    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getRqlx() {
        return this.rqlx;

    }

    public void setRqlx(String rqlx) {
        this.rqlx = rqlx;
    }
}
