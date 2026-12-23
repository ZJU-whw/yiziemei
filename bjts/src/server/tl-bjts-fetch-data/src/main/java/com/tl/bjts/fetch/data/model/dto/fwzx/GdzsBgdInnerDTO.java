package com.tl.bjts.fetch.data.model.dto.fwzx;


/**
 * 说明：关单助手的报关单数据传输对象
 * 作者：李坤
 * 时间：3/19/20
 */
public class GdzsBgdInnerDTO {
    private String hgbgdh; //报关单号
    private String flag; // 状态  0 :待处理 1:可申报 2：已申报

    public String getHgbgdh() {
        return hgbgdh;
    }

    public void setHgbgdh(String hgbgdh) {
        this.hgbgdh = hgbgdh;
    }


    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
