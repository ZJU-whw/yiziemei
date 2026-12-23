package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 备案单证数字化成果统计返回对象
 * @作者: likun
 * @时间: 2023/5/19 15:37
 */
public class StatInspectOutcomeVO {
    private String swjgdm; // 税务机关代码(前端隐藏)

    private String qxdm; // 税务机关权限代码
    @ExcelSetting(colTitleName = "地区",width = 14,isFirst = true)
    private String district; // 地区
    @ExcelSetting(colTitleName = "上年活跃户数",width = 16)
    private Integer snhyhs; // 1、上年活跃户数
    @ExcelSetting(colTitleName = "开通备案户数-本年新增",width = 25)
    private Integer bnxzKtbahs; // 2、本年新增-开通备案户数
    @ExcelSetting(colTitleName = "开通备案户数-累计开通",width = 25)
    private Integer ljKtbahs; // 3、累计开通-开通备案户数
    @ExcelSetting(colTitleName = "开通备案户数-其中已注销",width = 25)
    private Integer yzxKtbahs; // 4、其中已注销-开通备案户数
    @ExcelSetting(colTitleName = "本年新增备案情况-户数",width = 25)
    private Integer hsBnxzba; // 5、户数-本年新增备案情况
    @ExcelSetting(colTitleName = "本年新增备案情况-批次数",width = 25)
    private Integer pcsBnxzba; // 6、批次数-本年新增备案情况
    @ExcelSetting(colTitleName = "本年新增备案情况-业务笔数",width = 25)
    private Integer ywbsBnxzba; // 7、业务笔数-本年新增备案情况
    @ExcelSetting(colTitleName = "本年新增备案情况-单证份数",width = 25)
    private Integer dzfsBnxzba; // 8、单证份数-本年新增备案情况
    @ExcelSetting(colTitleName = "本年新增备案情况-退免税额（万元）",width = 30)
    private BigDecimal tmseBnxzba; // 9、退免税额-本年新增备案情况
    @ExcelSetting(colTitleName = "累计备案情况-户数",width = 25)
    private Integer hsLjba; // 10、户数-累计备案情况
    @ExcelSetting(colTitleName = "累计备案情况-批次数",width = 25)
    private Integer pcsLjba; // 11、批次数-累计备案情况
    @ExcelSetting(colTitleName = "累计备案情况-业务笔数",width = 25)
    private Integer ywbsLjba; // 12、业务笔数-累计备案情况
    @ExcelSetting(colTitleName = "累计备案情况-单证份数",width = 25)
    private Integer dzfsLjba; // 13、单证份数-累计备案情况
    @ExcelSetting(colTitleName = "累计备案情况-退免税额（万元）",width = 30, isLast = true)
    private BigDecimal tmseLjba; // 14、退免税额-累计备案情况

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Integer getSnhyhs() {
        return snhyhs;
    }

    public void setSnhyhs(Integer snhyhs) {
        this.snhyhs = snhyhs;
    }

    public Integer getBnxzKtbahs() {
        return bnxzKtbahs;
    }

    public void setBnxzKtbahs(Integer bnxzKtbahs) {
        this.bnxzKtbahs = bnxzKtbahs;
    }

    public Integer getLjKtbahs() {
        return ljKtbahs;
    }

    public void setLjKtbahs(Integer ljKtbahs) {
        this.ljKtbahs = ljKtbahs;
    }

    public Integer getYzxKtbahs() {
        return yzxKtbahs;
    }

    public void setYzxKtbahs(Integer yzxKtbahs) {
        this.yzxKtbahs = yzxKtbahs;
    }

    public Integer getPcsBnxzba() {
        return pcsBnxzba;
    }

    public void setPcsBnxzba(Integer pcsBnxzba) {
        this.pcsBnxzba = pcsBnxzba;
    }

    public Integer getYwbsBnxzba() {
        return ywbsBnxzba;
    }

    public void setYwbsBnxzba(Integer ywbsBnxzba) {
        this.ywbsBnxzba = ywbsBnxzba;
    }

    public Integer getDzfsBnxzba() {
        return dzfsBnxzba;
    }

    public void setDzfsBnxzba(Integer dzfsBnxzba) {
        this.dzfsBnxzba = dzfsBnxzba;
    }

    public BigDecimal getTmseBnxzba() {
        return tmseBnxzba;
    }

    public void setTmseBnxzba(BigDecimal tmseBnxzba) {
        this.tmseBnxzba = tmseBnxzba;
    }

    public Integer getPcsLjba() {
        return pcsLjba;
    }

    public void setPcsLjba(Integer pcsLjba) {
        this.pcsLjba = pcsLjba;
    }

    public Integer getYwbsLjba() {
        return ywbsLjba;
    }

    public void setYwbsLjba(Integer ywbsLjba) {
        this.ywbsLjba = ywbsLjba;
    }

    public Integer getDzfsLjba() {
        return dzfsLjba;
    }

    public void setDzfsLjba(Integer dzfsLjba) {
        this.dzfsLjba = dzfsLjba;
    }

    public BigDecimal getTmseLjba() {
        return tmseLjba;
    }

    public void setTmseLjba(BigDecimal tmseLjba) {
        this.tmseLjba = tmseLjba;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public Integer getHsBnxzba() {
        return hsBnxzba;
    }

    public void setHsBnxzba(Integer hsBnxzba) {
        this.hsBnxzba = hsBnxzba;
    }

    public Integer getHsLjba() {
        return hsLjba;
    }

    public void setHsLjba(Integer hsLjba) {
        this.hsLjba = hsLjba;
    }

    @Override
    public String toString() {
        return "StatInspectOutcomeVO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", qxdm='" + qxdm + '\'' +
                ", district='" + district + '\'' +
                ", snhyhs=" + snhyhs +
                ", bnxzKtbahs=" + bnxzKtbahs +
                ", ljKtbahs=" + ljKtbahs +
                ", yzxKtbahs=" + yzxKtbahs +
                ", hsBnxzba=" + hsBnxzba +
                ", pcsBnxzba=" + pcsBnxzba +
                ", ywbsBnxzba=" + ywbsBnxzba +
                ", dzfsBnxzba=" + dzfsBnxzba +
                ", tmseBnxzba=" + tmseBnxzba +
                ", hsLjba=" + hsLjba +
                ", pcsLjba=" + pcsLjba +
                ", ywbsLjba=" + ywbsLjba +
                ", dzfsLjba=" + dzfsLjba +
                ", tmseLjba=" + tmseLjba +
                '}';
    }
}
