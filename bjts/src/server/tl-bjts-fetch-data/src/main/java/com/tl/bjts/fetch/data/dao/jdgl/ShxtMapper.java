package com.tl.bjts.fetch.data.dao.jdgl;

import com.tl.bjts.fetch.data.model.jdgl.domain.FgLogDzdzzm;
import com.tl.bjts.fetch.data.utils.TlMapper;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public interface ShxtMapper {
    /**
     * 从业务流程信息表中获取相关的数据
     * @param lcslid
     * @return
     */
    Map selectFromYwlcInfo(String lcslid);

    /**
     * 从审核主表中获取相关的数据
     * @param lcslid
     * @return
     */
    Map selectFromShMain(String lcslid);
}