package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.IsNumber;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @描述: 超期即将超期办理业务数据传输对象
 * @作者: likun
 * @时间: 2021/9/3 13:40
 */
public class ExceedDTO extends BaseListDTO {
    private String swjgdm;
    private String gllb;
    private String qybs;
   //@NotEmpty(msg = "超期类型不能为空")
    private String exceedType;
    //@IsNumber(msg = "输入的天数必须为数字")
    //@NotNull(msg = "请输入天数")
    private Integer exceedDays;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getExceedType() {
        return exceedType;
    }

    public void setExceedType(String exceedType) {
        this.exceedType = exceedType;
    }

    public Integer getExceedDays() {
        return exceedDays;
    }

    public void setExceedDays(Integer exceedDays) {
        this.exceedDays = exceedDays;
    }
}

