package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.utils.TypeServiceEnum;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * @描述: 单证备案工厂类
 * @作者: likun
 * @时间: 2021/3/17 19:18
 */
public class DzbaServiceFactory {
    private DzbaServiceFactory() {
    }
    /**
     * 根据任务类型创建不同的业务服务实例
     * @param taskType 任务类型
     * @return 各业务服务实例
     */
    public static AbstractDzbaService instance(String taskType){
        //如果业务id为空，设置默认值
        if(StringUtils.isBlank(taskType)){
           return null;
        }
        //获取taskType对应的服务名
        TypeServiceEnum serviceEnum = TypeServiceEnum.getServiceEnumByType(taskType);
        String serviceName = serviceEnum.getServiceName();
        //根据服务名获取引子服务对象
        AbstractDzbaService introduction = (AbstractDzbaService)SpringContextUtil.getBean(serviceName);
        //获取真正的服务实例并初始化实例中参数与
        AbstractDzbaService dzbaService = introduction.instance();
        return dzbaService;
    }
}
