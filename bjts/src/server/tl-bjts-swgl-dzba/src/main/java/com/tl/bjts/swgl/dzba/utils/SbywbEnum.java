package com.tl.bjts.swgl.dzba.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * @描述: 申报业务表 对应mapper 枚举类
 * @作者: likun
 * @时间: 2021/3/18 20:31
 */
public enum SbywbEnum {
    SC_MXB(TlConstUtil.SBYWBDM_SC_MDT,"catalogScMxbMapper"),
    WM_CKMX(TlConstUtil.SBYWBDM_WM_MTS,"catalogWmMxbMapper"),
    WZF_DBTS(TlConstUtil.SBYWBDM_WZF_DBTS,"catalogWzfDbtsMapper"),
    ;
    private  String sbywb;
    private  String mapperName;


    SbywbEnum(String sbywb, String mapperName) {
        this.sbywb = sbywb;
        this.mapperName = mapperName;
    }

    public String getSbywb() {
        return sbywb;
    }

    public void setSbywb(String sbywb) {
        this.sbywb = sbywb;
    }

    public String getMapperName() {
        return mapperName;
    }

    public void setMapperName(String mapperName) {
        this.mapperName = mapperName;
    }

    /**
     * 根据sbbdm获取对应的枚举对象
     * @param sbywb   申报业务表
     * @return sbbdm对应的枚举对象
     */
    public static SbywbEnum getMapperNameBySbbdm(String sbywb){
        for(SbywbEnum sbywbEnum : SbywbEnum.values()){
            if(StringUtils.equals(sbywb, sbywbEnum.getSbywb())){
                return sbywbEnum;
            }
        }
        return null;
    }
}
