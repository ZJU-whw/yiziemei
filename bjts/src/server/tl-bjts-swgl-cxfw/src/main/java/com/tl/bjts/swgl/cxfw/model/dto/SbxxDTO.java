package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author：Mamf
 * @Date: 2019/8/1.
 * @Description:
 */
public class SbxxDTO extends BaseListDTO {

    private String sbywbDm; //申报业务表代码

    private String sbxxcxType;//申报信息查询的类型，比如生产企业、外贸企业

    private String qxdm;
    private String tsjg	; //	退税机关
    private String qybs	; //	社会信用代码
    private String qylx	; //	企业类型
    private String gllb	; //	管理类别
    private String lcjsFlag; //流程结束 （Y：是，N:否）
    private String lcfzcFlag; //流程非正常情况(bybl:不予办理、byts:不予退税、zh:暂缓办理、zbbl:暂不办理、不予核准：byhz、暂扣退税：zk)
    private String ssqq	; //	所属期起
    private String ssqz	; //	所属期止
    private Date slrqq; //受理日期起
    private Date slrqz ; //受理日期止
    private Date fhrqq ; //复审日期起
    private Date fhrqz ; //复审日期止
    private Date ywhzrqq ; //业务核准日期起
    private Date ywhzrqz ;  //业务核准日期止
    private Date sehzrqq ; //税额核准日期起
    private Date sehzrqz ; //税额核准日期止
    private Date kprqq ; //开票日期起
    private Date kprqz ;//开票日期止
    private BigDecimal sbtsAmtq ; //申报退税额起
    private BigDecimal sbtsAmtz  ;//申报退税额止
    private String group ;//接单分组(下拉框)

    public String getSbxxcxType() {
        return sbxxcxType;
    }

    public void setSbxxcxType(String sbxxcxType) {
        this.sbxxcxType = sbxxcxType;
    }

    public String getSbywbDm() {
        return sbywbDm;
    }

    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getTsjg() {
        return tsjg;
    }

    public void setTsjg(String tsjg) {
        this.tsjg = tsjg;
    }

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getLcjsFlag() {
        return lcjsFlag;
    }

    public void setLcjsFlag(String lcjsFlag) {
        this.lcjsFlag = lcjsFlag;
    }

    public String getLcfzcFlag() {
        return lcfzcFlag;
    }

    public void setLcfzcFlag(String lcfzcFlag) {
        this.lcfzcFlag = lcfzcFlag;
    }

    public String getSsqq() {
        return ssqq;
    }

    public void setSsqq(String ssqq) {
        this.ssqq = ssqq;
    }

    public String getSsqz() {
        return ssqz;
    }

    public void setSsqz(String ssqz) {
        this.ssqz = ssqz;
    }

    public Date getSlrqq() {
        return slrqq;
    }

    public void setSlrqq(Date slrqq) {
        this.slrqq = slrqq;
    }

    public Date getSlrqz() {
        return slrqz;
    }

    public void setSlrqz(Date slrqz) {
        this.slrqz = slrqz;
    }

    public Date getFhrqq() {
        return fhrqq;
    }

    public void setFhrqq(Date fhrqq) {
        this.fhrqq = fhrqq;
    }

    public Date getFhrqz() {
        return fhrqz;
    }

    public void setFhrqz(Date fhrqz) {
        this.fhrqz = fhrqz;
    }

    public Date getYwhzrqq() {
        return ywhzrqq;
    }

    public void setYwhzrqq(Date ywhzrqq) {
        this.ywhzrqq = ywhzrqq;
    }

    public Date getYwhzrqz() {
        return ywhzrqz;
    }

    public void setYwhzrqz(Date ywhzrqz) {
        this.ywhzrqz = ywhzrqz;
    }

    public Date getSehzrqq() {
        return sehzrqq;
    }

    public void setSehzrqq(Date sehzrqq) {
        this.sehzrqq = sehzrqq;
    }

    public Date getSehzrqz() {
        return sehzrqz;
    }

    public void setSehzrqz(Date sehzrqz) {
        this.sehzrqz = sehzrqz;
    }

    public Date getKprqq() {
        return kprqq;
    }

    public void setKprqq(Date kprqq) {
        this.kprqq = kprqq;
    }

    public Date getKprqz() {
        return kprqz;
    }

    public void setKprqz(Date kprqz) {
        this.kprqz = kprqz;
    }

    public BigDecimal getSbtsAmtq() {
        return sbtsAmtq;
    }

    public void setSbtsAmtq(BigDecimal sbtsAmtq) {
        this.sbtsAmtq = sbtsAmtq;
    }

    public BigDecimal getSbtsAmtz() {
        return sbtsAmtz;
    }

    public void setSbtsAmtz(BigDecimal sbtsAmtz) {
        this.sbtsAmtz = sbtsAmtz;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }
}
