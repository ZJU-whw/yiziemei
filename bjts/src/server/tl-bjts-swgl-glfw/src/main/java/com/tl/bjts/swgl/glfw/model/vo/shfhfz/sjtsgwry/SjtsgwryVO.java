package com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry;

import java.util.List;

/**
 * 说明：随机推送岗位人员
 * 作者：李坤
 * 时间：3/11/20
 */
public class SjtsgwryVO {
      private String swjgmc;
      private List<CzryxxVO> optional;
      private List<CzryxxVO> choose;
      private List<CzryxxGwxxVO> all;

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public List<CzryxxVO> getOptional() {
        return optional;
    }

    public void setOptional(List<CzryxxVO> optional) {
        this.optional = optional;
    }

    public List<CzryxxVO> getChoose() {
        return choose;
    }

    public void setChoose(List<CzryxxVO> choose) {
        this.choose = choose;
    }

    public List<CzryxxGwxxVO> getAll() {
        return all;
    }

    public void setAll(List<CzryxxGwxxVO> all) {
        this.all = all;
    }
}
