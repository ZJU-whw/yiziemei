package com.tl.bjts.swgl.dzba.model.vo.interchange;

/**
 * @描述: 备案目录剔除返回对象
 * @作者: likun
 * @时间: 2021/10/25 10:54
 */
public class RecordEliminateVO {
    private String sbnypc; // 申报年月批次
    private String eliminate; // 剔除标志(Y：需要剔除 N:不需要剔除)

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getEliminate() {
        return eliminate;
    }

    public void setEliminate(String eliminate) {
        this.eliminate = eliminate;
    }

    @Override
    public String toString() {
        return "RecordEliminateVO{" +
                "sbnypc='" + sbnypc + '\'' +
                ", eliminate='" + eliminate + '\'' +
                '}';
    }
}
