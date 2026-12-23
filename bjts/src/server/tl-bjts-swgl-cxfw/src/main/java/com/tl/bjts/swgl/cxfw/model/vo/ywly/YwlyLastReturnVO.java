package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：最近一次回退出参对象（BA_DETAIL 的 lastReturn）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyLastReturnVO {

    /** 回退原因 */
    private String htyy;

    /** 回退时间 */
    private String htSj;

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    public String getHtSj() {
        return htSj;
    }

    public void setHtSj(String htSj) {
        this.htSj = htSj;
    }

    @Override
    public String toString() {
        return "YwlyLastReturnVO{" +
                "htyy='" + htyy + '\'' +
                ", htSj='" + htSj + '\'' +
                '}';
    }
}
