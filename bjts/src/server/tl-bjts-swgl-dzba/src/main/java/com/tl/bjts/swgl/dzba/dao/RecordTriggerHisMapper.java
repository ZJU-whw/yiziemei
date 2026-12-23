package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordBaseInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordJs;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordTriggerHisLock;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordTriggerLock;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public interface RecordTriggerHisMapper {

    /**
     * 锁定待处理的产生备案任务的触发数据
     * @param lock
     * @return
     */
    int rerordTriggerHisLock(RecordTriggerHisLock lock);

    /**
     * 获取待处理的产生备案任务的触发数据
     * @param paramMap
     * @return
     */
    List<RecordTriggerHisLock> recordTriggerList(Map paramMap);


    /**
     * 根据业务主键删除备案任务触发表数据
     * @param busikey  业务主键
     * @return
     */
    int deleteByBusikey(String busikey);

    /**
     * 根据登记序号，所属时期、申报批次查询金三业务信息数据
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @return RecordJs
     */
    RecordJs queryYwblxxByDjxhSssqSbpc(@Param("djxh") String djxh,@Param("sbywzl") String sbywzl, @Param("sssq") String sssq, @Param("sbpc") Integer sbpc);

    /**
     * 根据登记序号、申报时间获取业务主键信息(生产免抵退、外贸免退税)
     * @param djxh  登记序号
     * @param sbsjStart  申报时间起
     * @param sbsjEnd  申报时间止
     * @return List<RecordJs>
     */
    List<RecordJs> queryYwblxxByDjxhSbsj(@Param("djxh") String djxh, @Param("sbsjStart") Date sbsjStart, @Param("sbsjEnd") Date sbsjEnd);


    /**
     * 新增备案任务触发数据
     * @param busikey 业务主键
     * @param lcslid 流程实例id
     * @param sjly 数据来源
     * @return
     */
    int insertTriggerHis(@Param("busikey") String busikey, @Param("lcslid") String lcslid, @Param("sjly") String sjly);

    /**
     * 新增备案任务触发历史数据（延迟，采用赋值提取标志，提取时间，提取次数）
     * @param busikey 业务主键
     * @param tqbz 提取标志
     * @param lcslid 流程实例id
     * @param sjly 数据来源
     * @return
     */
    int insertTriggerJsDelay(@Param("busikey") String busikey, @Param("tqbz") String tqbz, @Param("lcslid") String lcslid, @Param("sjly") String sjly);

    /**
     * 根据申报id获取数据
     * @param busikey 业务主键
     * @param sjly 数据来源
     * @return
     */
    String selectTriggerHisByBusikey(@Param("busikey") String busikey,@Param("sjly") String sjly);

    /**
     * 根据busikey更新备注信息
     * @param busikey
     * @param tqcs 提取次数
     * @param bz 备注
     * @return
     */
    int updateTqcsBzByBusikey(@Param("busikey") String busikey, @Param("tqcs") Integer tqcs, @Param("bz") String bz);


}