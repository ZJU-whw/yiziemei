package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.RwglExternalProfile;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.model.dto.task.TaskSyncProbDTO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public interface TaskMapper {

    /**
     * 提取待处理的任务
     * @param paramMap
     * @return List<TaskLock>
     */
    List<TaskLock> taskLockList(Map paramMap);

    /**
     * 锁定任务
     * @param taskLock
     * @return
     */
    int taskLock(TaskLock taskLock);

    /**
     * 清除业务主键(申报id)
     * @param task
     * @return
     */
    int clearBusikey(RwglExternalProfile task);

    /**
     * 获取待清除的线程池任务数据
     * @param taskStatus 任务状态=9
     * @param fetchFlag 获取标志=Y
     * @param creatTime 任务创建时间
     * @return
     */
    List<RwglExternalProfile>taskClearDatas(@Param("taskStatus") String taskStatus,@Param("fetchFlag") String fetchFlag,@Param("creatTime") Date creatTime);

    /**
     * 查询请求消息体中是否包含busikey
     * @param param 参数
     * @return
     */
    List<RwglExternalProfile> selectTaskReqIncludeBusikey(RwglExternalProfile param);

    /**
     * 查询请求消息体中包含mainid的任务数据
     * @param param 参数
     * @return
     */
    List<RwglExternalProfile> selectByTaskReq(RwglExternalProfile param);

    /**
     *  探测获取同步任务
     * @param syncProbDTO
     * @return
     */
    int countTaskSyncProb(TaskSyncProbDTO syncProbDTO);

    /**
     *  更新提取时间
     * @param taskId
     * @return
     */
    int updateTqsjByTaskId(@Param("id") Long taskId);

}