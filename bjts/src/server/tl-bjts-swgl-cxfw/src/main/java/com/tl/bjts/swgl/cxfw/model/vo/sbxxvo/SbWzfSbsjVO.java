package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-16
 * 描述：
 */
public class SbWzfSbsjVO {

    private BigDecimal usd_amt;

    private BigDecimal rmb_amt;

    private BigDecimal sl_zzs_ts_amt;

    private BigDecimal sl_xfs_ts_amt;

    public BigDecimal getUsd_amt() {
        return usd_amt;
    }

    public void setUsd_amt(BigDecimal usd_amt) {
        this.usd_amt = usd_amt;
    }

    public BigDecimal getRmb_amt() {
        return rmb_amt;
    }

    public void setRmb_amt(BigDecimal rmb_amt) {
        this.rmb_amt = rmb_amt;
    }

    public BigDecimal getSl_zzs_ts_amt() {
        return sl_zzs_ts_amt;
    }

    public void setSl_zzs_ts_amt(BigDecimal sl_zzs_ts_amt) {
        this.sl_zzs_ts_amt = sl_zzs_ts_amt;
    }

    public BigDecimal getSl_xfs_ts_amt() {
        return sl_xfs_ts_amt;
    }

    public void setSl_xfs_ts_amt(BigDecimal sl_xfs_ts_amt) {
        this.sl_xfs_ts_amt = sl_xfs_ts_amt;
    }
}
