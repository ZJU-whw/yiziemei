package com.tl.bjts.swgl.dzba.model.dto.rcgl;


/**
 * @description 附件申报任务查询参数
 * @author: Mamf
 * @date: 2025/2/25 10:34
 */
public class FjsbQueryDTO extends com.tl.bjts.swgl.dzba.model.dto.BaseListDTO {

    private String djxh;

    private String sbywMc;

    private String sbywDm;

    private String sbnyStart;

    private String sbnyEnd;

    private String ffbz;

    public String getSbywDm() {
        return this.sbywDm;

    }

    public void setSbywDm(String sbywDm) {
        this.sbywDm = sbywDm;
    }

    public String getFfbz() {
        return this.ffbz;

    }

    public void setFfbz(String ffbz) {
        this.ffbz = ffbz;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSbywMc() {
        return this.sbywMc;

    }

    public void setSbywMc(String sbywMc) {
        this.sbywMc = sbywMc;
    }

    public String getSbnyStart() {
        return this.sbnyStart;

    }

    public void setSbnyStart(String sbnyStart) {
        this.sbnyStart = sbnyStart;
    }

    public String getSbnyEnd() {
        return this.sbnyEnd;

    }

    public void setSbnyEnd(String sbnyEnd) {
        this.sbnyEnd = sbnyEnd;
    }
}
