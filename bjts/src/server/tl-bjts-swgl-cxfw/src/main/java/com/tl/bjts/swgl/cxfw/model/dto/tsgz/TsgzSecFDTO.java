package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import org.apache.commons.lang3.StringUtils;

/**
 * @Author whg
 * @create 2023/6/9 13:58
 * @description：
 */
public class TsgzSecFDTO extends TsgzDTO{

    /**
     * 业务类型：
     * 1.服务贸易
     * 2.离境退税
     * 3.新业态
     * 4.特殊业务
     * 5.新光电
     */
    private String pYwlx;

    /**
     * 业务类型：
     * 1.外综服
     * 2.跨境电商（9610）
     * 3.跨境电商（9710）
     * 4.跨境电商（9810）
     * 5.服务贸易
     * 6.离境退税
     * 7.国产设备
     * 8.水电气退税
     * 9.市场采购
     * 10.二手车出口
     * 11.新能源
     * 12.锂电子蓄电池
     * 13.太阳能电池
     */
    private Integer ywlx;

    /**
     * 查询类型：1-下属税局，2-下属企业
     */
    private String type;

    /**
     * 是否是更多 1-是
     */
    private String moreFlag;

    public String getMoreFlag() {
        return moreFlag;
    }

    public void setMoreFlag(String moreFlag) {
        this.moreFlag = moreFlag;
    }

    public String getpYwlx() {
        return pYwlx;
    }

    public void setpYwlx(String pYwlx) {
        this.pYwlx = pYwlx;
    }

    public Integer getYwlx() {
        return ywlx;
    }

    public void setYwlx(Integer ywlx) {
        this.ywlx = ywlx;
    }

    public String getType() {
        if (StringUtils.isEmpty(type)){
            return "1";
        }
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
