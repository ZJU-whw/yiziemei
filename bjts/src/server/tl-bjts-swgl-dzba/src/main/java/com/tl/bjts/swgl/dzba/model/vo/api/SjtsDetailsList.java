package com.tl.bjts.swgl.dzba.model.vo.api;

import java.math.BigDecimal;
import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：
 */
public class SjtsDetailsList {

    private String thsbh;   // 退还书编号
    private String thskjrq; // 退还开具日期
    private BigDecimal ztse;    // 退税总额

    private List<SjtsDetailsChildList>  sbstlist; //子数组

    public String getThsbh() {
        return thsbh;
    }

    public void setThsbh(String thsbh) {
        this.thsbh = thsbh;
    }

    public String getThskjrq() {
        return thskjrq;
    }

    public void setThskjrq(String thskjrq) {
        this.thskjrq = thskjrq;
    }

    public BigDecimal getZtse() {
        return ztse;
    }

    public void setZtse(BigDecimal ztse) {
        this.ztse = ztse;
    }

    public List<SjtsDetailsChildList> getSbstlist() {
        return sbstlist;
    }

    public void setSbstlist(List<SjtsDetailsChildList> sbstlist) {
        this.sbstlist = sbstlist;
    }
}
