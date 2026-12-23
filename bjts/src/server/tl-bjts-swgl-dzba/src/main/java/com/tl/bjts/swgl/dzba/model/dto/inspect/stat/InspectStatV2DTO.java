package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 单证备案2.0-查询统计
 * @作者: likun
 * @时间: 2022/3/2 18:59
 */
public class InspectStatV2DTO extends BaseListDTO {
    // 税务机关代码
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgdm;
    // 统计开始时间
    @NotEmpty(msg = "统计日期不能为空")
    private Date timeStart;
    // 统计截止时间
    @NotEmpty(msg = "统计日期不能为空")
    private Date timeEnd;

    /**
     * 分类管理等级（全部、A、B、C、D）
     */
    private String flglcd;

    /**
     * 退税计算方式(1：免抵退；2：免退税；3：免税；9：其他)
     */
    private String jsmode;

    /**
     * 核查情况（0-未核查 1-已核查）
     */
    private String hcqk;

    /**
     *  下达人
     */
    private String releaser;

    /**
     * 分组分型，1：按月度分组，2：按下达人分组，如果多个的话，以英文状态逗号隔开
     */
    private String groupSet;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public Date getTimeStart() {
        return timeStart;
    }

    public void setTimeStart(Date timeStart) {
        this.timeStart = timeStart;
    }

    public Date getTimeEnd() {
        return timeEnd;
    }

    public void setTimeEnd(Date timeEnd) {
        this.timeEnd = timeEnd;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getJsmode() {
        return jsmode;
    }

    public void setJsmode(String jsmode) {
        this.jsmode = jsmode;
    }

    public String getHcqk() {
        return hcqk;
    }

    public void setHcqk(String hcqk) {
        this.hcqk = hcqk;
    }

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }

    public String getGroupSet() {
        return groupSet;
    }

    public void setGroupSet(String groupSet) {
        this.groupSet = groupSet;
    }

    @Override
    public String toString() {
        return "InspectStatV2DTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", timeStart=" + timeStart +
                ", timeEnd=" + timeEnd +
                ", flglcd='" + flglcd + '\'' +
                ", jsmode='" + jsmode + '\'' +
                ", hcqk='" + hcqk + '\'' +
                ", releaser='" + releaser + '\'' +
                ", groupSet='" + groupSet + '\'' +
                '}';
    }
}
