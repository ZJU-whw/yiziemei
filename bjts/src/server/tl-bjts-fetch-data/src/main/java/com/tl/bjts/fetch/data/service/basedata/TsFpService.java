package com.tl.bjts.fetch.data.service.basedata;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.dao.TlHistoryBaseDataQueryMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.service.AbstractIteListData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-22
 * 描述：
 */
@Service
public class TsFpService extends AbstractIteListData {

   @Autowired
   TlHistoryBaseDataQueryMapper historyMapper;


    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public List<Map> getList(Map parampMap){
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        return historyMapper.TsFpQueryListFormInner(parampMap);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    // 有无需要特殊处理的统计值
    public Map getStat(Map parampMap){
        return historyMapper.TsFpQueryListFormInnerStat(parampMap);

    }

    


}
