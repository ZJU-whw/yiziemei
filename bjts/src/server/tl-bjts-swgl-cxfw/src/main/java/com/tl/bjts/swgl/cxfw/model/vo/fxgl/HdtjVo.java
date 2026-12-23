package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

/**
 * @description 函调统计返回对象
 * @author: Mamf
 * @date: 2024/7/16 16:00
 */
public class HdtjVo {

    private String swjgjc;

    private String swjgdm;

    private int fhsl;  //发函数量

    private int whhsl; //未回函数量

    private int zchhsl; //正常回函数量

    private int ychhsl; //异常回函数量

    private int qthhsl; //其他回函数量

    public int getQthhsl() {
        return this.qthhsl;

    }

    public void setQthhsl(int qthhsl) {
        this.qthhsl = qthhsl;
    }

    public String getSwjgjc() {
        return this.swjgjc;

    }

    public void setSwjgjc(String swjgjc) {
        this.swjgjc = swjgjc;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public int getFhsl() {
        return this.fhsl;

    }

    public void setFhsl(int fhsl) {
        this.fhsl = fhsl;
    }

    public int getWhhsl() {
        return this.whhsl;

    }

    public void setWhhsl(int whhsl) {
        this.whhsl = whhsl;
    }

    public int getZchhsl() {
        return this.zchhsl;

    }

    public void setZchhsl(int zchhsl) {
        this.zchhsl = zchhsl;
    }

    public int getYchhsl() {
        return this.ychhsl;

    }

    public void setYchhsl(int ychhsl) {
        this.ychhsl = ychhsl;
    }
}
