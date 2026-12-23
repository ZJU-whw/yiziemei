package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-变更记录基本信息 单元信息
 * @date : 2025/10/29 17:56
 */
public class AtfxQyjbxxBgjlUnitVO {

    public AtfxQyjbxxBgjlUnitVO() {
    }

    public AtfxQyjbxxBgjlUnitVO(Integer allSize, List<AtfxQyjbxxBgjlBaseVO> list) {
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
    private List<AtfxQyjbxxBgjlBaseVO> list;


    public Integer getAllSize() {
        return allSize;
    }

    public void setAllSize(Integer allSize) {
        this.allSize = allSize;
    }

    public List<AtfxQyjbxxBgjlBaseVO> getList() {
        return list;
    }

    public void setList(List<AtfxQyjbxxBgjlBaseVO> list) {
        this.list = list;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxBgjlUnitVO{" +
                "allSize=" + allSize +
                ", list=" + list +
                '}';
    }
}
