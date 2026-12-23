package com.tl.bjts.fetch.data.model.vo.fwzx;

import java.util.List;

/**
 * @描述: 智能退税-申报信息审批结束vo
 *  包含审批通知单、申报明细数据
 * @作者: likun
 * @时间: 2022/6/22 13:41
 */
public class ZntsSbxxSpjsVO {
    // 审批通知单
    private ZntsSptzdVO sptzd;
    // 申报明细列表
    private List<ZntsMxbVO> mxbs;

    public ZntsSptzdVO getSptzd() {
        return sptzd;
    }

    public void setSptzd(ZntsSptzdVO sptzd) {
        this.sptzd = sptzd;
    }

    public List<ZntsMxbVO> getMxbs() {
        return mxbs;
    }

    public void setMxbs(List<ZntsMxbVO> mxbs) {
        this.mxbs = mxbs;
    }
}
