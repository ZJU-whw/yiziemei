package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-历史记录-分类管理等级 单元
 * @date : 2025/10/29 18:02
 */
public class AtfxQyjbxxLsjlFlgldjUnitVO {

    public AtfxQyjbxxLsjlFlgldjUnitVO() {
    }

    public AtfxQyjbxxLsjlFlgldjUnitVO(Integer allSize, List<AtfxQyjbxxLsjlFlgldjVO> list) {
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
    private List<AtfxQyjbxxLsjlFlgldjVO> list;


    public Integer getAllSize() {
        return allSize;
    }

    public void setAllSize(Integer allSize) {
        this.allSize = allSize;
    }

    public List<AtfxQyjbxxLsjlFlgldjVO> getList() {
        return list;
    }

    public void setList(List<AtfxQyjbxxLsjlFlgldjVO> list) {
        this.list = list;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxLsjlFlgldjUnitVO{" +
                "allSize=" + allSize +
                ", list=" + list +
                '}';
    }
}
