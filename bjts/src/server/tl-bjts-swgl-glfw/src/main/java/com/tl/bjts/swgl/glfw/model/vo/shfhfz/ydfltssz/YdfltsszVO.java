package com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz;

/**
 * 说明：疑点分类推送规则设置
 * 作者：李坤
 * 时间：3/11/20
 */
public class YdfltsszVO {
    private String swjgmc;
    private YdfltsDefaultSetVO defaultSet; //疑点分类推送规则设置（省局默认设置）
    private YdfltsCustomSetVO customSet; // 疑点分类推送规则设置(本机关推送岗位设置)

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public YdfltsDefaultSetVO getDefaultSet() {
        return defaultSet;
    }

    public void setDefaultSet(YdfltsDefaultSetVO defaultSet) {
        this.defaultSet = defaultSet;
    }

    public YdfltsCustomSetVO getCustomSet() {
        return customSet;
    }

    public void setCustomSet(YdfltsCustomSetVO customSet) {
        this.customSet = customSet;
    }
}
