package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import javax.persistence.Column;
import javax.persistence.Id;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 单证核查(包括2.0版本的年度单证核查) 税务事项通知书记录
 * @作者: likun
 * @时间: 2022/2/23 17:02
 */
public class InspectNoticeDTO {
    private Long id;
    private BigDecimal inspectNo; // 年度单证核查项目序号
    private String swjgDm; // 税务机关代码
    private String wslx; //文书类型 1:单证核查(老版)  2:日常审单核查  3:年度单证核查
    private String nd; // 年度
    private String bh; // 编号
    private String zg; // 字轨

    private Date cjsj;
    private String cjr;
    private Date xdsj;
    private String xdr;

    private String wszgFull; //完整文号=“文书字轨[文书年度]文书编号号”

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(BigDecimal inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getWslx() {
        return wslx;
    }

    public void setWslx(String wslx) {
        this.wslx = wslx;
    }

    public String getNd() {
        return nd;
    }

    public void setNd(String nd) {
        this.nd = nd;
    }

    public String getBh() {
        return bh;
    }

    public void setBh(String bh) {
        this.bh = bh;
    }

    public String getZg() {
        return zg;
    }

    public void setZg(String zg) {
        this.zg = zg;
    }

    public String getWszgFull() {
        return wszgFull;
    }

    public void setWszgFull(String wszgFull) {
        this.wszgFull = wszgFull;
    }

    public Date getCjsj() {
        return cjsj;
    }

    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    public String getCjr() {
        return cjr;
    }

    public void setCjr(String cjr) {
        this.cjr = cjr;
    }

    public Date getXdsj() {
        return xdsj;
    }

    public void setXdsj(Date xdsj) {
        this.xdsj = xdsj;
    }

    public String getXdr() {
        return xdr;
    }

    public void setXdr(String xdr) {
        this.xdr = xdr;
    }
}
