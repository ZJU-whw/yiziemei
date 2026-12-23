package com.tl.bjts.swgl.cxfw.model.vo;

/**
 * @author : sxf
 * @description : 国别字典vo
 * @date : 2025/11/6 17:17
 */
public class DmGbcodeVO {

    /**
     * 代码
      */
    private String gbCode;

    /**
     * 中文名
      */
    private String gbName;

    /**
     * 英文名
      */
    private String gbEname;


    public String getGbCode() {
        return gbCode;
    }

    public void setGbCode(String gbCode) {
        this.gbCode = gbCode;
    }

    public String getGbName() {
        return gbName;
    }

    public void setGbName(String gbName) {
        this.gbName = gbName;
    }

    public String getGbEname() {
        return gbEname;
    }

    public void setGbEname(String gbEname) {
        this.gbEname = gbEname;
    }


    @Override
    public String toString() {
        return "DmGbcodeVO{" +
                "gbCode='" + gbCode + '\'' +
                ", gbName='" + gbName + '\'' +
                ", gbEname='" + gbEname + '\'' +
                '}';
    }


}
