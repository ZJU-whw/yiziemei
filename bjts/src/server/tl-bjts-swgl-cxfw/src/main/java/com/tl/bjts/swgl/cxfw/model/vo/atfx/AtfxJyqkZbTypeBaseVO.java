package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-占比数据基础vo
 * @date : 2025/11/3 15:53
 */
public class AtfxJyqkZbTypeBaseVO {

    public AtfxJyqkZbTypeBaseVO() {
    }

    public AtfxJyqkZbTypeBaseVO(String type, List<AtfxJyqkZbBaseVO> zbMetaList) {
        this.type = type;
        this.zbMetaList = zbMetaList;
    }

    private String type;

    private List<AtfxJyqkZbBaseVO> zbMetaList;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<AtfxJyqkZbBaseVO> getZbMetaList() {
        return zbMetaList;
    }

    public void setZbMetaList(List<AtfxJyqkZbBaseVO> zbMetaList) {
        this.zbMetaList = zbMetaList;
    }


    @Override
    public String toString() {
        return "AtfxJyqkZbTypeBaseVO{" +
                "type='" + type + '\'' +
                ", zbMetaList=" + zbMetaList +
                '}';
    }
}
