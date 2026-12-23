package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 年度单证核查工作考核统计返回对象
 * @作者: likun
 * @时间: 2022/3/3 13:45
 */
public class StatInspectYearVO {
    private String swjgdm; //税务机关代码(前端隐藏)
    @ExcelSetting(colTitleName = "税务机关",width = 20,isFirst = true)
    private String swjgmc; //税务机关(前端显示)
    @ExcelSetting(colTitleName = "总申报户数",width = 12)
    private Integer zsbHs; //总申报户数
    @ExcelSetting(colTitleName = "数字化单证备案登记户数",width = 24)
    private Integer szhDjhs; //数字化单证备案登记户数
    @ExcelSetting(colTitleName = "单证备案抽查户数-数字化备案企业",width = 32)
    private Integer szhCchs; //数字化备案企业(单证备案抽查户数)
    @ExcelSetting(colTitleName = "单证备案抽查户数-纸质备案企业",width = 32)
    private Integer zzCchs; //纸质备案企业(单证备案抽查户数)
    @ExcelSetting(colTitleName = "单证备案抽查户数-抽查企业合计",width = 32)
    private Integer hjCchs; //抽查企业合计(单证备案抽查户数)
    @ExcelSetting(colTitleName = "单证备案抽查户数-总抽查率(%)",width = 32)
    private BigDecimal zcclv; //总抽查率
    @ExcelSetting(colTitleName = "抽查合格企业户数-数字化备案企业",width = 32)
    private Integer szhHghs; //数字化备案企业(抽查合格企业户数)
    @ExcelSetting(colTitleName = "抽查合格企业户数-纸质备案企业",width = 32)
    private Integer zzHghs; //纸质备案企业(抽查合格企业户数)
    @ExcelSetting(colTitleName = "抽查合格企业户数-合格企业合计",width = 32)
    private Integer hjHghs; //合格企业合计(抽查合格企业户数)
    @ExcelSetting(colTitleName = "抽查合格企业户数-单证备案企业合格率(%)",width = 37)
    private BigDecimal hglv; //单证备案企业合格率
    @ExcelSetting(colTitleName = "数字化备案业务抽查情况-抽查业务总笔数",width = 37)
    private Integer ywzbsCcqk; //抽查业务总笔数(数字化备案业务抽查情况)
    @ExcelSetting(colTitleName = "数字化备案业务抽查情况-核查通过笔数",width = 37)
    private Integer hctgbsCcqk; //核查通过笔数(数字化备案业务抽查情况)
    @ExcelSetting(colTitleName = "数字化备案业务抽查情况-整改后通过笔数",width = 37)
    private Integer zghtgbsCcqk; //整改后通过笔数(数字化备案业务抽查情况)
    @ExcelSetting(colTitleName = "数字化备案业务抽查情况-不合格业务笔数",width = 37,isLast = true)
    private Integer bhgywbsCcqk; //不合格业务笔数(数字化备案业务抽查情况)

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public Integer getZsbHs() {
        return zsbHs;
    }

    public void setZsbHs(Integer zsbHs) {
        this.zsbHs = zsbHs;
    }

    public Integer getSzhDjhs() {
        return szhDjhs;
    }

    public void setSzhDjhs(Integer szhDjhs) {
        this.szhDjhs = szhDjhs;
    }

    public Integer getSzhCchs() {
        return szhCchs;
    }

    public void setSzhCchs(Integer szhCchs) {
        this.szhCchs = szhCchs;
    }

    public Integer getZzCchs() {
        return zzCchs;
    }

    public void setZzCchs(Integer zzCchs) {
        this.zzCchs = zzCchs;
    }

    public Integer getHjCchs() {
        return hjCchs;
    }

    public void setHjCchs(Integer hjCchs) {
        this.hjCchs = hjCchs;
    }

    public BigDecimal getZcclv() {
        return zcclv;
    }

    public void setZcclv(BigDecimal zcclv) {
        this.zcclv = zcclv;
    }

    public Integer getSzhHghs() {
        return szhHghs;
    }

    public void setSzhHghs(Integer szhHghs) {
        this.szhHghs = szhHghs;
    }

    public Integer getZzHghs() {
        return zzHghs;
    }

    public void setZzHghs(Integer zzHghs) {
        this.zzHghs = zzHghs;
    }

    public Integer getHjHghs() {
        return hjHghs;
    }

    public void setHjHghs(Integer hjHghs) {
        this.hjHghs = hjHghs;
    }

    public BigDecimal getHglv() {
        return hglv;
    }

    public void setHglv(BigDecimal hglv) {
        this.hglv = hglv;
    }

    public Integer getYwzbsCcqk() {
        return ywzbsCcqk;
    }

    public void setYwzbsCcqk(Integer ywzbsCcqk) {
        this.ywzbsCcqk = ywzbsCcqk;
    }

    public Integer getHctgbsCcqk() {
        return hctgbsCcqk;
    }

    public void setHctgbsCcqk(Integer hctgbsCcqk) {
        this.hctgbsCcqk = hctgbsCcqk;
    }

    public Integer getZghtgbsCcqk() {
        return zghtgbsCcqk;
    }

    public void setZghtgbsCcqk(Integer zghtgbsCcqk) {
        this.zghtgbsCcqk = zghtgbsCcqk;
    }

    public Integer getBhgywbsCcqk() {
        return bhgywbsCcqk;
    }

    public void setBhgywbsCcqk(Integer bhgywbsCcqk) {
        this.bhgywbsCcqk = bhgywbsCcqk;
    }
}
