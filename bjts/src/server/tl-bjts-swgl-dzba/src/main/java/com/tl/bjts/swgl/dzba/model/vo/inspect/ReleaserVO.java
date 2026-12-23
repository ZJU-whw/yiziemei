package com.tl.bjts.swgl.dzba.model.vo.inspect;

/**
 * @描述: 下达人返回对象
 * @作者: likun
 * @时间: 2022/12/12 19:03
 */
public class ReleaserVO {
    private String releaserCode; // 下达人代码
    private String releaser; // 	下达人名称

    public String getReleaserCode() {
        return releaserCode;
    }

    public void setReleaserCode(String releaserCode) {
        this.releaserCode = releaserCode;
    }

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }

    @Override
    public String toString() {
        return "ReleaserVO{" +
                "releaserCode='" + releaserCode + '\'' +
                ", releaser='" + releaser + '\'' +
                '}';
    }
}
