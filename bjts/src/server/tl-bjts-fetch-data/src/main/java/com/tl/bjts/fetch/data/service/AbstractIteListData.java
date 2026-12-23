package com.tl.bjts.fetch.data.service;

import com.github.pagehelper.Page;

import com.tl.bjts.fetch.data.model.TLITEListInfo;
import org.springframework.aop.framework.AopContext;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-24
 * 描述：     获取基础数据抽象类
 */
public abstract class AbstractIteListData {
    public TLITEListInfo getITEList(Map parampMap){
        AbstractIteListData proxy=(AbstractIteListData) AopContext.currentProxy();
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList=proxy.getList(parampMap);
        Page<Map> page = (Page<Map>) resList;
        res.setDetails(page.getResult());
        res.setOffset(offset);
        res.setSize(size);
        res.setTotal(Integer.valueOf((int)page.getTotal()));
        /* 是否需要进行特殊统计
         * 若只是单纯的用来分页，则使用PageHelper
         * 若需要统计某些金额及特殊值，需要在inner 服务中插入参数
         * NeedStat Y
         */
        if (parampMap.get("NeedStat")!=null&&
                "Y".equals(parampMap.get("NeedStat"))){
            Map stat=proxy.getStat(parampMap);
            res.setStat(stat);
        }
        return res;
    }
    public abstract List<Map> getList(Map parampMap);

    public abstract Map getStat(Map parampMap);
}
