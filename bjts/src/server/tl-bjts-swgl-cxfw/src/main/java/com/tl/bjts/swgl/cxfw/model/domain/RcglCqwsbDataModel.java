package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_TSSH.RCGL_CQWSB_DATA")
public class RcglCqwsbDataModel implements Serializable {

    @ExcelSetting(colTitleName = "税务机关")
    @Transient
    private String swjgmc;

    @ExcelSetting(colTitleName = "街道乡镇")
    @Transient
    private String jdxzmc;

    @Id
    @Column(name = "DJXH")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal djxh;

    @Column(name = "UUID")
    private String uuid;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "NSRSBH")
    @ExcelSetting(colTitleName = "税号")
    private String nsrsbh;

    @Column(name = "NSRMC")
    @ExcelSetting(colTitleName = "名称")
    private String nsrmc;

    @Column(name = "TSJSFFDM")
    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退税计算方式")
    private String tsjsffdm;

    @Id
    @Column(name = "CKBGDH")
    @ExcelSetting(colTitleName = "报关单号/代理证明号")
    private String ckbgdh;

    @Column(name = "CKRQ_1")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "出口日期")
    private Date ckrq1;

    @Column(name = "CKSP_DM")
    @ExcelSetting(colTitleName = "海关商品代码")
    private String ckspDm;

    @Column(name = "GFHHGSPMC")
    @ExcelSetting(colTitleName = "海关商品代码")
    private String gfhhgspmc;

    @Column(name = "JGFS_DM")
    private String jgfsDm;

    @Transient
    @ExcelSetting(colTitleName = "监管方式")
    private String jgfsMc;

    @Column(name = "MYLAJ")
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    @Column(name = "RMBLAJ")
    @ExcelSetting(colTitleName = "人民币离岸价")
    private BigDecimal rmblaj;

    @Column(name = "DYJLDW_DM")
    private String dyjldwDm;

    @Transient
    @ExcelSetting(colTitleName = "法定单位")
    private String jldwmc;

    @Column(name = "CKSL")
    @ExcelSetting(colTitleName = "出口数量")
    private BigDecimal cksl;

    @Column(name = "WSBSL")
    @ExcelSetting(colTitleName = "未申报数量")
    private BigDecimal wsbsl;

    @Column(name = "ZSSL")
    @ExcelSetting(colTitleName = "征税率")
    private BigDecimal zssl;

    @Column(name = "TSL")
    @ExcelSetting(colTitleName = "退税率")
    private BigDecimal tsl;

    @Column(name = "SJLY")
    @ExcelSetting(colTitleName = "数据来源")
    private String sjly;

    @Column(name = "CJRQ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "新增日期")
    private Date cjrq;

    @Column(name = "ZMTBZ")
    @Dict("zmtbz")
    @ExcelSetting(colTitleName = "征免税类型")
    private String zmtbz;

    @Column(name = "QYQR_RQ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "企业确认日期")
    private Date qyqrRq;

    @Column(name = "QYQR_ZT")
    @Dict("qyqrzt")
    @ExcelSetting(colTitleName = "企业确认状态")
    private String qyqrZt;

    @Column(name = "ZMS_SBSSQ")
    @ExcelSetting(colTitleName = "申报所属期")
    private String zmsSbssq;

    @ExcelSetting(colTitleName = "应税销售额")
    @Column(name = "ZS_YSXSE")
    private BigDecimal zsYsxse;

    @Column(name = "ZS_JTXXSE")
    @ExcelSetting(colTitleName = "计提销项税额")
    private BigDecimal zsJtxxse;

    @Column(name = "ZMS_CKFPHM")
    @ExcelSetting(colTitleName = "出口发票号码")
    private String zmsCkfphm;

    @Column(name = "MS_MSXSE")
    @ExcelSetting(colTitleName = "免税销售额")
    private BigDecimal msMsxse;

    @Column(name = "MS_JHPZHBZ")
    @ExcelSetting(colTitleName = "有无进货凭证号")
    private String msJhpzhbz;

    @Column(name = "MS_JHPZH")
    @ExcelSetting(colTitleName = "进货凭证号")
    private String msJhpzh;

    @Column(name = "MS_JXZCBZ")
    @ExcelSetting(colTitleName = "是否进项转出")
    private String msJxzcbz;

    @Column(name = "MS_JXZCSSQ")
    @ExcelSetting(colTitleName = "进项转出所属期")
    private String msJxzcssq;

    @Column(name = "MS_JXZCJE")
    @ExcelSetting(colTitleName = "进项转出金额")
    private BigDecimal msJxzcje;

    @Column(name = "ZMS_FJ")
    private String zmsFj;

    @Column(name = "ZMS_BZ")
    @ExcelSetting(colTitleName = "备注")
    private String zmsBz;

    @Column(name = "WSB_YYLX")
    @ExcelSetting(colTitleName = "未申报原因类型")
    private String wsbYylx;

    @Column(name = "WSB_YYSM")
    @ExcelSetting(colTitleName = "具体原因说明")
    private String wsbYysm;

    @Column(name = "SWSH_RQ")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "审核时间",datePattern="yyyy-MM-dd HH:mm:ss")
    private Date swshRq;

    @Column(name = "SWSH_ZT")
    @Dict("swshzt")
    @ExcelSetting(colTitleName = "审核状态")
    private String swshZt;

    @Column(name = "SWSH_RY")
    @ExcelSetting(colTitleName = "审核人员")
    private String swshRy;

    @Column(name = "SWSH_HTYJ")
    @ExcelSetting(colTitleName = "审核意见")
    private String swshHtyj;

    @Column(name = "CYTSSBJL")
    private String cytssbjl;

    @Column(name = "HGCJFS_DM")
    private String hgcjfsDm;

    @Column(name = "ZMS_CKFPBZ")
    private String zmsCkfpbz;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @Column(name = "JS_RQ")
    @ExcelSetting(colTitleName = "机审时间")
    private Date jsRq;

    @Dict("jszt")
    @ExcelSetting(colTitleName = "机审状态")
    @Column(name = "JS_ZT")
    private String jsZt;

    @Column(name = "JS_DM")
    private String jsDm;

    @ExcelSetting(colTitleName = "机审意见")
    @Column(name = "JS_YD")
    private String jsYd;


    private static final long serialVersionUID = 1L;

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getJdxzmc() {
        return this.jdxzmc;

    }

    public void setJdxzmc(String jdxzmc) {
        this.jdxzmc = jdxzmc;
    }

    public String getJsDm() {
        return jsDm;
    }

    public void setJsDm(String jsDm) {
        this.jsDm = jsDm;
    }

    public String getZmsCkfpbz() {
        return this.zmsCkfpbz;

    }

    public void setZmsCkfpbz(String zmsCkfpbz) {
        this.zmsCkfpbz = zmsCkfpbz;
    }

    public Date getJsRq() {
        return this.jsRq;

    }

    public void setJsRq(Date jsRq) {
        this.jsRq = jsRq;
    }

    public String getJsZt() {
        return this.jsZt;

    }

    public void setJsZt(String jsZt) {
        this.jsZt = jsZt;
    }

    public String getJsYd() {
        return this.jsYd;

    }

    public void setJsYd(String jsYd) {
        this.jsYd = jsYd;
    }

    public String getJldwmc() {
        return this.jldwmc;

    }

    public void setJldwmc(String jldwmc) {
        this.jldwmc = jldwmc;
    }

    public String getJgfsMc() {
        return this.jgfsMc;

    }

    public void setJgfsMc(String jgfsMc) {
        this.jgfsMc = jgfsMc;
    }

    public String getHgcjfsDm() {
        return this.hgcjfsDm;

    }

    public void setHgcjfsDm(String hgcjfsDm) {
        this.hgcjfsDm = hgcjfsDm;
    }

    /**
     * @return DJXH
     */
    public BigDecimal getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return CKBGDH
     */
    public String getCkbgdh() {
        return ckbgdh;
    }

    /**
     * @param ckbgdh
     */
    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh == null ? null : ckbgdh.trim();
    }

    /**
     * @return UUID
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * @param uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid == null ? null : uuid.trim();
    }

    /**
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return TSJSFFDM
     */
    public String getTsjsffdm() {
        return tsjsffdm;
    }

    /**
     * @param tsjsffdm
     */
    public void setTsjsffdm(String tsjsffdm) {
        this.tsjsffdm = tsjsffdm == null ? null : tsjsffdm.trim();
    }

    /**
     * @return CKRQ_1
     */
    public Date getCkrq1() {
        return ckrq1;
    }

    /**
     * @param ckrq1
     */
    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    /**
     * @return CKSP_DM
     */
    public String getCkspDm() {
        return ckspDm;
    }

    /**
     * @param ckspDm
     */
    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm == null ? null : ckspDm.trim();
    }

    /**
     * @return GFHHGSPMC
     */
    public String getGfhhgspmc() {
        return gfhhgspmc;
    }

    /**
     * @param gfhhgspmc
     */
    public void setGfhhgspmc(String gfhhgspmc) {
        this.gfhhgspmc = gfhhgspmc == null ? null : gfhhgspmc.trim();
    }

    /**
     * @return JGFS_DM
     */
    public String getJgfsDm() {
        return jgfsDm;
    }

    /**
     * @param jgfsDm
     */
    public void setJgfsDm(String jgfsDm) {
        this.jgfsDm = jgfsDm == null ? null : jgfsDm.trim();
    }

    /**
     * @return MYLAJ
     */
    public BigDecimal getMylaj() {
        return mylaj;
    }

    /**
     * @param mylaj
     */
    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    /**
     * @return RMBLAJ
     */
    public BigDecimal getRmblaj() {
        return rmblaj;
    }

    /**
     * @param rmblaj
     */
    public void setRmblaj(BigDecimal rmblaj) {
        this.rmblaj = rmblaj;
    }

    /**
     * @return DYJLDW_DM
     */
    public String getDyjldwDm() {
        return dyjldwDm;
    }

    /**
     * @param dyjldwDm
     */
    public void setDyjldwDm(String dyjldwDm) {
        this.dyjldwDm = dyjldwDm == null ? null : dyjldwDm.trim();
    }

    /**
     * @return CKSL
     */
    public BigDecimal getCksl() {
        return cksl;
    }

    /**
     * @param cksl
     */
    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    /**
     * @return WSBSL
     */
    public BigDecimal getWsbsl() {
        return wsbsl;
    }

    /**
     * @param wsbsl
     */
    public void setWsbsl(BigDecimal wsbsl) {
        this.wsbsl = wsbsl;
    }

    /**
     * @return ZSSL
     */
    public BigDecimal getZssl() {
        return zssl;
    }

    /**
     * @param zssl
     */
    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    /**
     * @return TSL
     */
    public BigDecimal getTsl() {
        return tsl;
    }

    /**
     * @param tsl
     */
    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    /**
     * @return SJLY
     */
    public String getSjly() {
        return sjly;
    }

    /**
     * @param sjly
     */
    public void setSjly(String sjly) {
        this.sjly = sjly == null ? null : sjly.trim();
    }

    /**
     * @return CJRQ
     */
    public Date getCjrq() {
        return cjrq;
    }

    /**
     * @param cjrq
     */
    public void setCjrq(Date cjrq) {
        this.cjrq = cjrq;
    }

    /**
     * @return ZMTBZ
     */
    public String getZmtbz() {
        return zmtbz;
    }

    /**
     * @param zmtbz
     */
    public void setZmtbz(String zmtbz) {
        this.zmtbz = zmtbz == null ? null : zmtbz.trim();
    }

    /**
     * @return QYQR_RQ
     */
    public Date getQyqrRq() {
        return qyqrRq;
    }

    /**
     * @param qyqrRq
     */
    public void setQyqrRq(Date qyqrRq) {
        this.qyqrRq = qyqrRq;
    }

    /**
     * @return QYQR_ZT
     */
    public String getQyqrZt() {
        return qyqrZt;
    }

    /**
     * @param qyqrZt
     */
    public void setQyqrZt(String qyqrZt) {
        this.qyqrZt = qyqrZt == null ? null : qyqrZt.trim();
    }

    /**
     * @return ZMS_SBSSQ
     */
    public String getZmsSbssq() {
        return zmsSbssq;
    }

    /**
     * @param zmsSbssq
     */
    public void setZmsSbssq(String zmsSbssq) {
        this.zmsSbssq = zmsSbssq == null ? null : zmsSbssq.trim();
    }

    /**
     * @return ZS_YSXSE
     */
    public BigDecimal getZsYsxse() {
        return zsYsxse;
    }

    /**
     * @param zsYsxse
     */
    public void setZsYsxse(BigDecimal zsYsxse) {
        this.zsYsxse = zsYsxse;
    }

    /**
     * @return ZS_JTXXSE
     */
    public BigDecimal getZsJtxxse() {
        return zsJtxxse;
    }

    /**
     * @param zsJtxxse
     */
    public void setZsJtxxse(BigDecimal zsJtxxse) {
        this.zsJtxxse = zsJtxxse;
    }

    /**
     * @return ZMS_CKFPHM
     */
    public String getZmsCkfphm() {
        return zmsCkfphm;
    }

    /**
     * @param zmsCkfphm
     */
    public void setZmsCkfphm(String zmsCkfphm) {
        this.zmsCkfphm = zmsCkfphm == null ? null : zmsCkfphm.trim();
    }

    /**
     * @return MS_MSXSE
     */
    public BigDecimal getMsMsxse() {
        return msMsxse;
    }

    /**
     * @param msMsxse
     */
    public void setMsMsxse(BigDecimal msMsxse) {
        this.msMsxse = msMsxse;
    }

    /**
     * @return MS_JHPZHBZ
     */
    public String getMsJhpzhbz() {
        return msJhpzhbz;
    }

    /**
     * @param msJhpzhbz
     */
    public void setMsJhpzhbz(String msJhpzhbz) {
        this.msJhpzhbz = msJhpzhbz == null ? null : msJhpzhbz.trim();
    }

    /**
     * @return MS_JHPZH
     */
    public String getMsJhpzh() {
        return msJhpzh;
    }

    /**
     * @param msJhpzh
     */
    public void setMsJhpzh(String msJhpzh) {
        this.msJhpzh = msJhpzh == null ? null : msJhpzh.trim();
    }

    /**
     * @return MS_JXZCBZ
     */
    public String getMsJxzcbz() {
        return msJxzcbz;
    }

    /**
     * @param msJxzcbz
     */
    public void setMsJxzcbz(String msJxzcbz) {
        this.msJxzcbz = msJxzcbz == null ? null : msJxzcbz.trim();
    }

    /**
     * @return MS_JXZCSSQ
     */
    public String getMsJxzcssq() {
        return msJxzcssq;
    }

    /**
     * @param msJxzcssq
     */
    public void setMsJxzcssq(String msJxzcssq) {
        this.msJxzcssq = msJxzcssq == null ? null : msJxzcssq.trim();
    }

    /**
     * @return MS_JXZCJE
     */
    public BigDecimal getMsJxzcje() {
        return msJxzcje;
    }

    /**
     * @param msJxzcje
     */
    public void setMsJxzcje(BigDecimal msJxzcje) {
        this.msJxzcje = msJxzcje;
    }

    /**
     * @return ZMS_FJ
     */
    public String getZmsFj() {
        return zmsFj;
    }

    /**
     * @param zmsFj
     */
    public void setZmsFj(String zmsFj) {
        this.zmsFj = zmsFj == null ? null : zmsFj.trim();
    }

    /**
     * @return ZMS_BZ
     */
    public String getZmsBz() {
        return zmsBz;
    }

    /**
     * @param zmsBz
     */
    public void setZmsBz(String zmsBz) {
        this.zmsBz = zmsBz == null ? null : zmsBz.trim();
    }

    /**
     * @return WSB_YYLX
     */
    public String getWsbYylx() {
        return wsbYylx;
    }

    /**
     * @param wsbYylx
     */
    public void setWsbYylx(String wsbYylx) {
        this.wsbYylx = wsbYylx == null ? null : wsbYylx.trim();
    }

    /**
     * @return WSB_YYSM
     */
    public String getWsbYysm() {
        return wsbYysm;
    }

    /**
     * @param wsbYysm
     */
    public void setWsbYysm(String wsbYysm) {
        this.wsbYysm = wsbYysm == null ? null : wsbYysm.trim();
    }

    /**
     * @return SWSH_RQ
     */
    public Date getSwshRq() {
        return swshRq;
    }

    /**
     * @param swshRq
     */
    public void setSwshRq(Date swshRq) {
        this.swshRq = swshRq;
    }

    /**
     * @return SWSH_ZT
     */
    public String getSwshZt() {
        return swshZt;
    }

    /**
     * @param swshZt
     */
    public void setSwshZt(String swshZt) {
        this.swshZt = swshZt == null ? null : swshZt.trim();
    }

    /**
     * @return SWSH_RY
     */
    public String getSwshRy() {
        return swshRy;
    }

    /**
     * @param swshRy
     */
    public void setSwshRy(String swshRy) {
        this.swshRy = swshRy == null ? null : swshRy.trim();
    }

    /**
     * @return SWSH_HTYJ
     */
    public String getSwshHtyj() {
        return swshHtyj;
    }

    /**
     * @param swshHtyj
     */
    public void setSwshHtyj(String swshHtyj) {
        this.swshHtyj = swshHtyj == null ? null : swshHtyj.trim();
    }

    /**
     * @return CYTSSBJL
     */
    public String getCytssbjl() {
        return cytssbjl;
    }

    /**
     * @param cytssbjl
     */
    public void setCytssbjl(String cytssbjl) {
        this.cytssbjl = cytssbjl == null ? null : cytssbjl.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", djxh=").append(djxh);
        sb.append(", ckbgdh=").append(ckbgdh);
        sb.append(", uuid=").append(uuid);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", tsjsffdm=").append(tsjsffdm);
        sb.append(", ckrq1=").append(ckrq1);
        sb.append(", ckspDm=").append(ckspDm);
        sb.append(", gfhhgspmc=").append(gfhhgspmc);
        sb.append(", jgfsDm=").append(jgfsDm);
        sb.append(", mylaj=").append(mylaj);
        sb.append(", rmblaj=").append(rmblaj);
        sb.append(", dyjldwDm=").append(dyjldwDm);
        sb.append(", cksl=").append(cksl);
        sb.append(", wsbsl=").append(wsbsl);
        sb.append(", zssl=").append(zssl);
        sb.append(", tsl=").append(tsl);
        sb.append(", sjly=").append(sjly);
        sb.append(", cjrq=").append(cjrq);
        sb.append(", zmtbz=").append(zmtbz);
        sb.append(", qyqrRq=").append(qyqrRq);
        sb.append(", qyqrZt=").append(qyqrZt);
        sb.append(", zmsSbssq=").append(zmsSbssq);
        sb.append(", zsYsxse=").append(zsYsxse);
        sb.append(", zsJtxxse=").append(zsJtxxse);
        sb.append(", zmsCkfphm=").append(zmsCkfphm);
        sb.append(", msMsxse=").append(msMsxse);
        sb.append(", msJhpzhbz=").append(msJhpzhbz);
        sb.append(", msJhpzh=").append(msJhpzh);
        sb.append(", msJxzcbz=").append(msJxzcbz);
        sb.append(", msJxzcssq=").append(msJxzcssq);
        sb.append(", msJxzcje=").append(msJxzcje);
        sb.append(", zmsFj=").append(zmsFj);
        sb.append(", zmsBz=").append(zmsBz);
        sb.append(", wsbYylx=").append(wsbYylx);
        sb.append(", wsbYysm=").append(wsbYysm);
        sb.append(", swshRq=").append(swshRq);
        sb.append(", swshZt=").append(swshZt);
        sb.append(", swshRy=").append(swshRy);
        sb.append(", swshHtyj=").append(swshHtyj);
        sb.append(", cytssbjl=").append(cytssbjl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}