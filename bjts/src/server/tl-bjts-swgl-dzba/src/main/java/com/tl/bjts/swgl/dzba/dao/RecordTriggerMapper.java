package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordBaseInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordTriggerLock;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public interface RecordTriggerMapper {

    /**
     * 锁定待处理的产生备案任务的触发数据
     * @param lock
     * @return
     */
    int rerordTriggerLock(RecordTriggerLock lock);

    /**
     * 获取待处理的产生备案任务的触发数据
     * @param paramMap
     * @return
     */
    List<RecordTriggerLock> recordTriggerList(Map paramMap);

    /**
     * 根据申报id获取备案任务信息
     * @param sbid  申报id
     * @param dbUserBjts  局端bjts同户名前缀
     * @return RecordBaseInfo
     */
    RecordBaseInfo getRecordTaskInfo(@Param("sbid") Long sbid, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 根据sbid删除备案任务触发表数据
     * @param sbid  申报id
     * @return
     */
    int deleteBySbid(Long sbid);

    /**
     * 新增备案任务触发数据
     * @param triggerLock {sbid,type}
     * @return
     */
    int insertTrigger(RecordTriggerLock triggerLock);

    /**
     * 根据申报id获取数据
     * @param triggerLock {sbid,type}
     * @return
     */
    Long selectBySbid(RecordTriggerLock triggerLock);

    /**
     * 根据sbid更新备注和提取次数
     * @param triggerLock {sbid,tqcs,bz}
     * @return
     */
    int updateTriggerBySbid(RecordTriggerLock triggerLock);
}