package com.tl.bjts.swgl.dzba.model.domain.inspect;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 抽取的年度单证核查业务数据对象
 * @作者: likun
 * @时间: 2022/2/17 18:52
 */
public class InspectBusinessCollect {
    private String sbywzl; // 申报业务种类
    private String sbnypc; // 申报年月批次
    private Date sbrq; // 申报日期
    private String entryId; // 报关单号
    private String ywlxCode; // 业务种类代码
    private BigDecimal je; // 出口销售额-FOB价(美元)
    private BigDecimal se; // 申报退免税额

    private String spdm; // 商品代码
    private String mygdqsz; // 贸易国及地区

    private Integer RN1; // 以18位报关单分组，然后以出口明细申报序号、进货明细申报序号排序
    private Integer RN2; // 以21位报关单分组，然后以出口明细申报序号排序

    private String range; // 校正后的核查类型范围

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

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public BigDecimal getJe() {
        return je;
    }

    public void setJe(BigDecimal je) {
        this.je = je;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getMygdqsz() {
        return mygdqsz;
    }

    public void setMygdqsz(String mygdqsz) {
        this.mygdqsz = mygdqsz;
    }

    public Integer getRN1() {
        return RN1;
    }

    public void setRN1(Integer RN1) {
        this.RN1 = RN1;
    }

    public Integer getRN2() {
        return RN2;
    }

    public void setRN2(Integer RN2) {
        this.RN2 = RN2;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }
}
