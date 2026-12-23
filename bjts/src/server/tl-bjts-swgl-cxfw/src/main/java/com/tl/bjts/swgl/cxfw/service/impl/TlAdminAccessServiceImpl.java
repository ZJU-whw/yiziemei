package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.TlAdminAccessMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.vo.DmGbcodeVO;
import com.tl.bjts.swgl.cxfw.model.vo.DmSwjgVO;
import com.tl.bjts.swgl.cxfw.service.ITlAdminAccessService;
import com.tl.common.ext.utils.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author : sxf
 * @description : tl_admin 数据源处理实现类
 * @date : 2025/11/5 17:04
 */
@Service
public class TlAdminAccessServiceImpl implements ITlAdminAccessService {

    @Autowired
    private TlAdminAccessMapper tlAdminAccessMapper;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<DmSwjgVO> querySwjgMetaBySwjgDm(List<String> swjgDmList) {
        if (CollectionUtils.isEmpty(swjgDmList)) {
            return new ArrayList<>();
        }
        return tlAdminAccessMapper.querySwjgMetaBySwjgDm(swjgDmList);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public Map<String, String> querySwjgMcBySwjgDm(List<String> swjgDmList) {
        List<DmSwjgVO> swjgList = this.querySwjgMetaBySwjgDm(swjgDmList);
        return swjgList.stream().collect(Collectors.toMap(DmSwjgVO::getSwjgDm, DmSwjgVO::getSwjgMc, (v1, v2) -> v1));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<DmGbcodeVO> queryGbcodeMetaByDm(List<String> dmList) {
        if (CollectionUtils.isEmpty(dmList)) {
            return new ArrayList<>();
        }
        return tlAdminAccessMapper.queryGbcodeMetaByDm(dmList);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public Map<String, String> queryGbcodeMcByDm(List<String> dmList) {
        List<DmGbcodeVO> swjgList = this.queryGbcodeMetaByDm(dmList);
        return swjgList.stream().collect(Collectors.toMap(DmGbcodeVO::getGbCode, DmGbcodeVO::getGbName, (v1, v2) -> v1));
    }

}
