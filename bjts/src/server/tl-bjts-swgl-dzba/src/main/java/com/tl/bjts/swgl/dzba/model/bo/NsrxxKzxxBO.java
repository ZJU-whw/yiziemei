package com.tl.bjts.swgl.dzba.model.bo;

/**
 * @author : likun
 * @description : 纳税人扩展信息业务对象
 * @date : 2024/12/10 17:15
 */
public class NsrxxKzxxBO {
    /**
     *  扩展类型
     *  FLGLCD： 分类管理登记
     *  SDQ：是否水电气
     *  WZHQY：无纸化企业
     *  NZYFJG：内资研发机构
     *  WZYFJG：外资研发机构
     *  TGSHZL：提供收汇资料
     */
    private String kzlx;
    /**
     *  扩展内容
     */
    private String kznr;

    public String getKzlx() {
        return kzlx;
    }

    public void setKzlx(String kzlx) {
        this.kzlx = kzlx;
    }

    public String getKznr() {
        return kznr;
    }

    public void setKznr(String kznr) {
        this.kznr = kznr;
    }

    @Override
    public String toString() {
        return "NsrxxKzxxBO{" +
                "kzlx='" + kzlx + '\'' +
                ", kznr='" + kznr + '\'' +
                '}';
    }
}
