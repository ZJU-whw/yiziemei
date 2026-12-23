package com.tl.bjts.fetch.data.model.dto;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-07-22
 * 描述：     获取审批通知单请求类
 */
public class SptzdDTO {

    private Long sbid;

    private String lcslid;
    /**
     * ywlx value 0  表示清理标记不为Y
     *      value 1  清理标记为Y
     */
    private String ywlx;

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getYwlx() {
        return ywlx;
    }

    public void setYwlx(String ywlx) {
        this.ywlx = ywlx;
    }
}
