package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：各场景记录数出参对象（BA_LIST 的 tjInfo、BA_COUNT 的出参）
 * 说明：字段名即序列化后的 JSON 键名，均为小写
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaCountVO {

    /** 未备案数 */
    private Integer wbba;
    /** 待备任务数 */
    private Integer dbrw;
    /** 待确认数 */
    private Integer dbqr;
    /** 已备案数 */
    private Integer yba;
    /** 回退申请数 */
    private Integer htsq;
    /** 全部备案数 */
    private Integer all;

    public Integer getWbba() {
        return this.wbba;

    }

    public void setWbba(Integer wbba) {
        this.wbba = wbba;
    }

    public Integer getDbrw() {
        return this.dbrw;

    }

    public void setDbrw(Integer dbrw) {
        this.dbrw = dbrw;
    }

    public Integer getDbqr() {
        return this.dbqr;

    }

    public void setDbqr(Integer dbqr) {
        this.dbqr = dbqr;
    }

    public Integer getYba() {
        return this.yba;

    }

    public void setYba(Integer yba) {
        this.yba = yba;
    }

    public Integer getHtsq() {
        return this.htsq;

    }

    public void setHtsq(Integer htsq) {
        this.htsq = htsq;
    }

    public Integer getAll() {
        return this.all;

    }

    public void setAll(Integer all) {
        this.all = all;
    }
}
