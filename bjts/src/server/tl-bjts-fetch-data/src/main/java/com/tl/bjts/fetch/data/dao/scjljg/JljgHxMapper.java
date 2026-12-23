package com.tl.bjts.fetch.data.dao.scjljg;

import com.tl.bjts.fetch.data.model.domain.jljghx.HxSbbUpdate;
import com.tl.bjts.fetch.data.model.domain.jljghx.Rwtxb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * @描述:进料加工核销（用于反馈申请，生成核销表）
 * @作者: likun
 * @时间: 2020/12/3 10:27
 */
@Repository
public interface JljgHxMapper {
    /**
     * 获取反馈申请和生成核销表的任务
     * @param rwztDm  任务状态代码
     * @return 待处理的任务
     */
     List<Rwtxb> rwtxbList(@Param("rwzt_dm") String rwztDm);

    /**
     * 更新任务提醒表
     * @param rwtxb
     * @return
     */
     int updateRwtxb(Rwtxb rwtxb);

    /**
     * 查询核销反馈的业务表
     * @return
     */
     List<Map<String,Object>> selectHxFkTbl();

    /**
     * 根据表名查询字段信息
     * @param tableName
     * @return
     */
    List<Map<String,Object>> selectFieldByTblname(String tableName);

    /**
     * 插入数据反馈表表记录
     * @param paramMap
     * @return
     */
    int insertHisSjfk(Map paramMap);

    /**
     * 根据申报id删除进料加工核销申报表数据
     * @param sbid 申报id
     * @return
     */
    int deleteJljgHxsbbBySbid(Long sbid);

    /**
     * i插入数据进料加工核销申报表数据
     * @param paramMap
     * @return
     */
    int insertJljgHxsbb(Map paramMap);

    /**
     * 更新进料加工核销表实际分配率（如果小于0，则赋值为0,如果大于100，则赋值100）
     * @param sbid 申报id
     * @return
     */
    int updateHxsbbFplv(Long sbid);

    /**
     * 更新进料加工核销表所属年
     * @param sbid 申报id
     * @param ssyear 所属年度
     * @return
     */
    int updateHxsbbSsyear(@Param("sbid") Long sbid,@Param("ssyear") String ssyear);

    /**
     * 更新进料加工核销表中的已申报出口额、应调整免抵退税额、应调整不得免征和抵扣税额
     * @param hxSbbUpdate
     * @return
     */
    int updateHxsbbJe(HxSbbUpdate hxSbbUpdate);

    /**
     *  更新手册的核销起始与截止日期为空
     * @param hxSbbUpdate
     * @return
     */
    int updateBeginEndNull(HxSbbUpdate hxSbbUpdate);

}
