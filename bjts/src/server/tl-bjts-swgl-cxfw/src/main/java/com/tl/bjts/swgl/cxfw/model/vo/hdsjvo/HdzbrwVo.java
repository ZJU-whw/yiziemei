package com.tl.bjts.swgl.cxfw.model.vo.hdsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author: Mamf
 * @date: 2022/5/16
 * @description 函调在办任务查询
 */
public class HdzbrwVo {

    @ExcelSetting(colTitleName = "核实函编号" ,isFirst = true)
    private String wsbh;                 //文书编号

    @ExcelSetting(colTitleName = "发函地税务机关代码")
    private String fahdswjg_dm;                 //发函地税务机关代码

    @ExcelSetting(colTitleName = "发函地税务机关名称")
    private String fahdswjgmc;                 //发函地税务机关名称

    @ExcelSetting(colTitleName = "购货企业纳税人识别号")
    private String ghqynsrsbh;                 //购货企业纳税人识别号

    @ExcelSetting(colTitleName = "购货企业名称")
    private String ghfqymc;                 //购货企业名称

    @ExcelSetting(colTitleName = "供货企业纳税人识别号")
    private String ghqynsrsbh_1;                 //供货企业纳税人识别号

    @ExcelSetting(colTitleName = "供货企业名称")
    private String ghfqymc_1;                 //供货企业名称

    @ExcelSetting(colTitleName = "行政区划数字代码")
    private String xzqhsz_dm;                 //行政区划数字代码

    @ExcelSetting(colTitleName = "供货方主管税务机关代码")
    private String ghfzgswjg_dm;                 //供货方主管税务机关代码

    @ExcelSetting(colTitleName = "供货方主管税务机关名称")
    private String ghfzgswjgmc;                 //供货方主管税务机关名称

    @ExcelSetting(colTitleName = "发票份数")
    private BigDecimal fpfs;                 //发票份数

    @ExcelSetting(colTitleName = "金额合计")
    private BigDecimal jehj;                 //金额合计

    @ExcelSetting(colTitleName = "税额合计")
    private BigDecimal sehj;                 //税额合计

    @ExcelSetting(colTitleName = "是否为代办退税发票")
    private String sfwdbtsfp;                 //是否为代办退税发票

    @ExcelSetting(colTitleName = "发函原因")
    private String fahyy;                 //发函原因

    @ExcelSetting(colTitleName = "发函次数")
    private String fahcs;                 //发函次数

    @ExcelSetting(colTitleName = "核实函签发日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date qfrq;                 //签发日期



    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date fuhjzrq;                 //复函截止日期（原）

    @ExcelSetting(colTitleName = "复函截止日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date fuhjzrq_1;                 //复函截止日期


    @ExcelSetting(colTitleName = "延期日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date yqrq_1;                 //延期日期

    @ExcelSetting(colTitleName = "延期复函原因")
    private String yqfhyy;                 //延期复函原因




    @ExcelSetting(colTitleName = "复函编号")
    private String fhbh;                 //发函编号

    @ExcelSetting(colTitleName = "复函类型代码")
    private String fhlx_dm;                 //复函类型代码

    @ExcelSetting(colTitleName = "复函联系人")
    private String lxr;                 //联系人

    @ExcelSetting(colTitleName = "复函联系电话")
    private String lxdh;                 //联系电话


    @ExcelSetting(colTitleName = "不予退免税情形")
    private String bytmsqx_tree;                 //不予退免税情形

    @ExcelSetting(colTitleName = "暂缓办理退（免）税情形")
    private String zhbltmsqx;                 //暂缓办理退（免）税情形

    @ExcelSetting(colTitleName = "是否非正常户")
    private String sffzchzxswdj;                 //是否暂缓标记

    @ExcelSetting(colTitleName = "复函次数")
    private String fhcs;                 //复函次数

    @ExcelSetting(colTitleName = "非首次复函原因")
    private String fscfhyy;                 //非首次复函原因

    @ExcelSetting(colTitleName = "异常情形")
    private String ycqx_tree;                 //异常情形

    @ExcelSetting(colTitleName = "审核人")
    private String shr;                 //审核人


    @ExcelSetting(colTitleName = "审核日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date shrq;                 //审核日期


    @ExcelSetting(colTitleName = "延期次数")
    private String yqcs;                 //延期次数

    @ExcelSetting(colTitleName = "延期复函再次回函正常标志")
    private String yqfhzchhzcbz;                 //延期复函再次回函正常标志

    @ExcelSetting(colTitleName = "是否向下游企业复函")
    private String sfxxyqyfh;                 //是否向下游企业复函


    @ExcelSetting(colTitleName = "复函处理意见代码")
    private String fhclyj_dm;                 //复函处理意见代码

    @ExcelSetting(colTitleName = "复函处理意见说明")
    private String fhclyjsm;                 //复函处理意见说明

    @ExcelSetting(colTitleName = "复函处理日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date fhclrq;                 //复函处理日期


    private String zgswskfj_dm;

    public String getZgswskfj_dm() {
        return this.zgswskfj_dm;

    }

    public void setZgswskfj_dm(String zgswskfj_dm) {
        this.zgswskfj_dm = zgswskfj_dm;
    }

    public String getWsbh() {
        return this.wsbh;

    }

    public void setWsbh(String wsbh) {
        this.wsbh = wsbh;
    }

    public String getFahdswjg_dm() {
        return this.fahdswjg_dm;

    }

    public void setFahdswjg_dm(String fahdswjg_dm) {
        this.fahdswjg_dm = fahdswjg_dm;
    }

    public String getFahdswjgmc() {
        return this.fahdswjgmc;

    }

    public void setFahdswjgmc(String fahdswjgmc) {
        this.fahdswjgmc = fahdswjgmc;
    }

    public String getGhqynsrsbh() {
        return this.ghqynsrsbh;

    }

    public void setGhqynsrsbh(String ghqynsrsbh) {
        this.ghqynsrsbh = ghqynsrsbh;
    }

    public String getGhfqymc() {
        return this.ghfqymc;

    }

    public void setGhfqymc(String ghfqymc) {
        this.ghfqymc = ghfqymc;
    }

    public String getGhqynsrsbh_1() {
        return this.ghqynsrsbh_1;

    }

    public void setGhqynsrsbh_1(String ghqynsrsbh_1) {
        this.ghqynsrsbh_1 = ghqynsrsbh_1;
    }

    public String getGhfqymc_1() {
        return this.ghfqymc_1;

    }

    public void setGhfqymc_1(String ghfqymc_1) {
        this.ghfqymc_1 = ghfqymc_1;
    }

    public String getXzqhsz_dm() {
        return this.xzqhsz_dm;

    }

    public void setXzqhsz_dm(String xzqhsz_dm) {
        this.xzqhsz_dm = xzqhsz_dm;
    }

    public String getGhfzgswjg_dm() {
        return this.ghfzgswjg_dm;

    }

    public void setGhfzgswjg_dm(String ghfzgswjg_dm) {
        this.ghfzgswjg_dm = ghfzgswjg_dm;
    }

    public String getGhfzgswjgmc() {
        return this.ghfzgswjgmc;

    }

    public void setGhfzgswjgmc(String ghfzgswjgmc) {
        this.ghfzgswjgmc = ghfzgswjgmc;
    }

    public BigDecimal getFpfs() {
        return this.fpfs;

    }

    public void setFpfs(BigDecimal fpfs) {
        this.fpfs = fpfs;
    }

    public BigDecimal getJehj() {
        return this.jehj;

    }

    public void setJehj(BigDecimal jehj) {
        this.jehj = jehj;
    }

    public BigDecimal getSehj() {
        return this.sehj;

    }

    public void setSehj(BigDecimal sehj) {
        this.sehj = sehj;
    }

    public String getSfwdbtsfp() {
        return this.sfwdbtsfp;

    }

    public void setSfwdbtsfp(String sfwdbtsfp) {
        this.sfwdbtsfp = sfwdbtsfp;
    }

    public String getFahyy() {
        return this.fahyy;

    }

    public void setFahyy(String fahyy) {
        this.fahyy = fahyy;
    }

    public String getFahcs() {
        return this.fahcs;

    }

    public void setFahcs(String fahcs) {
        this.fahcs = fahcs;
    }

    public String getLxr() {
        return this.lxr;

    }

    public void setLxr(String lxr) {
        this.lxr = lxr;
    }

    public String getLxdh() {
        return this.lxdh;

    }

    public void setLxdh(String lxdh) {
        this.lxdh = lxdh;
    }

    public Date getQfrq() {
        return this.qfrq;

    }

    public void setQfrq(Date qfrq) {
        this.qfrq = qfrq;
    }

    public Date getFuhjzrq() {
        return this.fuhjzrq;

    }

    public void setFuhjzrq(Date fuhjzrq) {
        this.fuhjzrq = fuhjzrq;
    }

    public Date getFuhjzrq_1() {
        return this.fuhjzrq_1;

    }

    public void setFuhjzrq_1(Date fuhjzrq_1) {
        this.fuhjzrq_1 = fuhjzrq_1;
    }

    public String getFhbh() {
        return this.fhbh;

    }

    public void setFhbh(String fhbh) {
        this.fhbh = fhbh;
    }

    public String getFhlx_dm() {
        return this.fhlx_dm;

    }

    public void setFhlx_dm(String fhlx_dm) {
        this.fhlx_dm = fhlx_dm;
    }

    public String getBytmsqx_tree() {
        return this.bytmsqx_tree;

    }

    public void setBytmsqx_tree(String bytmsqx_tree) {
        this.bytmsqx_tree = bytmsqx_tree;
    }

    public String getZhbltmsqx() {
        return this.zhbltmsqx;

    }

    public void setZhbltmsqx(String zhbltmsqx) {
        this.zhbltmsqx = zhbltmsqx;
    }

    public String getSffzchzxswdj() {
        return this.sffzchzxswdj;

    }

    public void setSffzchzxswdj(String sffzchzxswdj) {
        this.sffzchzxswdj = sffzchzxswdj;
    }

    public String getFhcs() {
        return this.fhcs;

    }

    public void setFhcs(String fhcs) {
        this.fhcs = fhcs;
    }

    public String getFscfhyy() {
        return this.fscfhyy;

    }

    public void setFscfhyy(String fscfhyy) {
        this.fscfhyy = fscfhyy;
    }

    public String getYcqx_tree() {
        return this.ycqx_tree;

    }

    public void setYcqx_tree(String ycqx_tree) {
        this.ycqx_tree = ycqx_tree;
    }

    public Date getYqrq_1() {
        return this.yqrq_1;

    }

    public void setYqrq_1(Date yqrq_1) {
        this.yqrq_1 = yqrq_1;
    }

    public String getYqfhyy() {
        return this.yqfhyy;

    }

    public void setYqfhyy(String yqfhyy) {
        this.yqfhyy = yqfhyy;
    }

    public String getFhclyj_dm() {
        return this.fhclyj_dm;

    }

    public void setFhclyj_dm(String fhclyj_dm) {
        this.fhclyj_dm = fhclyj_dm;
    }

    public String getFhclyjsm() {
        return this.fhclyjsm;

    }

    public void setFhclyjsm(String fhclyjsm) {
        this.fhclyjsm = fhclyjsm;
    }

    public Date getFhclrq() {
        return this.fhclrq;

    }

    public void setFhclrq(Date fhclrq) {
        this.fhclrq = fhclrq;
    }

    public String getShr() {
        return this.shr;

    }

    public void setShr(String shr) {
        this.shr = shr;
    }

    public Date getShrq() {
        return this.shrq;

    }

    public void setShrq(Date shrq) {
        this.shrq = shrq;
    }

    public String getYqcs() {
        return this.yqcs;

    }

    public void setYqcs(String yqcs) {
        this.yqcs = yqcs;
    }

    public String getYqfhzchhzcbz() {
        return this.yqfhzchhzcbz;

    }

    public void setYqfhzchhzcbz(String yqfhzchhzcbz) {
        this.yqfhzchhzcbz = yqfhzchhzcbz;
    }

    public String getSfxxyqyfh() {
        return this.sfxxyqyfh;

    }

    public void setSfxxyqyfh(String sfxxyqyfh) {
        this.sfxxyqyfh = sfxxyqyfh;
    }
}
