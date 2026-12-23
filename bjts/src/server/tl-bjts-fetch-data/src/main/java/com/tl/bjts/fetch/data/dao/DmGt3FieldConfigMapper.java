package com.tl.bjts.fetch.data.dao;

import com.tl.bjts.fetch.data.model.domain.DmGt3FieldConfig;
import com.tl.bjts.fetch.data.utils.TlMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DmGt3FieldConfigMapper extends TlMapper<DmGt3FieldConfig> {
    List<DmGt3FieldConfig> selectDmGt3Fields(@Param("sbbdm") String sbbdm);
}