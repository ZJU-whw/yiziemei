package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 10:11
 * @description：
 */
public class CollectSszjInfo {

    /**
     * 业务类型：1-风险出口、2-风险供货、3-指标筛选、4-画像报告
     */
    @ExcelSetting(colTitleName = "业务类型",isFirst = true)
    private String ywlx;

    /**
     * 数量
     */
    @ExcelSetting(colTitleName = "数量")
    private Integer num;

    public String getYwlx() {
        return ywlx;
    }

    public void setYwlx(String ywlx) {
        this.ywlx = ywlx;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }
}
