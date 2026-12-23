package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.dao.profile.*;
import com.tl.bjts.swgl.dzba.dao.TaskMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.bo.NsrxxKzxxBO;
import com.tl.bjts.swgl.dzba.model.bo.ShxtDjxxBO;
import com.tl.bjts.swgl.dzba.model.domain.*;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskReq;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskRes;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskResEnum;
import com.tl.bjts.swgl.dzba.model.dto.interchange.ApplyCommitDTO;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.model.dto.interchange.RecordTaskSyncDTO;
import com.tl.bjts.swgl.dzba.model.dto.task.TaskActiveDTO;
import com.tl.bjts.swgl.dzba.model.dto.task.TaskSyncProbDTO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.*;
import com.tl.bjts.swgl.dzba.model.vo.task.TaskPushVO;
import com.tl.bjts.swgl.dzba.model.vo.task.TaskSyncProbVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.badj.DzbaNsrxxVO;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @描述: 任务接口实现类
 * @作者: likun
 * @时间: 2021/3/9 8:50
 */
@Service
public class TaskServiceImpl implements ITaskService{
    private  final Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);

    private volatile List<String> localIpsCache; // 缓存所有IP列表

    @Autowired
    TPCommonService tpCommonService;
    @Autowired
    RwglExternalProfileMapper rwglExternalProfileMapper;
    @Autowired
    RwglExternalHisProfileMapper rwglExternalHisProfileMapper;
    @Autowired
    TaskMapper taskMapper;
    @Autowired
    ApplyProfileMapper applyProfileMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    CommonMapper commonMapper;
    @Autowired
    InspectTaskProfileMapper taskProfileMapper;
    @Autowired
    CommonService commonService;
    @Autowired
    private IApplyService applyService;
    @Autowired
    private IShxtService shxtService;
    @Autowired
    ExamineBusinessProfileMapper examineBusinessProfileMapper;
    @Autowired
    InspectProjectProfileMapper inspectProjectProfileMapper;
    @Autowired
    InspectBusinessProfileMapper inspectBusinessProfileMapper;

    /**
     *  简化输出任务类型数组
     * 与企业端交互，根据任务id获取响应报文，需要简化的业务id
     */
    public static String[] simplifyOutputTasktypeArr = {TlConstUtil.TASKTYPE_TASK_RECORD,TlConstUtil.TASKTYPE_TASK_INSPECT,
            TlConstUtil.TASKTYPE_INSPECT_BACK,TlConstUtil.TASKTYPE_INSPECT_WITHDRAW,TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW,
            TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY,TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW,TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK,
            TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR,TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW,TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK,
            TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE};

    /**
     *  初始化任务业务id数组
     *  任务请求参数相同时，任务初始化为最初状态
     */
    public static String[] initTaskBizidArr = {TlConstUtil.RECORD_SUBMIT,TlConstUtil.RECORD_WITHDRAW,TlConstUtil.TASK_RECORD_SYNC,
            TlConstUtil.TASK_RECORD_GENERATE,TlConstUtil.TASK_INSPECT_BACK_GENERATE,TlConstUtil.TASK_DECLARATION_WITHDRAW_GENERATE,
            TlConstUtil.INSPECT_SUBMIT,TlConstUtil.TASK_INSPECT_WITHDRAW_GENERATE,TlConstUtil.TASK_INSPECT_DAILY_GENERATE,
            TlConstUtil.TASK_INSPECT_DAILY_WITHDRAW_GENERATE,TlConstUtil.TASK_INSPECT_DAILY_BACK_GENERATE,
            TlConstUtil.TASK_INSPECT_YEAR_GENERATE,TlConstUtil.TASK_INSPECT_YEAR_WITHDRAW_GENERATE,
            TlConstUtil.TASK_INSPECT_YEAR_BACK_GENERATE,TlConstUtil.TASK_INSPECT_YEAR_ISSUE_GENERATE,
            TlConstUtil.INSPECT_YEAR_RECEIPT
    };

    /**
     *  以下分别表示探测获取同步任务，1: 同步备案任务； 2:老版单证核查； 3:日常审单核查；  4:年度单证核查
     */
    public static List<String> taskSyncProbRecordList = new ArrayList<>();
    public static List<String> taskSyncProbInspectList = new ArrayList<>();
    public static List<String> taskSyncProbDailyList = new ArrayList<>();
    public static List<String> taskSyncProbYearList = new ArrayList<>();

    @Override
    @Transactional
    public String taskPush (String bizid, String nsrsbh, String content) {
        TaskPushVO vo = new TaskPushVO();
        TaskEnumUtils taskEnum = TaskEnumUtils.getTaskEnumByBizid(bizid);
        //任务类型
        String taskType = taskEnum.getType();
        //任务名称
        String taskName = taskEnum.getName();

        //前置服务
        content = taskPushBefore(bizid,nsrsbh,content,vo,taskEnum);
        if (vo.getTaskid() != null) {
            if (TlConstUtil.INSPECT_SUBMIT.equals(bizid)) {  // 核查资料报送
                InspectCommitChangeVO inspectCommitChangeVO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<InspectCommitChangeVO>(){}.getType());
                if(inspectCommitChangeVO != null && inspectCommitChangeVO.getTaskId() != null){
                    logger.info("补充核查资料报送任务{}获取标志直接设置为Y", vo.getTaskid());
                    RwglExternalProfile taskRequest = new RwglExternalProfile();
                    taskRequest.setId(vo.getTaskid());
                    taskRequest.setFetchFlag(TlConstUtil.WHETHER_YES);
                    rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest);
                }
            }
            return GsonUtilsSelf.toJson(vo);
        }

        Long taskid = tpCommonService.nextVal(TlConstUtil.TABLE_RWGL_EXTERNAL);
        Date now = CommonService.getCurrentTime();
        //写入 rwgl_external表
        RwglExternalProfile  profile = new RwglExternalProfile();
        profile.setId(taskid);
        profile.setNsrsbh(nsrsbh);
        profile.setTaskType(taskType);
        profile.setTaskName(taskName);
        profile.setTaskReq(content);
        profile.setTaskHash(CommonService.getTaskHash(content));
        profile.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
        profile.setReqCount(0);
        profile.setCreatTime(now);
        profile.setUpdateTime(now);
        profile.setFetchFlag(TlConstUtil.WHETHER_NO);
        profile.setTqsj(now);
        rwglExternalProfileMapper.insertSelective(profile);
        //后置服务
        taskPushAfter(bizid,taskid,content);
       //封装返回对象
        vo.setTaskid(taskid);
        return GsonUtilsSelf.toJson(vo);
    }

    /**
     * 任务推送的前置服务
     * 1、如果请求报文的hash相同，直接返回任务id
     *        如果是备案目录报送、备案业务撤销、同步历史备案任务，生成单证备案任务、核查资料报送、生成单证核查退回任务、生成单证核查撤回任务、生成申报撤回任务修改线程池任务表状态为待处理
     *              对于重复提交的同步历史备案任务，把对应的生成单证备案任务的busikey置空，用于重新监控其状态
     *              对于生成单证备案任务，设置busikey对于生成单证备案任务，设置busikey（在同步历史备案任务时，用于监控所有的备案任务是否处理完毕，以此决定是否关闭同步历史备案任务）
     * 2、如果是资格申请类型，任务表中nsrsbh已经存在，直接返回任务id，
     *    资格申请表落地(edoc_apply),同时封装新的任务请求参数，格式为{tblname:edoc_apply,mainid:applyId}，便于任务线程池服务处理
     *
     * @param bizid 业务id
     * @param nsrsbh 纳税人识别号
     * @param content 请求报文
     * @param vo TaskPushVO
     * @param taskEnum 任务枚举类
     */
    public String taskPushBefore(String bizid, String nsrsbh, String content,TaskPushVO vo,TaskEnumUtils taskEnum){
        String retContent = content;
        //根据taskHash查询是否存在记录,如果存在直接返回
        String taskHash = CommonService.getTaskHash(content);
        RwglExternalProfile taskRequest = new RwglExternalProfile();
        taskRequest.setTaskHash(taskHash);
        RwglExternalProfile taskResponse = rwglExternalProfileMapper.selectOne(taskRequest);
        if(taskResponse != null){
            // 如果是备案目录报送、备案业务撤销、同步历史备案任务，生成单证备案任务、核查资料报送、生成单证核查退回任务、生成单证核查撤回任务、
            // 生成申报撤回任务修改线程池任务表状态为待处理
            // 单证备案2.0  生成日常审单核查任务、生成日常审单核查作废任务、生成日常审单核查退回任务
            // 生成年度单证核查任务、生成年度单证核查作废任务、生成年度单证核查退回任务、生成年度单证核查发放结果
            if(SnippetUtils.judgeArrContainElement(initTaskBizidArr,bizid)){
                taskRequest.setId(taskResponse.getId());
                taskRequest.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
                taskRequest.setTqcs(0);
                taskRequest.setTaskReq(content);
                taskRequest.setTqbz("");
                taskRequest.setFetchFlag(TlConstUtil.WHETHER_NO);
                taskRequest.setTaskRes("");
                rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest);

                //对于重复提交的同步历史备案任务，把对应的生成单证备案任务的busikey置空，用于重新监控其状态
                if(TlConstUtil.TASK_RECORD_SYNC.equals(bizid)){
                    if(!StringUtils.isEmpty(taskResponse.getTaskReq())){
                        RecordTaskSyncDTO recordTaskSyncDTO = GsonUtils.getDefaultGson().fromJson(taskResponse.getTaskReq(),new TypeToken<RecordTaskSyncDTO>(){}.getType());
                        if(recordTaskSyncDTO != null){
                            List<String> busikeyList = recordTaskSyncDTO.getBusikeyList();
                            if(!CollectionUtils.isEmpty(busikeyList)){
                                //如果为首次处理，根据税号和busikey清空busikey，用于保证重复提交的历史备案任务可以监控触发生成备案任务的状态
                                busikeyList.stream().forEach((busikey) -> {
                                    //根据税号、类型=获取备案任务、busikey查询查询rwgl_external表，获取任务信息
                                    RwglExternalProfile task = new RwglExternalProfile();
                                    task.setNsrsbh(recordTaskSyncDTO.getNsrsbh());
                                    task.setTaskType(TlConstUtil.TASKTYPE_TASK_RECORD);
                                    task.setBusikey(busikey);
                                    taskMapper.clearBusikey(task);
                                });
                            }
                        }
                    }
                }else if(TlConstUtil.TASK_RECORD_GENERATE.equals(bizid)){ //对于生成单证备案任务，设置busikey（在同步历史备案任务时，用于监控所有的备案任务是否处理完毕，以此决定是否关闭同步历史备案任务）
                    TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskResponse.getTaskReq(),new TypeToken<TaskReq>(){}.getType());
                    RwglExternalProfile taskRequest2 = new RwglExternalProfile();
                    taskRequest2.setId(taskResponse.getId());
                    taskRequest2.setBusikey(StringUtils.isEmpty(taskReq.getBusikey()) ? "" : taskReq.getBusikey());
                    rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest2);
                }
            }
            vo.setTaskid(taskResponse.getId());
            return retContent;
        }
        // 资格申请提交
        if(TlConstUtil.APPLY_COMMIT.equals(bizid)){
            //解析请求，落地资格申请表
            ApplyCommitDTO applyCommitDTO = GsonUtils.getDefaultGson().fromJson(content,ApplyCommitDTO.class);
            if(applyCommitDTO == null){
                return retContent;
            }

            //据nsrsbh查询是否存在任务，如果存在，直接取出
            RwglExternalProfile taskRequest2 = new RwglExternalProfile();
            taskRequest2.setNsrsbh(nsrsbh);
            taskRequest2.setTaskType(taskEnum.getType());

            RwglExternalProfile taskResponse2 = rwglExternalProfileMapper.selectOne(taskRequest2);
            if(taskResponse2 != null){
                vo.setTaskid(taskResponse2.getId());
                //根据applyId更新edoc_apply表的联系人信息
                ApplyProfile  applyProfile = new ApplyProfile();
                Long applyId = applyCommitDTO.getId();
                applyProfile.setId(BigDecimal.valueOf(applyId));
                applyProfile.setConcacts(applyCommitDTO.getContacts());
                applyProfile.setTel(applyCommitDTO.getTel());
                applyProfile.setAddress(applyCommitDTO.getAddress());
                applyProfileMapper.updateByPrimaryKeySelective(applyProfile);
                return retContent;
            }


            ApplyProfile  applyProfile = new ApplyProfile();
            applyProfile.setNsrsbh(applyCommitDTO.getNsrsbh());
            // 登记表可能存在数据，先删除
            applyProfileMapper.delete(applyProfile);

            Long applyId = applyCommitDTO.getId();
            applyProfile.setId(BigDecimal.valueOf(applyId));
            applyProfile.setApplyTime(applyCommitDTO.getApplyTime());
            applyProfile.setResult(TlConstUtil.APPLY_RESULT_APPLIED);
            applyProfile.setConcacts(applyCommitDTO.getContacts());
            applyProfile.setTel(applyCommitDTO.getTel());
            applyProfile.setAddress(applyCommitDTO.getAddress());

            //资格申请自动审核
            applyAuto(nsrsbh,applyProfile);

            applyProfileMapper.insertSelective(applyProfile);

            //重新组装任务请求报文，格式为{tblname:edoc_apply,mainid:applyId}
            TaskReq taskReq = new TaskReq();
            taskReq.setTblname(TlConstUtil.TABLE_EDOC_APPLY);
            taskReq.setMainid(applyId);
            retContent = GsonUtils.getDefaultGson().toJson(taskReq);
        }
        return retContent;
    }

    /**
     * 资格申请自动审核
     * 1、判断自动审核功能是否开启
     * 2、获取配置中心开启自动审核的税务机关代码集合并判断 是否已满足自动开启条件
     *    （如果用户所属税务机关代码包含配置的税务机关权限代码，则自动设置审核结果为开通以及审核时间）
     * @param nsrsbh  纳税人识别号
     * @param applyProfile ApplyProfile
     */
    public void applyAuto(String nsrsbh,ApplyProfile applyProfile){
        //自动审核处理
        if(TlConstUtil.WHETHER_YES.equals(appProperties.getApplyAutoOpen())){
            //获取用户所属税务机关代码
            Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
            if(nsrxx == null){
                throw new BusinessException(String.format("税号{%s}找不到对应的纳税人信息",nsrsbh));
            }
            String swjgdm = nsrxx.getSwjgdm();
            //获取配置中心开启自动审核的税务机关代码集合
            String autoSwjgdmSet = appProperties.getApplyAutoSwjgdmSet();
            if(!StringUtils.isEmpty(autoSwjgdmSet)){
                String[] autoSwjgdmArr = autoSwjgdmSet.split(",");
                for(String autoSwjgdm : autoSwjgdmArr){
                    //如果用户所属税务机关代码包含配置的税务机关权限代码，则自动设置审核结果为开通以及审核时间
                    if(swjgdm.contains(TlUtils.getPreSwjgdm(autoSwjgdm))){
                        applyProfile.setResult(TlConstUtil.APPLY_RESULT_PASS);
                        applyProfile.setAuditTime(CommonService.getCurrentTime());
                        break;
                    }
                }
            }
        }
    }

    /**
     * 任务推送的后置服务
     * 1、如果是资格申请类型，更新任务状态为最终状态
     * 2、如果是备案任务，写入busikey中，用于同步历史单证备案任务中：监控备案任务是否处理成功
     *
     * @param bizid 业务id
     * @param taskid 任务id
     */
    public void taskPushAfter(String bizid, Long taskid,String taskReqStr){
        // 资格申请提交
        if(TlConstUtil.APPLY_COMMIT.equals(bizid)){
            //据nsrsbh查询是否存在任务，如果存在，直接取出
            RwglExternalProfile taskRequest = new RwglExternalProfile();
            taskRequest.setId(taskid);
            taskRequest.setNote(TlConstUtil.NOTE_SUCCESS);
            taskRequest.setTaskStatus(TlConstUtil.TASK_STATUS_SUCCESS);
            rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest);
        }else if(TlConstUtil.TASK_RECORD_GENERATE.equals(bizid)){
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<TaskReq>(){}.getType());
            RwglExternalProfile taskRequest = new RwglExternalProfile();
            taskRequest.setId(taskid);
            taskRequest.setBusikey(StringUtils.isEmpty(taskReq.getBusikey()) ? "" : taskReq.getBusikey());
            rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest);
        } else if (TlConstUtil.INSPECT_SUBMIT.equals(bizid)) {  // 核查资料报送
            InspectCommitChangeVO inspectCommitChangeVO = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<InspectCommitChangeVO>(){}.getType());
            if(inspectCommitChangeVO == null){
               return;
            }

            /**
             *  任务表id(rwgl_external)，当有该节点并且值不为空时，代表补充核查资料报送
             *  问题： (企业端报送核查资料后，局端任务服务会监控上传的文件是否齐全，可能由于网络原因，上传的文件不全，而任务服务监控超过了最大的提取
             *  次数，会把该任务置为失败。企业端有个定时补充上传失败的服务，只把上传失败的文件同步到局端，而没有重新开启任务服务，让其监控，
             *  这样就造成企业端核查报送一直处于报送中)
             *   对于产生补充的核查报送任务，获取标志fetch_flag直接置为已获取
             */
            Long targetTaskId = inspectCommitChangeVO.getTaskId();
            if (targetTaskId != null) {
                logger.info("补充核查资料报送任务{}获取标志直接设置为Y", taskid);
                RwglExternalProfile taskRequest = new RwglExternalProfile();
                taskRequest.setId(taskid);
                taskRequest.setFetchFlag(TlConstUtil.WHETHER_YES);
                rwglExternalProfileMapper.updateByPrimaryKeySelective(taskRequest);


                /**
                 *  存在指定任务表数据时进行更新，不存在时创建（由于处理成功的任务会被迁移至历史表中，这里需要再次创建，保证任务的存在）
                 */
                RwglExternalProfile query = new RwglExternalProfile();
                query.setId(targetTaskId);
                RwglExternalProfile result = rwglExternalProfileMapper.selectByPrimaryKey(query);
                if (result == null) {
                    taskRequest.setId(targetTaskId);
                    taskRequest.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
                    taskRequest.setTqcs(0);
                    taskRequest.setTqbz("");
                    taskRequest.setTaskRes(""); // 处理结果置为空
                    taskRequest.setNsrsbh(inspectCommitChangeVO.getNsrsbh());
                    taskRequest.setTaskType(TaskEnumUtils.INSPECT_SUBMIT.getType());
                    taskRequest.setTaskName(TaskEnumUtils.INSPECT_SUBMIT.getName());

                    taskRequest.setReqCount(0);
                    taskRequest.setCreatTime(new Date());
                    taskRequest.setUpdateTime(new Date());
                    taskRequest.setTqsj(new Date());
                    if (!CollectionUtils.isEmpty(inspectCommitChangeVO.getDzmx())) {
                        logger.info("补充核查资料报送，不存在任务id:{}并创建该任务", targetTaskId );
                        InspectCommitChangeV2VO taskReq = new InspectCommitChangeV2VO();
                        taskReq.setNsrsbh(inspectCommitChangeVO.getNsrsbh());
                        taskReq.setInspectNo(inspectCommitChangeVO.getInspectNo());
                        taskReq.setType(inspectCommitChangeVO.getType());
                        taskReq.setFirst(inspectCommitChangeVO.getFirst());
                        taskReq.setDzmx(inspectCommitChangeVO.getDzmx());
                        String taskReqStrV2 = GsonUtils.getDefaultGson().toJson(taskReq);
                        taskRequest.setTaskReq(taskReqStrV2);
                    }
                    taskRequest.setTaskHash(CommonService.getTaskHash(taskRequest.getTaskReq()));
                    rwglExternalProfileMapper.insertSelective(taskRequest);
                }
            }
        }
    }

    @Override
    public String taskTake(String bizid, String nsrsbh, String content) {
        //返回任务的响应
        String taskRes = "";
        TaskEnumUtils taskEnum = TaskEnumUtils.getTaskEnumByBizid(bizid);
        if (taskEnum == null){
            throw new BusinessException(String.format("%s未配置任务类型",bizid));
        }

        Example ep = new Example(RwglExternalProfile.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("nsrsbh",nsrsbh);
        criteria.andEqualTo("taskType",taskEnum.getType());
        criteria.andEqualTo("taskStatus",TlConstUtil.TASK_STATUS_SUCCESS);
        criteria.andEqualTo("fetchFlag",TlConstUtil.WHETHER_NO);
        List<RwglExternalProfile> taskList = rwglExternalProfileMapper.selectByExample(ep);
        if(CollectionUtils.isEmpty(taskList)){
            return "";
        }

        if(TlConstUtil.TASK_RECORD.equals(bizid)){ //获取单证备案任务
            RecordListChangeVO  recordListChangeVO = new RecordListChangeVO();
            List<RecordListChangeVO.RecordChangeVO> recordChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                RecordListChangeVO.RecordChangeVO recordChangeVO = GsonUtils.getDefaultGson().fromJson(item.getTaskRes(),new TypeToken<RecordListChangeVO.RecordChangeVO>(){}.getType());
                if (recordChangeVO != null){
                    recordChangeVOS.add(recordChangeVO);
                }
            });
            recordListChangeVO.setTasks(recordChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(recordListChangeVO);
        }else if(TlConstUtil.TASK_INSPECT.equals(bizid)){ //获取单证核查任务
            InspectListChangeVO inspectListChangeVO = new InspectListChangeVO();
            List<InspectListChangeVO.InspectChangeVO> inspectChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectListChangeVO.InspectChangeVO inspectChangeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<InspectListChangeVO.InspectChangeVO>(){}.getType());
                if (inspectChangeVO != null){
                    inspectChangeVOS.add(inspectChangeVO);
                }
            });
            inspectListChangeVO.setTasks(inspectChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectListChangeVO,new TypeToken<InspectListChangeVO>(){}.getType());
        }else if(TlConstUtil.INSPECT_BACK.equals(bizid)){ //获取核查退回任务
            InspectBackChangeVO inspectBackChangeVO = new InspectBackChangeVO();
            List<InspectBackChangeVO.BackChangeVO> backChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectBackChangeVO.BackChangeVO backChangeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<InspectBackChangeVO.BackChangeVO>(){}.getType());
                if (backChangeVO != null){
                    backChangeVOS.add(backChangeVO);
                }
            });
            inspectBackChangeVO.setTasks(backChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectBackChangeVO,new TypeToken<InspectBackChangeVO>(){}.getType());
        }else if(TlConstUtil.INSPECT_WITHDRAW.equals(bizid) || TlConstUtil.INSPECT_DAILY_WITHDRAW.equals(bizid)){ //获取核查撤回的任务、获取日常审单核查作废的任务
            InspectWithdrawChangeVO inspectWithdrawChangeVO = new InspectWithdrawChangeVO();
            List<InspectWithdrawChangeVO.WithdrawChangeVO> withdrawChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectWithdrawChangeVO.WithdrawChangeVO withdrawChangeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<InspectWithdrawChangeVO.WithdrawChangeVO>(){}.getType());
                if (withdrawChangeVO != null){
                    withdrawChangeVOS.add(withdrawChangeVO);
                }
            });
            inspectWithdrawChangeVO.setTasks(withdrawChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectWithdrawChangeVO,new TypeToken<InspectWithdrawChangeVO>(){}.getType());
        }else if(TlConstUtil.DECLARATION_WITHDRAW.equals(bizid)){ //获取申报撤回的任务
            DeclarationWithdrawChangeVO declarationWithdrawChangeVO = new DeclarationWithdrawChangeVO();
            List<DeclarationWithdrawChangeVO.WithdrawChangeVO> withdrawChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                DeclarationWithdrawChangeVO.WithdrawChangeVO withdrawChangeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<DeclarationWithdrawChangeVO.WithdrawChangeVO>(){}.getType());
                if (withdrawChangeVO != null){
                    withdrawChangeVOS.add(withdrawChangeVO);
                }
            });
            declarationWithdrawChangeVO.setTasks(withdrawChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(declarationWithdrawChangeVO,new TypeToken<DeclarationWithdrawChangeVO>(){}.getType());
        }else if (TlConstUtil.TASK_INSPECT_DAILY.equals(bizid)){ // 获取日常审单核查任务
            InspectDailyListChangeVO inspectListChangeVO = new InspectDailyListChangeVO();
            List<InspectDailyListChangeVO.InspectDailyChangeVO> inspectChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectDailyListChangeVO.InspectDailyChangeVO inspectChangeVO =  GsonUtils.getDefaultGson().fromJson(cleanEmptyStringInJson(item.getTaskRes().trim(),"wlxx"),new TypeToken<InspectDailyListChangeVO.InspectDailyChangeVO>(){}.getType());
                if (inspectChangeVO != null){
                    inspectChangeVOS.add(inspectChangeVO);
                }
            });
            inspectListChangeVO.setTasks(inspectChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectListChangeVO,new TypeToken<InspectDailyListChangeVO>(){}.getType());
        }else if (TlConstUtil.INSPECT_DAILY_BACK.equals(bizid) || TlConstUtil.INSPECT_YEAR_BACK.equals(bizid)){ // 获取日常审单核查退回的任务
            InspectBackV2ChangeVO inspectBackChangeVO = new InspectBackV2ChangeVO();
            List<InspectBackV2ChangeVO.BackV2ChangeVO> backChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectBackV2ChangeVO.BackV2ChangeVO backChangeVO =  GsonUtils.getDefaultGson().fromJson(cleanEmptyStringInJson(item.getTaskRes().trim(),"wlxx"),new TypeToken<InspectBackV2ChangeVO.BackV2ChangeVO>(){}.getType());
                if (backChangeVO != null){
                    backChangeVOS.add(backChangeVO);
                }
            });
            inspectBackChangeVO.setTasks(backChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectBackChangeVO,new TypeToken<InspectBackV2ChangeVO>(){}.getType());
        }else if (TlConstUtil.TASK_INSPECT_YEAR.equals(bizid)){ // 获取年度单证核查任务
            InspectYearListChangeVO inspectListChangeVO = new InspectYearListChangeVO();
            List<InspectYearListChangeVO.InspectYearChangeVO> inspectChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectYearListChangeVO.InspectYearChangeVO inspectChangeVO =  GsonUtils.getDefaultGson().fromJson(cleanEmptyStringInJson(item.getTaskRes().trim(),"wlxx"),new TypeToken<InspectYearListChangeVO.InspectYearChangeVO>(){}.getType());
                if (inspectChangeVO != null){
                    inspectChangeVOS.add(inspectChangeVO);
                }
            });
            inspectListChangeVO.setTasks(inspectChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(inspectListChangeVO,new TypeToken<InspectYearListChangeVO>(){}.getType());
        }else if (TlConstUtil.INSPECT_YEAR_WITHDRAW.equals(bizid)){ // 获取年度单证核查作废的任务
            InspectWithdrawV2ChangeVO withdrawV2ChangeVO = new InspectWithdrawV2ChangeVO();
            List<InspectWithdrawV2ChangeVO.WithdrawV2ChangeVO> withdrawV2ChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectWithdrawV2ChangeVO.WithdrawV2ChangeVO changeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<InspectWithdrawV2ChangeVO.WithdrawV2ChangeVO>(){}.getType());
                if (changeVO != null){
                    withdrawV2ChangeVOS.add(changeVO);
                }
            });
            withdrawV2ChangeVO.setTasks(withdrawV2ChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(withdrawV2ChangeVO,new TypeToken<InspectWithdrawV2ChangeVO>(){}.getType());
        }else if (TlConstUtil.INSPECT_YEAR_ISSUE.equals(bizid)){ // 获取年度单证核查任务发放结果
            InspectIssueListChangeVO issueListChangeVO = new InspectIssueListChangeVO();
            List<InspectIssueListChangeVO.InspectIssueChangeVO> issueChangeVOS = new ArrayList<>();
            taskList.stream().forEach(item ->{
                InspectIssueListChangeVO.InspectIssueChangeVO issueChangeVO =  GsonUtils.getDefaultGson().fromJson(item.getTaskRes().trim(),new TypeToken<InspectIssueListChangeVO.InspectIssueChangeVO>(){}.getType());
                if (issueChangeVO != null){
                    issueChangeVOS.add(issueChangeVO);
                }
            });
            issueListChangeVO.setTasks(issueChangeVOS);
            taskRes =  GsonUtilsSelf.toJson(issueListChangeVO,new TypeToken<InspectIssueListChangeVO>(){}.getType());
        }

        // 更新访问时间，请求次数
        Date currentTime = CommonService.getCurrentTime();
        taskList.stream().forEach(item ->{
            RwglExternalProfile profile = new RwglExternalProfile();
            profile.setId(item.getId());
            profile.setFirstTime(item.getFirstTime() == null ? currentTime : item.getFirstTime());
            profile.setLastTime(currentTime);
            profile.setReqCount(item.getReqCount() + 1);
            rwglExternalProfileMapper.updateByPrimaryKeySelective(profile);
        });
        return taskRes;
    }

    /**
     * 获取任务响应结果
     */
    @Transactional
    public String taskResult(String bizid,String content) {
        //返回的响应参数
        String taskRes = "";
        try {
            TaskActiveDTO dto = GsonUtils.getDefaultGson().fromJson(content, TaskActiveDTO.class);
            //获取请求参数中的任务id
            Long taskid = dto.getTaskid();
            if(taskid == null){
                throw new BusinessException(Integer.parseInt(TaskResEnum.REQUEST_EMPTY.getCode()),"任务id不能为空");
            }
            //请求
            RwglExternalProfile request = new RwglExternalProfile();
            request.setId(taskid);

            //响应
            RwglExternalProfile response = rwglExternalProfileMapper.selectByPrimaryKey(request);
            if(response == null){
                throw new BusinessException(Integer.parseInt(TaskResEnum.QUERY_EMPTY.getCode()),"不存在任务");
            }
            //取任务响应结果 织入方法
            taskResultWeave(request,response);

            // 系统当前时间
            Date currentTime = CommonService.getCurrentTime();
            // 首次访问时间如果为空，则赋值当前时间
            if (response.getFirstTime() == null){
                request.setFirstTime(currentTime);
            }
            // 获取标志改为已获取
            request.setFetchFlag(TlConstUtil.WHETHER_YES);
            // 最后一次访问时间
            request.setLastTime(currentTime);
            // 访问次数增加1次
            request.setReqCount(response.getReqCount() + 1);
            rwglExternalProfileMapper.updateByPrimaryKeySelective(request);

            /**
             * 对于部分响应报文较大，为了简化，这里转化为简单的返回，减少网络传输
             * 这里是获取单证备案任务、获取单证核查任务、获取核查退回任务、获取单证核查删除任务、获取申报撤回任务
             * 单证备案2.0中的日常审单核查、年度单证核查
             */
            String taskType = response.getTaskType();
            if(SnippetUtils.judgeArrContainElement(simplifyOutputTasktypeArr,taskType) ){
                if (org.apache.commons.lang3.StringUtils.isNotBlank(response.getTaskRes()) && TlConstUtil.TASK_STATUS_SUCCESS.equals(response.getTaskStatus())){
                    response.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
                }
            }
            taskRes = !StringUtils.isEmpty(response.getTaskRes()) ? response.getTaskRes() : "";
        }catch (BusinessException e){
            logger.error("根据任务id获取响应结果出错-请求参数={}-errCode={}-errMsg={}",content,e.getCode(),e.getMsg());
            SimpleResult simpleResult = new SimpleResult();
            simpleResult.setCode(e.getCode());
            simpleResult.setMsg(e.getMsg());
            taskRes = GsonUtilsSelf.toJson(simpleResult);
        }catch (Exception e){
            logger.error("根据任务id获取响应结果出错-请求参数={}-errMsg={}",content,e);
            SimpleResult simpleResult = new SimpleResult();
            simpleResult.setCode(Integer.parseInt(TaskResEnum.BIZ_ERROR.getCode()));
            simpleResult.setMsg(e.toString());
            taskRes = GsonUtilsSelf.toJson(simpleResult);
        }
        return taskRes;
    }

    /**
     * 获取任务响应结果 织入方法
     * 1、资格申请，实时从资格申请表获取数据，如果审核状态不是"审核"，则写入响应参数
     * 2、获取核查任务和核查退回的任务，更改核查任务的状态为“已收讫”
     * 3、获取日常审单核查任务和日常审单核查退回的任务，更改核查任务的状态为“已收讫”
     * 4、获取年度单证核查任务和年度单证核查退回的任务，更改核查任务的状态为“已收讫”
     * @param request RwglExternalProfile
     * @param response  RwglExternalProfile
     */
    public void taskResultWeave(RwglExternalProfile request,RwglExternalProfile response){
        TaskReq  taskReq = GsonUtils.getDefaultGson().fromJson(response.getTaskReq(),TaskReq.class);
        if(taskReq == null){
            SimpleResult simpleResult = new SimpleResult();
            simpleResult.setCode(Integer.parseInt(TaskResEnum.REQUEST_EMPTY.getCode()));
            simpleResult.setMsg(TaskResEnum.REQUEST_EMPTY.getMsg());
            String taskRes = GsonUtilsSelf.toJson(simpleResult);
            request.setTaskRes(taskRes);
            response.setTaskRes(taskRes);
            return;
        }
        // 资格申请
        if(TlConstUtil.TASKTYPE_APPLY_COMMIT.equals(response.getTaskType())){
            //根据主键查询资格申请
            ApplyProfile applyReq = new ApplyProfile();
            applyReq.setId(BigDecimal.valueOf(taskReq.getMainid()));
            ApplyProfile applyRes = applyProfileMapper.selectByPrimaryKey(applyReq);
            if(applyRes == null){
                logger.error("查询资格申请表数据为空,请求参数={}", GsonUtils.getDefaultGson().toJson(applyReq));
                SimpleResult simpleResult = new SimpleResult();
                simpleResult.setCode(Integer.parseInt(TaskResEnum.QUERY_EMPTY.getCode()));
                simpleResult.setMsg(TaskResEnum.QUERY_EMPTY.getMsg());
                String taskRes = GsonUtilsSelf.toJson(simpleResult);
                request.setTaskRes(taskRes);
                response.setTaskRes(taskRes);
               return;
            }
            //资格申请状态
            String result = applyRes.getResult();
            //资格申请状态不是“申请”，则写入响应参数
            if(!result.equals(TlConstUtil.APPLY_RESULT_APPLIED)){
                ApplyChangeVO applyChangeVO = new ApplyChangeVO();
                BeanUtils.copyProperties(applyRes,applyChangeVO);
                String taskRes = GsonUtilsSelf.toJson(applyChangeVO);
                request.setTaskRes(taskRes);
                response.setTaskRes(taskRes);
            }else{
                logger.warn("资格申请状态为申请中,响应参数={}", GsonUtils.getDefaultGson().toJson(applyRes));
            }
        }else if(TlConstUtil.TASKTYPE_TASK_INSPECT.equals(response.getTaskType())
                || TlConstUtil.TASKTYPE_INSPECT_BACK.equals(response.getTaskType())){ //获取核查任务和核查退回的任务，更改核查任务的状态为“已收讫”
            InspectTaskProfile inspectTaskReq = new InspectTaskProfile();
            inspectTaskReq.setInspectNo(BigDecimal.valueOf(taskReq.getMainid()));
            InspectTaskProfile inspectTaskRes = taskProfileMapper.selectByPrimaryKey(inspectTaskReq);
            if(inspectTaskRes != null){
                //如果状态为“已上报”，直接退出（因为单证软件采用定时任务推送核查任务的状态为“已收讫”，可能已经上报成功，但是还没有推送已收讫的状态）
                if(inspectTaskRes.getStatus().equals(TlConstUtil.INSPECT_STATUS_REPORT)){
                    return;
                }
                //否则修改状态为已收讫
                inspectTaskReq.setStatus(TlConstUtil.INSPECT_STATUS_ACCEPT);
                taskProfileMapper.updateByPrimaryKeySelective(inspectTaskReq);
            }
        }else if (TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY.equals(response.getTaskType())
                || TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK.equals(response.getTaskType())){ // 获取日常审单核查任务和日常审单核查退回的任务，更改核查任务的状态为“已收讫”
            ExamineBusinessProfile profile = new ExamineBusinessProfile();
            profile.setId(BigDecimal.valueOf(taskReq.getMainid()));
            ExamineBusinessProfile ret = examineBusinessProfileMapper.selectByPrimaryKey(profile);
            if (ret != null){
                //如果状态为“已上报”，直接退出（因为单证软件采用定时任务推送核查任务的状态为“已收讫”，可能已经上报成功，但是还没有推送已收讫的状态）
                if(TlConstUtil.INSPECT_STATUS_REPORT.equals(ret.getStatus())){
                    return;
                }
                //否则修改状态为已收讫
                profile.setStatus(TlConstUtil.INSPECT_STATUS_ACCEPT);
                examineBusinessProfileMapper.updateByPrimaryKeySelective(profile);
            }
        } else if (TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR.equals(response.getTaskType())
                || TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK.equals(response.getTaskType())){ // 获取年度单证核查任务和年度单证核查退回的任务，更改核查任务的状态为“已收讫”
            Long mainid = taskReq.getMainid(); // 当任务类型是获取年度单证核查任务表示项目序号; 当任务类型是获取年度单证核查退回的任务表示业务序号

            List <InspectBusinessProfile> businessProfileList = new ArrayList<>();
            // 获取年度单证核查任务
            if (TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR.equals(response.getTaskType())){
                InspectBusinessProfile businessProfile = new InspectBusinessProfile();
                businessProfile.setId(BigDecimal.valueOf(mainid));
                businessProfileList = inspectBusinessProfileMapper.select(businessProfile);

            }else { // 获取年度单证核查退回任务
                InspectBusinessProfile businessProfile = new InspectBusinessProfile();
                businessProfile.setId(BigDecimal.valueOf(mainid));
                InspectBusinessProfile ret = inspectBusinessProfileMapper.selectByPrimaryKey(businessProfile);
                if (ret != null){
                    businessProfileList.add(ret);
                }
            }
            if (!CollectionUtils.isEmpty(businessProfileList)){
                for (InspectBusinessProfile businessProfile1 : businessProfileList){
                    //如果状态为“已上报”，直接退出（因为单证软件采用定时任务推送核查任务的状态为“已收讫”，可能已经上报成功，但是还没有推送已收讫的状态）
                    if(TlConstUtil.INSPECT_STATUS_REPORT.equals(businessProfile1.getStatus())){
                        continue;
                    }
                    //否则修改状态为已收讫
                    businessProfile1.setStatus(TlConstUtil.INSPECT_STATUS_ACCEPT);
                    inspectBusinessProfileMapper.updateByPrimaryKeySelective(businessProfile1);
                }
            }
        }
    }

    @Override
    public List<TaskLock> taskLockList(Map<String, Object> paramMap) {
        return taskMapper.taskLockList(paramMap);
    }

    @Override
    public boolean taskLock(TaskLock taskLock) {
        //设置提取标志
        taskLock.setCurrentTqbz( CommonService.getTqbz());
        //            logger.info("数据交互线程池服务成功提取任务id={}",taskLock.getId());
        return taskMapper.taskLock(taskLock) > 0;
    }

    @Override
    @Deprecated
    public boolean execute(TaskLock taskLock) {
        try {
            //创建服务实例
            AbstractDzbaService dzbaService = DzbaServiceFactory.instance(taskLock.getTaskType());
            //初始化对象
            dzbaService.doTaskBefore();
            //处理服务
            dzbaService.doTask(taskLock);
        }catch (BusinessException e){
            logger.error("数据交互线程池服务出错(BusinessException)-taskid={}-err-{}",taskLock.getId(),e);
            return true;
        }catch (Exception e){
            logger.error("数据交互线程池服务出错(Exception)-taskid={}-err-{}",taskLock.getId(),e);
            return true;
        }
        return false;
    }


    @Override
    public boolean executeV2(TaskLock taskLock) {
        Integer currentTqcs = taskLock.getTqcs() == null ? 0 : taskLock.getTqcs();
        TaskServiceImpl proxy = (TaskServiceImpl) AopContext.currentProxy();
        try {
            // 创建服务实例
            AbstractDzbaService dzbaService = DzbaServiceFactory.instance(taskLock.getTaskType());
            dzbaService.doTaskBefore();
            // 执行业务，得到 TaskRes
            TaskRes taskRes = dzbaService.doTaskV2(taskLock);
            // 业务成功，保存成功状态
            proxy.saveTaskProfile(taskLock, taskRes, currentTqcs, true);
        }  catch (BusinessException e) {
            // 业务异常：构造失败的 TaskRes，保存失败状态
            TaskRes failedRes = new TaskRes();
            failedRes.setTaskRes(TaskResEnum.BIZ_ERROR, e.getMsg());
            proxy.saveTaskProfile(taskLock, failedRes, currentTqcs, false);
            logger.error("数据交互线程池服务出错(BusinessException)-taskid={}-err-{}", taskLock.getId(), e);
            return true;
        } catch (Exception e) {
            // 系统异常：保存失败状态
            TaskRes failedRes = new TaskRes();
            failedRes.setTaskRes(TaskResEnum.BIZ_ERROR, e.toString());
            proxy.saveTaskProfile(taskLock, failedRes, currentTqcs, false);
            logger.error("数据交互线程池服务出错(Exception)-taskid={}-err-{}", taskLock.getId(), e);
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public void taskClear() {
        try {
            //清理任务创建时间的截止时间
            Date clearCreatTime = DateUtils.addDays(CommonService.getCurrentTime(),appProperties.getClearTaskDaysBefore());
            //查询待清理的数据
            List<RwglExternalProfile> clearDatas = taskMapper.taskClearDatas(TlConstUtil.TASK_STATUS_SUCCESS,TlConstUtil.WHETHER_YES,clearCreatTime);
            if(CollectionUtils.isEmpty(clearDatas)){
                return;
            }
            //把线程池任务数据写入历史表中，同时删除线程池任务数据
            clearDatas.stream().forEach(item ->{
                RwglExternalHisProfile taskHis = new RwglExternalHisProfile();
                BeanUtils.copyProperties(item,taskHis);
                try {
                    rwglExternalHisProfileMapper.insert(taskHis);
                }catch (Exception e){
                    rwglExternalHisProfileMapper.updateByPrimaryKeySelective(taskHis);
                }
                rwglExternalProfileMapper.deleteByPrimaryKey(item);
            });
            logger.info("定时清除线程池服务-本次共清理备份{}条数据",clearDatas.size());
        }catch (BusinessException e){
            logger.error("BusinessException-定时清除线程池任务服务出错{}:",e);
        }catch (Exception e){
            logger.error("Exception--定时清除线程池任务服务出错{}:",e);
        }
    }

    /**
     *  线程池任务表写入任务类型=获取单证备案任务的记录
     * @param nsrsbh 纳税人识别号
     * @param busikey 业务主键
     */
    public void insertTaskRecord(String nsrsbh,String busikey){
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname("历史备案任务-零申报");
        taskReq.setTaskType(TlConstUtil.TASKTYPE_TASK_RECORD);
        taskReq.setBusikey(busikey);
        String taskReqStr = GsonUtils.getDefaultGson().toJson(taskReq);
        //根据taskHash查询是否存在记录,如果存在直接返回
        String taskHash = CommonService.getTaskHash(taskReqStr);
        RwglExternalProfile taskRequest = new RwglExternalProfile();
        taskRequest.setTaskHash(taskHash);
        RwglExternalProfile taskResponse = rwglExternalProfileMapper.selectOne(taskRequest);
        if (taskResponse == null){
            Long taskid = tpCommonService.nextVal(TlConstUtil.TABLE_RWGL_EXTERNAL);
            //写入 rwgl_external表
            RwglExternalProfile  profile = new RwglExternalProfile();
            profile.setId(taskid);
            profile.setNsrsbh(nsrsbh);
            profile.setTaskHash(taskHash);
            profile.setTaskType(TlConstUtil.TASKTYPE_TASK_RECORD);
            profile.setTaskName(TlConstUtil.TASK_TYPE_NAME_003);
            profile.setTaskStatus(TlConstUtil.TASK_STATUS_SUCCESS);
            profile.setCreatTime(CommonService.getCurrentTime());
            profile.setFetchFlag(TlConstUtil.WHETHER_YES);
            profile.setBusikey(busikey);
            profile.setNote(TlConstUtil.MESSAGE_NOT_EXIST_DATA);
            profile.setTaskReq(taskReqStr);
            rwglExternalProfileMapper.insertSelective(profile);
        }
    }

    @Override
    public String getNsrxx(String content) {
        NsrsbhDTO dto = GsonUtils.getDefaultGson().fromJson(content, NsrsbhDTO.class);
        String nsrsbh = dto.getNsrsbh();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh,null);
        NsrxxGetVO vo = new NsrxxGetVO();
        vo.setNsrsbh(nsrsbh);
        if(nsrxx != null){
            vo.setTsjsfs(nsrxx.getTsjsfs());
            vo.setGllb(nsrxx.getGllb());
            vo.setTsjsfsName(commonService.tsjsfs2Name(nsrxx.getTsjsfs()));
            vo.setGllbName(commonService.gllb2Name(nsrxx.getGllb()));
        }else{
            logger.info("企业端软件根据税号获取不到用户信息-税号={}-请求参数={}",nsrsbh,content);
        }
        String nsrxxStr = GsonUtilsSelf.toJson(vo);
        return nsrxxStr;
    }

    @Override
    public String taskSyncProb(String content) {
        //返回的响应参数
        String taskRes = "";
        TaskSyncProbDTO dto = GsonUtils.getDefaultGson().fromJson(content, TaskSyncProbDTO.class);
        String nsrsbh = dto.getNsrsbh();
        try {
            if(StringUtils.isEmpty(nsrsbh)){
                throw new BusinessException(Integer.parseInt(TaskResEnum.REQUEST_EMPTY.getCode()),"纳税人识别号不能为空");
            }
            TaskSyncProbVO syncProbVO = new TaskSyncProbVO();
            String recordFlag = null; // 同步备案任务标志
            String inspectFlag = null; // 同步老版单证核查标志
            String dailyFlag = null; // 同步日常审单核查标志
            String yearFlag = null; // 同步年度单证核查标志
            // 同步标志
            String syncFlag = dto.getSyncFlag();
            if (StringUtils.isEmpty(syncFlag)){
                recordFlag = taskSyncProbRecord(dto);
                inspectFlag = taskSyncProbInspect(dto);
                dailyFlag = taskSyncProbDaily(dto);
                yearFlag = taskSyncProbYear(dto);
            } else if (TlConsUtilV2.TASK_SYNC_PROB_RECORD.equals(syncFlag)){
                recordFlag = taskSyncProbRecord(dto);
            } else if (TlConsUtilV2.TASK_SYNC_PROB_INSPECT.equals(syncFlag)){
                inspectFlag = taskSyncProbInspect(dto);
            } else if (TlConsUtilV2.TASK_SYNC_PROB_DAILY.equals(syncFlag)){
                dailyFlag = taskSyncProbDaily(dto);
            } else if (TlConsUtilV2.TASK_SYNC_PROB_YEAR.equals(syncFlag)){
                yearFlag = taskSyncProbYear(dto);
            }
            syncProbVO.setRecordFlag(recordFlag);
            syncProbVO.setInspectFlag(inspectFlag);
            syncProbVO.setDailyFlag(dailyFlag);
            syncProbVO.setYearFlag(yearFlag);
            taskRes =  GsonUtilsSelf.toJson(syncProbVO);
        }catch (BusinessException e){
            logger.error("{}探测获取同步任务出错-{}",nsrsbh,e);
            throw e;
        }catch (Exception e){
            logger.error("{}探测获取同步任务出错-{}",nsrsbh,e);
            throw new BusinessException("探测获取同步任务-" + e);
        }
        return taskRes;
    }

    @Override
    public String getUser(String nsrsbh, String content) {
        if (org.apache.commons.lang3.StringUtils.isNotBlank(content)) {
            NsrsbhDTO dto = GsonUtils.getDefaultGson().fromJson(content, NsrsbhDTO.class);
            nsrsbh = dto.getNsrsbh();
        }

        Nsrxx nsrxx = commonService.getNsrxxV2(nsrsbh);
        if (nsrxx == null) {
            /**
             *  局端不存在用户信息时，则从金三获取用户信息并保存数据
             */
            boolean flag = fetchAndSaveNsrxxFromJs(nsrsbh);
            if (flag) {
                nsrxx = commonService.getNsrxxV2(nsrsbh);
                if (nsrxx == null) {
                    return null;
                }
            } else {
                return null;
            }
        }
        /**
         *  如果是备案注销企业，则不返回用户信息
         */
        if (nsrxx != null && Objects.equals(TlConstUtil.WHETHER_YES, nsrxx.getZxFlag())) {
            logger.info("{}用户信息为备案注销企业，不返回用户信息", nsrsbh);
            return null;
        }

        DzbaNsrxxVO vo = new DzbaNsrxxVO();
        TlBeanUtils.copyPropertiesIgnoreNull(nsrxx, vo);

        ApplyProfile apply = applyService.getEdocApplyByNsrsbh(nsrsbh);
        if (apply == null) {
            vo.setQybz(TlConstUtil.WHETHER_NO);
        } else {
            vo.setQybz(TlConstUtil.WHETHER_YES);
            vo.setContacts(apply.getConcacts());
            vo.setAddress(apply.getAddress());
            vo.setTel(apply.getTel());
            vo.setApplyTime(DateUtilSelf.format(apply.getApplyTime(), DateUtilSelf.cnFormat));
        }
        return GsonUtilsSelf.toJson(vo);
    }

    /**
     *  从金三系统获取纳税人登记信息并保存数据
     * @param nsrsbh 纳税人识别号
     * @return true:获取到数据并保存成功
     */
    private boolean fetchAndSaveNsrxxFromJs(String nsrsbh) {
        logger.info("未获取到{}的用户信息，则从金三获取用户信息并保存到用户表中", nsrsbh);
        try {
            // 1、根据税号从金三系统获取纳税人登记信息
            ShxtDjxxBO djxxBo = shxtService.getNsrDjxxFromJsxt(nsrsbh);
            if (djxxBo == null) {
                logger.info("从金三系统中未获取到{}的用户信息", nsrsbh);
                return false;
            }
            logger.info("从金三系统中获取到{}的用户信息:{}", nsrsbh, djxxBo);

            // 2、处理分类管理登记、水电气企业标识、无纸化企业、研发机构
            List<String> kzlxList = Stream.of("FLGLCD", "SDQ", "WZHQY", "NZYFJG", "WZYFJG")
                    .collect(Collectors.toList());
            // 根据登记序号和扩展类型从金三系统获取扩展内容
            List<NsrxxKzxxBO> nsrxxKzxxList = shxtService.getFlglcdFromJsxt(djxxBo.getDjxhJs(), kzlxList);
            // 获取分类管理登记
            String flglcd = getKznrFromKzxxList("FLGLCD", nsrxxKzxxList);
            djxxBo.setFlglcd(flglcd);
            logger.info("从金三系统中获取到{}的用户的分类管理登记:{}", nsrsbh, flglcd);
            // 获取水电气企业标识
            String sdqqy = getKznrFromKzxxList("SDQ", nsrxxKzxxList);
            djxxBo.setSdqqy(sdqqy);
            logger.info("从金三系统中获取到{}的用户的水电气企业:{}", nsrsbh, sdqqy);
            // 获取无纸化企业
            String wzhqy = getKznrFromKzxxList("WZHQY", nsrxxKzxxList);
            djxxBo.setWzfqy(wzhqy);
            logger.info("从金三系统中获取到{}的用户的无纸化企业:{}", nsrsbh, wzhqy);
            // 获取研发机构
            String yfjg = getKznrFromKzxxList("NZYFJG", nsrxxKzxxList);
            if (org.apache.commons.lang3.StringUtils.isBlank(yfjg)) {
                yfjg = getKznrFromKzxxList("WZYFJG", nsrxxKzxxList);
            }
            djxxBo.setYfjg(yfjg);
            logger.info("从金三系统中获取到{}的用户的研发机构:{}", nsrsbh, yfjg);

            djxxBo.setDbUserTssh(appProperties.getDbUserTssh());
            // 3、保存金三系统中用户的登记信息
            int count = commonMapper.saveShxtDjxx(djxxBo);
            boolean flag = count > 0;
            logger.info("从金三系统中获取到{}的用户信息,保存{}", nsrsbh, flag ? "成功" : "失败");
            return flag;
        } catch (Exception e) {
            logger.error("未获取到{}的用户信息，则从金三获取用户信息并保存到用户表中失败", nsrsbh, e);
        }
        return false;
    }

    /**
     *  根据扩真类型从扩展信息列表中获取扩展内容
     * @param kzlx 扩展类型
     * @param nsrxxKzxxList 扩展信息列表
     * @return 扩展内容
     */
    private String getKznrFromKzxxList(String kzlx,  List<NsrxxKzxxBO> nsrxxKzxxList) {
        if (CollectionUtils.isEmpty(nsrxxKzxxList)) {
           return null;
        }
        NsrxxKzxxBO kzxxBo = nsrxxKzxxList.stream().filter(item -> Objects.equals(kzlx, item.getKzlx())).
                findFirst().orElse(null);
        if (kzxxBo == null) {
            return null;
        }
        return kzxxBo.getKznr();
    }

    /**
     * 探测获取同步任务-备案任务
     * 1、获取单证备案任务
     * 2、申报撤回
     * @param syncProbDTO{税号，任务类型集合}
     * @return  Y:需要同步  N：不需要同步
     */
    public String taskSyncProbRecord(TaskSyncProbDTO syncProbDTO){
        if (CollectionUtils.isEmpty(taskSyncProbRecordList)){
            // 获取单证备案任务
            taskSyncProbRecordList.add(TlConstUtil.TASKTYPE_TASK_RECORD);
            // 申报撤回
            taskSyncProbRecordList.add(TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW);
        }
        syncProbDTO.setTypeList(taskSyncProbRecordList);
        // 获取是否有未同步的任务
        int count = taskMapper.countTaskSyncProb(syncProbDTO);
        if (count == 0) {
            return TlConstUtil.WHETHER_NO;
        } else {
            return TlConstUtil.WHETHER_YES;
        }
    }

    /**
     * 探测获取同步任务-老版本单证核查任务
     * 1、获取单证核查任务
     * 2、获取单证核查退回的任务
     * 3、获取单证核查撤回的任务
     * @param syncProbDTO{税号，任务类型集合}
     * @return  Y:需要同步  N：不需要同步
     */
    public String taskSyncProbInspect(TaskSyncProbDTO syncProbDTO){
        if (CollectionUtils.isEmpty(taskSyncProbInspectList)){
            // 获取单证核查任务
            taskSyncProbInspectList.add(TlConstUtil.TASKTYPE_TASK_INSPECT);
            // 获取单证核查退回的任务
            taskSyncProbInspectList.add(TlConstUtil.TASKTYPE_INSPECT_BACK);
            // 获取单证核查撤回的任务
            taskSyncProbInspectList.add(TlConstUtil.TASKTYPE_INSPECT_WITHDRAW);
        }
        syncProbDTO.setTypeList(taskSyncProbInspectList);
        // 获取是否有未同步的任务
        int count = taskMapper.countTaskSyncProb(syncProbDTO);
        if (count == 0) {
            return TlConstUtil.WHETHER_NO;
        } else {
            return TlConstUtil.WHETHER_YES;
        }
    }

    /**
     * 探测获取同步任务-日常审单核查
     * 1、获取日常审单核查任务
     * 2、获取日常审单核查作废任务
     * 3、获取日常审单核查退回任务
     * @param syncProbDTO{税号，任务类型集合}
     * @return  Y:需要同步  N：不需要同步
     */
    public String taskSyncProbDaily(TaskSyncProbDTO syncProbDTO){
        if (CollectionUtils.isEmpty(taskSyncProbDailyList)){
            // 获取日常审单核查任务
            taskSyncProbDailyList.add(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY);
            // 获取日常审单核查作废任务
            taskSyncProbDailyList.add(TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW);
            // 获取日常审单核查退回任务
            taskSyncProbDailyList.add(TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK);
        }
        syncProbDTO.setTypeList(taskSyncProbDailyList);
        // 获取是否有未同步的任务
        int count = taskMapper.countTaskSyncProb(syncProbDTO);
        if (count == 0) {
            return TlConstUtil.WHETHER_NO;
        } else {
            return TlConstUtil.WHETHER_YES;
        }
    }

    /**
     * 探测获取同步任务-年度单证核查
     * 1、获取年度单证核查任务
     * 2、获取年度单证核查作废任务
     * 3、获取年度单证核查退回任务
     * 4、获取年度单证核查任务发放结果
     * @param syncProbDTO{税号，任务类型集合}
     * @return  Y:需要同步  N：不需要同步
     */
    public String taskSyncProbYear(TaskSyncProbDTO syncProbDTO){
        if (CollectionUtils.isEmpty(taskSyncProbYearList)){
            // 获取年度单证核查任务
            taskSyncProbYearList.add(TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR);
            // 获取年度单证核查作废任务
            taskSyncProbYearList.add(TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW);
            // 获取年度单证核查退回任务
            taskSyncProbYearList.add(TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK);
            // 获取年度单证核查任务发放结果
            taskSyncProbYearList.add(TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE);
        }
        syncProbDTO.setTypeList(taskSyncProbYearList);
        // 获取是否有未同步的任务
        int count = taskMapper.countTaskSyncProb(syncProbDTO);
        if (count == 0) {
            return TlConstUtil.WHETHER_NO;
        } else {
            return TlConstUtil.WHETHER_YES;
        }
    }

    /**
     * 保存任务处理结果（使用独立事务，不受调用方事务回滚影响）
     * @param taskLock     原始任务锁对象
     * @param taskRes      业务处理结果（可为null，表示异常情况）
     * @param currentTqcs  本次处理前的提取次数
     * @param bizSuccess   业务是否成功（true=业务处理成功，false=业务处理失败）
     * @return 更新后的任务对象
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public RwglExternalProfile saveTaskProfile(TaskLock taskLock, TaskRes taskRes,
                                               Integer currentTqcs, boolean bizSuccess) {
        RwglExternalProfile task = new RwglExternalProfile();
        task.setId(taskLock.getId());
        task.setTqcs(currentTqcs + 1);
        task.setTqbz("");  // 清空提取标志

        boolean exceedMax = currentTqcs >= appProperties.getTqcsMax();

        if (exceedMax) {
            logger.info("数据交互线程池服务处理超过最大提取次数-taskid={}-返回结果-{}",taskLock.getId(), GsonUtils.getDefaultGson().toJson(taskRes));
            // 超过最大次数：强制失败
            task.setTaskStatus(TlConstUtil.TASK_STATUS_FAILURE);
            /**
             * 由于企业端会带着taskid获取回执信息，当响应参数task_res不为空时，代表局端相关的功能已经处理完毕。
             * 所以，这里的响应参数做封装处理，返回simpleResult
             */
            SimpleResult simpleResult = new SimpleResult();
            safeSetCode(simpleResult, TaskResEnum.TQCS_MAX_LIMIT.getCode());
            simpleResult.setMsg(TaskResEnum.TQCS_MAX_LIMIT.getMsg());
            task.setTaskRes(GsonUtils.getDefaultGson().toJson(simpleResult));
            task.setNote(TlConstUtil.TQCS_MAX_LIMIT);
        } else if (bizSuccess && taskRes != null && TlConstUtil.TASKRES_CODE_SUCCESS.equals(taskRes.getCode())) {
            // 业务成功且未超限   当响应参数不为空时，代表处理结束
            if (org.apache.commons.lang3.StringUtils.isNotBlank(taskRes.getTaskRes())) {
                task.setTaskStatus(TlConstUtil.TASK_STATUS_SUCCESS);
                task.setTaskRes(taskRes.getTaskRes());
                task.setNote(SnippetUtils.cutStringByU8(taskRes.getMsg(), TlConstUtil.MAX_LENGTH_500));
            }
            // 响应参数为空，则继续在线程池中处理
        } else {
            logger.info("数据交互线程池服务处理返回异常代码-taskid={}-返回结果-{}",taskLock.getId(), GsonUtils.getDefaultGson().toJson(taskRes));
            // 业务失败（自定义的某些失败，例如请求参数为空、根据请求参数无法从数据库中查询数据等）
            task.setTaskStatus(TlConstUtil.TASK_STATUS_FAILURE);
            /**
             * 由于企业端会带着taskid获取回执信息，当响应参数task_res不为空时，代表局端相关的功能已经处理完毕。
             * 所以，这里的响应参数做封装处理，返回simpleResult
             */
            SimpleResult simpleResult = new SimpleResult();
            String code = (taskRes != null && taskRes.getCode() != null) ? taskRes.getCode() : TaskResEnum.BIZ_ERROR.getCode();
            safeSetCode(simpleResult, code);
            String msg = (taskRes != null && org.apache.commons.lang3.StringUtils.isNotBlank(taskRes.getTaskRes()))
                    ? taskRes.getMsg() + TlConstUtil.IDENTIFIER_ROD + taskRes.getTaskRes()
                    : (taskRes != null ? taskRes.getMsg() : "未知错误");
            simpleResult.setMsg(msg);
            task.setTaskRes(GsonUtils.getDefaultGson().toJson(simpleResult));
            task.setNote(SnippetUtils.cutStringByU8(msg, TlConstUtil.MAX_LENGTH_500));
        }

        rwglExternalProfileMapper.updateByPrimaryKeySelective(task);
        return task;
    }

    private void safeSetCode(SimpleResult result, String codeStr) {
        if (codeStr == null) {
            result.setCode(-1);
            return;
        }
        try {
            result.setCode(Integer.parseInt(codeStr));
        } catch (NumberFormatException e) {
            result.setCode(-1);
        }
    }

    // 通用工具方法
    public static String cleanEmptyStringInJson(String json, String... fields) {
        if(json==null){
            return null;
        }
        String result = json;
        for (String field : fields) {
            result = result.replace(",\"" + field + "\":\"\"", "");
            result = result.replace("\"" + field + "\":\"\"", "");
        }
        return result;
    }
}
