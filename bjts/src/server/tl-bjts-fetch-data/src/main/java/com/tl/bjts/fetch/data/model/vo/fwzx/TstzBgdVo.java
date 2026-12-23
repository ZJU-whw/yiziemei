package com.tl.bjts.fetch.data.model.vo.fwzx;

import java.util.List;

/**
 * @描述: 退税台账报关单
 * @作者: likun
 * @时间: 2021/1/22 16:15
 */
public class TstzBgdVo {
    private List<BgdMainVo> bgdMainListVo;
    private List<BgdSubVo> bgdSubListVo ;

    public List<BgdMainVo> getBgdMainListVo() {
        return bgdMainListVo;
    }

    public void setBgdMainListVo(List<BgdMainVo> bgdMainListVo) {
        this.bgdMainListVo = bgdMainListVo;
    }

    public List<BgdSubVo> getBgdSubListVo() {
        return bgdSubListVo;
    }

    public void setBgdSubListVo(List<BgdSubVo> bgdSubListVo) {
        this.bgdSubListVo = bgdSubListVo;
    }
}
