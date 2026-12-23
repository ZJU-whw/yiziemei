package com.tl.bjts.swgl.cxfw.model.vo.atfx;


import java.util.List;

/**
 * @author : sxf
 * @description : 查询企业经营情况-概要信息 返回vo
 * @date : 2025/10/31 10:54
 */
public class AtfxJyqkGyxxQueryResVO {

    private String type;

    private List<AtfxJyqkGyxxQssjVO> qssjMetaList;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<AtfxJyqkGyxxQssjVO> getQssjMetaList() {
        return qssjMetaList;
    }

    public void setQssjMetaList(List<AtfxJyqkGyxxQssjVO> qssjMetaList) {
        this.qssjMetaList = qssjMetaList;
    }


    @Override
    public String toString() {
        return "AtfxJyqkGyxxQueryResVO{" +
                "type='" + type + '\'' +
                ", qssjMetaList=" + qssjMetaList +
                '}';
    }

}
