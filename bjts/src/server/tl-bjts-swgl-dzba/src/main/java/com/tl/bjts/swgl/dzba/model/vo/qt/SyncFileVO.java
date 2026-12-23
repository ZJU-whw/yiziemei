package com.tl.bjts.swgl.dzba.model.vo.qt;

/**
 * @描述: 同步文件返回对象
 * @作者: likun
 * @时间: 2021/10/27 14:14
 */
public class SyncFileVO {
    private String nsrdzdah;
    private String content;

    public String getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(String nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "SyncFileVO{" +
                "nsrdzdah='" + nsrdzdah + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
