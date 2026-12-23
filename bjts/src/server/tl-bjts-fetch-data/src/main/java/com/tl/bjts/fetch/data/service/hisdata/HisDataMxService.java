package com.tl.bjts.fetch.data.service.hisdata;


import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.service.MapperFactory;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-29
 * 描述：    历史数据查询 用于查询审批结束的数据
 *          某一次的历史数据查询 按流程受理ID 查询
 */
@Service
public class HisDataMxService extends AbstractHisData{


    /** 此处可能切换数据源 可能到时候会使用历史库数据源 历史库数据源待定
     * 获取具体业务表明细
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<Map> getList(Map parampMap) {
        String namespace=(String) parampMap.get("namespace");
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        return MapperFactory.createMapper(namespace).selectHisMx(parampMap);
    }
    /** 此处可能切换数据源 可能到时候会使用历史库数据源 历史库数据源待定
     * 获取具体业务表统计值（常见如 生产明细表金额统计值等）
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map getStat(Map parampMap) {
        String namespace=(String) parampMap.get("namespace");
        return MapperFactory.createMapper(namespace).selectHisMxStat(parampMap);
    }




}
