package com.tl.bjts.swgl.glfw.model.dto.flglpdzb;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：分类管理评定指标
 * 作者：李坤
 * 时间：2/11/20
 */
public class FlglpdzbDTO extends BaseListDTO {
    private String swjg_dm; //税务机关代码
    private String ssny;

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getSsny() {
        return ssny;
    }

    public void setSsny(String ssny) {
        this.ssny = ssny;
    }
}
