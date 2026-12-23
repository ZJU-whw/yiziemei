package com.tl.bjts.swgl.dzba.model.vo.tsgz;

/**
 * @描述: 本年累计新增、变更、注销的企业信息
 * @作者: likun
 * @时间: 2021/7/12 16:31
 */
public class QtBaxx {
    private Long cntAdd; //新增
    private Long cntModify; //变更
    private Long cntDel;//注销

    public Long getCntAdd() {
        return cntAdd;
    }

    public void setCntAdd(Long cntAdd) {
        this.cntAdd = cntAdd;
    }

    public Long getCntModify() {
        return cntModify;
    }

    public void setCntModify(Long cntModify) {
        this.cntModify = cntModify;
    }

    public Long getCntDel() {
        return cntDel;
    }

    public void setCntDel(Long cntDel) {
        this.cntDel = cntDel;
    }
}
