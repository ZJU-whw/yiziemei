package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 日常审单核查-单笔下达dto
 * @作者: likun
 * @时间: 2022/2/11 14:25
 */
public class DailyReleaseSingleDTO {
    @NotNull(msg="序号不能为空")
    private Long id; // 日常审单核查业务序号
    @NotEmpty(msg="资料报送期限不能为空")
    private Date overdule; // 	资料报送期限
    @MaxLength(length = 30,msg = "【联系电话】最大长度不能超过30位")
    private String lxdh; // 联系电话

    /**
     * 以下用于判断、生成线程池任务，非客户端传递参数
     */
    private String nsrsbh; // 税号
    private String nsrmc; // 企业名称
    private String balx; // 备案类型
    private String entryId; // 18位报关单号或代理证明号
    private String sbywzl; // 申报业务种类
    private String sbnypc; //申报年月批次
    private Date sbrq; // 申报日期
    private String tsjsfsChg; // 退税计算方式变更字段

    /**
     * 用于重置后存储
     */
    private String range; // 核查类型范围
    private String ywlxCode; // 业务类型代码

    private String qtxgzlMsg; // 其他相关资料说明
    private String hwysdlclMsg; // 货物运输代理资料说明

    public String getQtxgzlMsg() {
        return this.qtxgzlMsg;

    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg;
    }

    public String getHwysdlclMsg() {
        return this.hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getOverdule() {
        return overdule;
    }

    public void setOverdule(Date overdule) {
        this.overdule = overdule;
    }

    public String getLxdh() {
        return lxdh;
    }

    public void setLxdh(String lxdh) {
        this.lxdh = lxdh;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getBalx() {
        return balx;
    }

    public void setBalx(String balx) {
        this.balx = balx;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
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

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }

    @Override
    public String toString() {
        return "DailyReleaseSingleDTO{" +
                "id=" + id +
                ", overdule=" + overdule +
                ", lxdh='" + lxdh + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", balx='" + balx + '\'' +
                '}';
    }
}
