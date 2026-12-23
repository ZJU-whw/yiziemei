package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/13 17:18
 * @description：
 */
public class TsgzCollectDataDTO {

    /**
     * 各模块抽取数据频率类型：0-不收集 1-低频 2-高频
     * 数组中每个值代表的模块：
     * 1.首页-退（免）税办理情况+首页-地图
     * 2.首页+子屏-绩效管理
     * 3.首页-风险管理
     * 4.子屏-退（免）税办理情况
     * 5.子屏-风险管理
     * 6.子屏+首页-内控情况
     * 7.子屏+首页-一号开放工程
     */
    private List<String> list;

    /**
     * 要抽取的税务机关代码
     */
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgDm;

    /**
     * 频率类型：0-不收集 1-低频 2-高频
     */
    @NotEmpty(msg = "频率类型不能为空")
    private String frequency;

    /**
     * 真实数据标志
     */
    private Boolean realFlag;

    public List<String> getList() {
        return list;
    }

    public void setList(List<String> list) {
        this.list = list;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public Boolean getRealFlag() {
        return realFlag;
    }

    public void setRealFlag(Boolean realFlag) {
        this.realFlag = realFlag;
    }
}
