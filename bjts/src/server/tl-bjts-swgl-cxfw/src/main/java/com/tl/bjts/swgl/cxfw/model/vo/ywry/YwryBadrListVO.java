package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.math.BigDecimal;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：备案确认管理（税务端待办工作台）列表出参
 * 说明：属性名与列配置 T_C_CODE（ywrybadrExport）一一对应，调整列配置需同步调整本类
 * 说明：日期字段在 SQL 层已格式化为 yyyy-MM-dd 字符串
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrListVO {

    @ExcelSetting(colTitleName = "纳税人识别号", isFirst = true, nextColName = "qymc")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称", nextColName = "basj")
    private String qymc;

    @ExcelSetting(colTitleName = "备案日期", nextColName = "qylx")
    private String basj;

    @ExcelSetting(colTitleName = "企业类型", nextColName = "gllb")
    @Dict("qylx_dm")
    private String qylx;

    @ExcelSetting(colTitleName = "管理类别", nextColName = "swjgmc")
    @Dict("flglcd")
    private String gllb;

    @ExcelSetting(colTitleName = "主管退税机关", nextColName = "ywyxm")
    private String swjgmc;

    @ExcelSetting(colTitleName = "业务员姓名", nextColName = "zjlx")
    private String ywyxm;

    @ExcelSetting(colTitleName = "证件类型", nextColName = "zjhm")
    @Dict("YWY_ZJLX")
    private String zjlx;

    @ExcelSetting(colTitleName = "证件号码", nextColName = "sjhm")
    private String zjhm;

    @ExcelSetting(colTitleName = "手机号码", nextColName = "gzrqKs")
    private String sjhm;

    @ExcelSetting(colTitleName = "工作日期起", nextColName = "gzrqJz")
    private String gzrqKs;

    @ExcelSetting(colTitleName = "工作日期止", nextColName = "zyckcp")
    private String gzrqJz;

    @ExcelSetting(colTitleName = "主要出口产品", nextColName = "htqtbz")
    private String zyckcp;

    @ExcelSetting(colTitleName = "是否签订劳动合同", nextColName = "sjjfbz")
    @Dict("sf_num")
    private String htqtbz;

    @ExcelSetting(colTitleName = "是否代缴社保", nextColName = "gzzfbz")
    @Dict("sf_num")
    private String sjjfbz;

    @ExcelSetting(colTitleName = "是否发放工资", nextColName = "ywyzt")
    @Dict("sf_num")
    private String gzzfbz;

    @ExcelSetting(colTitleName = "业务员状态", nextColName = "ywyly")
    @Dict("YWY_YWYZT")
    private String ywyzt;

    @ExcelSetting(colTitleName = "业务员来源", nextColName = "qtlysm")
    @Dict("YWY_YWYLY")
    private String ywyly;

    @ExcelSetting(colTitleName = "其他来源说明", nextColName = "sfydy")
    private String qtlysm;

    @ExcelSetting(colTitleName = "是否有跟单员", nextColName = "sfzj")
    private String sfydy;

    @ExcelSetting(colTitleName = "是否有证件照片", nextColName = "bz")
    private String sfzj;

    @ExcelSetting(colTitleName = "备注", nextColName = "bazt")
    private String bz;

    @ExcelSetting(colTitleName = "备案状态", nextColName = "bacs")
    @Dict("YWY_BAZT")
    private String bazt;

    @ExcelSetting(colTitleName = "备案次数", nextColName = "tjr")
    private Integer bacs;

    @ExcelSetting(colTitleName = "提交人", nextColName = "tjSj")
    private String tjr;

    @ExcelSetting(colTitleName = "提交时间", nextColName = "qrr")
    private String tjSj;

    @ExcelSetting(colTitleName = "确认人", nextColName = "qrSj")
    private String qrr;

    @ExcelSetting(colTitleName = "确认时间", nextColName = "sqzt")
    private String qrSj;

    /** 回退申请状态（取最新一条「企业申请回退」记录的 SQZT） */
    @ExcelSetting(colTitleName = "回退申请状态", nextColName = "htyy")
    @Dict("YWY_SQZT")
    private String sqzt;

    /** 最近回退原因（税务受理意见，取备案主表 HTYY） */
    @ExcelSetting(colTitleName = "最近回退原因", nextColName = "htSj")
    private String htyy;

    /** 最近回退时间（取备案主表 HT_SJ） */
    @ExcelSetting(colTitleName = "最近回退时间", nextColName = "htr")
    private String htSj;

    /** 回退人（取备案主表 HTR，税务受理人） */
    @ExcelSetting(colTitleName = "回退人", nextColName = "glqysl")
    private String htr;

    @ExcelSetting(colTitleName = "关联企业计数", nextColName = "sygsl")
    private Integer glqysl;

    @ExcelSetting(colTitleName = "三员关联户数", nextColName = "ybgsl")
    private Integer sygsl;

    @ExcelSetting(colTitleName = "一般关联户数", nextColName = "fxmksl")
    private Integer ybgsl;

    @ExcelSetting(colTitleName = "风险名库计数", nextColName = "fxdj")
    private Integer fxmksl;

    @ExcelSetting(colTitleName = "风险等级", nextColName = "cjqd")
    @Dict("YWY_FXDJ")
    private String fxdj;

    @ExcelSetting(colTitleName = "创建渠道", nextColName = "cjsj")
    @Dict("YWY_CJQD")
    private String cjqd;

    @ExcelSetting(colTitleName = "任务发起时间", nextColName = "rwjzsj")
    private String cjsj;

    @ExcelSetting(colTitleName = "任务截止时间", nextColName = "sfcq")
    private String rwjzsj;

    @ExcelSetting(colTitleName = "是否超期", isLast = true)
    private String sfcq;

    /**
     * 备案ID，操作定位用，不参与导出
     */
    private BigDecimal baId;

    // ==================== 回退申请相关字段（不参与导出） ====================

    /** 申请回退理由（企业填写，取最新一条「企业申请回退」记录） */
    private String sqHtyy;

    /** 税务回退原因（税务受理意见，取备案主表 HTYY） */
    private String spHtyy;

    /** 驳回原因（取最新一条「企业申请回退」记录） */
    private String bhyy;

    /** 申请时间（取最新一条「企业申请回退」记录） */
    private String applySj;

    /** 处理时间（取最新一条「企业申请回退」记录） */
    private String clSj;

    /** 处理人（取最新一条「企业申请回退」记录） */
    private String clr;

    /** 处理方式（最新一条回退类记录的变更类型：02待受理/03受理回退/04驳回/05税务主动回退） */
    @Dict("YWY_BGLX")
    private String clzt;

    /** 变更来源（1企业/2税务） */
    @Dict("YWY_BGLY")
    private String bgly;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getBasj() {
        return basj;
    }

    public void setBasj(String basj) {
        this.basj = basj;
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

    public String getQtlysm() {
        return qtlysm;
    }

    public void setQtlysm(String qtlysm) {
        this.qtlysm = qtlysm;
    }

    public String getSfydy() {
        return sfydy;
    }

    public void setSfydy(String sfydy) {
        this.sfydy = sfydy;
    }

    public String getSfzj() {
        return sfzj;
    }

    public void setSfzj(String sfzj) {
        this.sfzj = sfzj;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public Integer getBacs() {
        return bacs;
    }

    public void setBacs(Integer bacs) {
        this.bacs = bacs;
    }

    public String getTjr() {
        return tjr;
    }

    public void setTjr(String tjr) {
        this.tjr = tjr;
    }

    public String getTjSj() {
        return tjSj;
    }

    public void setTjSj(String tjSj) {
        this.tjSj = tjSj;
    }

    public String getQrr() {
        return qrr;
    }

    public void setQrr(String qrr) {
        this.qrr = qrr;
    }

    public String getQrSj() {
        return qrSj;
    }

    public void setQrSj(String qrSj) {
        this.qrSj = qrSj;
    }

    public String getSqzt() {
        return sqzt;
    }

    public void setSqzt(String sqzt) {
        this.sqzt = sqzt;
    }

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    public String getHtSj() {
        return htSj;
    }

    public void setHtSj(String htSj) {
        this.htSj = htSj;
    }

    public String getHtr() {
        return htr;
    }

    public void setHtr(String htr) {
        this.htr = htr;
    }

    public Integer getGlqysl() {
        return glqysl;
    }

    public void setGlqysl(Integer glqysl) {
        this.glqysl = glqysl;
    }

    public Integer getSygsl() {
        return sygsl;
    }

    public void setSygsl(Integer sygsl) {
        this.sygsl = sygsl;
    }

    public Integer getYbgsl() {
        return ybgsl;
    }

    public void setYbgsl(Integer ybgsl) {
        this.ybgsl = ybgsl;
    }

    public Integer getFxmksl() {
        return fxmksl;
    }

    public void setFxmksl(Integer fxmksl) {
        this.fxmksl = fxmksl;
    }

    public String getFxdj() {
        return fxdj;
    }

    public void setFxdj(String fxdj) {
        this.fxdj = fxdj;
    }

    public String getCjqd() {
        return cjqd;
    }

    public void setCjqd(String cjqd) {
        this.cjqd = cjqd;
    }

    public String getCjsj() {
        return cjsj;
    }

    public void setCjsj(String cjsj) {
        this.cjsj = cjsj;
    }

    public String getRwjzsj() {
        return rwjzsj;
    }

    public void setRwjzsj(String rwjzsj) {
        this.rwjzsj = rwjzsj;
    }

    public String getSfcq() {
        return sfcq;
    }

    public void setSfcq(String sfcq) {
        this.sfcq = sfcq;
    }

    public BigDecimal getBaId() {
        return baId;
    }

    public void setBaId(BigDecimal baId) {
        this.baId = baId;
    }

    public String getSqHtyy() {
        return sqHtyy;
    }

    public void setSqHtyy(String sqHtyy) {
        this.sqHtyy = sqHtyy;
    }

    public String getSpHtyy() {
        return spHtyy;
    }

    public void setSpHtyy(String spHtyy) {
        this.spHtyy = spHtyy;
    }

    public String getBhyy() {
        return bhyy;
    }

    public void setBhyy(String bhyy) {
        this.bhyy = bhyy;
    }

    public String getApplySj() {
        return applySj;
    }

    public void setApplySj(String applySj) {
        this.applySj = applySj;
    }

    public String getClSj() {
        return clSj;
    }

    public void setClSj(String clSj) {
        this.clSj = clSj;
    }

    public String getClr() {
        return clr;
    }

    public void setClr(String clr) {
        this.clr = clr;
    }

    public String getClzt() {
        return clzt;
    }

    public void setClzt(String clzt) {
        this.clzt = clzt;
    }

    public String getBgly() {
        return bgly;
    }

    public void setBgly(String bgly) {
        this.bgly = bgly;
    }
}
