package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.List;

/**
 * @描述: 新增单证核查项目返回的vo
 * @作者: likun
 * @时间: 2022/2/17 18:00
 */
public class ProjectBaseinfoAddVO {
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String qyhgdm; //企业海关代码
    @Dict("qylx_dm")
    private String qylx; //企业类型 (已转换为中文)
    private String flglcd; //管理等级
    private String qygm; //企业规模代码
    @Dict("qygm_full")
    private String qygmName; //企业规模
    private BigDecimal fobqd; //fob起点

    private List<HgspVO> spdmxx; // 意向商品代码
    private List<GbxxVO> mygjdqxx; // 敏感贸易国家及地区
    private List<YwccblVO> ywccblxx; // 业务抽查比例
    private String lxdh; // 操作人联系电话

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

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getQygm() {
        return qygm;
    }

    public void setQygm(String qygm) {
        this.qygm = qygm;
    }


    public BigDecimal getFobqd() {
        return fobqd;
    }

    public void setFobqd(BigDecimal fobqd) {
        this.fobqd = fobqd;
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

    public String getQygmName() {
        return qygmName;
    }

    public void setQygmName(String qygmName) {
        this.qygmName = qygmName;
    }

    public String getLxdh() {
        return lxdh;
    }

    public void setLxdh(String lxdh) {
        this.lxdh = lxdh;
    }

    @Override
    public String toString() {
        return "ProjectBaseinfoAddVO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", qylx='" + qylx + '\'' +
                ", flglcd='" + flglcd + '\'' +
                ", qygm='" + qygm + '\'' +
                ", qygmName='" + qygmName + '\'' +
                ", fobqd=" + fobqd +
                ", spdmxx=" + spdmxx +
                ", mygjdqxx=" + mygjdqxx +
                ", ywccblxx=" + ywccblxx +
                '}';
    }
}
