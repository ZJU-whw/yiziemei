package com.tl.bjts.fetch.data.service.dzzmkj;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.aop.ToLowerMapKey;
import com.tl.bjts.fetch.data.dao.DzzmkjMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.service.AbstractIteListData;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2019-09-14
 * 描述：  出口转内销证明
 */
@Service
public class CkznxzmSerivce extends AbstractIteListData  {

    @Autowired
    DzzmkjMapper dzzmkjMapper;

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo getDetailList(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.ckznxzmMainSelect(parampMap);

        for (Map objMap : resList) {

            String lcslid = (String)objMap.get("LCSLID");

            String cjrdm = (String) objMap.get("cjr");


            if(StringUtils.isNotBlank(cjrdm)){
                String cjr = dzzmkjMapper.selectCjrmc(cjrdm);
                objMap.put("cjr",cjr);
            }

            String fsr = dzzmkjMapper.selectFsr(lcslid);
            objMap.put("fsr",fsr);


        }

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
        List<Map> resList = dzzmkjMapper.ckznxzmSubSelect(parampMap);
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
    public TLITEListInfo getDetailSubTotal(Map parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList = dzzmkjMapper.ckznxzmSubTotalSelect(parampMap);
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
        List<Map> resList = dzzmkjMapper.ckznxzmMainOneSelect(parampMap);

        Map map = resList.get(0);
        if(map!=null){
            String lcslid = (String)map.get("LCSLID");


            String cjrdm = (String) map.get("cjr");

            String cjr = dzzmkjMapper.selectCjrmc(cjrdm);

            String fsr = dzzmkjMapper.selectFsr(lcslid);

            for (Map objMap : resList) {
                objMap.put("fsr",fsr);
                objMap.put("cjr",cjr);
            }

        }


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
