package com.tl.bjts.swgl.dzba.model.dto.file;

/**
 * @Description: 文件加签盖章
 * @Author 王兆阳
 * @Date 2022/1/24 16:14
 * @Version 1.0
 */
public class SignFileDTO {
    private String b64file; // base64编码
    private int pageIndex; // 加签的页码
    private int ulx; // 横坐标
    private int uly; // 纵坐标
    private String swjg_dm; // 税务机关代码
    private String wslx; // 文书类型
    private String sealTyp = "1";

    public String getB64file() {
        return b64file;
    }

    public void setB64file(String b64file) {
        this.b64file = b64file;
    }

    public int getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(int pageIndex) {
        this.pageIndex = pageIndex;
    }

    public int getUlx() {
        return ulx;
    }

    public void setUlx(int ulx) {
        this.ulx = ulx;
    }

    public int getUly() {
        return uly;
    }

    public void setUly(int uly) {
        this.uly = uly;
    }

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getWslx() {
        return wslx;
    }

    public void setWslx(String wslx) {
        this.wslx = wslx;
    }

    public String getSealTyp() {
        return sealTyp;
    }

    public void setSealTyp(String sealTyp) {
        this.sealTyp = sealTyp;
    }
}
