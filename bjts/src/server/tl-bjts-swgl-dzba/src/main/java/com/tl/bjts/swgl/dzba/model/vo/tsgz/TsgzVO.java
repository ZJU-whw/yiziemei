package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.util.List;

/**
 * @描述: 态势感知返回对象
 * @作者: likun
 * @时间: 2021/6/30 11:42
 */
public class TsgzVO {
    private TsgzUserInfo userInfo;//用户信息
    private SzhJcxx  szhJcxx; //数字化单证备案-基础信息
    private SzhDjhs szhDjhs; //数字化单证备案-登记户数
    private List<SzhDjBdqs> szhDjBdqs; //数字化单证备案-登记户数变动趋势
    private SzhBaTsfstj szhBaTsfstj; //数字化单证备案-备案按退税方式统计
    private List<SzhBaBdqs> szhBaBdqs; //数字化单证备案-备案变动趋势
    private HcQktj hcQktj; //税务端单证核查
    private CktsYwflqktj cktsYwflqktj; //出口退税-按业务分类退税情况统计(本年累计）
    private List<CktsBdqs> cktsBdqs; //出口退税-变动趋势
    private List<CktsFlgltj> cktsFlgltj; //出口退税-按分类管理统计
    private List<QtYwblqktj> qtYwblqktj; //出口退税-业务办理情况
    private List<QtBaxzzx> qtBaxzzx; //出口退税-近6个月退税变动趋势表
    private QtBaxx qtBaxx;//本年累计新增、变更、注销的企业信息

    public SzhJcxx getSzhJcxx() {
        return szhJcxx;
    }

    public void setSzhJcxx(SzhJcxx szhJcxx) {
        this.szhJcxx = szhJcxx;
    }

    public SzhDjhs getSzhDjhs() {
        return szhDjhs;
    }

    public void setSzhDjhs(SzhDjhs szhDjhs) {
        this.szhDjhs = szhDjhs;
    }

    public List<SzhDjBdqs> getSzhDjBdqs() {
        return szhDjBdqs;
    }

    public void setSzhDjBdqs(List<SzhDjBdqs> szhDjBdqs) {
        this.szhDjBdqs = szhDjBdqs;
    }

    public SzhBaTsfstj getSzhBaTsfstj() {
        return szhBaTsfstj;
    }

    public void setSzhBaTsfstj(SzhBaTsfstj szhBaTsfstj) {
        this.szhBaTsfstj = szhBaTsfstj;
    }

    public List<SzhBaBdqs> getSzhBaBdqs() {
        return szhBaBdqs;
    }

    public void setSzhBaBdqs(List<SzhBaBdqs> szhBaBdqs) {
        this.szhBaBdqs = szhBaBdqs;
    }

    public HcQktj getHcQktj() {
        return hcQktj;
    }

    public void setHcQktj(HcQktj hcQktj) {
        this.hcQktj = hcQktj;
    }

    public CktsYwflqktj getCktsYwflqktj() {
        return cktsYwflqktj;
    }

    public void setCktsYwflqktj(CktsYwflqktj cktsYwflqktj) {
        this.cktsYwflqktj = cktsYwflqktj;
    }

    public List<CktsBdqs> getCktsBdqs() {
        return cktsBdqs;
    }

    public void setCktsBdqs(List<CktsBdqs> cktsBdqs) {
        this.cktsBdqs = cktsBdqs;
    }

    public List<CktsFlgltj> getCktsFlgltj() {
        return cktsFlgltj;
    }

    public void setCktsFlgltj(List<CktsFlgltj> cktsFlgltj) {
        this.cktsFlgltj = cktsFlgltj;
    }

    public List<QtYwblqktj> getQtYwblqktj() {
        return qtYwblqktj;
    }

    public void setQtYwblqktj(List<QtYwblqktj> qtYwblqktj) {
        this.qtYwblqktj = qtYwblqktj;
    }

    public List<QtBaxzzx> getQtBaxzzx() {
        return qtBaxzzx;
    }

    public void setQtBaxzzx(List<QtBaxzzx> qtBaxzzx) {
        this.qtBaxzzx = qtBaxzzx;
    }

    public TsgzUserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(TsgzUserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public QtBaxx getQtBaxx() {
        return qtBaxx;
    }

    public void setQtBaxx(QtBaxx qtBaxx) {
        this.qtBaxx = qtBaxx;
    }
}
