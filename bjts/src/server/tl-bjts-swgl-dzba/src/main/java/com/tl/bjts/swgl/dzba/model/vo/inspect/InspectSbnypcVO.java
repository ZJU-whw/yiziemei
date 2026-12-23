package com.tl.bjts.swgl.dzba.model.vo.inspect;

/**
 * @描述: 申报年月批次
 * @作者: likun
 * @时间: 2022/2/10 9:38
 */
public class InspectSbnypcVO {
    private String sbnypc;

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    @Override
    public String toString() {
        return "InspectSbnypcVO{" +
                "sbnypc='" + sbnypc + '\'' +
                '}';
    }
}
