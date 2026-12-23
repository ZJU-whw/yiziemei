package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.bo.CktsTyYwblxxBO;
import com.tl.bjts.swgl.dzba.model.bo.NsrxxEdocApplyBO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * @author : likun
 * @description : 定时任务mapper
 * @date : 2024/7/9 14:41
 */
@Repository
public interface ScheduleMapper {

    /**
     * 根据登记序号获取纳税人备案登记信息
     * @param djxh 登记序号
     * @param dbUserTssh 局端tssh用户前缀
     * @param dbUserAdmin 局端admin用户前缀
     * @return
     */
    List<NsrxxEdocApplyBO> getEdocApplyByDjxh(@Param("djxh") String djxh, @Param("dbUserTssh") String dbUserTssh, @Param("dbUserAdmin") String dbUserAdmin);

    /**
     *  获取在指定处理时间之内的业务办理信息列表
     * @param dealTimeLast 上次处理时间
     * @param dealTimeCur 当前处理时间
     * @return 业务办理信息列表
     */
    List<CktsTyYwblxxBO> listCktsTyYwblxx(@Param("dealTimeLast") Date dealTimeLast,
                                          @Param("dealTimeCur") Date dealTimeCur);
}
