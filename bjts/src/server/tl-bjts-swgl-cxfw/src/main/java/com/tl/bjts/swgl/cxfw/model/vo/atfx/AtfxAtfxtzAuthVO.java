package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @author : sxf
 * @description : 案头分析台账数据权限校验结果vo
 * @date : 2025/10/28 18:08
 */
public class AtfxAtfxtzAuthVO {

    /**
     * 审批权限（1：有；0：没有）
     */
    private String spFlag;

    /**
     * 查看权限（1：有；0：没有）
     */
    private String ckFlag;


    public String getSpFlag() {
        return spFlag;
    }

    public void setSpFlag(String spFlag) {
        this.spFlag = spFlag;
    }

    public String getCkFlag() {
        return ckFlag;
    }

    public void setCkFlag(String ckFlag) {
        this.ckFlag = ckFlag;
    }


    @Override
    public String toString() {
        return "AtfxAtfxtzAuthVO{" +
                "spFlag='" + spFlag + '\'' +
                ", ckFlag='" + ckFlag + '\'' +
                '}';
    }
}
