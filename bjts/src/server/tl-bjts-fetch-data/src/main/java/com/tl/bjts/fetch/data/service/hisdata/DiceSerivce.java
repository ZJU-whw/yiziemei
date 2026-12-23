package com.tl.bjts.fetch.data.service.hisdata;

import com.tl.bjts.fetch.data.dao.DmGt3FieldConfigMapper;
import com.tl.bjts.fetch.data.dao.DmGt3TblConfigMapper;
import com.tl.bjts.fetch.data.model.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-06-06
 * 描述：     缓存对应的云平台 ，局端字段配置关系服务
 */
@Service
public class DiceSerivce {
    @Autowired
    DmGt3FieldConfigMapper fieldMapper;
    @Autowired
    DmGt3TblConfigMapper tableMapper;
    // 使用的是默认数据源
    public List<DmGt3FieldConfig> getFileList(String sbbdm){
        List<DmGt3FieldConfig> fieldList=fieldMapper.selectDmGt3Fields(sbbdm);
        return fieldList;
    }
    // 使用的是默认数据源
    public DmGt3TblConfig getNameSpace(String sbbdm){
        Example example=new Example(DmGt3TblConfig.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("sbbDm",sbbdm);

        List<DmGt3TblConfig> var=tableMapper.selectByExample(example);
        if (var!=null&&var.size()>0){
            DmGt3TblConfig obj=var.get(0);
            return obj;
        }
        return null;
    }
}
