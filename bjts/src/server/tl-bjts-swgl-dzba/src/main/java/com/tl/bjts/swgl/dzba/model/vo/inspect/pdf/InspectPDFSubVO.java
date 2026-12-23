package com.tl.bjts.swgl.dzba.model.vo.inspect.pdf;

/**
 * @描述: 核查税务事项通知书出口货物报关单清单数据
 * @作者: likun
 * @时间: 2021/4/5 15:17
 */
public class InspectPDFSubVO {
    private String xh; //序号
    private String sbywzl; //申报业务种类
    private String sbnypc;//申报年月批次
    private String sbrq; //申报日期
    private String entryId; // 报关单号/代理证明号
    private String inspectType;//核查类型

    public String getXh() {
        return xh;
    }

    public void setXh(String xh) {
        this.xh = xh;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getSbrq() {
        return sbrq;
    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getInspectType() {
        return inspectType;
    }

    public void setInspectType(String inspectType) {
        this.inspectType = inspectType;
    }
}
