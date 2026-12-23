package com.tl.bjts.swgl.glfw.model.vo;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     电子证明日志查询
 */
public class DzzmrzcxVO {

    private Long id;
    private String hh;
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型")
    private String qylx;
    @Dict("dzzmkj_dzlx")
    @ExcelSetting(colTitleName = "单证类型")
    private String dzlx;
    @ExcelSetting(colTitleName = "证明编号")
    private String zmbh;
    @ExcelSetting(colTitleName = "申报年月")
    private String sbym;
    @ExcelSetting(colTitleName = "申报批次")
    private String sbpc;
    @ExcelSetting(colTitleName = "正常打印日期")
    private String zcdyrq;
    @ExcelSetting(colTitleName = "补打次数")
    private String bdcs;
    @ExcelSetting(colTitleName = "补打日期")
    private String bdrq;
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "补打标志")
    private String bdbz;
    @ExcelSetting(colTitleName = "作废日期")
    private String zfrq;
    @ExcelSetting(colTitleName = "作废人")
    private String zfr;
    @ExcelSetting(colTitleName = "出具日期")
    private String cjrq;
    @ExcelSetting(colTitleName = "出具人员", isLast = true)
    private String cjr;
    private String zfbz;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHh() {
        return hh;
    }

    public void setHh(String hh) {
        this.hh = hh;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getDzlx() {
        return dzlx;
    }

    public void setDzlx(String dzlx) {
        this.dzlx = dzlx;
    }

    public String getZmbh() {
        return zmbh;
    }

    public void setZmbh(String zmbh) {
        this.zmbh = zmbh;
    }

    public String getSbym() {
        return sbym;
    }

    public void setSbym(String sbym) {
        this.sbym = sbym;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getZcdyrq() {
        return zcdyrq;
    }

    public void setZcdyrq(String zcdyrq) {
        this.zcdyrq = zcdyrq;
    }

    public String getBdcs() {
        return bdcs;
    }

    public void setBdcs(String bdcs) {
        this.bdcs = bdcs;
    }

    public String getBdrq() {
        return bdrq;
    }

    public void setBdrq(String bdrq) {
        this.bdrq = bdrq;
    }

    public String getBdbz() {
        return bdbz;
    }

    public void setBdbz(String bdbz) {
        this.bdbz = bdbz;
    }

    public String getZfrq() {
        return zfrq;
    }

    public void setZfrq(String zfrq) {
        this.zfrq = zfrq;
    }

    public String getZfr() {
        return zfr;
    }

    public void setZfr(String zfr) {
        this.zfr = zfr;
    }

    public String getCjrq() {
        return cjrq;
    }

    public void setCjrq(String cjrq) {
        this.cjrq = cjrq;
    }

    public String getCjr() {
        return cjr;
    }

    public void setCjr(String cjr) {
        this.cjr = cjr;
    }

    public String getZfbz() {
        return zfbz;
    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }
}
