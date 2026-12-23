package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-历史记录-企业认定 单元
 * @date : 2025/10/29 18:04
 */
public class AtfxQyjbxxLsjlQyrdUnitVO {

    public AtfxQyjbxxLsjlQyrdUnitVO() {
    }

    public AtfxQyjbxxLsjlQyrdUnitVO(Integer allSize, List<AtfxQyjbxxLsjlQyrdVO> list) {
        this.allSize = allSize;
        this.list = list;
    }

    /**
     * 总数量
     */
    private Integer allSize;

    /**
     * 数据
     */
    private List<AtfxQyjbxxLsjlQyrdVO> list;


    public Integer getAllSize() {
        return allSize;
    }

    public void setAllSize(Integer allSize) {
        this.allSize = allSize;
    }

    public List<AtfxQyjbxxLsjlQyrdVO> getList() {
        return list;
    }

    public void setList(List<AtfxQyjbxxLsjlQyrdVO> list) {
        this.list = list;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxLsjlQyrdUnitVO{" +
                "allSize=" + allSize +
                ", list=" + list +
                '}';
    }
}
