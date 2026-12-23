package com.tl.bjts.swgl.dzba.model.vo.dzzs;

/**
 * @描述: 单证助手请求获取参数返回(主要用于监控本地磁盘相关的参数)
 * @作者: likun
 * @时间: 2022/5/5 16:49
 */
public class DzzsParamVO {
    private Integer minSpaceProportion; // 最小空间比例阈值(百分比)    |
    private Integer minSpace; // 最小空间阈值 返回的单位为KB  |
    private Integer clearSpaceProportion; // 清理目标比例阈值(百分比)   |
    private Integer clearSpace; // 清理目标阈值 返回的单位为KB  |

    public Integer getMinSpaceProportion() {
        return minSpaceProportion;
    }

    public void setMinSpaceProportion(Integer minSpaceProportion) {
        this.minSpaceProportion = minSpaceProportion;
    }

    public Integer getMinSpace() {
        return minSpace;
    }

    public void setMinSpace(Integer minSpace) {
        this.minSpace = minSpace;
    }

    public Integer getClearSpaceProportion() {
        return clearSpaceProportion;
    }

    public void setClearSpaceProportion(Integer clearSpaceProportion) {
        this.clearSpaceProportion = clearSpaceProportion;
    }

    public Integer getClearSpace() {
        return clearSpace;
    }

    public void setClearSpace(Integer clearSpace) {
        this.clearSpace = clearSpace;
    }
}
