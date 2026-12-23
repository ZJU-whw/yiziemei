package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

/**
 * @author : wgc
 * @description : 进货凭证明细信息
 * @date : 2025/4/14 13:47
 */
public class JhpzMxxxVo {

    /**
     * 发票代码
     */
    private String fpdm;

    /**
     * 发票号码
     */
    private String fphm;

    /**
     * 进项明细信息
     */
    private String xmmc;

    public String getFpdm() {
        if (null == fpdm){
            return "";
        }
        return fpdm;
    }

    public void setFpdm(String fpdm) {
        this.fpdm = fpdm;
    }

    public String getFphm() {
        return fphm;
    }

    public void setFphm(String fphm) {
        this.fphm = fphm;
    }

    public String getXmmc() {
        return xmmc;
    }

    public void setXmmc(String xmmc) {
        this.xmmc = xmmc;
    }
}
