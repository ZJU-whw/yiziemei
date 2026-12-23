package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.AtfxYdfxYzjl;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxYdfxYzjlVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @description 企业疑点分析指标对应阈值记录表 Mapper
 * @author: mamf
 * @date: 2026/10/19
 */
@Repository
public interface AtfxYdfxYzjlMapper {

    /**
     * 按 (UUID, BUSINESS_TYPE) 落库：不存在则插入，存在且参数变化则更新
     *
     * @param model 记录
     * @return 影响行数
     */
    int mergeYzjl(AtfxYdfxYzjl model);

    /**
     * 查询某台账下全部指标的最近一次记录（参数JSON + 记录数），供前端回填与菜单计数
     *
     * @param uuid 台账UUID
     * @return 记录列表
     */
    List<AtfxYdfxYzjlVO> selectByUuid(@Param("uuid") String uuid);
}
