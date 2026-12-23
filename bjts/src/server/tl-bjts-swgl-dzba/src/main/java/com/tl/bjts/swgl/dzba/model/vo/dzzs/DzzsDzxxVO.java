package com.tl.bjts.swgl.dzba.model.vo.dzzs;

/**
 * @描述: 单证助手请求获取单证类型信息
 * @作者: likun
 * @时间: 2022/5/20 11:38
 */
public class DzzsDzxxVO {
    private String dzdm; // 单证代码
    private String dzmc; // 单证类型
    private String pcode; // 父代码

    public String getDzdm() {
        return dzdm;
    }

    public void setDzdm(String dzdm) {
        this.dzdm = dzdm;
    }

    public String getDzmc() {
        return dzmc;
    }

    public void setDzmc(String dzmc) {
        this.dzmc = dzmc;
    }

    public String getPcode() {
        return pcode;
    }

    public void setPcode(String pcode) {
        this.pcode = pcode;
    }
}
