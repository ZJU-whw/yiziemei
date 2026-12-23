package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.profile.RwglExternalProfileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.domain.RwglExternalProfile;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskRes;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskResEnum;
import com.tl.bjts.swgl.dzba.utils.SnippetUtils;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @描述: 抽象单证备案类
 * @作者: likun
 * @时间: 2021/3/17 19:25
 */
@Service
public abstract class AbstractDzbaService extends TPSysDictTransferDoor {
    private final Logger logger = LoggerFactory.getLogger(AbstractDzbaService.class);
    private RwglExternalProfileMapper taskMapper;
    private AppProperties appProperties;

    /**
     * 创建服务实例
     * @return
     */
    protected abstract AbstractDzbaService instance();

    /**
     * 初始化类里面的对象实例
     */
    protected abstract void init();

    /**
     * 解析任务请求参数，并对请求进行处理
     * @param taskLock
     * @return 处理完毕后的结果
     */
    protected  abstract TaskRes doTaskExecutor(TaskLock taskLock);

    /**
     * 初始化对象
     */
    public void doTaskBefore(){
        this.taskMapper = SpringContextUtil.getBean(RwglExternalProfileMapper.class);
        this.appProperties = SpringContextUtil.getBean(AppProperties.class);
    }


    @Transactional
    public void doTask(TaskLock taskLock) {
        Integer tqcs = taskLock.getTqcs() == null ? 0 : taskLock.getTqcs();
        //初始化引用实例
        init();
        TaskRes taskRes = new TaskRes();
        try{
            //解析任务请求参数，并对请求进行处理
             taskRes = doTaskExecutor(taskLock);
        }catch (BusinessException e){
            taskRes.setTaskRes(TaskResEnum.BIZ_ERROR,e.getMsg());
            throw e;
        }catch (Exception e){
            taskRes.setTaskRes(TaskResEnum.BIZ_ERROR,e.toString());
            throw e;
        }finally {
            RwglExternalProfile task = new RwglExternalProfile();
            task.setId(taskLock.getId());
            //增加提取次数
            task.setTqcs(tqcs + 1);
            //提取标志置空，便于下次继续提取
            task.setTqbz("");

            if(TlConstUtil.TASKRES_CODE_SUCCESS.equals(taskRes.getCode()) ){ //处理成功
                //当响应参数不为空时，代表处理结束
                if(StringUtils.isNotBlank(taskRes.getTaskRes())){
                    //状态置为成功
                    task.setTaskStatus(TlConstUtil.TASK_STATUS_SUCCESS);
                    task.setTaskRes(taskRes.getTaskRes());
                    task.setNote(SnippetUtils.cutStringByU8(taskRes.getMsg() ,TlConstUtil.MAX_LENGTH_500));
                }

                //提取次数超过上限，状态置为失败
                if(tqcs >= appProperties.getTqcsMax()){
                    logger.info("数据交互线程池服务处理超过最大提取次数-taskid={}-返回结果-{}",taskLock.getId(), GsonUtils.getDefaultGson().toJson(taskRes));
                    //状态置为失败
                    task.setTaskStatus(TlConstUtil.TASK_STATUS_FAILURE);

                    /**
                     * 由于企业端会带着taskid获取回执信息，当响应参数task_res不为空时，代表局端相关的功能已经处理完毕。
                     * 所以，这里的响应参数做封装处理，返回simpleResult
                     */
                    SimpleResult simpleResult = new SimpleResult();
                    simpleResult.setCode(Integer.parseInt(TaskResEnum.TQCS_MAX_LIMIT.getCode()));
                    simpleResult.setMsg(TaskResEnum.TQCS_MAX_LIMIT.getMsg());
                    task.setTaskRes(GsonUtils.getDefaultGson().toJson(simpleResult));
                    task.setNote(TlConstUtil.TQCS_MAX_LIMIT);
                }
            }else{  //处理失败（自定义的某些失败，例如请求参数为空、根据请求参数无法从数据库中查询数据等）
                logger.info("数据交互线程池服务处理返回异常代码-taskid={}-返回结果-{}",taskLock.getId(), GsonUtils.getDefaultGson().toJson(taskRes));
                //状态置为失败
                task.setTaskStatus(TlConstUtil.TASK_STATUS_FAILURE);
                /**
                 * 由于企业端会带着taskid获取回执信息，当响应参数task_res不为空时，代表局端相关的功能已经处理完毕。
                 * 所以，这里的响应参数做封装处理，返回simpleResult
                 */
                SimpleResult simpleResult = new SimpleResult();
                simpleResult.setCode(Integer.parseInt(taskRes.getCode()));
                simpleResult.setMsg(StringUtils.isNotBlank(taskRes.getTaskRes()) ? taskRes.getMsg().concat(TlConstUtil.IDENTIFIER_ROD).concat(taskRes.getTaskRes()) : taskRes.getMsg());
                task.setTaskRes(GsonUtils.getDefaultGson().toJson(simpleResult));
                task.setNote(SnippetUtils.cutStringByU8(StringUtils.isNotBlank(taskRes.getTaskRes()) ? taskRes.getMsg().concat(TlConstUtil.IDENTIFIER_ROD).concat(taskRes.getTaskRes()) : taskRes.getMsg() ,TlConstUtil.MAX_LENGTH_500));
            }
            //更新任务
            taskMapper.updateByPrimaryKeySelective(task);
        }
    }

    public TaskRes doTaskV2(TaskLock taskLock) {
        init();  // 初始化业务资源
        try {
            // 执行业务处理
            return doTaskExecutor(taskLock);
        } catch (BusinessException e) {
            throw e;  // 继续抛出，让上层处理状态保存
        } catch (Exception e) {
            logger.error("error",e);
            throw new RuntimeException(e);  // 包装后抛出
        }
    }
}
