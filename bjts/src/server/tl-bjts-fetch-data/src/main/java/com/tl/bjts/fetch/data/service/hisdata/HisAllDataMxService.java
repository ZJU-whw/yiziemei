package com.tl.bjts.fetch.data.service.hisdata;


import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.service.MapperFactory;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


/**
 * 作者:     zhouxi
 * 创建时间： 2019-06-06
 * 描述：    历史数据查询 用于查询审批结束的数据
 *           按条件查询所有的历史明细
 */
@Service
public class HisAllDataMxService extends AbstractHisData{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    TlHistoryMxDataMapper tlHistoryMxDataMapper;

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @Override
    public List<Map> getList(Map parampMap) {
        String namespace=(String) parampMap.get("namespace");
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
//        PageHelper.offsetPage(offset,size);

        //分页
        RowBounds rowBounds = new RowBounds(offset, size);
        return MapperFactory.createMapper(namespace).selectSbmxls(parampMap,rowBounds);
    }
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @Override
    public Map getStat(Map parampMap) {
        String namespace=(String) parampMap.get("namespace");
        return MapperFactory.createMapper(namespace).selectSbmxlsStat(parampMap);
    }

    /**
     * 根据企业海关代码查询登记序号
     * @param parampMap
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public void  addCpcode(Map parampMap){
        String qyhgdm = (String) parampMap.get("qyhgdm");
        parampMap.put("djxh",tlHistoryMxDataMapper.selectCpcodeByQyhgdm(qyhgdm));
        if(parampMap.get("djxh")==null){
            throw new BusinessException("未查询到企业海关代码，" + qyhgdm + "的纳税人登记信息");
        }
    }

    /**
     * 根据企业海关代码查询登记序号
     * @param qyhgdm  企业海关代码
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public String  addCpcode(String qyhgdm){
        if (StringUtils.isBlank(qyhgdm)){
            return null;
        }
        return tlHistoryMxDataMapper.selectCpcodeByQyhgdm(qyhgdm);
    }

}



