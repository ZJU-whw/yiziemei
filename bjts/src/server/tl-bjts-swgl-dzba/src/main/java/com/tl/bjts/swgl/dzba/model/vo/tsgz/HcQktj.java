package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @描述: 税务端单证核查
 * @作者: likun
 * @时间: 2021/6/30 14:31
 */
public class HcQktj {
    private Integer cntAll; //核查业务笔数
    private Integer cntEnd; //已结束笔数
    private Integer cntWarn; //问题业务笔数
    private BigDecimal tseWarn; //问题退免税额
    private BigDecimal hcblv; //单证核查比例

    public Integer getCntAll() {
        return cntAll;
    }

    public void setCntAll(Integer cntAll) {
        this.cntAll = cntAll;
    }

    public Integer getCntEnd() {
        return cntEnd;
    }

    public void setCntEnd(Integer cntEnd) {
        this.cntEnd = cntEnd;
    }

    public Integer getCntWarn() {
        return cntWarn;
    }

    public void setCntWarn(Integer cntWarn) {
        this.cntWarn = cntWarn;
    }

    public BigDecimal getTseWarn() {
        return tseWarn;
    }

    public void setTseWarn(BigDecimal tseWarn) {
        this.tseWarn = tseWarn;
    }

    public BigDecimal getHcblv() {
        return hcblv;
    }

    public void setHcblv(BigDecimal hcblv) {
        this.hcblv = hcblv;
    }
}
