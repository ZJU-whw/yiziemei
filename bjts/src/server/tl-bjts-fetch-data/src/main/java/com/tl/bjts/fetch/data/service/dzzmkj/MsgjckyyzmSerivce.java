package com.tl.bjts.fetch.data.service.dzzmkj;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.dao.DzzmkjMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.service.AbstractIteListData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2019-09-16
 * 描述：  准予免税购进出口卷烟证明
 */
@Service
public class MsgjckyyzmSerivce extends AbstractIteListData  {

    @Autowired
    DzzmkjMapper dzzmkjMapper;

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.msgjckyyzmMainSelect(parampMap);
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
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailSubList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.msgjckyyzmSubSelect(parampMap);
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

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailMainOne(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.msgjckyyzmMainOneSelect(parampMap);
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

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public List<Map> getList(Map parampMap) {
      return  null;
    }
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @ToLowerMapKey
    @Override
    public Map getStat(Map parampMap) {
        return null;
    }
}
