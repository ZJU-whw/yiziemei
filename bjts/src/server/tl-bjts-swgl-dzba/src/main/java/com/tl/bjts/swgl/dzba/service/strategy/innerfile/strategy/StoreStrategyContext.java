package com.tl.bjts.swgl.dzba.service.strategy.innerfile.strategy;


import com.tl.bjts.swgl.dzba.service.strategy.innerfile.HuaweiYunObsHandle;
import com.tl.bjts.swgl.dzba.service.strategy.innerfile.InnerfileALYunOssHandle;
import com.tl.bjts.swgl.dzba.utils.SysConst;

/**
 * @描述: 存储策略管理类
 * @作者: likun
 * @时间: 2021/11/23 13:45
 */
public class StoreStrategyContext {
    /**
     * 根据存储使用服务商类型初始化策略子类实例对象
     * @param storeType  存储使用服务商类型
     * @return 策略子类实例对象
     */
    public static IStoreStrategy getStrategy(String storeType){
        IStoreStrategy storeStrategy = null;
        // 阿里云oss
        if(SysConst.STORETYPE_ALIYUN_OSS.equals(storeType)){
            storeStrategy =  InnerfileALYunOssHandle.instance();
        }else if(SysConst.STORETYPE_HUAWEIYUN_OBS.equals(storeType)){ //华为云obs
            storeStrategy =  HuaweiYunObsHandle.instance();
        }
        storeStrategy.init();
        return storeStrategy;
    }
}
