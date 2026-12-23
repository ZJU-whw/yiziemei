package com.tl.bjts.swgl.dzba.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.*;
import com.tl.bjts.swgl.dzba.dao.profile.*;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.domain.*;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskReq;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskRes;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskResEnum;
import com.tl.bjts.swgl.dzba.model.dto.interchange.RecordEliminateDTO;
import com.tl.bjts.swgl.dzba.model.dto.interchange.RecordTaskSyncDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.RecordQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.tsgl.*;
import com.tl.bjts.swgl.dzba.model.vo.dzzs.DzzsDzxxVO;
import com.tl.bjts.swgl.dzba.model.dto.record.SdhcQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.*;
import com.tl.bjts.swgl.dzba.model.vo.record.RecordQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.barw.RecordTaskXmlVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog.CatalogDzdlVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog.CatalogDzmxVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog.CatalogFileVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog.CatalogResult;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @描述: 备案管理服务
 * @作者: likun
 * @时间: 2021/3/12 17:07
 */
@Service
public class RecordServiceImpl extends AbstractDzbaService implements IRecordService {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private RecordMapper recordMapper;
    @Autowired
    private CommonService commonService;
    @Autowired
    private RecordTaskProfileMapper taskProfileMapper;
    @Autowired
    private CatalogFirstProfileMapper firstProfileMapper;
    @Autowired
    private IndexRangeProfileMapper rangeProfileMapper;
    @Autowired
    IRecordTriggerService triggerService;
    @Autowired
    private RwglExternalProfileMapper taskMapperProfile;
    @Autowired
    private TaskMapper taskMapper;
    @Autowired
    private EntryMainProfileMapper entryMainProfileMapper;
    @Autowired
    private ShxtMapper shxtMapper;
    @Autowired
    private ExamineBusinessProfileMapper examineBusinessProfileMapper;
    @Autowired
    private InspectBusinessProfileMapper inspectBusinessProfileMapper;
    @Autowired
    InspectDailyServiceImpl inspectDailyService;
    @Autowired
    IInspectYearService  inspectYearService;
    @Autowired
    InspectServiceImpl inspectService;
    @Autowired
    AppProperties appProperties;
    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private TPCommonService tpCommonService;
    @Autowired
    private CatalogSecondProfileMapper secondProfileMapper;
    @Autowired
    private CatalogFileProfileMapper edocFileMapper;
    @Autowired
    private IFileService fileService;

    private static final ThreadLocal<RecordServiceImpl> recordServiceThreadLocal = new ThreadLocal<RecordServiceImpl>();

    public RecordServiceImpl (){
    }

    /**
     * 创建实例
     * @return 服务实例
     */
    public  AbstractDzbaService instance(){
        RecordServiceImpl recordService = CommonService.getInstance(recordServiceThreadLocal,RecordServiceImpl.class);
        return recordService;
    }

    public void init(){
        this.recordMapper = SpringContextUtil.getBean(RecordMapper.class);
        this.commonService = SpringContextUtil.getBean(CommonService.class);
        this.taskProfileMapper = SpringContextUtil.getBean(RecordTaskProfileMapper.class);
        this.firstProfileMapper = SpringContextUtil.getBean(CatalogFirstProfileMapper.class);
        this.rangeProfileMapper = SpringContextUtil.getBean(IndexRangeProfileMapper.class);
        this.triggerService = SpringContextUtil.getBean(IRecordTriggerService.class);
        this.taskMapperProfile = SpringContextUtil.getBean(RwglExternalProfileMapper.class);
        this.taskMapper = SpringContextUtil.getBean(TaskMapper.class);
        this.entryMainProfileMapper = SpringContextUtil.getBean(EntryMainProfileMapper.class);
        this.shxtMapper = SpringContextUtil.getBean(ShxtMapper.class);
        this.examineBusinessProfileMapper = SpringContextUtil.getBean(ExamineBusinessProfileMapper.class);
        this.inspectDailyService = SpringContextUtil.getBean(InspectDailyServiceImpl.class);
        this.inspectService = SpringContextUtil.getBean(InspectServiceImpl.class);
        this.appProperties = SpringContextUtil.getBean(AppProperties.class);
    }

    @Override
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    protected TaskRes doTaskExecutor(TaskLock taskLock) {
        TaskRes taskRes = new TaskRes();
        String taskType = taskLock.getTaskType();
        String taskReqStr = taskLock.getTaskReq();
        if(StringUtils.isBlank(taskReqStr)){
            taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
            return taskRes;
        }
        //获取单证备案任务
        if(TlConstUtil.TASKTYPE_TASK_RECORD.equals(taskType)){
            /**
             * 封装响应报文，主要包括
             * 1、处理备案任务
             * 2、处理备案业务
             * 3、处理单证索引范围
             */
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<TaskReq>(){}.getType());
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long mainid = taskReq.getMainid();
            //根据id获取备案任务
            RecordTaskProfile taskProfileRequest = new RecordTaskProfile();
            taskProfileRequest.setId(BigDecimal.valueOf(mainid));
            RecordTaskProfile taskProfileResponse = taskProfileMapper.selectByPrimaryKey(taskProfileRequest);
            if(taskProfileResponse == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据备案任务id获取备案任务");
                return taskRes;
            }
            //封装备案任务
            RecordListChangeVO.RecordChangeVO recordChangeVO = new RecordListChangeVO().new RecordChangeVO();
            BeanUtils.copyProperties(taskProfileResponse,recordChangeVO);
            recordChangeVO.setTaskid(taskLock.getId());

            //处理business节点
            //根据备案序号查询备案目录主表（备案业务）信息
            CatalogFirstProfile firstProfileRequest = new CatalogFirstProfile();
            firstProfileRequest.setBaxh(taskProfileResponse.getBaxh());
            List<CatalogFirstProfile> firstProfiles = firstProfileMapper.select(firstProfileRequest);
            if(CollectionUtils.isEmpty(firstProfiles)){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据备案序号查询备案业务表");
                return taskRes;
            }
            //封装备案业务
            List<RecordListChangeVO.CatalogFirstChangeVO> firstChangeVOS = new ArrayList<>();
            firstProfiles.stream().forEach(item -> {
                RecordListChangeVO.CatalogFirstChangeVO firstChangeVO = new RecordListChangeVO().new CatalogFirstChangeVO();
                BeanUtils.copyProperties(item,firstChangeVO);

                //根据纳税人识别号+报关单号查询出口业务明细表edoc_entry_main,然后赋值业务数据
                EntryMainProfile mainProfileReq = new EntryMainProfile();
                mainProfileReq.setNsrsbh(item.getNsrsbh());
                mainProfileReq.setEntryId(item.getEntryId());
                EntryMainProfile mainProfileRes = entryMainProfileMapper.selectOne(mainProfileReq);
                if(mainProfileRes != null){
                    BeanUtils.copyProperties(mainProfileRes,firstChangeVO);
                }
                firstChangeVO.setId(item.getId().longValue());
                firstChangeVOS.add(firstChangeVO);
            });
            recordChangeVO.setBusiness(firstChangeVOS);

            //处理range节点
            //根据备案序号查询单证索引范围表
            IndexRangeProfile rangeProfileRequest = new IndexRangeProfile();
            rangeProfileRequest.setBaxh(taskProfileResponse.getBaxh());
            List<IndexRangeProfile> rangeProfileList = rangeProfileMapper.select(rangeProfileRequest);
            if(CollectionUtils.isEmpty(rangeProfileList)){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据备案序号查询单证索引范围");
                return taskRes;
            }

            List<RecordListChangeVO.CatalogRangeChangeVO> rangeChangeVOS = new ArrayList<>();
            rangeProfileList.stream().forEach(item -> {
                RecordListChangeVO.CatalogRangeChangeVO rangeChangeVO = new RecordListChangeVO().new CatalogRangeChangeVO();
                BeanUtils.copyProperties(item,rangeChangeVO);
                rangeChangeVOS.add(rangeChangeVO);
            });
            recordChangeVO.setRange(rangeChangeVOS);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(recordChangeVO));
        }else if(TlConstUtil.TASKTYPE_RECORD_SUBMIT.equals(taskType)){ //单证备案目录报送
            /**
             * 1、更新备案任务状态为"备案完成"、出口业务笔数、单证份数
             */
            RecordCommitChangeVO recordCommitChangeVO = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<RecordCommitChangeVO>(){}.getType());
            if(recordCommitChangeVO == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }

            String nsrsbh = recordCommitChangeVO.getNsrsbh();
            if(StringUtils.isBlank(nsrsbh)){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"税号");
                return taskRes;
            }
            //备案序号
            String baxh = recordCommitChangeVO.getBaxh();
            if(StringUtils.isBlank(baxh)){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"备案序号");
                return taskRes;
            }
            //根据备案序号更新备案任务状态为“备案完成”、出口业务笔数、单证份数
            RecordTaskProfile taskProfile = new RecordTaskProfile();
            taskProfile.setBaxh(baxh);
            taskProfile.setBazt(TlConstUtil.RECORD_BAZT_FINISH);
            taskProfile.setBasj(CommonService.getCurrentTime());
            taskProfile.setCkywbs(recordCommitChangeVO.getCkywbs());
            taskProfile.setDzfs(recordCommitChangeVO.getDzfs());

            recordMapper.updateByBaxh(taskProfile);

            taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
        }else if(TlConstUtil.TASKTYPE_RECORD_WITHDRAW.equals(taskType)){ //备案任务的撤销
            /**
             * 1、更新备案任务表的状态为"待备案"，清空备案时间
             */
            RecordWithdrawChangeVO recordWithdrawChangeVO =  GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<RecordWithdrawChangeVO>(){}.getType());
            if(recordWithdrawChangeVO == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }

            //根据备案序号更新备案任务状态为“待备案”,备案时间清空
            RecordTaskProfile taskProfile = new RecordTaskProfile();
            taskProfile.setBaxh(recordWithdrawChangeVO.getBaxh());
            taskProfile.setBazt(TlConstUtil.RECORD_BAZT_TODO);
            taskProfile.setBasj(null);
            recordMapper.updateByBaxh(taskProfile);

            taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
        }else if(TlConstUtil.TASKTYPE_TASK_RECORD_SYNC.equals(taskType)){ //同步历史单证备案任务
            /**
             *  同步历史单证备案任务和生成单证备案任务紧密相连
             *  当创建一个历史单证备案任务的时候，会创建一笔或多笔生成单证备案任务，当所有生成的单证备案任务全部处理完成时，才会关闭历史单证备案任务
             * 1、利用触发器服务生成单证备案任务(因为历史单证备案任务的关闭依赖所有生成的单证备案任务都处理完毕，为了保证只生成一次触发器数据，参数中设置了first标志)
             * 2、监控所有生成的单证备案任务的处理状态，当所有都处理完毕后，不在继续监控
             */
            RecordTaskSyncDTO recordTaskSyncDTO = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<RecordTaskSyncDTO>(){}.getType());

            //是否首次处理标志
            String first = recordTaskSyncDTO.getFirst();
            if(StringUtils.isBlank(first)){
                first = TlConstUtil.WHETHER_YES;
            }

            //生成备案任务触发数据的业务主键集合，为edoc_record_trigger表的busikey
            List<String> busikeyList = null;

            //首次处理的时候，生成备案任务触发数据
            if(TlConstUtil.WHETHER_YES.equals(first)){
                busikeyList = triggerService.addRecordTrigger(recordTaskSyncDTO.getNsrsbh(),recordTaskSyncDTO.getSyncTimeStart(),recordTaskSyncDTO.getSyncTimeEnd());
            }else{
                busikeyList = recordTaskSyncDTO.getBusikeyList();
            }

            //如果没有数据，任务中响应参数直接返回
            if(TlConstUtil.WHETHER_YES.equals(first) && (busikeyList == null || CollectionUtils.isEmpty(busikeyList))){
                taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
            }else{
                //触发数据是否被任务线程池处理标志
                final Boolean[] allDoneFlag = {true};
                //监控生成备案任务状态
                busikeyList.stream().forEach((busikey) -> {
                    //根据税号、类型=获取备案任务、busikey=申报id查询查询rwgl_external表，获取任务信息
                    RwglExternalProfile task = new RwglExternalProfile();
                    task.setNsrsbh(recordTaskSyncDTO.getNsrsbh());
                    task.setTaskType(TlConstUtil.TASKTYPE_TASK_RECORD);
                    task.setBusikey(busikey);
                    List<RwglExternalProfile> taskResults = taskMapperProfile.select(task);

                    //如果不存在，说明还没有生成任务，此时直接退出
                    if(CollectionUtils.isEmpty(taskResults)){
                        //可能rwgl_external中的busikey没有写入值，此时使用task_req是否包含busikey进行判断
                        taskResults = taskMapper.selectTaskReqIncludeBusikey(task);
                        if(CollectionUtils.isEmpty(taskResults)){
                            allDoneFlag[0] = false;
                            return;
                        }
                    }
                    //如果有值，并且任务状态为未处理，也直接退出
                    if(TlConstUtil.TASK_STATUS_TODO.equals(taskResults.get(0).getTaskStatus())){
                        allDoneFlag[0] = false;
                    }
                });

                //已经全部被任务线程池处理完毕
                if (allDoneFlag[0]) {
                    taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
                }

                recordTaskSyncDTO.setFirst(TlConstUtil.WHETHER_NO);
                recordTaskSyncDTO.setBusikeyList(busikeyList);
                RwglExternalProfile taskProfile = new RwglExternalProfile();
                taskProfile.setId(taskLock.getId());
                taskProfile.setTaskReq(GsonUtilsSelf.toJson(recordTaskSyncDTO));
                //根据任务id更新任务请求
                taskMapperProfile.updateByPrimaryKeySelective(taskProfile);
            }
        }else if(TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW.equals(taskType)){ //申报撤回
            /**
             * 1、组装返回客户端的响应报文
             * 2、删除备案任务表、备案业务表
             * 3、为了避免申报撤回之前产生的备案任务(还未被企业端获取)被企业端获取，局端需要找出任务，
             *   然后把获取标志改为已获取（rwgl_external中的fetch_flag 改为Y）
             *
             * 4、如果存在核查任务，处理如下：
             *  对于单证备案1.0
             *    根据nsrsbh+entryId查询是否存在核查序号
             *    如果不存在，直接退出
             *    如果存在， 状态是已审核，直接退出
             *             状态是未下达，删除edoc_inspect_task和edoc_inspect_task_mx,直接退出
             *            其他状态执行以下操作：
             *     查询产生该笔单证核查的任务(rwgl_external表,任务类型为005)是否被企业端获取（根据fetch_flag判断），
             *     如果没有获取，执行下面的A，如果已经获取，执行下面的B
             *     A、
             *      rwgl_external表中获取标志由N改为Y
             *      删除核查任务主表和明细表
             *     B、
             *     调用核查任务撤回
             *       1、删除核查任务主表和明细表
             *       2、如果核查任务已上报，删除核查单证索引表和单证文件表
             *       3、生成核查任务撤回的线程池任务，交给线程池服务处理
             *
             *  对于单证备案2.0
             *  根据nsrsbh+entryId查询是否存在日常审单业务(edoc_examine_business)，
             *  如果不存在，直接退出
             *  如果存在， 状态是已审核或未下达
             *            修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销),直接退出
             *            其他状态执行以下操作：
             *   查询产生该笔日常审单核查的任务(rwgl_external表，任务类型为011)是否被企业端获取（根据fetch_flag判断），
             *   如果没有获取，执行下面的A，如果已经获取，执行下面的B
             *    A、
             *     rwgl_external表中获取标志由N改为Y
             *     修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
             *    B、
             *      修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
             *      生成日常审单核查的作废任务，交给线程池服务处理，待企业端获取
             *      如果状态为"已上报"，删除核查单证索引表和单证文件表
             */
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<TaskReq>(){}.getType());
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long mainid = taskReq.getMainid();
            //根据id获取备案任务
            RecordTaskProfile taskProfileRequest = new RecordTaskProfile();
            taskProfileRequest.setId(BigDecimal.valueOf(mainid));
            RecordTaskProfile taskProfileResponse = taskProfileMapper.selectByPrimaryKey(taskProfileRequest);
            if(taskProfileResponse == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据备案任务id获取备案任务");
                return taskRes;
            }
            //1、组装返回客户端的响应报文
            String nsrsbh = taskProfileResponse.getNsrsbh();
            DeclarationWithdrawChangeVO.WithdrawChangeVO withdrawChangeVO = new DeclarationWithdrawChangeVO().new WithdrawChangeVO();
            withdrawChangeVO.setTaskid(taskLock.getId());
            withdrawChangeVO.setNsrsbh(nsrsbh);
            withdrawChangeVO.setSbywzl(taskProfileResponse.getSbywzl());
            withdrawChangeVO.setSbnypc(taskProfileResponse.getSbnypc());
            taskRes.setTaskRes(GsonUtilsSelf.toJson(withdrawChangeVO,new TypeToken<DeclarationWithdrawChangeVO.WithdrawChangeVO>(){}.getType()));

            //根据备案序号查询备案业务表
            CatalogFirstProfile firstProfileReq = new CatalogFirstProfile();
            firstProfileReq.setBaxh(taskProfileResponse.getBaxh());
            List<CatalogFirstProfile> firstProfiles = firstProfileMapper.select(firstProfileReq);

            //2、删除备案任务表
            taskProfileMapper.delete(taskProfileRequest);
            //3、删除备案业务表（根据备案序号删除）
            firstProfileMapper.delete(firstProfileReq);

            try{
                // 3、为了避免申报撤回之前产生的备案任务(还未被企业端获取)被企业端获取，局端需要找出任务，然后把获取标志改为已获取（rwgl_external中的fetch_flag 改为Y）
                RwglExternalProfile rwglExternal = new  RwglExternalProfile();
                rwglExternal.setNsrsbh(nsrsbh);
                rwglExternal.setTaskType(TlConstUtil.TASKTYPE_TASK_RECORD);
                rwglExternal.setTaskStatus(TlConstUtil.TASK_STATUS_SUCCESS);
                rwglExternal.setFetchFlag(TlConstUtil.WHETHER_NO);
                rwglExternal.setTaskReq(mainid.toString());
                List<RwglExternalProfile> tasks = taskMapper.selectByTaskReq(rwglExternal);
                if(!CollectionUtils.isEmpty(tasks)){
                    for(RwglExternalProfile item : tasks){
                        String taskReqItemStr = item.getTaskReq();
                        if(StringUtils.isBlank(taskReqItemStr)){
                            continue;
                        }
                        TaskReq taskReqItem = GsonUtils.getDefaultGson().fromJson(taskReqItemStr,new TypeToken<TaskReq>(){}.getType());
                        if(taskReqItem != null){
                            //注意包装类不能直接使用==比较，可以使用equals，也可转换为基本类型,然后使用==，比如Long转危为long,以mainid为例，可以是mainid.longValue()
                            if(taskReqItem.getMainid().equals(mainid)){
                                RwglExternalProfile rwglUpdate = new RwglExternalProfile();
                                rwglUpdate.setId(item.getId());
                                rwglUpdate.setFetchFlag(TlConstUtil.WHETHER_YES);
                                taskMapperProfile.updateByPrimaryKeySelective(rwglUpdate);
                            }
                        }
                    }
                }

                Date currentDate =  CommonService.getCurrentTime();

                /**
                 * 4、如果存在核查任务，处理如下：
                 */
                if(!CollectionUtils.isEmpty(firstProfiles)){
                    /**
                        单证备案2.0
                     *  根据nsrsbh+entryId查询是否存在日常审单业务(edoc_examine_business)，
                     *  如果不存在，直接退出
                     *  如果存在， 状态是未下达
                     *            修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销),直接退出
                     *            其他状态执行以下操作：
                     *  查询产生该笔日常审单核查的任务(rwgl_external表)是否被企业端获取（根据fetch_flag判断），
                     *  如果没有获取，执行下面的A，如果已经获取，执行下面的B
                     * A、
                     *   rwgl_external表中获取标志由N改为Y
                     *   修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
                     * B、
                     *   修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
                     *   生成日常审单核查的作废任务，交给线程池服务处理，待企业端获取
                     *   如果状态为"已上报"或者"已审核"，删除核查单证索引表和单证文件表
                     */
                    firstProfiles.stream().forEach(item ->{
                        //根据税号、申报业务种类、申报年月批次和报关单号查询日常审单业务数据
                        ExamineBusinessProfile businessProfileRequest = new ExamineBusinessProfile();
                        businessProfileRequest.setNsrsbh(item.getNsrsbh());
                        businessProfileRequest.setSbywzl(taskProfileResponse.getSbywzl());
                        businessProfileRequest.setSbnypc(taskProfileResponse.getSbnypc());
                        businessProfileRequest.setEntryId(item.getEntryId());
                        businessProfileRequest.setVoidFlag(TlConsUtilV2.VOID_FLAG_WZF);
                        ExamineBusinessProfile businessProfileResponse = examineBusinessProfileMapper.selectOne(businessProfileRequest);
                        if(businessProfileResponse == null){
                            return;
                        }
                        //  状态是未下达
                        //  修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销),直接退出
                        if (TlConstUtil.INSPECT_STATUS_RELEASE_NOT.equals(businessProfileResponse.getStatus()) ){
                            updateExamineBusinessVoid(businessProfileResponse.getId().longValue(),currentDate);
                            return;
                        }

                        // 查询产生该笔日常审单核查的任务(rwgl_external表，任务类型011)是否被企业端获取（根据fetch_flag判断）
                        //组装任务请求报文{tblname:edoc_examine_business,mainid:id}
                        TaskReq taskReq011 = new TaskReq();
                        taskReq011.setTblname(TlConstUtil.TABLE_EXAMINE_BUSINESS);
                        taskReq011.setMainid(businessProfileResponse.getId().longValue());
                        taskReq011.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY);

                        String taskHash = CommonService.getTaskHash(GsonUtils.getDefaultGson().toJson(taskReq011));
                        RwglExternalProfile taskRequest = new RwglExternalProfile();
                        taskRequest.setTaskHash(taskHash);
                        RwglExternalProfile taskResponse011 = taskMapperProfile.selectOne(taskRequest);
                        if (taskResponse011 == null){
                            return;
                        }
                        /**
                         如果没有获取，执行下面的A，如果已经获取，执行下面的B
                         * A、
                         *   rwgl_external表中获取标志由N改为Y
                         *   修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
                         * B、
                         *   修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
                         *   生成日常审单核查的作废任务，交给线程池服务处理，待企业端获取
                         *   如果状态为"已上报"或者"已审核"，删除核查单证索引表和单证文件表
                         */
                        //  修改edoc_examine_business表的作废标志、作废时间、作废人(申报撤销)
                        updateExamineBusinessVoid(businessProfileResponse.getId().longValue(),currentDate);
                        if (TlConstUtil.WHETHER_NO.equals(taskResponse011.getFetchFlag())){
                            RwglExternalProfile rwglUpdate = new RwglExternalProfile();
                            rwglUpdate.setId(taskResponse011.getId());
                            rwglUpdate.setFetchFlag(TlConstUtil.WHETHER_YES);
                            taskMapperProfile.updateByPrimaryKeySelective(rwglUpdate);
                        }else {
                            /**
                             * 生成日常审单核查的作废任务，交给线程池服务处理，待企业端获取
                             * 如果状态为"已上报"或者"已审核"，删除核查单证索引表和单证文件表
                             */
                            inspectDailyService.declarationWithdraw4Daily(businessProfileResponse);
                        }
                    });
                }
            }catch (Exception e){
                logger.error("申报撤回时处理核查任务(日常审单核查)出错taskReq={}-err={}",new Gson().toJson(taskReq),e);
                throw new BusinessException("申报撤回时处理核查任务(日常审单核查)出错");
            }
        }
        return taskRes;
    }

    /**
     *  更新日常审单核查业务作废信息
     *  1、置作费标志
     *  2、作废人为申报撤回
     *  3、设置作废时间
     * @param id 日常审单核查序号
     * @param currectDate 当前时间
     */
    public void updateExamineBusinessVoid(Long id, Date currectDate){
        ExamineBusinessProfile businessProfile = new ExamineBusinessProfile();
        businessProfile.setId(BigDecimal.valueOf(id));
        businessProfile.setVoidFlag(TlConsUtilV2.VOID_FLAG_YZF);
        businessProfile.setVoider("申报撤回");
        businessProfile.setVoidTime(currectDate);
        businessProfile.setNote(TlConstUtil.MESSAGE_INSPECT_SBCH);
        examineBusinessProfileMapper.updateByPrimaryKeySelective(businessProfile);
    }

    @Override
    public List<RecordQueryVO> queryRecordList(RecordQueryDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return recordMapper.queryRecordList(dto);
    }

    @Override
    public Long queryRecordCount(RecordQueryDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return recordMapper.queryRecordList_Stat(dto);
    }

    @Override
    public String recordEliminate(String content) {
        List<RecordEliminateVO> eliminateVOS = new ArrayList<>();
        if(StringUtils.isBlank(content)){
            throw new BusinessException(ResultCode.BIZ_REQPARAM_EMPTY);
        }
        RecordEliminateDTO dto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<RecordEliminateDTO>(){}.getType());
        if(dto == null){
            throw new BusinessException(ResultCode.BIZ_REQPARAM_ERROR);
        }
        String nsrsbh = dto.getNsrsbh(); // 纳税人识别号
        String entryId = dto.getEntryId(); // 18位报关单号/代理证明号
        List<String> sbnypcDTOS = dto.getSbnypcs();
        if (StringUtils.isBlank(nsrsbh) || StringUtils.isBlank(entryId) || CollectionUtils.isEmpty(sbnypcDTOS)){
            throw new BusinessException(ResultCode.BIZ_REQPARAM_ERROR);
        }
        // 类型
        String entryType = dto.getEntryType();
        if (StringUtils.isBlank(entryType)){
            entryType = TlConstUtil.ENTRY_TYPE_BGD;
        }
        // 获取纳税人详细信息
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null){
            throw new BusinessException(String.format("税号{%s}找不到对应的纳税人信息",nsrsbh));
        }
        // 获取登记序号
        String djxh = nsrxx.getDjxh();
        // 退税计算方式
        String tsjsfs = nsrxx.getTsjsfs();
        // 是否为生产企业
        Boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);
        if (StringUtils.isBlank(djxh)){
            throw new BusinessException(String.format("税号{%s}找不到对应的登记序号",nsrsbh));
        }
        RecordServiceImpl proxy = (RecordServiceImpl) AopContext.currentProxy();
        // 解析所属时期、申报批次
        String finalEntryType = entryType;
        sbnypcDTOS.stream().forEach(sbnypc -> {
            RecordEliminateVO eliminateVO = new RecordEliminateVO();
            // 申报年月批次 格式为所属时期-申报批次 例如：202110-001
            String[] sbnypcArr = sbnypc.split(TlConstUtil.IDENTIFIER_ROD);
            // 所属时期
            String sssq = sbnypcArr[0];
            // 申报批次
            Integer sbpc = Integer.parseInt(sbnypcArr[1]);
            // 根据djxh+sssq(sbpc)+18位报关单号查询是否存在不予退税，如果输出结果=0（存在不予退税），允许备案单证目录剔除该报关单，否则不允许。
            int bytsCount = 0;
            // 剔除标志 当bytsCount=0时，值为Y，否则为N
            String eliminate = TlConstUtil.WHETHER_NO;
            RecordEliminateDTO.EliminateQueryDTO  queryDTO = new RecordEliminateDTO().new EliminateQueryDTO();
            queryDTO.setDjxh(djxh);
            queryDTO.setSssq(sssq);
            queryDTO.setSbpc(sbpc);
            queryDTO.setEntryId(entryId);
            bytsCount = proxy.checkByts(queryDTO,scqyCheck);

            if(bytsCount != 0){ // 不允许剔除
                eliminate = TlConstUtil.WHETHER_NO;
            }else { // 允许剔除（全部为"不予退税"或“不予办理”）
                eliminate = TlConstUtil.WHETHER_YES;
            }

            // 当报关单允许剔除时，删除备案目录业务表 edoc_record_first
            if (TlConstUtil.WHETHER_YES.equals(eliminate)){
                CatalogFirstProfile profile = new CatalogFirstProfile();
                profile.setNsrsbh(nsrsbh);
                profile.setSbnypc(sbnypc);
                if (TlConstUtil.ENTRY_TYPE_BGD.equals(finalEntryType)){
                    profile.setEntryId(entryId);
                }else {
                    profile.setDlzmh(entryId);
                }
                int count = firstProfileMapper.delete(profile);
                logger.info("备案目录剔除-允许剔除并且操作{}，请求参数={}", count > 0 ? "成功" : "失败",content);
            }else {
                logger.info("备案目录剔除-不允许剔除，请求参数={}",content);
            }

            eliminateVO.setSbnypc(sbnypc);
            eliminateVO.setEliminate(eliminate);
            eliminateVOS.add(eliminateVO);
        });
        return  GsonUtilsSelf.toJson(eliminateVOS);
    }

    @Override
    public String queryRecordTaskListForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        RecordQueryDTO dto = GsonUtils.getDefaultGson().fromJson(content, RecordQueryDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        AnnoUtil.checkParam(dto);
        // 设置税号
        dto.setNsrsbh(nsrsbh);
        // 设置税务机关代码
        dto.setSwjg_dm(TlUtils.getPreSwjgdm(nsrxx.getSwjgdm()));
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<RecordQueryVO> retList = recordMapper.queryRecordList(dto);
//        if (CollectionUtils.isEmpty(retList)) {
//            return GsonUtilsSelf.getDefaultGson().toJson(new SimpleResult<>());
//        }
        RecordServiceImpl proxy=(RecordServiceImpl) AopContext.currentProxy();
        PageInfo pageInfo = TlUtils.dealPageInfo(proxy.transferDictCode2Name(retList));
        return GsonUtilsSelf.getDefaultGson().toJson(pageInfo);
    }

    @Override
    public String downloadRecordTaskForTsgl(String nsrsbh, String content) {
        Map contentMap = GsonUtils.getDefaultGson().fromJson(content, Map.class);
        if (contentMap == null || contentMap.isEmpty()) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String baxh = (String)contentMap.get("baxh");
        if (StringUtils.isBlank(baxh)) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        //根据备案序号获取备案任务
        RecordTaskProfile recordTaskQuery = new RecordTaskProfile();
        recordTaskQuery.setNsrsbh(nsrsbh);
        recordTaskQuery.setBaxh(baxh);
        RecordTaskProfile recordTaskResult = taskProfileMapper.selectOne(recordTaskQuery);
        if(recordTaskResult == null){
            throw new BusinessException("不存在备案任务,请核对!");
        }

        //处理business节点
        //根据备案序号查询备案目录主表（备案业务）信息
        CatalogFirstProfile firstQuery = new CatalogFirstProfile();
        firstQuery.setBaxh(baxh);
        List<CatalogFirstProfile> firstResultList = firstProfileMapper.select(firstQuery);
        if (CollectionUtils.isEmpty(firstResultList)){
            throw new BusinessException("不存在备案业务数据,请核对!");
        }
        RecordTaskXmlVO xmlVO = new RecordTaskXmlVO();
        TlBeanUtils.copyPropertiesIgnoreNull(recordTaskResult, xmlVO);
        //封装备案业务
        List<RecordTaskXmlVO.CatalogFirstChangeVO> firstXmlList = new ArrayList<>();
        firstResultList.stream().forEach(item -> {
            RecordTaskXmlVO.CatalogFirstChangeVO firstChangeVO = new RecordTaskXmlVO.CatalogFirstChangeVO();
            BeanUtils.copyProperties(item,firstChangeVO);

            //根据纳税人识别号+报关单号查询出口业务明细表edoc_entry_main,然后赋值业务数据
            EntryMainProfile mainProfileReq = new EntryMainProfile();
            mainProfileReq.setNsrsbh(item.getNsrsbh());
            mainProfileReq.setEntryId(item.getEntryId());
            EntryMainProfile mainProfileRes = entryMainProfileMapper.selectOne(mainProfileReq);
            if(mainProfileRes != null){
                BeanUtils.copyProperties(mainProfileRes,firstChangeVO);
            }
            firstChangeVO.setId(item.getId().longValue());
            firstXmlList.add(firstChangeVO);
        });
        xmlVO.setBusiness(firstXmlList);

        //处理range节点
        //根据备案序号查询单证索引范围表
        IndexRangeProfile rangeQuery = new IndexRangeProfile();
        rangeQuery.setBaxh(baxh);
        List<IndexRangeProfile> rangeResultList = rangeProfileMapper.select(rangeQuery);
        if(CollectionUtils.isEmpty(rangeResultList)){
            throw new BusinessException("不存在单证索引范围,请核对!");
        }

        List<RecordTaskXmlVO.CatalogRangeChangeVO> rangeXmlList = new ArrayList<>();
        rangeResultList.stream().forEach(item -> {
            RecordTaskXmlVO.CatalogRangeChangeVO rangeChangeVO = new RecordTaskXmlVO.CatalogRangeChangeVO();
            BeanUtils.copyProperties(item,rangeChangeVO);
            rangeXmlList.add(rangeChangeVO);
        });
        xmlVO.setRange(rangeXmlList);

        /**
         *  当备案任务状态为待备案时更新为备案中
         */
        if (Objects.equals(TlConstUtil.RECORD_BAZT_TODO, recordTaskResult.getBazt())) {
            RecordTaskProfile updateRecord = new RecordTaskProfile();
            updateRecord.setId(recordTaskResult.getId());
            updateRecord.setBazt(TlConstUtil.RECORD_BAZT_DOING);
            taskProfileMapper.updateByPrimaryKeySelective(updateRecord);
        }
        return  JAXBUtils.modelToStringXML(xmlVO);
    }

    @Override
    public String updateRecordTaskBaztForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        RecordCommitChangeVO dto = GsonUtils.getDefaultGson().fromJson(content, RecordCommitChangeVO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        if (StringUtils.isBlank(dto.getBazt())) {
            throw new BusinessException("请求参数【备案状态】不能为空");
        }
        if (StringUtils.isBlank(dto.getBaxh())) {
            throw new BusinessException("请求参数【备案序号】不能为空");
        }
        // 如果是备案完成，则请求参数单证份数和备案时间不能为空
        if (Objects.equals(TlConstUtil.RECORD_BAZT_FINISH, dto.getBazt())) {
            if (dto.getDzfs() == null) {
                throw new BusinessException("单证份数不能为空");
            }
            if (dto.getBasj() == null) {
                throw new BusinessException("备案时间不能为空");
            }
        }
        //根据备案序号获取备案任务
        RecordTaskProfile recordTaskQuery = new RecordTaskProfile();
        recordTaskQuery.setNsrsbh(nsrsbh);
        recordTaskQuery.setBaxh(dto.getBaxh());
        RecordTaskProfile recordTaskResult = taskProfileMapper.selectOne(recordTaskQuery);
        if(recordTaskResult == null){
            throw new BusinessException("不存在备案任务,请核对!");
        }
        RecordTaskProfile recordTaskUpdate = new RecordTaskProfile();
        recordTaskUpdate.setId(recordTaskResult.getId());
        recordTaskUpdate.setBazt(dto.getBazt());
        if (Objects.equals(TlConstUtil.RECORD_BAZT_FINISH, dto.getBazt())) {
            if (Objects.equals(TlConstUtil.RECORD_BAZT_FINISH, recordTaskResult.getBazt())) {
                throw new BusinessException("备案任务已处于备案完成状态,不能再次备案完成！");
            }
            recordTaskUpdate.setBasj(dto.getBasj());
            recordTaskUpdate.setDzfs(dto.getDzfs());
            recordTaskUpdate.setCkywbs(dto.getCkywbs());
        }
        taskProfileMapper.updateByPrimaryKeySelective(recordTaskUpdate);
        return "";
    }

    @Override
    public String viewCatalogForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        ViewCatalogDTO dto = GsonUtils.getDefaultGson().fromJson(content, ViewCatalogDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        AnnoUtil.checkParam(dto);
        // 根据报关单号获取备案目录索引数据
        String inspectType = dto.getInspectType();
        // 核查业务序号
        Long inspectNo = dto.getInspectNo();
        // 报关单号
        String entryId = dto.getEntryId();
        // 根据报关单获取核查类型范围
        String range = null;
        if (Objects.equals(TlConsUtilV2.INSPECT_TYPE_DAILY, inspectType)) {
            range = inspectDailyService.getRangeByNsrsbhAndInspectNo(nsrsbh, inspectNo);
        } else if (Objects.equals(TlConsUtilV2.INSPECT_TYPE_YEAR, inspectType)) {
            range = inspectYearService.getRangeByInspectNo(inspectNo);
        }
        if (StringUtils.isBlank(range)) {
            throw new BusinessException("未获取到核查类型范围");
        }
        // 根据报关单号和核查类型范围获取备案目录信息
        List<String> rangeList = Arrays.stream(range.split(",")).collect(Collectors.toList());

        List<DzzsDzxxVO> dzxxList = commonMapper.listDzxxByCode(rangeList);
        if (CollectionUtils.isEmpty(dzxxList)) {
            throw new BusinessException("不存在单证字典信息");
        }
        List<String> dzdlCodeList = dzxxList.stream().map(item -> item.getPcode()).distinct().collect(Collectors.toList());
        List<DzzsDzxxVO> dzxxDzdlList = commonMapper.listDzxxByCode(dzdlCodeList);

        // 获取报关单核查类型范围的备案目录信息
        List<CatalogResult> catalogList  =  recordMapper.listCatalogByEntryIdAndType(nsrsbh, entryId, rangeList);

        // 封装返回
        List<CatalogDzdlVO> catalogDzdlList = new ArrayList<>();
        for (DzzsDzxxVO dzxxDzdl : dzxxDzdlList) {
            CatalogDzdlVO catalogDzdlVo = new CatalogDzdlVO();
            catalogDzdlVo.setDzdl(dzxxDzdl.getDzdm());
            catalogDzdlVo.setDzdlName(dzxxDzdl.getDzmc());
            List<CatalogDzmxVO> catalogDzmxList = new ArrayList<>();

            // 获取单证类型明细
            List<DzzsDzxxVO> dzxxMxList = dzxxList.stream().filter(item -> Objects.equals(item.getPcode(), dzxxDzdl.getDzdm())).
                    collect(Collectors.toList());
            catalogDzdlVo.setDetailList(catalogDzmxList);
            for (DzzsDzxxVO dzxxDzmx : dzxxMxList) {
                CatalogDzmxVO catalogDzmxVo = new CatalogDzmxVO();
                catalogDzmxVo.setEdocType(dzxxDzmx.getDzdm());
                catalogDzmxVo.setEdocTypeName(dzxxDzmx.getDzmc());
                if (!CollectionUtils.isEmpty(catalogList)) {
                    CatalogResult catalogResult = catalogList.stream()
                            .filter(item -> Objects.equals(item.getEdocType(), dzxxDzmx.getDzdm()))
                            .findFirst().orElse(null);
                    if (catalogResult != null) {
                        catalogDzmxVo.setEdocFlag(catalogResult.getEdocFlag());
                        catalogDzmxVo.setEdocName(catalogResult.getEdocName());
                        List<CatalogResult> catalogResultList = catalogList.stream()
                                .filter(item -> Objects.equals(item.getEdocType(), dzxxDzmx.getDzdm()))
                                .collect(Collectors.toList());
                        if (!CollectionUtils.isEmpty(catalogResultList)) {
                            List<CatalogFileVO> catalogFileList = new ArrayList<>();
                            catalogDzmxVo.setFileList(catalogFileList);
                            int i = 1;
                            for (CatalogResult result : catalogResultList) {
                                Long bizKey = result.getEdocId();
                                // 获取局端bjts同户名前缀
                                String dbUserBjts = appProperties.getDbUserBjts();
                                //根据bizType和bizKey获取文件信息
                                DocFileInfo docFileInfo = fileMapper.getDocFileInfoByBiz("inspect", bizKey, dbUserBjts);
                                if (docFileInfo != null) {
                                    CatalogFileVO catalogFileVo = new CatalogFileVO();
                                    catalogFileVo.setFileId(docFileInfo.getFileId());
                                    String filename = docFileInfo.getFileName();
                                    if (StringUtils.isBlank(filename)) {
                                        filename = "文件" + i++;
                                    }
                                    catalogFileVo.setFilename(filename);
                                    catalogFileVo.setFilesize(docFileInfo.getFileSize());
                                    catalogFileVo.setEdocId(docFileInfo.getBusiKey());
                                    catalogFileList.add(catalogFileVo);
                                }
                            }
                        }
                    }
                } else {
                    catalogDzmxVo.setEdocFlag(TlConstUtil.EDOC_FLAG_BB);
                }
                catalogDzmxList.add(catalogDzmxVo);
            }
            catalogDzdlList.add(catalogDzdlVo);
        }
        return GsonUtils.getDefaultGson().toJson(catalogDzdlList);
    }

    @Override
    public String uploadFileOfCatalogForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        FileUploadCatalogDTO dto = GsonUtils.getDefaultGson().fromJson(content, FileUploadCatalogDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        AnnoUtil.checkParam(dto);
        Long secondIdVal = tpCommonService.nextVal(TlConstUtil.TABLE_CATALOG_SECOND);
        Long secondId = -secondIdVal;
        Long edocIdVal = tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_FILE_INFO);
        Long edocId = -edocIdVal;
        CatalogSecondProfile secondProfile = new CatalogSecondProfile();
        TlBeanUtils.copyPropertiesIgnoreNull(dto, secondProfile);
        secondProfile.setId(new BigDecimal(secondId));
        secondProfile.setEdocId(new BigDecimal(edocId));
        secondProfile.setNsrsbh(nsrsbh);
        // 特色管理未指定具体的类型，这里赋值单证小类
        secondProfile.setEdocTypeSub(dto.getEdocType());

        CatalogFileProfile fileProfile = new CatalogFileProfile();
        fileProfile.setEdocId(new BigDecimal(edocId));
        fileProfile.setEdocType(dto.getEdocType());
        fileProfile.setEdocName(dto.getEdocName());
        fileProfile.setEdocSize(TlUtils.convertBytesToKB(dto.getFilesize()));

        /**
         *  新增备案目录索引表数据（edoc_catalog_second）
         *  新增备案目录文件数据（edoc_file_info）
         *  更新核查业务表的单证齐全标志
         */
         RecordServiceImpl proxy = (RecordServiceImpl) AopContext.currentProxy();
         proxy.uploadFileOfCatalogForTsgl(secondProfile, fileProfile);

        // 判断并获取单证齐全标志
        String dzqqbz = judgeAndGetDzqqbz(nsrsbh, dto.getEntryId(), dto.getInspectType(), dto.getInspectNo());
        InpectDzqqbzSaveDTO dzqqbzDto = new InpectDzqqbzSaveDTO();
        dzqqbzDto.setInspectNo(dto.getInspectNo());
        dzqqbzDto.setDzqqbz(dzqqbz);
        if (Objects.equals(dto.getInspectType(), TlConsUtilV2.INSPECT_TYPE_DAILY)) {
            dzqqbzDto.setTableName(TlConstUtil.TABLE_EXAMINE_BUSINESS);
        } else {
            dzqqbzDto.setTableName(TlConstUtil.TABLE_INSPECT_BUSINESS);
        }
        // 更新单证齐全标志
        recordMapper.updateInspectDzqqbz(dzqqbzDto);
         return String.valueOf(edocId);
    }

    @Override
    public void deleteFileOfCatalogForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        FileDeleteCatalogDTO dto = GsonUtils.getDefaultGson().fromJson(content, FileDeleteCatalogDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        CatalogSecondProfile secondProfile = new CatalogSecondProfile();
        secondProfile.setNsrsbh(nsrsbh);
        secondProfile.setEntryId(dto.getEntryId());
        secondProfile.setEdocId(new BigDecimal(dto.getEdocId()));

        CatalogFileProfile fileProfile = new CatalogFileProfile();
        fileProfile.setEdocId(new BigDecimal(dto.getEdocId()));

        /**
         *  删除备案目录索引表数据（edoc_catalog_second）
         *  删除备案目录文件数据（edoc_file_info）
         *  更新核查业务表的单证齐全标志
         */
        RecordServiceImpl proxy = (RecordServiceImpl) AopContext.currentProxy();
        proxy.deleteFileOfCatalogForTsgl(secondProfile, fileProfile);

        // 判断并获取单证齐全标志
        String dzqqbz = judgeAndGetDzqqbz(nsrsbh, dto.getEntryId(), dto.getInspectType(), dto.getInspectNo());
        InpectDzqqbzSaveDTO dzqqbzDto = new InpectDzqqbzSaveDTO();
        dzqqbzDto.setInspectNo(dto.getInspectNo());
        dzqqbzDto.setDzqqbz(dzqqbz);
        if (Objects.equals(dto.getInspectType(), TlConsUtilV2.INSPECT_TYPE_DAILY)) {
            dzqqbzDto.setTableName(TlConstUtil.TABLE_EXAMINE_BUSINESS);
        } else {
            dzqqbzDto.setTableName(TlConstUtil.TABLE_INSPECT_BUSINESS);
        }
        // 更新单证齐全标志
        recordMapper.updateInspectDzqqbz(dzqqbzDto);

        // 删除文件(包含oss)
        fileService.deleteFileAndOss(nsrsbh, dto.getFileId());
    }

    /**
     *  判断并设置单证齐全标志
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @param inspectType 核查类型
     * @param inspectNo 核查任务编号
     * @return
     */
    private String judgeAndGetDzqqbz(String nsrsbh, String entryId, String inspectType, Long inspectNo) {
        // 根据报关单获取核查类型范围
        String range = null;
        if (Objects.equals(TlConsUtilV2.INSPECT_TYPE_DAILY, inspectType)) {
            range = inspectDailyService.getRangeByNsrsbhAndInspectNo(nsrsbh, inspectNo);
        } else if (Objects.equals(TlConsUtilV2.INSPECT_TYPE_YEAR, inspectType)) {
            range = inspectYearService.getRangeByInspectNo(inspectNo);
        }
        if (StringUtils.isBlank(range)) {
            throw new BusinessException("未获取到核查类型范围");
        }
        // 根据报关单号和核查类型范围获取备案目录信息
        List<String> rangeList = Arrays.stream(range.split(",")).collect(Collectors.toList());
        // 获取核查类型范围在备案目录索引表中的数量，如果相等则设置已齐全
        int count = recordMapper.countAndDistinctByEdocType(nsrsbh, entryId, rangeList);
        if (rangeList.size() == count) {
            return TlConsUtilV3.DZQQBZ_YQQ;
        }
        return TlConsUtilV3.DZQQBZ_WQQ;
    }

    @Override
    public void commitInspectForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        SubmitInspectDTO dto = GsonUtils.getDefaultGson().fromJson(content, SubmitInspectDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        // 更新上报状态和上报时间
        String inspectType = dto.getInspectType();
        if (Objects.equals(inspectType, TlConsUtilV2.INSPECT_TYPE_DAILY)) {
            ExamineBusinessProfile profile = new ExamineBusinessProfile();
            profile.setId(new BigDecimal(dto.getInspectNo()));
            ExamineBusinessProfile result = examineBusinessProfileMapper.selectByPrimaryKey(profile);
            if (result == null) {
                throw new BusinessException("不存在核查任务");
            }
            if (Objects.equals(TlConstUtil.INSPECT_STATUS_REPORT, result.getStatus())
                   || Objects.equals(TlConstUtil.INSPECT_STATUS_VERITY, result.getStatus())) {
               throw new BusinessException("核查任务已上报或已审核，不允许再次报送!");
            }
            profile.setStatus(TlConstUtil.INSPECT_STATUS_REPORT);
            profile.setReportTime(new Date());
            examineBusinessProfileMapper.updateByPrimaryKeySelective(profile);
        } else {
            InspectBusinessProfile profile = new InspectBusinessProfile();
            profile.setId(new BigDecimal(dto.getInspectNo()));
            InspectBusinessProfile result = inspectBusinessProfileMapper.selectByPrimaryKey(profile);
            if (result == null) {
                throw new BusinessException("不存在核查任务");
            }
            if (Objects.equals(TlConstUtil.INSPECT_STATUS_REPORT, result.getStatus())
                    || Objects.equals(TlConstUtil.INSPECT_STATUS_VERITY, result.getStatus())) {
                throw new BusinessException("核查任务已上报或已审核，不允许再次报送!");
            }
            profile.setStatus(TlConstUtil.INSPECT_STATUS_REPORT);
            profile.setReportTime(new Date());
            inspectBusinessProfileMapper.updateByPrimaryKeySelective(profile);
        }
    }

    @Override
    public int countRecordTaskByNsrsbhSbywzlSbnypc(String nsrsbh, String sbywzl, String sbnypc) {
        RecordTaskProfile recordTaskReq = new RecordTaskProfile();
        recordTaskReq.setNsrsbh(nsrsbh);
        recordTaskReq.setSbywzl(sbywzl);
        recordTaskReq.setSbnypc(sbnypc);
        return taskProfileMapper.selectCount(recordTaskReq);
    }

    @Transactional(rollbackFor = Exception.class)
    public void uploadFileOfCatalogForTsgl(CatalogSecondProfile secondProfile,
                                           CatalogFileProfile fileProfile) {
        secondProfileMapper.insertSelective(secondProfile);
        edocFileMapper.insertSelective(fileProfile);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteFileOfCatalogForTsgl(CatalogSecondProfile secondProfile,
                                           CatalogFileProfile fileProfile) {
        secondProfileMapper.delete(secondProfile);
        edocFileMapper.deleteByPrimaryKey(fileProfile);
    }

    /**
     * 校验不予退税
     * @param queryDTO RecordEliminateDTO.EliminateQueryDTO
     * @param scqyCheck 是否为生产企业
     * @return 等于0表示全部为“不予退税”和“不予办理”
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public int checkByts(RecordEliminateDTO.EliminateQueryDTO  queryDTO,Boolean scqyCheck){
        // 默认不全部是“不予退税”和“不予办理”，不允许剔除
        int bytsCount = 1;
        try{
            // 生产企业
            if (scqyCheck){
                bytsCount = shxtMapper.bytsCheck4Sc(queryDTO);
            }else { // 返回0表示全部为“不予退税”和“不予办理”，允许剔除
                bytsCount = shxtMapper.bytsCheck4Wm(queryDTO);
                /**
                 *  1. 问题
                 *     a. 目前单证备案目录中备案业务生成后，若后续税局端执行了不予退税，则企业不需要备案，单证备案中允许手工剔除对于的备案业务；判断逻辑为出口凭证是否标注为不予退税；
                 *     b. 当前发现部分企业办理退税申报时，税务局端标注不予退税，但是不予退税的标志标注在发票，而非出口凭证，在做单证备案目录剔除的时候，这种情况剔除不掉
                 * 2. 优化
                 *     a. 税局段执行备案目录剔除时，若是外贸企业，除了判断出口凭证是否标注了不予退税，应增加出口凭证对于关联的所有进项明细是否全部标注了不予退税；
                 *     若关联的进项明细全部标注了不予退税，该出口凭证也应允许剔除
                 */
                if (bytsCount > 0) {
                    logger.info("备案目录剔除-获取不予退税，请求参数={}-外贸企业，进一步关联进货明细-查询bytsCount={}",queryDTO.toString(),bytsCount);
                    bytsCount = shxtMapper.bytsCheck4WmGlJhmx(queryDTO);
                }
            }
            logger.info("备案目录剔除-获取不予退税，请求参数={}-是否生产企业={}-查询bytsCount={}",queryDTO.toString(),scqyCheck,bytsCount);
        }catch (Exception e){
            bytsCount = 1;
            logger.error("备案目录剔除-获取不予退税出错，请求参数={}-是否生产企业={}-错误信息={}",queryDTO.toString(),scqyCheck,e);
        }catch (Throwable t){
            bytsCount = 1;
            logger.error("备案目录剔除-获取不予退税出错，请求参数={}-是否生产企业={}-错误信息={}",queryDTO.toString(),scqyCheck,t);
        }
        return bytsCount;
    }

    @Override
    public List<ExamineBusinessProfile> querySdhcList(SdhcQueryDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        dto.setQxdm(commonService.getQxdm());
        return recordMapper.querySdhcList(dto);
    }
}
