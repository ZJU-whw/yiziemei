package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 备案单证数字化情况分析返回对象
 * @作者: likun
 * @时间: 2023/5/19 15:38
 */
public class StatInspectAnalysisVO {
    private String swjgdm; // 税务机关代码(前端隐藏)
    private String qxdm; // 权限代码
    @ExcelSetting(colTitleName = "地区",width = 14,isFirst = true)
    private String district; // 地区
    @ExcelSetting(colTitleName = "户数统计-总申报数",width = 22)
    private Integer zsbsHstj; // 1、总申报数-户数统计
    @ExcelSetting(colTitleName = "户数统计-已开通-总数",width = 25)
    private Integer zsYktHstj; // 2、总数-已开通-户数统计
    @ExcelSetting(colTitleName = "户数统计-已开通-存在备案",width = 30)
    private Integer ybaYktHstj; // 存在备案-已开通-户数统计
    @ExcelSetting(colTitleName = "户数统计-已开通-存在未备案",width = 30)
    private Integer wbaYktHstj; // 3、存在未备案-已开通-户数统计
    @ExcelSetting(colTitleName = "户数统计-已开通-存在超期备案",width = 30)
    private Integer cqbaYktHstj; // 4、存在超期备案-已开通-户数统计
    @ExcelSetting(colTitleName = "户数统计-未开通数",width = 25)
    private Integer wktsHstj; // 5、未开通数-户数统计
    @ExcelSetting(colTitleName = "批次数统计-总申报数",width = 25)
    private Integer zsbsPcstj; // 6、总申报数-批次数统计
    @ExcelSetting(colTitleName = "批次数统计-应备案数",width = 25)
    private Integer ybasPcstj; // 7、应备案数-批次数统计
    @ExcelSetting(colTitleName = "批次数统计-其中-正常备案",width = 30)
    private Integer zcbaPcstj; // 8、正常备案-其中-批次数统计
    @ExcelSetting(colTitleName = "批次数统计-其中-超期备案",width = 30)
    private Integer cqbaPcstj; // 9、超期备案-其中-批次数统计
    @ExcelSetting(colTitleName = "批次数统计-其中-未备案",width = 30)
    private Integer wbaPcstj; // 10、未备案-其中-批次数统计
    @ExcelSetting(colTitleName = "业务数统计-应备案数",width = 25)
    private Integer ybasYwstj; // 11、应备案数-业务数统计
    @ExcelSetting(colTitleName = "业务数统计-其中-正常备案",width = 30)
    private Integer zcbaYwstj; // 12、正常备案-其中-业务数统计
    @ExcelSetting(colTitleName = "业务数统计-其中-超期备案",width = 30)
    private Integer cqbaYwstj; // 13、超期备案-其中-业务数统计
    @ExcelSetting(colTitleName = "业务数统计-其中-未备案",width = 30)
    private Integer wbaYwstj; // 14、未备案-其中-业务数统计
    @ExcelSetting(colTitleName = "退免税额统计-应备案数（万元）",width = 30)
    private BigDecimal ybasTmsetj; // 15、应备案数-退免税额统计
    @ExcelSetting(colTitleName = "退免税额统计-其中-正常备案（万元）",width = 33)
    private BigDecimal zcbaTmsetj; // 16、正常备案-其中-退免税额统计
    @ExcelSetting(colTitleName = "退免税额统计-其中-超期备案（万元）",width = 33)
    private BigDecimal cqbaTmsetj; // 17、超期备案-其中-退免税额统计
    @ExcelSetting(colTitleName = "退免税额统计-其中-未备案（万元）",width = 32)
    private BigDecimal wbaTmsetj; // 18、未备案-其中-退免税额统计
    @ExcelSetting(colTitleName = "备案单证份数",width = 25, isLast = true)
    private Integer baDzfs; // 19、备案单证份数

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

    public Integer getZsbsHstj() {
        return zsbsHstj;
    }

    public void setZsbsHstj(Integer zsbsHstj) {
        this.zsbsHstj = zsbsHstj;
    }

    public Integer getZsYktHstj() {
        return zsYktHstj;
    }

    public void setZsYktHstj(Integer zsYktHstj) {
        this.zsYktHstj = zsYktHstj;
    }

    public Integer getWbaYktHstj() {
        return wbaYktHstj;
    }

    public void setWbaYktHstj(Integer wbaYktHstj) {
        this.wbaYktHstj = wbaYktHstj;
    }

    public Integer getCqbaYktHstj() {
        return cqbaYktHstj;
    }

    public void setCqbaYktHstj(Integer cqbaYktHstj) {
        this.cqbaYktHstj = cqbaYktHstj;
    }

    public Integer getWktsHstj() {
        return wktsHstj;
    }

    public void setWktsHstj(Integer wktsHstj) {
        this.wktsHstj = wktsHstj;
    }

    public Integer getZsbsPcstj() {
        return zsbsPcstj;
    }

    public void setZsbsPcstj(Integer zsbsPcstj) {
        this.zsbsPcstj = zsbsPcstj;
    }

    public Integer getYbasPcstj() {
        return ybasPcstj;
    }

    public void setYbasPcstj(Integer ybasPcstj) {
        this.ybasPcstj = ybasPcstj;
    }

    public Integer getZcbaPcstj() {
        return zcbaPcstj;
    }

    public void setZcbaPcstj(Integer zcbaPcstj) {
        this.zcbaPcstj = zcbaPcstj;
    }

    public Integer getCqbaPcstj() {
        return cqbaPcstj;
    }

    public void setCqbaPcstj(Integer cqbaPcstj) {
        this.cqbaPcstj = cqbaPcstj;
    }

    public Integer getWbaPcstj() {
        return wbaPcstj;
    }

    public void setWbaPcstj(Integer wbaPcstj) {
        this.wbaPcstj = wbaPcstj;
    }

    public Integer getYbasYwstj() {
        return ybasYwstj;
    }

    public void setYbasYwstj(Integer ybasYwstj) {
        this.ybasYwstj = ybasYwstj;
    }

    public Integer getZcbaYwstj() {
        return zcbaYwstj;
    }

    public void setZcbaYwstj(Integer zcbaYwstj) {
        this.zcbaYwstj = zcbaYwstj;
    }

    public Integer getCqbaYwstj() {
        return cqbaYwstj;
    }

    public void setCqbaYwstj(Integer cqbaYwstj) {
        this.cqbaYwstj = cqbaYwstj;
    }

    public Integer getWbaYwstj() {
        return wbaYwstj;
    }

    public void setWbaYwstj(Integer wbaYwstj) {
        this.wbaYwstj = wbaYwstj;
    }

    public BigDecimal getYbasTmsetj() {
        return ybasTmsetj;
    }

    public void setYbasTmsetj(BigDecimal ybasTmsetj) {
        this.ybasTmsetj = ybasTmsetj;
    }

    public BigDecimal getZcbaTmsetj() {
        return zcbaTmsetj;
    }

    public void setZcbaTmsetj(BigDecimal zcbaTmsetj) {
        this.zcbaTmsetj = zcbaTmsetj;
    }

    public BigDecimal getCqbaTmsetj() {
        return cqbaTmsetj;
    }

    public void setCqbaTmsetj(BigDecimal cqbaTmsetj) {
        this.cqbaTmsetj = cqbaTmsetj;
    }

    public BigDecimal getWbaTmsetj() {
        return wbaTmsetj;
    }

    public void setWbaTmsetj(BigDecimal wbaTmsetj) {
        this.wbaTmsetj = wbaTmsetj;
    }

    public Integer getBaDzfs() {
        return baDzfs;
    }

    public void setBaDzfs(Integer baDzfs) {
        this.baDzfs = baDzfs;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public Integer getYbaYktHstj() {
        return ybaYktHstj;
    }

    public void setYbaYktHstj(Integer ybaYktHstj) {
        this.ybaYktHstj = ybaYktHstj;
    }

    @Override
    public String toString() {
        return "StatInspectAnalysisVO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", qxdm='" + qxdm + '\'' +
                ", district='" + district + '\'' +
                ", zsbsHstj=" + zsbsHstj +
                ", zsYktHstj=" + zsYktHstj +
                ", ybaYktHstj=" + ybaYktHstj +
                ", wbaYktHstj=" + wbaYktHstj +
                ", cqbaYktHstj=" + cqbaYktHstj +
                ", wktsHstj=" + wktsHstj +
                ", zsbsPcstj=" + zsbsPcstj +
                ", ybasPcstj=" + ybasPcstj +
                ", zcbaPcstj=" + zcbaPcstj +
                ", cqbaPcstj=" + cqbaPcstj +
                ", wbaPcstj=" + wbaPcstj +
                ", ybasYwstj=" + ybasYwstj +
                ", zcbaYwstj=" + zcbaYwstj +
                ", cqbaYwstj=" + cqbaYwstj +
                ", wbaYwstj=" + wbaYwstj +
                ", ybasTmsetj=" + ybasTmsetj +
                ", zcbaTmsetj=" + zcbaTmsetj +
                ", cqbaTmsetj=" + cqbaTmsetj +
                ", wbaTmsetj=" + wbaTmsetj +
                ", baDzfs=" + baDzfs +
                '}';
    }
}
