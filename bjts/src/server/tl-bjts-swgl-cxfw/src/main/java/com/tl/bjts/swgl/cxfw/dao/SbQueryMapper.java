package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.*;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by THINK on 2019/12/14.
 */
@Repository
public interface SbQueryMapper {

    // 根据流程受理ID 获取
    SbScmdtSbsjVO queryScsbsj(String lcslid);

    // 查询购进自用货物申报数据
    List<SbGjzyhwSbsjVO> queryGjzyhwSbsj(String lcslid);

    // 查询外综服申报数据
    SbWzfSbsjVO queryWzfSbsj(String lcslid);

    SbFwmySbsjVO queryFwmySbsj(String lcslid);

}
