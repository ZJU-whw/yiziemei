package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2023/6/7 10:22
 * @description：
 */
public class CollectDHdInfo {

    @ExcelSetting(colTitleName = "发函数量",isFirst = true)
    private Integer fahsl;

    /**
     * 正常业务
     */
    @ExcelSetting(colTitleName = "正常回函")
    private Integer zcywnum;
    /**
     * 异常业务
     */
    @ExcelSetting(colTitleName = "异常回函")
    private Integer ycywnum;
    /**
     * 尚未复函
     */
    @ExcelSetting(colTitleName = "尚未回函")
    private Integer swfhnum;
    /**
     * 其他
     */
    @ExcelSetting(colTitleName = "其他回函")
    private Integer othernum;

    public Integer getFahsl() {
        return this.fahsl;

    }

    public void setFahsl(Integer fahsl) {
        this.fahsl = fahsl;
    }

    public Integer getZcywnum() {
        return zcywnum;
    }

    public void setZcywnum(Integer zcywnum) {
        this.zcywnum = zcywnum;
    }

    public Integer getYcywnum() {
        return ycywnum;
    }

    public void setYcywnum(Integer ycywnum) {
        this.ycywnum = ycywnum;
    }

    public Integer getSwfhnum() {
        return swfhnum;
    }

    public void setSwfhnum(Integer swfhnum) {
        this.swfhnum = swfhnum;
    }

    public Integer getOthernum() {
        return othernum;
    }

    public void setOthernum(Integer othernum) {
        this.othernum = othernum;
    }
}
