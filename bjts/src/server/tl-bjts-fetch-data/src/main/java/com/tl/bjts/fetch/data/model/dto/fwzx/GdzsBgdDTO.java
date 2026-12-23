package com.tl.bjts.fetch.data.model.dto.fwzx;

import java.util.List;

/**
 * @描述: 关单助手的报关单申报状态(请求局端)
 * @作者: likun
 * @时间: 2021/11/9 11:01
 */
public class GdzsBgdDTO {
    private String qyhgdm; //企业海关代码
    private List<GdzsBgdInnerDTO> innerDTO;

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public List<GdzsBgdInnerDTO> getInnerDTO() {
        return innerDTO;
    }

    public void setInnerDTO(List<GdzsBgdInnerDTO> innerDTO) {
        this.innerDTO = innerDTO;
    }
}
