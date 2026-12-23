package com.tl.bjts.swgl.dzba.model.vo.apply;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @描述: 未开通数字化单证备案企业返回对象
 * @作者: likun
 * @时间: 2022/4/15 16:19
 */
public class ApplyNotQueryVO {
    @ExcelSetting(colTitleName = "退税机关代码",isFirst = true)
    private String swjgdm;
    @ExcelSetting(colTitleName = "退税机关名称",width = 28)
    private String swjgmc; // 退税机关名称
    @ExcelSetting(colTitleName = "社会信用码",width = 21)
    private String nsrsbh; //社会信用码
    @ExcelSetting(colTitleName = "企业名称",width = 30)
    private String nsrmc; // 企业名称
    @ExcelSetting(colTitleName = "企业海关代码",width = 18)
    private String qyhgdm; // 企业海关代码
    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退税计算方式",width = 15)
    private String tsjsfs; // 退税计算方式(已转换为中文)
    @ExcelSetting(colTitleName = "管理类别",width = 12)
    private String gllb; // 管理类别
    @ExcelSetting(colTitleName = "接单分组",width = 28,isLast = true)
    private String groupName; //接单分组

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

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
}
