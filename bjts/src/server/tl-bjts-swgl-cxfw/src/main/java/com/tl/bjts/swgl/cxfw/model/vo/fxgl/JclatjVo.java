package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

/**
 * @description 稽查立案数据统计查询返回数据对象
 * @author: Mamf
 * @date: 2024/7/16 16:36
 */
public class JclatjVo {

    private String swjgjc;

    private String swjgdm;

    private int jclasl;  //稽查立案数量

    private int wjasl; //未结案数量

    private int jaywtsl; //结案有问题数量

    private int jawwtsl; //结案无问题数量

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

    public int getJclasl() {
        return this.jclasl;

    }

    public void setJclasl(int jclasl) {
        this.jclasl = jclasl;
    }

    public int getWjasl() {
        return this.wjasl;

    }

    public void setWjasl(int wjasl) {
        this.wjasl = wjasl;
    }

    public int getJaywtsl() {
        return this.jaywtsl;

    }

    public void setJaywtsl(int jaywtsl) {
        this.jaywtsl = jaywtsl;
    }

    public int getJawwtsl() {
        return this.jawwtsl;

    }

    public void setJawwtsl(int jawwtsl) {
        this.jawwtsl = jawwtsl;
    }
}
