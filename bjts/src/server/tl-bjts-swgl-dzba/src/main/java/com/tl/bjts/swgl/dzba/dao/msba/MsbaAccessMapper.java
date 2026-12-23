package com.tl.bjts.swgl.dzba.dao.msba;

import org.springframework.stereotype.Repository;

/**
 * @author : likun
 * @description : 无票免税备案
 * @date : 2024/6/16 17:23
 */
@Repository
public interface MsbaAccessMapper {
    /**
     * 根据id更新免税备案审核信息{审批信息、经办人}
     * @param id
     * @return
     */
    int updateMsbaApproveInfo(Long id);
}
