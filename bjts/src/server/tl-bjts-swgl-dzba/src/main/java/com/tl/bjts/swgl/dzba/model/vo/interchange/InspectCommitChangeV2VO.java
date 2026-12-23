package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @author : likun
 * @description :
 * @date : 2025/6/18 11:23
 */
public class InspectCommitChangeV2VO {
    private String nsrsbh;
    /**
     * 上报类型（单证备案1.0时可以没有该参数， 日常审单核查传值daily,年度单证核查传值year）
     */
    private String type;
    // 核查业务序号 当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号。备案1.0的模式保持不变
    private Long inspectNo;
    private List<InspectCommitChangeVO.CommitChangeVO> dzmx;
    private String first;//是否是首次成功处理
    private WlxxVO wlxx;

    public WlxxVO getWlxx() {
        return this.wlxx;

    }

    public void setWlxx(WlxxVO wlxx) {
        this.wlxx = wlxx;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public List<InspectCommitChangeVO.CommitChangeVO> getDzmx() {
        return dzmx;
    }

    public void setDzmx(List<InspectCommitChangeVO.CommitChangeVO> dzmx) {
        this.dzmx = dzmx;
    }

    public String getFirst() {
        return first;
    }

    public void setFirst(String first) {
        this.first = first;
    }
}
