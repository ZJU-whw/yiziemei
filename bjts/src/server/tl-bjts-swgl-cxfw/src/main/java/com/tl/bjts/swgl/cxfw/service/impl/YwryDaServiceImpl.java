package com.tl.bjts.swgl.cxfw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.dao.YwryDaMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryArchiveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaService;

/**
 * 说明：档案信息库（税务端第三个菜单）查询服务实现
 * 说明：数据源统一 TL_TSSH；列表读 YWRY_DA，tab1 读 YWRY_BA，tab2 读 YWRY_FXMK，均不做辖区过滤
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class YwryDaServiceImpl implements YwryDaService {

    @Resource
    private YwryDaMapper daMapper;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryArchiveListVO> queryArchiveList(YwryArchiveDTO dto) {
        return daMapper.queryArchiveList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwryArchiveDetailVO detail(String zjhm) {
        return daMapper.queryArchiveDetail(zjhm);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryQueryBaVO> baList(String zjhm) {
        return daMapper.queryBaListByZjhm(zjhm);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryFxmkRowVO> fxmkList(String zjhm) {
        return daMapper.queryFxmkListByZjhm(zjhm);
    }
}
