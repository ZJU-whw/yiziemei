package com.tl.bjts.fetch.data.model.vo.fwzx;

import java.util.Date;

/**
 * @描述: 报关单
 * @作者: likun
 * @时间: 2022/1/21 16:18
 */
public class BgdSimpleVO {
    // 出口日期
    private Date ckrq;
    // 数量 （tssbsl + tysl + dlsbsl）
    private Long sl;

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    public Long getSl() {
        return sl;
    }

    public void setSl(Long sl) {
        this.sl = sl;
    }
}
