package com.tl.bjts.fetch.data.service.dzzmkj;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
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
 * 创建时间： 2019-09-14
 * 描述：  来料加工免税证明
 */
@Service
public class LljgmszmSerivce extends AbstractIteListData  {

    @Autowired
    DzzmkjMapper dzzmkjMapper;

    @Autowired
    BjtsMapper bjtsMapper;

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.lljgmszmMainSelect(parampMap);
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
        List<Map> resList = dzzmkjMapper.lljgmszmSubSelect(parampMap);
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
        List<Map> resList = dzzmkjMapper.lljgmszmMainOneSelect(parampMap);


        //切换数据源
        MultipleDataSourceHolder.clearDBType();
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
        Map map = resList.get(0);
        if(map !=null){
            String swjgJc = bjtsMapper.selectSwjgjcBySwjgdm ((String) map.get("scdwswjg"));
            map.put("scdwswjgmc",swjgJc);
        }

        MultipleDataSourceHolder.clearDBType();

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
