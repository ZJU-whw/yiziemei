package com.tl.bjts.fetch.data.service;

import com.tl.bjts.fetch.data.dao.jdgl.CktsSbMdtHzbProfileMapper;
import com.tl.bjts.fetch.data.dao.scmdts.SbMdtsHzbMapper;
import com.tl.bjts.fetch.data.dao.scmdts.SbMdtsLslvYsfwMapper;
import com.tl.bjts.fetch.data.dao.scmdts.SbMdtsMxbMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtHzbProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 说明：生产免抵退税汇总数据获取历史数据服务类
 * 作者：李坤
 * 时间：6/22/19
 */
@Service
public class MdtsHzService {
    @Autowired
    SbMdtsHzbMapper sbMdtsHzbMapper;
    @Autowired
    SbMdtsMxbMapper sbMdtsMxbMapper;
    @Autowired
    SbMdtsLslvYsfwMapper sbMdtsLslvYsfwMapper;
    @Autowired
    private CktsSbMdtHzbProfileMapper cktsSbMdtHzbProfileMapper;

    /**
     * 上年末汇总表
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map<String, Object> getSnmHzb(Map paramMap){
        return sbMdtsHzbMapper.selectBySssq4Snm(paramMap);
    }

    /**
     * 上期汇总表
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map<String, Object> getSqHzb(Map paramMap){
        return sbMdtsHzbMapper.selectBySssq4Sq(paramMap);
    }

    /**
     * 通过属期范围统计产生上期累计数据。
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map<String, Object> getSqHzbLj(Map paramMap){
        return sbMdtsHzbMapper.selectBySssqFw(paramMap);
    }

    /**
     * 获取上期汇总表数据（智能退税使用）
     * （包含申报汇总和对审汇总）
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<CktsSbMdtHzbProfile> getSqHzbForZnts(Map paramMap){
        String djxh = (String)paramMap.get("djxh");
        String sssq = (String)paramMap.get("sssq");
        return cktsSbMdtHzbProfileMapper.selectListForSq(djxh, sssq);
    }

}
