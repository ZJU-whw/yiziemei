package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

/**
 * @Author whg
 * @create 2023/1/4 17:35
 * @description：
 */
public class CockpitSbInfoBaVO {

    /**
     * 本年新增户数
     */
    private Long xzhs;

    /**
     * 本年注销户数
     */
    private Long zxhs;

    /**
     * 截止目前有效户数
     */
    private Long yxhs;

    /**
     * 其中退（免）税企业户数
     */
    private Long tmshs;

    public Long getXzhs() {
        return xzhs;
    }

    public void setXzhs(Long xzhs) {
        this.xzhs = xzhs;
    }

    public Long getZxhs() {
        return zxhs;
    }

    public void setZxhs(Long zxhs) {
        this.zxhs = zxhs;
    }

    public Long getYxhs() {
        return yxhs;
    }

    public void setYxhs(Long yxhs) {
        this.yxhs = yxhs;
    }

    public Long getTmshs() {
        return tmshs;
    }

    public void setTmshs(Long tmshs) {
        this.tmshs = tmshs;
    }
}
