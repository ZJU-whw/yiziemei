package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.YwccblVO;
import com.tl.common.ext.annotation.IsNumber;
import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @描述: 年度单证核查项目-新增dto
 * @作者: likun
 * @时间: 2022/2/17 18:19
 */
public class ProjectBusinessAddDTO {
    @NotEmpty(msg="【纳税人识别号】不能为空")
    private String nsrsbh; //纳税人识别号
    @NotEmpty(msg="【立项年度】不能为空")
    @MaxLength(length = 4,msg = "【立项年度】最大长度不能超过4位")
    private String year; //立项年度
    private String qygm; //企业规模 ，参见备注说明
    @NotEmpty(msg="【项目期限】不能为空")
    private Date deadline; //项目期限 （用户输入，支持往后选择3个月的时间
    @NotEmpty(msg="【审核人】不能为空")
    @MaxLength(length = 30,msg = "【审核人】最大长度不能超过30位")
    private String inspector; //审核人 参见备注说明
    @MaxLength(length = 30,msg = "【联系电话】最大长度不能超过30位")
    private String lxdh; //联系电话
    @IsNumber(msg="【fob起点】不是数值")
    private BigDecimal fobqd; //fob起点
    @NotEmpty(msg="【核查类型范围】不能为空")
    @MaxLength(length = 500,msg = "【核查类型范围】最大长度不能超过500位")
    private String range; //核查类型范围
    private List<HgspVO> spdmxx; // 意向商品代码
    private List<GbxxVO> mygjdqxx; // 敏感贸易国家及地区
    @NotEmpty(msg="【业务抽查比例】不能为空")
    private List<YwccblVO> ywccblxx; // 业务抽查比例

    private Integer maxYwbsCollect; // 最大抽取业务笔数

    @MaxLength(length = 100,msg = "【其他相关资料说明】最大长度不能超过100位")
    private String qtxgzlMsg;
    @MaxLength(length = 100,msg = "【货物运输代理资料说明】最大长度不能超过100位")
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

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getQygm() {
        return qygm;
    }

    public void setQygm(String qygm) {
        this.qygm = qygm;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }


    public String getLxdh() {
        return lxdh;
    }

    public void setLxdh(String lxdh) {
        this.lxdh = lxdh;
    }

    public BigDecimal getFobqd() {
        return fobqd;
    }

    public void setFobqd(BigDecimal fobqd) {
        this.fobqd = fobqd;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public Integer getMaxYwbsCollect() {
        return maxYwbsCollect;
    }

    public void setMaxYwbsCollect(Integer maxYwbsCollect) {
        this.maxYwbsCollect = maxYwbsCollect;
    }

    public List<HgspVO> getSpdmxx() {
        return spdmxx;
    }

    public void setSpdmxx(List<HgspVO> spdmxx) {
        this.spdmxx = spdmxx;
    }

    public List<GbxxVO> getMygjdqxx() {
        return mygjdqxx;
    }

    public void setMygjdqxx(List<GbxxVO> mygjdqxx) {
        this.mygjdqxx = mygjdqxx;
    }

    public List<YwccblVO> getYwccblxx() {
        return ywccblxx;
    }

    public void setYwccblxx(List<YwccblVO> ywccblxx) {
        this.ywccblxx = ywccblxx;
    }

    @Override
    public String toString() {
        return "ProjectBusinessAddDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", year='" + year + '\'' +
                ", qygm='" + qygm + '\'' +
                ", deadline=" + deadline +
                ", inspector='" + inspector + '\'' +
                ", lxdh='" + lxdh + '\'' +
                ", fobqd=" + fobqd +
                ", range='" + range + '\'' +
                ", spdmxx=" + spdmxx +
                ", mygjdqxx=" + mygjdqxx +
                ", ywccblxx=" + ywccblxx +
                ", maxYwbsCollect=" + maxYwbsCollect +
                '}';
    }
}
