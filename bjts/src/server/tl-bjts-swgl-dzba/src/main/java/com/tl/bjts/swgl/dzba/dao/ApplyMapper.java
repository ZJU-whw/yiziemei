package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyNotQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyNotQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyQueryVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplyMapper {

    /**
     * 查询资格申请列表
     * @param dto ApplyQueryDTO
     * @return List<ApplyQueryVO>
     */
    List<ApplyQueryVO> queryApplyList(ApplyQueryDTO dto);

    /**
     * 查询资格申请列表 记录数
     * @param dto ApplyQueryDTO
     * @return 记录数
     */
    Long queryApplyList_Stat(ApplyQueryDTO dto);

    /**
     * 资格申请-更新审核结果
     * @param id  资格申请表id
     * @param result  资格申请通过标志
     * @return 是否更新成功
     */
    int updateResultById(@Param("id") Long id,@Param("result") String result);

    /**
     * 未开通数字化单证备案企业查询
     * @param dto
     * @return
     */
    List<ApplyNotQueryVO> listApplyNot(ApplyNotQueryDTO dto);

}