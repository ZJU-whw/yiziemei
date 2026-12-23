package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.model.vo.task.TaskPushVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @描述: 线程池任务接口
 * @作者: likun
 * @时间: 2021/3/9 8:50
 */
@Service
public interface ITaskService {
    /**
     *  推送任务
     *  1、外网请求数据，产生的任务
     *  2、内网自动生成的任务
     * @param nsrsbh 税号
     * @param content 请求报文
     * @return ApplyCommitVO{taskid}
     */
    String taskPush(String bizid, String nsrsbh, String content);

    /**
     * 获取线程池任务处理结果
     * @param content  请求报文
     * @return 任务结果
     */
    String taskTake(String bizid, String nsrsbh, String content);

    /**
     * 根据任务id获取响应结果
     * @param bizid
     * @param content
     * @return
     */
    String taskResult(String bizid,String content);

    /**
     * 提取待处理的任务
     * @return
     */
    List<TaskLock> taskLockList(Map<String, Object> paramMap);

    /**
     * 锁定待处理的任务
     * @param taskLock
     * @return
     */
    boolean taskLock(TaskLock taskLock);

    /**
     * 执行处理任务
     * @param taskLock
     * @return
     */
    @Deprecated
    @SuppressWarnings("已调整为使用executeV2")
    boolean execute(TaskLock taskLock);
    /**
     * 执行处理任务（升级版本）
     * 1、优化代码逻辑
     * 2、优化事务处理
     * 3、增加征纳互动的后置处理
     * @param taskLock
     * @return
     */
    boolean executeV2(TaskLock taskLock);


    /**
     * 清除线程池任务
     */
    void taskClear();

    /**
     *
     * @param nsrsbh 纳税人识别号
     * @param busikey 业务主键
     */
    void insertTaskRecord(String nsrsbh,String busikey);

    /**
     * 获取纳税人信息
     * @param content 税号
     * @return 退税计算方式、管理类别
     */
    String getNsrxx(String content);

    /**
     *  探测获取同步任务
     * @param content 请求内容
     * @return
     */
    String taskSyncProb(String content);

    /**
     * 获取纳税人信息
     * @param nsrsbh 税号
     * @param content 请求内容
     * @return 用户信息
     */
    String getUser(String nsrsbh, String content);
}
