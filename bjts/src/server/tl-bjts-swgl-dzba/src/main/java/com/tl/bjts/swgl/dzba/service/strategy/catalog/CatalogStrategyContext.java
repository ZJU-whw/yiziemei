package com.tl.bjts.swgl.dzba.service.strategy.catalog;

import com.tl.bjts.swgl.dzba.utils.TlConstUtil;

/**
 * @描述: 产生备案目录策略类的管理
 * @作者: likun
 * @时间: 2021/3/18 19:20
 */
public class CatalogStrategyContext {
    /**
     * 根据便捷退税大版本 初始化策略子类实例对象
     * @param bjtsVersion  便捷退税大版本
     * @return 策略子类实例对象
     */
    public static ICatalogStrategy getStrategy(String bjtsVersion){
       if(bjtsVersion.equals(TlConstUtil.BJTS_VERSION_4JS)){
            return Bjts4JsCatalogStrategy.instance();
        }
        return null;
    }
}
