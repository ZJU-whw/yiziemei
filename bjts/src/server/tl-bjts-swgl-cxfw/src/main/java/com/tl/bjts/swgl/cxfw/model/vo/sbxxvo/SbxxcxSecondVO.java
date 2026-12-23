package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 申报信息查询查询(二级)
 * @作者: likun
 * @时间: 2021/9/2 16:51
 */
public class SbxxcxSecondVO {
    /**
     * 基础信息
     */
    private SbBaisVO baseinfo;
    /**
     * 业务事项情况
     */
    private YwsxqkVO ywsxqk;

    /**
     * 审核情况
     */
    private ShqkVO shqk;

    /**
     * 收核退调库情况
     */
    private TtkqkVO ttkqk;

    /**
     * 绩效考核
     */
    private JxkhVO jxkh;

    /**
     * 核准情况
     */
    private HzqkVO hzqk;

    public SbBaisVO getBaseinfo() {
        return baseinfo;
    }

    public void setBaseinfo(SbBaisVO baseinfo) {
        this.baseinfo = baseinfo;
    }

    public YwsxqkVO getYwsxqk() {
        return ywsxqk;
    }

    public void setYwsxqk(YwsxqkVO ywsxqk) {
        this.ywsxqk = ywsxqk;
    }

    public ShqkVO getShqk() {
        return shqk;
    }

    public void setShqk(ShqkVO shqk) {
        this.shqk = shqk;
    }

    public TtkqkVO getTtkqk() {
        return ttkqk;
    }

    public void setTtkqk(TtkqkVO ttkqk) {
        this.ttkqk = ttkqk;
    }

    public JxkhVO getJxkh() {
        return jxkh;
    }

    public void setJxkh(JxkhVO jxkh) {
        this.jxkh = jxkh;
    }

    public HzqkVO getHzqk() {
        return hzqk;
    }

    public void setHzqk(HzqkVO hzqk) {
        this.hzqk = hzqk;
    }

    public class YwsxqkVO{
        private BigDecimal usd_amt;
        private BigDecimal rmb_amt;
        private BigDecimal sb_ts_amt;
        private BigDecimal sb_md_amt;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date bjts_date;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date sb_date;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date sl_date;
        private String sl_user;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date bljz_date;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date lcjsrq;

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

        public BigDecimal getSb_ts_amt() {
            return sb_ts_amt;
        }

        public void setSb_ts_amt(BigDecimal sb_ts_amt) {
            this.sb_ts_amt = sb_ts_amt;
        }

        public BigDecimal getSb_md_amt() {
            return sb_md_amt;
        }

        public void setSb_md_amt(BigDecimal sb_md_amt) {
            this.sb_md_amt = sb_md_amt;
        }

        public Date getBjts_date() {
            return bjts_date;
        }

        public void setBjts_date(Date bjts_date) {
            this.bjts_date = bjts_date;
        }

        public Date getSb_date() {
            return sb_date;
        }

        public void setSb_date(Date sb_date) {
            this.sb_date = sb_date;
        }

        public Date getSl_date() {
            return sl_date;
        }

        public void setSl_date(Date sl_date) {
            this.sl_date = sl_date;
        }

        public String getSl_user() {
            return sl_user;
        }

        public void setSl_user(String sl_user) {
            this.sl_user = sl_user;
        }

        public Date getBljz_date() {
            return bljz_date;
        }

        public void setBljz_date(Date bljz_date) {
            this.bljz_date = bljz_date;
        }

        public Date getLcjsrq() {
            return lcjsrq;
        }

        public void setLcjsrq(Date lcjsrq) {
            this.lcjsrq = lcjsrq;
        }
    }

    public class ShqkVO{
        private BigDecimal bybl_amt;
        private BigDecimal byts_amt;
        private BigDecimal zh_amt;
        private BigDecimal zbbl_amt;
        private BigDecimal fh_ts_amt;
        private BigDecimal fh_md_amt;
        private String fh_user ;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date fh_date;

        public BigDecimal getBybl_amt() {
            return bybl_amt;
        }

        public void setBybl_amt(BigDecimal bybl_amt) {
            this.bybl_amt = bybl_amt;
        }

        public BigDecimal getByts_amt() {
            return byts_amt;
        }

        public void setByts_amt(BigDecimal byts_amt) {
            this.byts_amt = byts_amt;
        }

        public BigDecimal getZh_amt() {
            return zh_amt;
        }

        public void setZh_amt(BigDecimal zh_amt) {
            this.zh_amt = zh_amt;
        }

        public BigDecimal getZbbl_amt() {
            return zbbl_amt;
        }

        public void setZbbl_amt(BigDecimal zbbl_amt) {
            this.zbbl_amt = zbbl_amt;
        }

        public BigDecimal getFh_ts_amt() {
            return fh_ts_amt;
        }

        public void setFh_ts_amt(BigDecimal fh_ts_amt) {
            this.fh_ts_amt = fh_ts_amt;
        }

        public BigDecimal getFh_md_amt() {
            return fh_md_amt;
        }

        public void setFh_md_amt(BigDecimal fh_md_amt) {
            this.fh_md_amt = fh_md_amt;
        }

        public String getFh_user() {
            return fh_user;
        }

        public void setFh_user(String fh_user) {
            this.fh_user = fh_user;
        }

        public Date getFh_date() {
            return fh_date;
        }

        public void setFh_date(Date fh_date) {
            this.fh_date = fh_date;
        }
    }

    public class HzqkVO{
        private BigDecimal sehz_ts_amt;
        private BigDecimal sehz_md_amt;
        private BigDecimal byhz_ts_amt;
        private BigDecimal byhz_md_amt;
        private BigDecimal zk_amt;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date ywhz_date;
        private String ywhz_user;
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
        private Date sehz_date;
        private String sehz_user;

        public BigDecimal getSehz_ts_amt() {
            return sehz_ts_amt;
        }

        public void setSehz_ts_amt(BigDecimal sehz_ts_amt) {
            this.sehz_ts_amt = sehz_ts_amt;
        }

        public BigDecimal getSehz_md_amt() {
            return sehz_md_amt;
        }

        public void setSehz_md_amt(BigDecimal sehz_md_amt) {
            this.sehz_md_amt = sehz_md_amt;
        }

        public BigDecimal getByhz_ts_amt() {
            return byhz_ts_amt;
        }

        public void setByhz_ts_amt(BigDecimal byhz_ts_amt) {
            this.byhz_ts_amt = byhz_ts_amt;
        }

        public BigDecimal getByhz_md_amt() {
            return byhz_md_amt;
        }

        public void setByhz_md_amt(BigDecimal byhz_md_amt) {
            this.byhz_md_amt = byhz_md_amt;
        }

        public BigDecimal getZk_amt() {
            return zk_amt;
        }

        public void setZk_amt(BigDecimal zk_amt) {
            this.zk_amt = zk_amt;
        }

        public Date getYwhz_date() {
            return ywhz_date;
        }

        public void setYwhz_date(Date ywhz_date) {
            this.ywhz_date = ywhz_date;
        }

        public String getYwhz_user() {
            return ywhz_user;
        }

        public void setYwhz_user(String ywhz_user) {
            this.ywhz_user = ywhz_user;
        }

        public Date getSehz_date() {
            return sehz_date;
        }

        public void setSehz_date(Date sehz_date) {
            this.sehz_date = sehz_date;
        }

        public String getSehz_user() {
            return sehz_user;
        }

        public void setSehz_user(String sehz_user) {
            this.sehz_user = sehz_user;
        }
    }

    public class TtkqkVO{
        private BigDecimal kp_ts_amt;
        private BigDecimal kp_md_amt;
        @JsonFormat(pattern="yyyy-MM-dd hh:mm:ss",timezone = "GMT+8")
        private Date tskp_date;
        private BigDecimal tk_ts_amt;
        private BigDecimal tk_md_amt;

        public BigDecimal getKp_ts_amt() {
            return kp_ts_amt;
        }

        public void setKp_ts_amt(BigDecimal kp_ts_amt) {
            this.kp_ts_amt = kp_ts_amt;
        }

        public BigDecimal getKp_md_amt() {
            return kp_md_amt;
        }

        public void setKp_md_amt(BigDecimal kp_md_amt) {
            this.kp_md_amt = kp_md_amt;
        }

        public Date getTskp_date() {
            return tskp_date;
        }

        public void setTskp_date(Date tskp_date) {
            this.tskp_date = tskp_date;
        }

        public BigDecimal getTk_ts_amt() {
            return tk_ts_amt;
        }

        public void setTk_ts_amt(BigDecimal tk_ts_amt) {
            this.tk_ts_amt = tk_ts_amt;
        }

        public BigDecimal getTk_md_amt() {
            return tk_md_amt;
        }

        public void setTk_md_amt(BigDecimal tk_md_amt) {
            this.tk_md_amt = tk_md_amt;
        }
    }

    public class JxkhVO{
        private BigDecimal sh_day;
        private BigDecimal hz_day;
        private BigDecimal kp_day;
        private BigDecimal sum_day;

        public BigDecimal getSh_day() {
            return sh_day;
        }

        public void setSh_day(BigDecimal sh_day) {
            this.sh_day = sh_day;
        }

        public BigDecimal getHz_day() {
            return hz_day;
        }

        public void setHz_day(BigDecimal hz_day) {
            this.hz_day = hz_day;
        }

        public BigDecimal getKp_day() {
            return kp_day;
        }

        public void setKp_day(BigDecimal kp_day) {
            this.kp_day = kp_day;
        }

        public BigDecimal getSum_day() {
            return sum_day;
        }

        public void setSum_day(BigDecimal sum_day) {
            this.sum_day = sum_day;
        }
    }
}
