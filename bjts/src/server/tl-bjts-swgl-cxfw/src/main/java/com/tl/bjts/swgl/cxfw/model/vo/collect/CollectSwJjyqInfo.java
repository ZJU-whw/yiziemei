package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/6 16:49
 * @description：即将逾期业务(税局)/即将逾期函调(税局)
 */
public class CollectSwJjyqInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;

    /**
     * 即将逾期数量
     */
    @ExcelSetting(colTitleName = "即将逾期数量")
    private Integer jjyqnum;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public Integer getJjyqnum() {
        return jjyqnum;
    }

    public void setJjyqnum(Integer jjyqnum) {
        this.jjyqnum = jjyqnum;
    }
}
