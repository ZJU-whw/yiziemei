package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.dao.ShxtMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.model.bo.NsrxxKzxxBO;
import com.tl.bjts.swgl.dzba.model.bo.ShxtDjxxBO;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.service.IShxtService;
import com.tl.common.ext.utils.CollectionUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @描述: 审核系统服务实现
 * @作者: likun
 * @时间: 2021/4/8 15:28
 */
@Service
public class ShxtServiceImpl implements IShxtService{
    @Autowired
    ShxtMapper shxtMapper;

    @Override
    public HgbgdInfo getBgdDataBjts3(String bgdh) {
        return shxtMapper.getBgdDataBjts3(bgdh);
    }

    @Override
    public HgbgdInfo getBgdDataBjts4(String djxh,String bgdh) {
        return shxtMapper.getBgdDataBjts4(djxh,bgdh);
    }

    @Override
    public HgbgdInfo getBgdDataBjts4FromDlzm(String djxh, String dlzmhm) {
        return shxtMapper.getBgdDataBjts4FromDlzm(djxh,dlzmhm);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public ShxtDjxxBO getNsrDjxxFromJsxt(String nsrsbh) {
        List<ShxtDjxxBO> list = shxtMapper.getNsrDjxxFromJsxt(nsrsbh);
        return !CollectionUtils.isEmpty(list) ? list.get(0) : null;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<NsrxxKzxxBO> getFlglcdFromJsxt(String djxh, List<String> kzlxList) {
        return shxtMapper.getKznrFromJsxt(djxh, kzlxList);
    }
}
