package com.tl.bjts.fetch.data.service.basedata;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.dao.TlHistoryBaseDataQueryMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.service.AbstractIteListData;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-24
 * 描述：     获取审批通知单服务类
 */
@Service
public class SptzdService extends AbstractIteListData {


    @Autowired
    TlHistoryBaseDataQueryMapper historyMapper;

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public List<Map> getList(Map parampMap) {
        // 只会存在一条结果
        int offset = 0;
        int size = 1;
        PageHelper.offsetPage(offset, size);
        return historyMapper.getSptzdFormJgb(parampMap);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public Map getStat(Map parampMap) {
        return null;
    }
}
