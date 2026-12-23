package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author : wgc
 * @description : 出口发票主要信息
 * @date : 2025/4/11 9:08
 */
public class CkfpxxVo {

    private String tableFlag;

    /**
     * 发票代码
     */
    private String fpdm;

    /**
     * 发票号码
     */
    private String fphm;

    /**
     * 开票日期
     */
    private Date kprq;

    /**
     * 合计金额
     */
    private BigDecimal hjje;

    /**
     * 合计税额
     */
    private BigDecimal hjse;

    public String getFpdm() {
        if (null == fpdm){
            return "";
        }
        return fpdm;
    }

    public void setFpdm(String fpdm) {
        this.fpdm = fpdm;
    }

    public String getTableFlag() {
        return tableFlag;
    }

    public void setTableFlag(String tableFlag) {
        this.tableFlag = tableFlag;
    }

    public BigDecimal getHjse() {
        return hjse;
    }

    public void setHjse(BigDecimal hjse) {
        this.hjse = hjse;
    }

    public BigDecimal getHjje() {
        return hjje;
    }

    public void setHjje(BigDecimal hjje) {
        this.hjje = hjje;
    }

    public String getFphm() {
        return fphm;
    }

    public void setFphm(String fphm) {
        this.fphm = fphm;
    }

    public Date getKprq() {
        return kprq;
    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }
}
