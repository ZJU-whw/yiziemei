package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.math.BigDecimal;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：备案情况查询 —— 变更历史页版本行出参
 * 说明：要素值来自变更历史表的 GJJY_JSON 全量快照，diff 由后端与同企业上一版本比对后计算
 * 说明：证件号码不参与差异标注，故 diff 中没有 zjhm 这个 key
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryQueryHistoryVO {

    /**
     * 版本序号，同一企业内从最早一版开始递增（1 = 最早），最新一版为末版
     */
    private Integer version;

    /**
     * 是否最新版本
     */
    private Boolean isLatest;

    /**
     * 企业登记序号
     */
    private String djxh;

    /**
     * 备案企业名称
     */
    private String qymc;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 主管退税机关名称
     */
    private String swjgmc;

    /**
     * 业务员姓名
     */
    private String ywyxm;

    /**
     * 证件类型
     */
    @Dict("YWY_ZJLX")
    private String zjlx;

    /**
     * 证件号码
     */
    private String zjhm;

    /**
     * 手机号码
     */
    private String sjhm;

    /**
     * 工作日期起
     */
    private String gzrqKs;

    /**
     * 工作日期止
     */
    private String gzrqJz;

    /**
     * 主要出口产品
     */
    private String zyckcp;

    /**
     * 是否签订劳动合同
     */
    @Dict("sf_num")
    private String htqtbz;

    /**
     * 是否代缴社保
     */
    @Dict("sf_num")
    private String sjjfbz;

    /**
     * 是否发放工资
     */
    @Dict("sf_num")
    private String gzzfbz;

    /**
     * 业务员状态
     */
    @Dict("YWY_YWYZT")
    private String ywyzt;

    /**
     * 业务员来源
     */
    @Dict("YWY_YWYLY")
    private String ywyly;

    /**
     * 差异标记，key 为关键要素名（不含证件号码），value 为是否相对上一版本发生变更
     */
    private Map<String, Boolean> diff;

    /**
     * 该版本的备案次数
     */
    private Integer bacs;

    /**
     * 提交时间 yyyy-MM-dd HH:mm:ss
     */
    private String sjsj;

    /**
     * 备案状态
     */
    @Dict("YWY_BAZT")
    private String bazt;

    /**
     * 变更类型
     */
    @Dict("YWY_BGLX")
    private String bglx;

    /**
     * 变更历史ID（内部字段，不输出到前端）
     */
    @JsonIgnore
    private BigDecimal bglsId;

    /**
     * 关键要素全量快照 JSON（内部字段，由业务层解析后回填各要素字段）
     */
    @JsonIgnore
    private String gjjyJson;

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Boolean getIsLatest() {
        return isLatest;
    }

    public void setIsLatest(Boolean isLatest) {
        this.isLatest = isLatest;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getSjhm() {
        return sjhm;
    }

    public void setSjhm(String sjhm) {
        this.sjhm = sjhm;
    }

    public String getGzrqKs() {
        return gzrqKs;
    }

    public void setGzrqKs(String gzrqKs) {
        this.gzrqKs = gzrqKs;
    }

    public String getGzrqJz() {
        return gzrqJz;
    }

    public void setGzrqJz(String gzrqJz) {
        this.gzrqJz = gzrqJz;
    }

    public String getZyckcp() {
        return zyckcp;
    }

    public void setZyckcp(String zyckcp) {
        this.zyckcp = zyckcp;
    }

    public String getHtqtbz() {
        return htqtbz;
    }

    public void setHtqtbz(String htqtbz) {
        this.htqtbz = htqtbz;
    }

    public String getSjjfbz() {
        return sjjfbz;
    }

    public void setSjjfbz(String sjjfbz) {
        this.sjjfbz = sjjfbz;
    }

    public String getGzzfbz() {
        return gzzfbz;
    }

    public void setGzzfbz(String gzzfbz) {
        this.gzzfbz = gzzfbz;
    }

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public String getYwyly() {
        return ywyly;
    }

    public void setYwyly(String ywyly) {
        this.ywyly = ywyly;
    }

    public Map<String, Boolean> getDiff() {
        return diff;
    }

    public void setDiff(Map<String, Boolean> diff) {
        this.diff = diff;
    }

    public Integer getBacs() {
        return bacs;
    }

    public void setBacs(Integer bacs) {
        this.bacs = bacs;
    }

    public String getSjsj() {
        return sjsj;
    }

    public void setSjsj(String sjsj) {
        this.sjsj = sjsj;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getBglx() {
        return bglx;
    }

    public void setBglx(String bglx) {
        this.bglx = bglx;
    }

    public BigDecimal getBglsId() {
        return bglsId;
    }

    public void setBglsId(BigDecimal bglsId) {
        this.bglsId = bglsId;
    }

    public String getGjjyJson() {
        return gjjyJson;
    }

    public void setGjjyJson(String gjjyJson) {
        this.gjjyJson = gjjyJson;
    }
}
