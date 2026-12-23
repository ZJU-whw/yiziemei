package com.tl.bjts.swgl.dzba.service.strategy.file;

import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.utils.SpringContextUtil;

/**
 * @描述: 产生文件策略类的管理
 * @作者: likun
 * @时间: 2021/3/25 22:27
 */
public class FileStrategyContext {
    /**
     * 根据业务类型初始化策略子类实例对象
     * @param bizType  业务类型
     * @return 策略子类实例对象
     */
    public static IFileStrategy getStrategy(String bizType){
        IFileStrategy fileStrategy = null;
        if(TlConstUtil.BUSITYPE_APPLY.equals(bizType) || TlConstUtil.BUSITYPE_RECEIPT.equals(bizType)){
             fileStrategy =  AttachFileStrategy.instance();
        }else if(TlConstUtil.BUSITYPE_INSPECT.equals(bizType)){
            fileStrategy =  EdocFileStrategy.instance();
        }
        fileStrategy.init();
        return fileStrategy;
    }
}
