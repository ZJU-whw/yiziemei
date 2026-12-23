package com.tl.bjts.fetch.data.service.basedata;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.dao.TlHistoryBaseDataQueryMapper;
import com.tl.bjts.fetch.data.service.AbstractIteListData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-24
 * 描述：     退税退还书服务类
 */
@Service
public class TsthsSerivce  extends AbstractIteListData  {

    @Autowired
    TlHistoryBaseDataQueryMapper historyMapper;


    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList=historyMapper.TsthsQueryDetailFormInner(parampMap);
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
        if ("Y".equals(parampMap.get("NeedStat"))){

        }
        return res;
    }
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    @ToLowerMapKey
    @Override
    public List<Map> getList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        return historyMapper.TsthsQueryListFormInner(parampMap);
    }
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public Map getStat(Map parampMap) {
        return null;
    }
}
