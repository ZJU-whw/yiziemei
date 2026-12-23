package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

/**
 * @description 实地核查数据统计数据对象
 * @author: Mamf
 * @date: 2024/7/16 16:19
 */
public class SdhctjVo {

    private String swjgjc;

    private String swjgdm;

    private int hcsl;  //实地核查数量

    private int hczsl; //核查中数量

    private int hcywtsl; //核查有问题数量

    private int hcwwtsl; //核查无问题数量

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

    public int getHcsl() {
        return this.hcsl;

    }

    public void setHcsl(int hcsl) {
        this.hcsl = hcsl;
    }

    public int getHczsl() {
        return this.hczsl;

    }

    public void setHczsl(int hczsl) {
        this.hczsl = hczsl;
    }

    public int getHcywtsl() {
        return this.hcywtsl;

    }

    public void setHcywtsl(int hcywtsl) {
        this.hcywtsl = hcywtsl;
    }

    public int getHcwwtsl() {
        return this.hcwwtsl;

    }

    public void setHcwwtsl(int hcwwtsl) {
        this.hcwwtsl = hcwwtsl;
    }
}
