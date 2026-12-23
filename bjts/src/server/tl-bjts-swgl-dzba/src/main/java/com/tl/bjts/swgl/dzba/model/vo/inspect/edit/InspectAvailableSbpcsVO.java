package com.tl.bjts.swgl.dzba.model.vo.inspect.edit;

import java.util.List;

/**
 * @描述:
 * @作者: likun
 * @时间: 2021/4/6 10:30
 */
public class InspectAvailableSbpcsVO {
    private List<SbpcsVO> sbpcs;

    public List<SbpcsVO> getSbpcs() {
        return sbpcs;
    }

    public void setSbpcs(List<SbpcsVO> sbpcs) {
        this.sbpcs = sbpcs;
    }

    public class SbpcsVO{
        private String sbpc;

        public String getSbpc() {
            return sbpc;
        }

        public void setSbpc(String sbpc) {
            this.sbpc = sbpc;
        }
    }
}
