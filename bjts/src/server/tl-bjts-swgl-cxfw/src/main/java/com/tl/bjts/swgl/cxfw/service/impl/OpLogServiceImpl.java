package com.tl.bjts.swgl.cxfw.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.dao.OpLogMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.dto.common.OpLogDTO;
import com.tl.bjts.swgl.cxfw.service.OpLogService;

/**
 * 说明：操作留痕服务实现
 * 说明：留痕表位于 TL_ADMIN，与业务表分属不同数据源，写入前切换数据源
 * 说明：本类须为独立 Bean，切面同类自调会导致数据源切换与切面均失效
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class OpLogServiceImpl implements OpLogService {

    @Resource
    private OpLogMapper opLogMapper;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public void save(OpLogDTO dto) {
        if (dto == null) {
            return;
        }
        opLogMapper.insert(dto);
    }
}
