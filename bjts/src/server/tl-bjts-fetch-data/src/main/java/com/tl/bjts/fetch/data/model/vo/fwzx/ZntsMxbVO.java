package com.tl.bjts.fetch.data.model.vo.fwzx;

/**
 * @描述:
 * @作者: likun
 * @时间: 2022/6/22 13:34
 */
public class ZntsMxbVO {
    private String hgbgdh; // 21位报关单号
    private String dlckhwzm; // 20位代理证明号
    private String zbbl; // 暂不办理标志(Y/N)
    private String bybl; // 不予办理标志(Y/N)
    private String byts; // 不予退税标志(Y/N)

    public String getHgbgdh() {
        return hgbgdh;
    }

    public void setHgbgdh(String hgbgdh) {
        this.hgbgdh = hgbgdh;
    }

    public String getDlckhwzm() {
        return dlckhwzm;
    }

    public void setDlckhwzm(String dlckhwzm) {
        this.dlckhwzm = dlckhwzm;
    }

    public String getZbbl() {
        return zbbl;
    }

    public void setZbbl(String zbbl) {
        this.zbbl = zbbl;
    }

    public String getBybl() {
        return bybl;
    }

    public void setBybl(String bybl) {
        this.bybl = bybl;
    }

    public String getByts() {
        return byts;
    }

    public void setByts(String byts) {
        this.byts = byts;
    }
}
