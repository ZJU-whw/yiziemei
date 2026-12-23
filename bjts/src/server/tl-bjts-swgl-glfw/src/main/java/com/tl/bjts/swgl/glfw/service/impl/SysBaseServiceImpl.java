package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.JdglMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.dao.TlSWJGProfileMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfile;
import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfileExample;
import com.tl.bjts.swgl.glfw.model.vo.common.SysDictVO;
import com.tl.bjts.swgl.glfw.service.SysBaseService;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2017/7/17.
 * @Description:
 */
@Service
public class SysBaseServiceImpl implements SysBaseService {
    @Autowired
    TlSWJGProfileMapper swjgProfileMapper;

    @Autowired
    JdglMapper jdglMapper;

    @Autowired
    TlMapper tlMapper;

    @Override
    public List<TlSWJGProfile> getSwjgxxByParDm(String swjgDm, String swjgBz) {
        List<TlSWJGProfile> retList;
        TlSWJGProfileExample exp=new TlSWJGProfileExample();
        TlSWJGProfileExample.Criteria criteria = exp.createCriteria();
        criteria.andSwjgDmSjEqualTo(swjgDm);
        if("1".equals(swjgBz)){
            criteria.andTsjgBzEqualTo(swjgBz);
            criteria.andQybzEqualTo("Y");
        }else{
            criteria.andSwjgBzEqualTo(swjgBz);
            criteria.andQybzEqualTo("Y");
        }

        exp.setOrderByClause("swjg_dm desc ");
        retList = swjgProfileMapper.selectByExample(exp);
        return retList;
    }

    @Override
    public List<TlSWJGProfile> querySwjgState(Map<String, String> map) {
        return jdglMapper.querySwjgState(map);
    }

    @Override
    public List<SysDictVO> getDictInfoByDtype(Map<String,Object> map) {
        String dtype = (String)map.get("dtype");
        if(StringUtils.isBlank(dtype)){
            throw new BusinessException("字典类型不能为空");
        }
        return tlMapper.getDictInfoByDtype(dtype);
    }

}
