package com.tl.bjts.swgl.cxfw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.AjxxJsxtMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxExtractQueryService;

/**
 * 说明：案件信息传递单「金三提取」查询服务实现（数据源 JSXT）
 * 作者：Mamf
 * 日期：2026-11-27
 */
@Service
public class AjxxExtractQueryServiceImpl implements AjxxExtractQueryService {

    @Resource
    private AjxxJsxtMapper ajxxJsxtMapper;

    @Resource
    private AppProperties appProperties;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<RcglAjxxcdModel> extract() {
        return ajxxJsxtMapper.selectExtractList(appProperties.getAjxxExtractLookbackDays());
    }
}
