package com.tl.bjts.fetch.data.dao.jdgl;

import com.tl.bjts.fetch.data.model.dto.HisDataDownloadDTO;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtHzbProfile;
import com.tl.bjts.fetch.data.utils.TlMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CktsSbMdtHzbProfileMapper extends TlMapper<CktsSbMdtHzbProfile> {
    /**
     *  获取汇总表数据
     * @param dto HisDataDownloadDTO
     * @return
     */
    List<CktsSbMdtHzbProfile> selectList(HisDataDownloadDTO dto);

    /**
     *  获取上期汇总表数据（包含申报汇总和对审汇总）
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @return
     */
    List<CktsSbMdtHzbProfile> selectListForSq(@Param("djxh") String djxh, @Param("sssq") String sssq);
}