package com.tl.bjts.swgl.dzba.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.cache.LocalCache;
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
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientCatalogFileVo;
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientFileVo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectSeparateStatDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTaskStatDTO;
import com.tl.bjts.swgl.dzba.model.dto.interchange.ProjectReceiptChangeDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.AttachDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.NoticeDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.NsrxxListVO;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableSbpcsVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectQybsVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFMainVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFSubVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectDistrictStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectSeparateStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectTaskStatVO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.*;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.service.ddoc.PDFService;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.CatalogStrategyContext;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.ICatalogStrategy;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.cache.local.RedisCacheManager;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.DateTimeUtils;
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
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @描述: 核查管理实现类(1.0版本)
 * @作者: likun
 * @时间: 2021/3/12 17:13
 */
@Service
public class InspectServiceImpl extends AbstractDzbaService implements IInspectService{
    private  final Logger logger = LoggerFactory.getLogger(InspectServiceImpl.class);

    BigDecimal HUNDRED = new BigDecimal(100);

    //核查任务统计集合列表
    private static final List<Map> inspectStatList = new LinkedList<>();
    /**
     * 出口业务类型
     * STZC-01	视同-39号所列
       STZC-02	视同-符合外购
       STZC-03	视同-配套出口
       STZC-04	视同-集团收购
       STZC-05	视同-委托加工
       STZC-06	视同-中标机电
       STZC-07	视同-对外承包
       STZC-08	视同-境外投资
       STZC-09	视同-对外援助
       STZC-10	视同-外购设备
     */
    public static String[] ckywlxStzcArr = {"STZC-01","STZC-02","STZC-03","STZC-04","STZC-05","STZC-06","STZC-07","STZC-08","STZC-09","STZC-10"};

    /**
     * 出口业务类型
     * ZB  中标机电、
     * JGW 海洋结构物
     * WL  外轮货物
     * HKSP  航空食品
     * XTHH-CJ  先退后核-冲减
     * XTHH-HH  先退后核-后核
     * XTHH-XT  先退后核-先退
     * XLXP 修理修配
     * HXWH 航线维护
     * HCWX 航次维修
     * WLMSP 未列明商品
     */
    public static String[] ckywlxXnbgdArr = {"ZB","JGW","WL","HKSP","XTHH-CJ","XTHH-HH","XTHH-XT","XLXP","HXWH","HCWX","WLMSP"};
    //组装任务统计集合 数据
    static {
        String flglcd = ""; //分类管理等级
        String jsmode = ""; //退税方式
        for(int i = 1; i <= 9; i++){
            if(i == 1 || i == 5){
                flglcd = "A";
            }else if(i == 2 || i == 6){
                flglcd = "B";
            }else if(i == 3 || i == 7){
                flglcd = "C";
            }else if(i == 4 || i == 8){
                flglcd = "D";
            }else if(i == 9){
                flglcd = "";
            }
            if(i == 1 || i == 2  || i == 3 || i == 4){
                jsmode = "2";
            }else if(i == 5 || i == 6 || i == 7 || i == 8){
                jsmode = "1";
            }else if(i == 9){
                jsmode = "";
            }
            Map map = new HashMap();
            map.put("flglcd",flglcd);
            map.put("jsmode",jsmode);
            inspectStatList.add(map);
        }
    }
    @Autowired
    private InspectMapper inspectMapper;
    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    private InspectTaskProfileMapper inspectTaskMapper;
    @Autowired
    private InspectTaskMxProfileMapper inspectTaskMxMapper;
    @Autowired
    private CatalogSecondProfileMapper catalogSecondMapper;
    @Autowired
    private CatalogFileProfileMapper fileProfileMapper;
    @Autowired
    private RwglExternalProfileMapper taskMapper;
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private CommonService commonService;
    @Autowired
    private TPCommonService tpCommonService;
    @Autowired
    private AppProperties appProperties;
    @Autowired
    private ITaskService taskService;
    @Autowired
    RecordTriggerMapper triggerMapper;
    @Autowired
    INoticeService noticeService;
    @Autowired
    PDFService pdfService;
    @Autowired
    InspectNoticeProfileMapper noticeProfileMapper;
    @Autowired
    LocalCache localCache;
    @Autowired
    IFileService fileService;
    @Autowired
    RecordTriggerServiceImpl recordTriggerService;
    @Autowired
    ShxtMapper shxtMapper;
    @Autowired
    EntryMainProfileMapper mainProfileMapper;
    @Autowired
    IRecordTriggerService triggerService;
    @Autowired
    InspectDailyMapper inspectDailyMapper;
    @Autowired
    ExamineBusinessProfileMapper examineBusinessProfileMapper;
    @Autowired
    InspectBusinessProfileMapper inspectBusinessProfileMapper;
    @Autowired
    InspectProjectProfileMapper inspectProjectProfileMapper;
    @Autowired
    InspectDailyServiceImpl  inspectDailyService;
    @Autowired
    InspectYearServiceImpl  inspectYearService;
    @Autowired
    InspectYearMapper inspectYearMapper;
    @Autowired
    InspectStoreProfileMapper storeProfileMapper;
    @Autowired
    ApplyServiceImpl applyService;
    @Autowired
    YjWlxxService yjWlxxService;

    private static final ThreadLocal<InspectServiceImpl> inspectServiceThreadLocal = new ThreadLocal<InspectServiceImpl>();

    public InspectServiceImpl (){
    }

    /**
     * 创建实例
     * @return 服务实例
     */
    public  AbstractDzbaService instance(){
        InspectServiceImpl inspectService = CommonService.getInstance(inspectServiceThreadLocal,InspectServiceImpl.class);
        return inspectService;
    }

    @Override
    protected void init() {
        this.inspectMapper = SpringContextUtil.getBean(InspectMapper.class);
        this.commonService = SpringContextUtil.getBean(CommonService.class);
        this.inspectTaskMapper = SpringContextUtil.getBean(InspectTaskProfileMapper.class);
        this.inspectTaskMxMapper = SpringContextUtil.getBean(InspectTaskMxProfileMapper.class);
        this.catalogSecondMapper = SpringContextUtil.getBean(CatalogSecondProfileMapper.class);
        this.fileProfileMapper = SpringContextUtil.getBean(CatalogFileProfileMapper.class);
        this.taskMapper = SpringContextUtil.getBean(RwglExternalProfileMapper.class);
        this.fileMapper = SpringContextUtil.getBean(FileMapper.class);
        this.commonMapper = SpringContextUtil.getBean(CommonMapper.class);
        this.tpCommonService = SpringContextUtil.getBean(TPCommonService.class);
        this.appProperties = SpringContextUtil.getBean(AppProperties.class);
        this.taskService = SpringContextUtil.getBean(ITaskService.class);
        this.triggerMapper = SpringContextUtil.getBean(RecordTriggerMapper.class);
        this.noticeService =  SpringContextUtil.getBean(INoticeService.class);
        this.pdfService = SpringContextUtil.getBean(PDFService.class);
        this.localCache = SpringContextUtil.getBean(LocalCache.class);
        this.fileService = SpringContextUtil.getBean(IFileService.class);
        this.recordTriggerService = SpringContextUtil.getBean(RecordTriggerServiceImpl.class);
        this.shxtMapper = SpringContextUtil.getBean(ShxtMapper.class);
        this.mainProfileMapper = SpringContextUtil.getBean(EntryMainProfileMapper.class);
        this.inspectDailyMapper = SpringContextUtil.getBean(InspectDailyMapper.class);
        this.inspectDailyService = SpringContextUtil.getBean(InspectDailyServiceImpl.class);
        this.inspectYearMapper = SpringContextUtil.getBean(InspectYearMapper.class);
        this.inspectYearService = SpringContextUtil.getBean(InspectYearServiceImpl.class);
        this.inspectBusinessProfileMapper = SpringContextUtil.getBean(InspectBusinessProfileMapper.class);
        this.inspectProjectProfileMapper = SpringContextUtil.getBean(InspectProjectProfileMapper.class);
        this.examineBusinessProfileMapper = SpringContextUtil.getBean(ExamineBusinessProfileMapper.class);
        this.storeProfileMapper = SpringContextUtil.getBean(InspectStoreProfileMapper.class);
        this.applyService = SpringContextUtil.getBean(ApplyServiceImpl.class);
        this.yjWlxxService = SpringContextUtil.getBean(YjWlxxService.class);
    }

    @Override
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public TaskRes doTaskExecutor(TaskLock taskLock) {
        TaskRes taskRes = new TaskRes();
        String taskType = taskLock.getTaskType();
        String taskReqStr = taskLock.getTaskReq();
        taskReqStr = cleanEmptyStringInJson(taskReqStr,"wlxx");
        //获取单证核查任务
        if(TlConstUtil.TASKTYPE_TASK_INSPECT.equals(taskType)){
            /**
             * 1、处理核查任务主表
             * 2、处理核查任务明细表
             * 3、处理核查出口业务明细数据
             */
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                 taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                 return taskRes;
            }
            Long inspectNo = taskReq.getMainid();
            //处理核查任务主表
            InspectTaskProfile inspectTaskRequest = new InspectTaskProfile();
            inspectTaskRequest.setInspectNo(BigDecimal.valueOf(inspectNo));
            InspectTaskProfile inspectTaskResponse = inspectTaskMapper.selectByPrimaryKey(inspectTaskRequest);
            if(inspectTaskResponse == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查任务主表");
                return taskRes;
            }

            //处理核查任务明细表
            InspectTaskMxProfile taskMxProfileReq = new InspectTaskMxProfile();
            taskMxProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
            InspectTaskMxProfile taskMxProfileRes =inspectTaskMxMapper.selectOne(taskMxProfileReq);

            if(taskMxProfileRes == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查任务明细表");
                return taskRes;
            }

            //处理核查出口业务明细数据
            EntryMainProfile mainProfileReq = new EntryMainProfile();
            mainProfileReq.setNsrsbh(inspectTaskResponse.getNsrsbh());
            mainProfileReq.setEntryId(taskMxProfileRes.getEntryId());
            EntryMainProfile mainProfileRes = mainProfileMapper.selectOne(mainProfileReq);
            if(mainProfileRes == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查出口业务明细数据");
                return taskRes;
            }

            /**
             * 以下封装报文
             */
            InspectListChangeVO.InspectChangeVO inspectChangeVO = new InspectListChangeVO().new InspectChangeVO();

            //税务事项通知书(如果为空，表示下达还未处理完成，直接返回，等待任务继续提取处理)
            if(StringUtils.isBlank(inspectTaskResponse.getTaxNotice())){
                return taskRes;
            }

            //生成核查任务报文
            BeanUtils.copyProperties(inspectTaskResponse,inspectChangeVO);
            inspectChangeVO.setTaskid(taskLock.getId());
            inspectChangeVO.setInspectNo(inspectNo);

            //生成核查任务明细表报文
            InspectListChangeVO.InspectMxChangeVO inspectMxChangeVO = new InspectListChangeVO().new InspectMxChangeVO();
            BeanUtils.copyProperties(taskMxProfileRes,inspectMxChangeVO);
            inspectMxChangeVO.setId(taskMxProfileRes.getId().longValue());
            inspectMxChangeVO.setInspectNo(taskMxProfileRes.getInspectNo().longValue());
            inspectChangeVO.setMx(inspectMxChangeVO);

            //生成核查出口业务明细数据报文
            InspectListChangeVO.InspectBusinessChangeVO inspectBusinessChangeVO = new InspectListChangeVO().new InspectBusinessChangeVO();
            BeanUtils.copyProperties(mainProfileRes,inspectBusinessChangeVO);
            inspectChangeVO.setBusiness(inspectBusinessChangeVO);

            taskRes.setTaskRes(GsonUtilsSelf.toJson(inspectChangeVO,new TypeToken<InspectListChangeVO.InspectChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_INSPECT_SUBMIT.equals(taskType)){ //核查资料报送
            /**
             *  核查资料报送，第一步文件上传交给附件机制完成，这一步主要是检测上报的文件是否完成
             *  当创建一个核查资料报送的任务的时候，会根据报送的核查单证信息，查看附表表是否应完成，只有所有的附件已经上传完毕，才会关闭核查资料报送的任务
             * 1、先删除单证索引表和单证文件信息表，然后再生成，为了保证只执行一次，参数中设置了first标志
             * 2、监控所有文件是否已经上传，当所有都已经上传完毕后，不在继续监控
             * 3、核查任务状态改为已上报，赋值上报时间
             */
            InspectCommitChangeVO inspectCommitChangeVO = GsonUtils.getDefaultGson().fromJson(taskReqStr,new TypeToken<InspectCommitChangeVO>(){}.getType());

            if(inspectCommitChangeVO == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }

            /**
             *  任务表id(rwgl_external)，当有该节点并且值不为空时，代表补充核查资料报送
             *  问题： (企业端报送核查资料后，局端任务服务会监控上传的文件是否齐全，可能由于网络原因，上传的文件不全，而任务服务监控超过了最大的提取
             *  次数，会把该任务置为失败。企业端有个定时补充上传失败的服务，只把上传失败的文件同步到局端，而没有重新开启任务服务，让其监控，
             *  这样就造成企业端核查报送一直处于报送中)
             *  解决方式：这里增加taskId=rwgl_external表的主键， 更新任务表的状态为初始状态，提取次数置为0，让该任务重新处理
             */
            Long taskId = inspectCommitChangeVO.getTaskId();
            if (taskId != null) {
                logger.info("补充核查资料报送，初始化taskId={}", taskId);
                RwglExternalProfile taskRequest = new RwglExternalProfile();
                // 根据taskId 更新rwgl_external表的任务状态=待处理，提取次数置为0
                taskRequest.setId(taskId);
                taskRequest.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
                taskRequest.setTqcs(0);
                taskRequest.setTqbz("");
                taskRequest.setTaskRes(""); // 处理结果置为空
                if (!CollectionUtils.isEmpty(inspectCommitChangeVO.getDzmx())) {
                    logger.info("补充核查资料报送，初始化请求报文");
                    InspectCommitChangeV2VO taskReq = new InspectCommitChangeV2VO();
                    taskReq.setNsrsbh(inspectCommitChangeVO.getNsrsbh());
                    taskReq.setInspectNo(inspectCommitChangeVO.getInspectNo());
                    taskReq.setType(inspectCommitChangeVO.getType());
                    taskReq.setFirst(inspectCommitChangeVO.getFirst());
                    taskReq.setDzmx(inspectCommitChangeVO.getDzmx());
                    taskReq.setWlxx(inspectCommitChangeVO.getWlxx());
                    String taskReqStrV2 = GsonUtils.getDefaultGson().toJson(taskReq);
                    taskRequest.setTaskReq(taskReqStrV2);
                }
                taskRequest.setFetchFlag(TlConstUtil.WHETHER_NO);

                /**
                 *  存在任务表数据时进行更新，不存在时创建（由于处理成功的任务会被迁移至历史表中，这里需要再次创建）
                 */
                RwglExternalProfile query = new RwglExternalProfile();
                query.setId(taskId);
                RwglExternalProfile result = taskMapper.selectByPrimaryKey(query);
                if (result != null) {
                    taskMapper.updateByPrimaryKeySelective(taskRequest);
                } else {
                    taskRequest.setNsrsbh(taskLock.getNsrsbh());
                    taskRequest.setTaskType(taskType);
                    taskRequest.setTaskName("核查资料报送");
                    taskRequest.setTaskHash(CommonService.getTaskHash(taskRequest.getTaskReq()));
                    taskRequest.setReqCount(0);
                    taskRequest.setCreatTime(new Date());
                    taskRequest.setUpdateTime(new Date());
                    taskRequest.setTqsj(new Date());
                    taskMapper.insertSelective(taskRequest);
                }

                taskRes.setMsg(String.format(TlConstUtil.SUPPLY_INSPECT, taskId));
                taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
                return taskRes;
            }

            //任务是否首次处理标志
            String first = inspectCommitChangeVO.getFirst();
            if(StringUtils.isBlank(first)){
                first = TlConstUtil.WHETHER_YES;
            }

            // 上报类型（单证备案1.0时可以没有该参数， 日常审单核查传值daily,年度单证核查传值year）
            String type = inspectCommitChangeVO.getType();

            List<InspectCommitChangeVO.CommitChangeVO> commitChangeVOs = inspectCommitChangeVO.getDzmx();

            if(CollectionUtils.isEmpty(commitChangeVOs)){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"单证明细dzmx");
                return taskRes;
            }
            Date currentTime = CommonService.getCurrentTime();
            //首次处理的时候，对核对单证列表进行处理（删除备案单证索引表和单证文件信息表）
            boolean isNeedWlxxHc =false;
            if(TlConstUtil.WHETHER_YES.equals(first)){
                String nsrsbh = "";
                String entryId = "";
                Long inspectNo = inspectCommitChangeVO.getInspectNo();
                if (StringUtils.isBlank(type)){ // 单证备案1.0的核查
                    //根据核查序号查询纳税人识别号、报关单/代理证明号
                    InspectQueryVO queryVO = inspectMapper.getNsrsbhEntryIdByInspectNo(inspectNo);
                    if(queryVO == null){
                        taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据核查序号无法获取到税号和报关单号");
                        return taskRes;
                    }
                    nsrsbh = queryVO.getNsrsbh();
                    entryId = queryVO.getEntryId();
                } else if (TlConsUtilV2.INSPECT_TYPE_DAILY.equals(type)){ // 日常审单核查
                    ExamineBusinessProfile examineBusinessRet = inspectDailyService.getIfExistExamineBusiness(inspectNo);
                    if(examineBusinessRet == null){
                        taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据日常审单核查业务序号无法获取到税号和报关单号");
                        return taskRes;
                    }
                    if(examineBusinessRet.getRange().contains(TlConstUtil.DZLX_WLXX)){
                        isNeedWlxxHc =true;
                    }
                    nsrsbh = examineBusinessRet.getNsrsbh();
                    entryId = examineBusinessRet.getEntryId();
                } else if ((TlConsUtilV2.INSPECT_TYPE_YEAR.equals(type))){ // 年度单证核查
                    InspectBusinessProfile profile = new InspectBusinessProfile();
                    profile.setId(new BigDecimal(inspectNo));
                    InspectBusinessProfile ret = inspectBusinessProfileMapper.selectByPrimaryKey(profile);
                    if (ret == null) {
                        taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据日常审单核查业务序号无法获取到报关单号");
                        return taskRes;
                    }
                    if(ret.getRange().contains(TlConstUtil.DZLX_WLXX)){
                        isNeedWlxxHc =true;
                    }
                    nsrsbh = inspectCommitChangeVO.getNsrsbh();
                    entryId = ret.getEntryId();
                }

                if((TlConsUtilV2.INSPECT_TYPE_DAILY.equals(type) || TlConsUtilV2.INSPECT_TYPE_YEAR.equals(type)) && isNeedWlxxHc){
                    WlxxVO wlxx = inspectCommitChangeVO.getWlxx();
                    String djxh = commonMapper.getDjxhByNsrsbh(nsrsbh, appProperties.getDbUserBjts());
                    yjWlxxService.saveQySubmitWlxx(wlxx,djxh,entryId);
                }


                //根据纳税人识别号和报关单/代理证明号查询单证备案索引表信息
                CatalogSecondProfile secondRequest = new CatalogSecondProfile();
                secondRequest.setNsrsbh(nsrsbh);
                secondRequest.setEntryId(entryId);

                List<CatalogSecondProfile> secondProfiles = catalogSecondMapper.select(secondRequest);
                if(!CollectionUtils.isEmpty(secondProfiles)){
                    //删除备案单证索引表和单证文件信息表
                    secondProfiles.stream().forEach(itemSecond -> {
                        catalogSecondMapper.deleteByPrimaryKey(itemSecond);
                        CatalogFileProfile fileProfile = new CatalogFileProfile();
                        fileProfile.setEdocId(itemSecond.getEdocId());
                        fileProfileMapper.deleteByPrimaryKey(fileProfile);
                    });
                }

                //新增单证索引表和单证文件表
                String finalNsrsbh = nsrsbh;
                String finalEntryId = entryId;
                commitChangeVOs.stream().forEach(item -> {
                    CatalogSecondProfile secondProfile = new CatalogSecondProfile();
                    BeanUtils.copyProperties(item,secondProfile);
                    secondProfile.setId(BigDecimal.valueOf(item.getId()));
                    secondProfile.setNsrsbh(finalNsrsbh);
                    secondProfile.setEntryId(finalEntryId);
                    secondProfile.setEdocId(item.getEdocId() != null ? BigDecimal.valueOf(item.getEdocId()) : null);
                    if(catalogSecondMapper.selectByPrimaryKey(secondProfile) == null){
                        catalogSecondMapper.insertSelective(secondProfile);
                    }else {
                        secondProfile.setUpdateTime(currentTime);
                        catalogSecondMapper.updateByPrimaryKeySelective(secondProfile);
                    }
                    //如果edocId为空，则直接退出
                    if(item.getEdocId() == null){
                        return;
                    }

                    CatalogFileProfile fileProfile = new CatalogFileProfile();
                    fileProfile.setEdocId(BigDecimal.valueOf(item.getEdocId()));
                    fileProfile.setEdocType(item.getEdocTypeSub());
                    fileProfile.setEdocNo(item.getEdocNo());
                    fileProfile.setEdocName(item.getEdocName());
                    fileProfile.setEdocSize(item.getEdocSize());
                    if(fileProfileMapper.selectByPrimaryKey(fileProfile) == null){
                        fileProfile.setCrtime(currentTime);
                        fileProfileMapper.insertSelective(fileProfile);
                    }else {
                        fileProfileMapper.updateByPrimaryKeySelective(fileProfile);
                    }
                });
            }

            //全部文件已经上传标志，默认全部上传
            final Boolean[] allUploadFlag = {true};
            commitChangeVOs.stream().forEach((InspectCommitChangeVO.CommitChangeVO item) -> {
                if(item.getEdocId() != null){
                    //根据edocId和busitype查询tl_bjts.doc_fileinfo是否存在数据，如果有代表该文件已经上传成功，如果不存在，则置allUploadFlag=false
                    // 获取局端bjts同户名前缀
                    String dbUserBjts = appProperties.getDbUserBjts();
                    if(fileMapper.selectDocFileInfoByBiz(TlConstUtil.BUSITYPE_INSPECT,item.getEdocId(), dbUserBjts) == 0){
                        allUploadFlag[0] = false;
                    }
                }
            });
            //已经全部上传
            if (allUploadFlag[0]) {
                //根据核查序号更新核查任务状态为“已上报”，上报时间
                Long inspectNo = inspectCommitChangeVO.getInspectNo();
                if (StringUtils.isBlank(type)){ // 单证备案1.0的核查
                    inspectMapper.inspectReport(inspectNo,TlConstUtil.INSPECT_STATUS_REPORT);
                } else if (TlConsUtilV2.INSPECT_TYPE_DAILY.equals(type)){ // 日常审单核查
                    inspectDailyMapper.inspectReport(inspectNo,TlConstUtil.INSPECT_STATUS_REPORT);
                } else if ((TlConsUtilV2.INSPECT_TYPE_YEAR.equals(type))){ // 年度单证核查
                    inspectYearMapper.inspectReport(inspectNo,TlConstUtil.INSPECT_STATUS_REPORT);
                }
                taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
            }else{//还没有全部上传
                //设置非首次处理标志
                inspectCommitChangeVO.setFirst(TlConstUtil.WHETHER_NO);
                RwglExternalProfile taskProfile = new RwglExternalProfile();
                taskProfile.setId(taskLock.getId());
                taskProfile.setTaskReq(GsonUtilsSelf.toJson(inspectCommitChangeVO));
                //根据任务id更新任务请求
                taskMapper.updateByPrimaryKeySelective(taskProfile);
            }
        }else if(TlConstUtil.TASKTYPE_INSPECT_BACK.equals(taskType)){ //获取单证核查退回的任务
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long inspectNo = taskReq.getMainid();
            //根据inspectNo查询核查任务表
            InspectTaskProfile inspectTaskRequest = new InspectTaskProfile();
            inspectTaskRequest.setInspectNo(BigDecimal.valueOf(inspectNo));
            InspectTaskProfile inspectTaskResponse = inspectTaskMapper.selectByPrimaryKey(inspectTaskRequest);
            if(inspectTaskResponse == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"根据核查序号查询核查任务主表");
                return taskRes;
            }

            InspectBackChangeVO.BackChangeVO backChangeVO = new InspectBackChangeVO().new BackChangeVO();
            backChangeVO.setTaskid(taskLock.getId());
            backChangeVO.setNsrsbh(inspectTaskResponse.getNsrsbh());
            backChangeVO.setInspectNo(inspectNo);
            //退回原因
            backChangeVO.setWithdrawReason(inspectTaskResponse.getInspectState());
            taskRes.setTaskRes(GsonUtilsSelf.toJson(backChangeVO,new TypeToken<InspectBackChangeVO.BackChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_INSPECT_WITHDRAW.equals(taskType) || TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW.equals(taskType)){ //获取单证核查撤回的任务、获取日常审单核查作废的任务
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long inspectNo = taskReq.getMainid();

            // 根据税号判断是否有正在处理的单证核查任务，如果有的话，退出以下处理，保证单证核查任务优先处理
            if (TlConstUtil.TASKTYPE_INSPECT_WITHDRAW.equals(taskType)){
                RwglExternalProfile task = new RwglExternalProfile();
                task.setNsrsbh(taskLock.getNsrsbh());
                task.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT);
                task.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
                int count = taskMapper.selectCount(task);
                if (count > 0){
                    taskRes.setTaskRes(null);
                    return taskRes;
                }
            } else {
                RwglExternalProfile task = new RwglExternalProfile();
                task.setNsrsbh(taskLock.getNsrsbh());
                task.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY);
                task.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
                int count = taskMapper.selectCount(task);
                if (count > 0){
                    taskRes.setTaskRes(null);
                    return taskRes;
                }
            }

            InspectWithdrawChangeVO.WithdrawChangeVO withdrawChangeVO = new InspectWithdrawChangeVO().new WithdrawChangeVO();
            withdrawChangeVO.setTaskid(taskLock.getId());
            withdrawChangeVO.setInspectNo(inspectNo);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(withdrawChangeVO,new TypeToken<InspectWithdrawChangeVO.WithdrawChangeVO>(){}.getType()));
        } else if(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY.equals(taskType)){ // 获取日常审单核查任务
            /**
             * 1、从日常审单核查任务表中获取数据
             * 2、业务数据从edoc_entry_main表中获取
             */
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long inspectNo = taskReq.getMainid();

            ExamineBusinessProfile profileRequest = new ExamineBusinessProfile();
            profileRequest.setId(new BigDecimal(inspectNo));
            ExamineBusinessProfile examineBusinessRet = examineBusinessProfileMapper.selectByPrimaryKey(profileRequest);
            if (examineBusinessRet == null){
                throw new BusinessException(String.format("序号%s不存在日常审单核查任务，请检查",inspectNo));
            }

            String nsrsbh = examineBusinessRet.getNsrsbh();
            Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
            if (nsrxx == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"纳税人信息");
                return taskRes;
            }
            // 获取出口业务信息(报关单信息)
            HgbgdInfo hgbgdInfo = inspectDailyService.getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),examineBusinessRet.getEntryId());
            if(hgbgdInfo == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查出口业务明细数据");
                return taskRes;
            }

            /**
             * 以下封装报文
             */
            InspectDailyListChangeVO.InspectDailyChangeVO inspectChangeVO = new InspectDailyListChangeVO().new InspectDailyChangeVO();

            //生成日常审单核查任务报文
            BeanUtils.copyProperties(examineBusinessRet,inspectChangeVO);
            inspectChangeVO.setDeadline(examineBusinessRet.getOverdule());
            inspectChangeVO.setTaskid(taskLock.getId());

            // 处理出口业务明细
            BusinessChangeVO businessChangeVO = new BusinessChangeVO();
            BeanUtils.copyProperties(examineBusinessRet,businessChangeVO);
            BeanUtils.copyProperties(hgbgdInfo,businessChangeVO);
            // 日常审单核查业务序号
            businessChangeVO.setInspectNo(inspectNo);
            // 日常审单核查备注
            businessChangeVO.setRemark(examineBusinessRet.getNote());

            // ========== 下达物流信息处理==========
            try{
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                String range = examineBusinessRet.getRange();
                String entryId = examineBusinessRet.getEntryId();
                handleWlxxPushLogic(businessChangeVO, range,entryId, nsrxx);
            }finally {
                MultipleDataSourceHolder.clearDBType();
            }

            // 其他相关材料说明信息
            businessChangeVO.setQtxgzlMsg(examineBusinessRet.getQtxgzlMsg());
            // 货物运输代理资料说明信息
            businessChangeVO.setHwysdlclMsg(examineBusinessRet.getHwysdlclMsg());

            inspectChangeVO.setBusiness(businessChangeVO);

            // 处理预警信息
            List<InspectYjxxChangeVO> yjxxChangeVOS = new ArrayList<>();

            if (examineBusinessRet.getYjsl() > 0){
                 yjxxChangeVOS = inspectDailyService.listInspectDailyYjxx(inspectNo);
                inspectChangeVO.setYjxx(yjxxChangeVOS);
            }
            inspectChangeVO.setYjxx(yjxxChangeVOS);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(inspectChangeVO,new TypeToken<InspectDailyListChangeVO.InspectDailyChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK.equals(taskType)){ //获取日常审单核查退回任务
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long inspectNo = taskReq.getMainid();
            ExamineBusinessProfile examineBusinessRet = inspectDailyService.getIfExistExamineBusiness(inspectNo);
            if(examineBusinessRet == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"日常审单");
                return taskRes;
            }
            Nsrxx nsrxx = commonService.getNsrxx(examineBusinessRet.getNsrsbh());
            if (nsrxx == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"纳税人信息");
                return taskRes;
            }

            InspectBackV2ChangeVO.BackV2ChangeVO backChangeVO = new InspectBackV2ChangeVO().new BackV2ChangeVO();
            backChangeVO.setTaskid(taskLock.getId());
            backChangeVO.setInspectNo(inspectNo);
            //退回原因
            backChangeVO.setBackReason(examineBusinessRet.getBackReason());
            // 核查类型范围

            // ========== 下达物流信息处理==========
            handleWlxxBackLogic(backChangeVO, examineBusinessRet, nsrxx);

            // 其他相关材料说明信息
            backChangeVO.setQtxgzlMsg(examineBusinessRet.getQtxgzlMsg());
            // 货物运输代理资料说明信息
            backChangeVO.setHwysdlclMsg(examineBusinessRet.getHwysdlclMsg());

            // 处理预警信息
            List<InspectYjxxChangeVO> yjxxChangeVOS = new ArrayList<>();
            if (examineBusinessRet.getYjsl() > 0){
                yjxxChangeVOS = inspectDailyService.listInspectDailyYjxx(inspectNo);
                backChangeVO.setYjxx(yjxxChangeVOS);
            }
            backChangeVO.setYjxx(yjxxChangeVOS);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(backChangeVO,new TypeToken<InspectBackV2ChangeVO.BackV2ChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR.equals(taskType)){ // 获取年度单证核查任务
            /**
             * 1、从年度单证核查项目表中获取项目数据
             * 2、业务数据从edoc_inspect_business和edoc_entry_main表中获取
             */
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            // 项目序号
            Long projectNo = taskReq.getMainid();
            InspectProjectProfile projectProfile = inspectYearService.getIfExistInspectProject(projectNo);
            if(projectProfile == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"年度单证核查项目");
                return taskRes;
            }
            String nsrsbh = projectProfile.getNsrsbh();
            Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
            if (nsrxx == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"纳税人信息");
                return taskRes;
            }

            /**
             * 以下封装报文
             */
            InspectYearListChangeVO.InspectYearChangeVO inspectChangeVO = new InspectYearListChangeVO().new InspectYearChangeVO();

            //生成年度单证核查项目报文
            BeanUtils.copyProperties(projectProfile,inspectChangeVO);
            inspectChangeVO.setProjectNo(projectNo);

            // 处理税务事项通知书(从单证备案存储大对象表中获取)
            InspectStoreProfile storeProfileReq = new InspectStoreProfile();
            storeProfileReq.setMainid(BigDecimal.valueOf(projectNo));
            storeProfileReq.setType(TlConsUtilV2.INSPECT_STORE_SWSXTZS);
            InspectStoreProfile storeProfileRes = storeProfileMapper.selectOne(storeProfileReq);
            if (storeProfileRes != null){
                inspectChangeVO.setTaxNotice(storeProfileRes.getRecord());
            }

            inspectChangeVO.setTaskid(taskLock.getId());

            // 处理出口业务明细
            InspectBusinessProfile businessProfileRequest = new InspectBusinessProfile();
            businessProfileRequest.setProjectId(BigDecimal.valueOf(projectNo));
            List<InspectBusinessProfile>  businessProfileList = inspectBusinessProfileMapper.select(businessProfileRequest);
            if(CollectionUtils.isEmpty(businessProfileList)){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查出口业务明细数据");
                return taskRes;
            }
            List<BusinessChangeVO> businessChangeVOS = new ArrayList<>();
            for (InspectBusinessProfile businessProfile : businessProfileList){
                BusinessChangeVO businessChangeVO = new BusinessChangeVO();
                BeanUtils.copyProperties(businessProfile,businessChangeVO);
                businessChangeVO.setInspectNo(businessProfile.getId().longValue());
                businessChangeVO.setRemark(businessProfile.getNote());
                // 获取出口业务信息(报关单信息)
                HgbgdInfo hgbgdInfo = inspectDailyService.getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),businessProfile.getEntryId());
                if(hgbgdInfo == null){
                    taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"核查出口业务明细数据(报关单)");
                    return taskRes;
                }
                BeanUtils.copyProperties(hgbgdInfo,businessChangeVO);

                // ========== 下达物流信息处理==========
                try{
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                    String range = businessProfile.getRange();
                    String entryid = businessProfile.getEntryId();
                    handleWlxxPushLogic(businessChangeVO, range,entryid, nsrxx);
                }finally {
                    MultipleDataSourceHolder.clearDBType();
                }

                // 其他相关材料说明信息
                businessChangeVO.setQtxgzlMsg(businessProfile.getQtxgzlMsg());
                // 货物运输代理资料说明信息
                businessChangeVO.setHwysdlclMsg(businessProfile.getHwysdlclMsg());

                businessChangeVOS.add(businessChangeVO);
            }
            inspectChangeVO.setBusiness(businessChangeVOS);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(inspectChangeVO,new TypeToken<InspectYearListChangeVO.InspectYearChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK.equals(taskType)){ //获取年度单证核查退回任务
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long inspectNo = taskReq.getMainid(); // 年度单证核查业务序号
            InspectBusinessProfile inspectBusinessRet = inspectYearService.getIfExistInspectBusiness(inspectNo);
            if(inspectBusinessRet == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"年度单证核查业务");
                return taskRes;
            }

            InspectBackV2ChangeVO.BackV2ChangeVO backChangeVO = new InspectBackV2ChangeVO().new BackV2ChangeVO();
            backChangeVO.setTaskid(taskLock.getId());
            backChangeVO.setInspectNo(inspectNo);

            // 由于年度单证核查没有预警信息，但是使用了和日常审单相同的返回vo，这里需要设置空预警对象，否则解析会报错
            List<InspectYjxxChangeVO> yjxxChangeVOS = new ArrayList<>();
            backChangeVO.setYjxx(yjxxChangeVOS);

            //退回原因
            backChangeVO.setBackReason(inspectBusinessRet.getBackReason());
            taskRes.setTaskRes(GsonUtilsSelf.toJson(backChangeVO,new TypeToken<InspectBackV2ChangeVO.BackV2ChangeVO>(){}.getType()));
        }else if(TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW.equals(taskType)){ //获取年度单证核查作废任务
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long projectNo = taskReq.getMainid(); // 年度单证核查项目序号
            // 根据税号判断是否有正在处理的年度单证核查任务，如果有的话，退出以下处理，保证年度单证核查任务优先处理
            RwglExternalProfile task = new RwglExternalProfile();
            task.setNsrsbh(taskLock.getNsrsbh());
            task.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR);
            task.setTaskStatus(TlConstUtil.TASK_STATUS_TODO);
            int count = taskMapper.selectCount(task);
            if (count > 0){
                taskRes.setTaskRes(null);
                return taskRes;
            }

            InspectWithdrawV2ChangeVO.WithdrawV2ChangeVO withdrawV2ChangeVO = new InspectWithdrawV2ChangeVO().new WithdrawV2ChangeVO();
            withdrawV2ChangeVO.setTaskid(taskLock.getId());
            withdrawV2ChangeVO.setProjectNo(projectNo);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(withdrawV2ChangeVO,new TypeToken<InspectWithdrawV2ChangeVO.WithdrawV2ChangeVO>(){}.getType()));
        } else if (TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE.equals(taskType)){ // 获取年度单证核查任务发放结果
            TaskReq taskReq = GsonUtils.getDefaultGson().fromJson(taskReqStr,TaskReq.class);
            if(taskReq == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            Long projectNo = taskReq.getMainid();
            InspectProjectProfile projectProfile = inspectYearService.getIfExistInspectProject(projectNo);
            if (projectProfile == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"年度单证核查项目");
                return taskRes;
            }
            List<InspectBusinessProfile> inspectBusinessList = inspectYearService.getIfExistInspectBusinessList(projectNo);
            if (CollectionUtils.isEmpty(inspectBusinessList)){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"年度单证核查业务");
                return taskRes;
            }

            /**
             * 封装返回报文
             */
            InspectIssueListChangeVO.InspectIssueChangeVO issueChangeVO = new InspectIssueListChangeVO().new InspectIssueChangeVO();
            BeanUtils.copyProperties(projectProfile,issueChangeVO);
            issueChangeVO.setProjectNo(projectProfile.getId().longValue());
            issueChangeVO.setInspectTime(DateUtilSelf.format(projectProfile.getInspectTime(),DateUtilSelf.standard));
            issueChangeVO.setTaskid(taskLock.getId());

            // 处理业务明细
            List<InspectIssueBusinessChangeVO> business = new ArrayList<>();
            for (InspectBusinessProfile businessProfile : inspectBusinessList){
                InspectIssueBusinessChangeVO  businessChangeVO = new InspectIssueBusinessChangeVO();
                BeanUtils.copyProperties(businessProfile,businessChangeVO);
                businessChangeVO.setInspectNo(businessProfile.getId().longValue());
                business.add(businessChangeVO);
            }
            issueChangeVO.setBusiness(business);
            taskRes.setTaskRes(GsonUtilsSelf.toJson(issueChangeVO,new TypeToken<InspectIssueListChangeVO.InspectIssueChangeVO>(){}.getType()));
        }else if (TlConstUtil.TASKTYPE_INSPECT_YEAR_RECEIPT.equals(taskType)){ // 年度单证核查上传单证
            /**
             *  1、判断年度单证核查项目是否存在，如果不存在，直接抛出异常
             *  2、根据busitype=receipt和busikey=项目序号查询tl_bjts.doc_fileinfo表是否存在数据
             *     存在数据，表示上传成功，更新edoc_inspect_project表的回证信息(回证标志-已回证，回证时间)
             *     不存在数据，表示还没有上传成功。继续执行该功能操作
             */
            ProjectReceiptChangeDTO receiptChangeDTO = GsonUtils.getDefaultGson().fromJson(taskReqStr,ProjectReceiptChangeDTO.class);
            if(receiptChangeDTO == null){
                taskRes.setTaskRes(TaskResEnum.REQUEST_EMPTY,"");
                return taskRes;
            }
            // 年度单证核查项目序号
            Long projectNo = receiptChangeDTO.getProjectNo();

            InspectProjectProfile projectProfile = inspectYearService.getIfExistInspectProject(projectNo);
            if (projectProfile == null){
                taskRes.setTaskRes(TaskResEnum.QUERY_EMPTY,"年度单证核查项目");
                return taskRes;
            }
            // 当前时间
            Date currentTime = CommonService.getCurrentTime();

            //回证文件已经上传标志，默认上传
             Boolean uploadFlag = true;
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            if(fileMapper.selectDocFileInfoByBiz(TlConstUtil.BUSITYPE_RECEIPT,projectNo, dbUserBjts) == 0){
                uploadFlag = false;
            }

            //已经上传
            if (uploadFlag) {
                InspectProjectProfile updateProfile = new InspectProjectProfile();
                updateProfile.setId(BigDecimal.valueOf(projectNo));
                updateProfile.setReceiptFlag(TlConsUtilV2.RECEIPT_FLAG_YES); // 已回证
                updateProfile.setReceiptTime(currentTime);
                inspectProjectProfileMapper.updateByPrimaryKeySelective(updateProfile);
                taskRes.setTaskRes(GsonUtils.getDefaultGson().toJson(new SimpleResult<>()));
            }
        }
        return taskRes;
    }

    @Override
    public List<InspectQueryVO> queryInspectList(InspectQueryDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        List<InspectQueryVO> inspectQueryVOS =  inspectMapper.queryInspectList(dto);
        //特殊处理返回前端的一些显示
        if(!CollectionUtils.isEmpty(inspectQueryVOS)){
            inspectQueryVOS.stream().forEach( item ->{
                //处理核查类型范围，从代码转换为中文
                item.setRange(transferInspectRange(item.getRange()));
                //处理申报业务种类
                item.setSbywzl(CommonService.swywbDm2Name(item.getSbywzl()));
                 //如果状态为已下达(已退回),
                if(TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus())  && item.getWithdrawCount() != null && item.getWithdrawCount() > 0){
                    item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                }
            });
        }
       return inspectQueryVOS;
    }

    @Override
    public Long queryInspectCount(InspectQueryDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return inspectMapper.queryInspectList_Stat(dto);
    }

    @Override
    public void inspectReleaseBatch(InspectReleaseBatchDTO dto) {
        String inspectNos = dto.getInspectNos();
        String[] inspectNoArr = inspectNos.split(",");

        //   根据核查序号和选择标志判断核查明细表数据是否为空
        for(String inspectNoStr : inspectNoArr){
            Long inspectNo = Long.parseLong(inspectNoStr);
            InspectTaskMxProfile mxProfile = new InspectTaskMxProfile();
            mxProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
            mxProfile.setChoiceFlag(TlConstUtil.INSPECT_TASK_MX_CHOICES);
            if(inspectTaskMxMapper.selectCount(mxProfile) == 0){
                throw new BusinessException("核查序号【" + inspectNoStr +"】没有添加需要核查的出口业务明细数据，请先添加");
            }
        }

        // 记录下达失败的核查序号
        List<String> inspectNosFailure = new ArrayList<>();
        // 下达失败的笔数
        int countFailure = 0;
        //逐条执行下达操作
        for(String inspectNoStr : inspectNoArr){
            if(StringUtils.isBlank(inspectNoStr)){
                continue;
            }
            InspectReleaseSingleDTO singleDTO = new InspectReleaseSingleDTO();
            singleDTO.setInspectNo(Long.parseLong(inspectNoStr));
            singleDTO.setDeadline(dto.getDeadline());
            if(!inspectReleaseSingle(singleDTO,false)){
                inspectNosFailure.add(inspectNoStr);
                countFailure = countFailure + 1;
            }
        }
        //如果存在下达失败的任务，返回给前端，进行提醒
        if(countFailure > 0){
            throw new BusinessException("核查序号【" + inspectNosFailure.stream().collect(Collectors.joining(",")) +"】" +
                    "不存在出口业务数据，请检查。" + (inspectNoArr.length > countFailure ? "其他核查序号已成功下达!" : ""));
        }
    }

    @Override
    public Boolean inspectReleaseSingle(InspectReleaseSingleDTO dto,boolean checkInspectSubExist) {
        Long inspectNo = dto.getInspectNo();
        //根据核查序号和选择标志判断核查明细表数据是否为空
        if(checkInspectSubExist){
            InspectTaskMxProfile mxProfile = new InspectTaskMxProfile();
            mxProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
            mxProfile.setChoiceFlag(TlConstUtil.INSPECT_TASK_MX_CHOICES);
            if(inspectTaskMxMapper.selectCount(mxProfile) == 0){
                throw new BusinessException("请添加需要核查的出口业务明细数据。");
            }
        }

        //根据核查序号查询核查的税号和报关单/代理证明号
        InspectQueryVO inspectQueryVO = inspectMapper.getNsrsbhEntryIdByInspectNo(inspectNo);
        String nsrsbh = inspectQueryVO.getNsrsbh();
        String entryId = inspectQueryVO.getEntryId();
        if(inspectQueryVO == null || (StringUtils.isBlank(nsrsbh) || StringUtils.isBlank(entryId))){
            throw new BusinessException("单证核查管理下达-核查序号【" + inspectNo +"】的任务不存在税号或者报关单/代理证明号，请核对");
        }
        // 校验 报关单在edoc_entry_main中是否存在数据
        checkExistEntryMain(nsrsbh,entryId,inspectQueryVO.getSbywzl(),inspectQueryVO.getSbnypc(),
                true,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);

        // 生产企业标识
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());
        EntryMainProfile entryMainProfile = getEntryMain(nsrsbh,entryId);
        /**
         * 校正核查类型范围
         */
        String targetRange = inspectDailyService.correctingRange(scqyCheck,inspectQueryVO.getRange(),entryMainProfile.getYwlxCode(),null, false);
        //(方法调用在同一个类中，被调用方法使用事务，调用方要使用代理，否则被调用方法的事务会失效)
        InspectServiceImpl proxy=(InspectServiceImpl) AopContext.currentProxy();
        proxy.inspectReleaseSingleExecutor(inspectNo,dto.getDeadline(), targetRange);
        return  true;
    }

    /**
     * 根据税号和报关单号获取报关单信息
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @return
     */
    public EntryMainProfile getEntryMain(String nsrsbh,String entryId){
        //处理出口业务数据
        EntryMainProfile mainProfileRequest = new EntryMainProfile();
        mainProfileRequest.setNsrsbh(nsrsbh);
        mainProfileRequest.setEntryId(entryId);
        EntryMainProfile mainProfileResponse = mainProfileMapper.selectOne(mainProfileRequest);
        return mainProfileResponse;
    }

    /**
     * 下达具体执行者
     * @param inspectNo  核查序号
     * @param deadLine 资料报送期限
     * @param range 校正后的核查类型范围
     */
    @Transactional
    public void inspectReleaseSingleExecutor(Long inspectNo,Date deadLine, String range){
        //生成线程池任务,交给线程池服务处理
        generateInspectTask(inspectNo);

        /**
         * 修改核查任务主表的相关数据
         * 核查状态改为已下达，赋值下达时间，下达人，资料报送截止时间
         */
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
        taskProfileReq.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_YES);
        taskProfileReq.setReleaseTime(CommonService.getCurrentTime());
        taskProfileReq.setReleaser(commonService.getCurrentUser().getCzryMc());
        taskProfileReq.setDeadline(deadLine);
        taskProfileReq.setRange(range);
        inspectTaskMapper.updateByPrimaryKeySelective(taskProfileReq);

        //向电子税务局企业端发布通知和附件（税务事项通知书）
        publishNoticeAndAttach2Yun(inspectNo);
    }


    /**
     * 向电子税务局企业端发送通知和事务事项通知书
     * 1、生成并向电子税务局企业端发送通知
     * 2、生成并向电子税务局企业端发送税务事项通知书
     * 3、写入税务事项通知书记录表
     * 4、核查任务主表中写入税务事项通知书内容（base64编码）
     * @param inspectNo 核查序号
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public void publishNoticeAndAttach2Yun(Long inspectNo){
        //根据核查序号查询核查任务
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
        InspectTaskProfile taskProfileRes = inspectTaskMapper.selectByPrimaryKey(taskProfileReq);
        if(taskProfileRes == null){
            return;
        }
        String nsrsbh = taskProfileRes.getNsrsbh();
        //根据税号查询纳税人电子档案号
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);

        //获取纳税人详细信息
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if(nsrxx == null){
            throw new BusinessException("管理系统用户表中不存在税号" + nsrsbh);
        }

        //1、生成并向电子税务局企业端发送通知
        NoticeDTO noticeDTO = new NoticeDTO();
        Long noticeId = tpCommonService.nextVal(TlConstUtil.TABLE_FG_NOTICE_QY_MAIN);
        String swjgMc = commonService.getSwjgJcBySwjgDm(nsrxx.getSwjgdm());
        noticeDTO.setNoticeId(noticeId);
        noticeDTO.setTitle(TlConstUtil.NOTICE_TITLE_INSPECT_RELEASE);
        noticeDTO.setReleaseUser(swjgMc);
        noticeDTO.setReleaseSwjg(swjgMc);
        noticeDTO.setReleaseTime(CommonService.getCurrentTime());
        noticeDTO.setQybj(TlConstUtil.WHETHER_YES);
        noticeDTO.setNsrdzdahSet(nsrdzdah != null ? nsrdzdah.toString() : null);

        //获取申报年月批次
        InspectTaskMxProfile taskMxProfileReq = new InspectTaskMxProfile();
        taskMxProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
        taskMxProfileReq.setChoiceFlag(TlConstUtil.INSPECT_TASK_MX_CHOICES);
        List<InspectTaskMxProfile> taskMxProfileRes = inspectTaskMxMapper.select(taskMxProfileReq);

        //核查内容
        //DateTimeUtils.format(taskProfileRes.getDeadline(),"yyyy年MM月dd日")
        String andSoOn = taskMxProfileRes.size() > 1 ? "等" : "";
        String content = "根据以上文件规定，出口企业应在申报出口退（免）税后15日内，收齐所申报退（免）税货物的备案单证以备核查，" +
                "现请你单位准备好" + taskMxProfileRes.get(0).getSbnypc() + andSoOn +  "批次备案单证配合核查";
        noticeDTO.setContent(content + ",详情请见税务事项通知书附件。");
        //发送通知
        noticeService.publishNotice2Yun(noticeDTO);


        // 2、生成并向电子税务局企业端发送税务事项通知书
        String nd = String.valueOf(Calendar.getInstance().get(Calendar.YEAR)); //当年前度
        //根据税务机关代码、核查类型、年度，查询最大的编号，如果没有则为0001
        String bh = inspectMapper.selectMaxWsbh(nsrxx.getSwjgdm(),TlConstUtil.INSPECT_NOTICE_WSLX_DZHC,nd);
        if(StringUtils.isBlank(bh)){
            bh = TlConstUtil.INSPECT_NOTICE_BH_INIT;
        }else{
            bh = String.format("%04d", Integer.parseInt(bh)+ 1);
        }
        //文书字轨 = 税务机关字轨 + 核查类型
        String zg = nsrxx.getZg() + CommonService.wslxCode2Name(TlConstUtil.INSPECT_NOTICE_WSLX_DZHC);

        //完整文号=“文书字轨[文书年度]文书编号号”
        String wszgFull = zg + "[" + nd + "]" + bh + "号";
        //获取通知书首页内容
        InspectPDFMainVO inspectPDFMainVO = new InspectPDFMainVO();
        inspectPDFMainVO.setNsrsbh(nsrsbh);
        inspectPDFMainVO.setNsrmc(nsrxx.getNsrmc());
        inspectPDFMainVO.setSwjgmc(nsrxx.getSwjgmc());
        inspectPDFMainVO.setXdrq(DateTimeUtils.format(CommonService.getCurrentTime(),"yyyy年MM月dd日"));
        inspectPDFMainVO.setContent(content);
        inspectPDFMainVO.setWszg(wszgFull);

        //获取通知书中的出口报关单清单数据清单
        List<InspectTaskMxProfile> taskMxProfileResPools = inspectTaskMxMapper.select(taskMxProfileReq);
        List<InspectPDFSubVO> inspectPDFSubVOS = new ArrayList<>();
        final int[] xh = {1};
        if(!CollectionUtils.isEmpty(taskMxProfileResPools)){
            taskMxProfileResPools.stream().forEach(item -> {
                InspectPDFSubVO inspectPDFSubVO = new InspectPDFSubVO();
                BeanUtils.copyProperties(item,inspectPDFSubVO);
                inspectPDFSubVO.setXh( String.valueOf(xh[0]++));
                inspectPDFSubVO.setInspectType(CommonService.inspectTypeCode2Name(TlConstUtil.INSPECT_TYPE_HC));
                inspectPDFSubVO.setSbywzl(CommonService.swywbDm2Name(item.getSbywzl()));
                inspectPDFSubVO.setSbrq(DateTimeUtils.format(item.getSbrq()));
                inspectPDFSubVOS.add(inspectPDFSubVO);
            });

        }
        //生成税务事项通知书的pdf
        byte[] noticeBytes = null;
        try{
            noticeBytes = pdfService.createPdfInspect(inspectPDFMainVO,inspectPDFSubVOS);
        }catch (Exception e){
            logger.error("核查序号:{}-下达核查任务生成税务事项通知书出错:{}",inspectNo,e);
        }

        if(noticeBytes == null){
            return;
        }

//        //测试写入本地
//        //创建一个文件字节输出流
//        FileOutputStream out = null;
//        try {
//            out = new FileOutputStream("D:\\home\\tonlan\\temp\\notice2.pdf");
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        }
//        byte[] b = noticeBytes;
//        for(int i=0; i<b.length; i++) {
//            try {
//                out.write(b[i]);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//        try {
//            out.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        AttachDTO attachDTO = new AttachDTO();
        Long attachId = tpCommonService.nextVal(TlConstUtil.TABLE_FG_NOTICE_QY_ATTACH);
        attachDTO.setAttachId(attachId);
        attachDTO.setNoticeId(noticeId);
        attachDTO.setContent(noticeBytes);
        attachDTO.setFilename("税务事项通知书" + DateTimeUtils.format(CommonService.getCurrentTime()) + TlConstUtil.FILE_SUFFIX_PDF);
        attachDTO.setFilesize(new Long(noticeBytes.length));
        attachDTO.setFiletype(TlConstUtil.FILE_TYPE_PDF);
        noticeService.publishAttach2Yun(attachDTO);


        //3、写入税务事项通知书记录表
        //如果存在核查序号的文件，则先删除
        InspectNoticeProfile noticeProfileDel = new InspectNoticeProfile();
        noticeProfileDel.setInspectNo(BigDecimal.valueOf(inspectNo));
        noticeProfileDel.setWslx(TlConstUtil.INSPECT_NOTICE_WSLX_DZHC);
        noticeProfileMapper.delete(noticeProfileDel);

        //然后新增
        InspectNoticeProfile noticeProfile = new InspectNoticeProfile();
        noticeProfile.setId(tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_INSPECT_NOTICE));
        noticeProfile.setNoticeid(noticeId);
        noticeProfile.setAttachid(attachId);
        noticeProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
        noticeProfile.setSwjgDm(nsrxx.getSwjgdm());
        noticeProfile.setNd(nd);
        noticeProfile.setWslx(TlConstUtil.INSPECT_NOTICE_WSLX_DZHC);

        noticeProfile.setBh(bh);
        //设置文书字轨：根据税务机关代码和文书类型来产生
        noticeProfile.setZg(zg);
        noticeProfile.setCjr(commonService.getCurrentUser().getCzryMc());
        noticeProfile.setCjsj(CommonService.getCurrentTime());
        noticeProfile.setXdr(commonService.getCurrentUser().getCzryMc());
        noticeProfile.setXdsj(CommonService.getCurrentTime());
        noticeProfileMapper.insertSelective(noticeProfile);

        //4、核查任务主表中写入税务事项通知书内容（base64编码）
        String taxNotice = org.apache.commons.codec.binary.Base64.encodeBase64String(noticeBytes);
        //base64后可能存在双引号，需要做替换空格处理，否则反序列化时会出问题
        taskProfileReq.setTaxNotice(taxNotice.replaceAll("\"\"",""));
        inspectTaskMapper.updateByPrimaryKeySelective(taskProfileReq);

    }

    /**
     * 删除核查任务
     * 1、根据核查序号删除核查任务表
     * 2、根据核查序号删除核查任务字表
     * @param dto InspectNoDTO
     */
    @Transactional
    public void inspectTaskDelete(InspectNoDTO dto) {
        Long inspectNo = dto.getInspectNo();
        InspectTaskProfile taskProfile = new InspectTaskProfile();
        taskProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
        //根据核查序号删除核查任务表
        inspectTaskMapper.delete(taskProfile);

        //根据核查序号删除核查任务字表
        InspectTaskMxProfile taskMxProfile = new InspectTaskMxProfile();
        taskMxProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
        inspectTaskMxMapper.delete(taskMxProfile);
    }

    @Override
    public InspectQybsVO inspectGetNsrxx(InspectQybsDTO dto) {
        InspectQybsVO vo = new InspectQybsVO();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(dto.getQybs());
        BeanUtils.copyProperties(nsrxx,vo);
        vo.setTsjsfsName(nsrxx.getTsjsfs());
        vo.setSbywzl(commonService.getSbywbByTsjsfs(nsrxx.getTsjsfs()));
        // 校正联系人信息(联系人、联系电话、经营地址)
        correctLxrInfo(nsrxx);
        vo.setLxr(nsrxx.getLxr());
        vo.setLxrDh(nsrxx.getLxrDh());
        vo.setJydz(nsrxx.getJydz());
        //操作人联系人电话(税局操作人电话)
        vo.setLxrDhCzr(getCzryLxdh(commonService.getCurrentUser().getCzryDm()));
        return vo;
    }

    /**
     * 获取操作人员联系电话
     * @param czryDm 操作人员代码
     * @return 操作人员联系电话
     */
    public String getCzryLxdh(String czryDm){
        if (StringUtils.isBlank(czryDm)){
            return null;
        }
        return commonMapper.getCzryLxdh(czryDm);
    }

    /**
     * 校正联系人信息(联系人、联系电话、经营地址)
     * 从背完登记表中获取，如果存在，写入到纳税人信息中
     * @param nsrxx
     */
    public void correctLxrInfo(Nsrxx nsrxx){
        //根据税号查询登记表中的联系人信息
        ApplyProfile  applyProfileRes = applyService.getEdocApplyByNsrsbh(nsrxx.getNsrsbh());
        if(applyProfileRes != null){
            // 联系人
            if (StringUtils.isNotBlank(applyProfileRes.getConcacts())){
                nsrxx.setLxr(applyProfileRes.getConcacts());
            }
            // 联系电话
            if (StringUtils.isNotBlank(applyProfileRes.getTel())){
                nsrxx.setLxrDh(applyProfileRes.getTel());
            }
            // 经营地址
            if (StringUtils.isNotBlank(applyProfileRes.getAddress())){
                nsrxx.setJydz(applyProfileRes.getAddress());
            }
        }
    }

    /**
     * 1、生成出口业务数据
     * 2、生成核查任务主表、核查任务明细表
     * @param dto InspectTaskAddDTO
     */
    @Override
    public void inspectTaskAdd(InspectTaskAddDTO dto) {
        String nsrsbh = dto.getNsrsbh();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);

        List<InspectTaskAddDTO.AvailableAddDTO> inspectDatas = dto.getInspectDatas();
        if(CollectionUtils.isEmpty(inspectDatas)){
            throw new BusinessException("出口业务数据不能为空");
        }
        // 根据税号查询在备案登记表中是否存在数据
        ApplyProfile  applyProfileRes = applyService.getEdocApplyByNsrsbh(nsrxx.getNsrsbh());
        if(applyProfileRes == null){
            throw new BusinessException("税号【" + nsrsbh + "】还未开通数字化单证备案功能，不能创建核查任务。");
        }

        inspectDatas.stream().forEach(item -> {
            //如果没有出口业务数据，尝试再次生成出口业务明细数据
            checkExistEntryMain(nsrsbh,item.getEntryId(),item.getSbywzl(),item.getSbnypc(),
                    false,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);
        });
        InspectServiceImpl proxy=(InspectServiceImpl) AopContext.currentProxy();
        //2、生成核查任务主表、核查任务明细表
        proxy.inspectTaskAddExecutor(dto,nsrxx);
    }

    /**
     * 校验 报关单在edoc_entry_main中是否存在数据
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param throwExp 是否抛出异常
     * @param includeGcb 查询结果是否包含过程表
     * @param includeDlzm 查询结果是否包含代理证明号
     */
    public void checkExistEntryMain(String nsrsbh,String entryId,String sbywzl,String sbnypc,
                                    Boolean throwExp,String includeGcb, String includeDlzm){
        //查询出口业务数据，如果存在则下达核查任务，否则提示
        EntryMainProfile mainProfileReq = new EntryMainProfile();
        mainProfileReq.setNsrsbh(nsrsbh);
        mainProfileReq.setEntryId(entryId);

        /**
         * 根据税号和报关单/代理证明号 查询出口业务表中是否存在数据
         */
        int count = mainProfileMapper.selectCount(mainProfileReq);

        /**
         *  修改原因：单证核查、日常审单、年度核查适应税总第9号公告关于单证备案的政策调整，
         *  edoc_entry_main表中增加委托报关单位代码sbdwdm和委托报关单位名称sbdwmc
         *  由于在政策调整前，已经生成的edoc_entry_main表中sbdwdm和sbdwmc没有值，这里做一个判断，如果sbdwdm和sbdwmc为空，
         *  则再次尝试从金三数据库中获取，然后赋值
         *  程序逻辑：
         *   如果委托报关单位代码sbdwdm和委托报关单位名称sbdwmc为空，则强制设置count=0,则会从金三数据库中获取，然后赋值
         */
        if (count > 0){
            EntryMainProfile mainProfileRes = mainProfileMapper.selectOne(mainProfileReq);
            if (StringUtils.isBlank(mainProfileRes.getSbdwdm()) || StringUtils.isBlank(mainProfileRes.getSbdwmc())){
                count = 0;
            }
        }

        /**
         *  如果没有出口业务数据，尝试再次生成出口业务明细数据
         */
        if(count == 0){
            Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
            // 再次尝试生成报关单业务数据
            triggerService.generateEntryMain(nsrsbh,nsrxx.getDjxh(),sbywzl,sbnypc,includeGcb,includeDlzm);
            count = mainProfileMapper.selectCount(mainProfileReq);
        }

        /**
         * 再次尝试后没有数据，抛出错误信息
         */
        if (count == 0){
            logger.warn("税号{}-申报年月批次{}-中的报关单，不存在出口明细数据",nsrsbh,sbnypc,entryId);
            if (throwExp){
                throw new BusinessException(String.format("%s在申报年月批次%s中的报关单%s,不存在出口明细数据",nsrsbh,sbnypc,entryId));
            }
        }
    }

    /**
     * 创建核查任务执行者
     * @param dto InspectTaskAddDTO
     * @param nsrxx 纳税人信息
     */
    @Transactional
    public void inspectTaskAddExecutor(InspectTaskAddDTO dto,Nsrxx nsrxx) {
        //业务数据
        List<InspectTaskAddDTO.AvailableAddDTO> inspectDatas = dto.getInspectDatas();
        // 退税计算方式
        String tsjsfs = nsrxx.getTsjsfs();
        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);
        //重复的报关单信息
        StringBuffer dulpEntryId = new StringBuffer();
        String range = dto.getRange();
        //统计重复的报关单记录数
        final int[] countDulp = {0};
        inspectDatas.stream().forEach(item -> {
            /**
             *  校正核查类型范围
             */
            String targetRange = inspectDailyService.correctingRange(scqyCheck,range,item.getYwlxCode(),null,  false);

            //同一个sbywzl、sbnypc、entry_id保持唯一
            //如果存在，返回给前端
            String sbywzl = item.getSbywzl();
            String sbnypc = item.getSbnypc();
            InspectTaskMxProfile taskMxDulpProfile = new InspectTaskMxProfile();
            taskMxDulpProfile.setSbywzl(sbywzl);
            taskMxDulpProfile.setSbnypc(sbnypc);
            taskMxDulpProfile.setEntryId(item.getEntryId());
            List<InspectTaskMxProfile> taskMxProfiles = inspectTaskMxMapper.select(taskMxDulpProfile);
            if(!CollectionUtils.isEmpty(taskMxProfiles)){
                dulpEntryId.append("报关单/代理证明号=" + item.getEntryId()+ "在核查序号【" + taskMxProfiles.get(0).getInspectNo() + "】,");
                countDulp[0] = countDulp[0] + 1;
                return;
            }

            //核查序号
            Long inspectNo = tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_TASK);
            //新增核查任务主表信息
            InspectTaskProfile taskProfile = new InspectTaskProfile();
            taskProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
            taskProfile.setNsrsbh(dto.getNsrsbh());
            taskProfile.setNsrmc(nsrxx.getNsrmc());
            taskProfile.setCustomCode(nsrxx.getQyhgdm());
            taskProfile.setInspectType(TlConstUtil.INSPECT_TYPE_HC);
            taskProfile.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_NOT);
            taskProfile.setCreateTime(CommonService.getCurrentTime());
            /**
             * 重新根据rangleList组装核查任务范围
             */
            taskProfile.setRange(targetRange);
            inspectTaskMapper.insertSelective(taskProfile);

            // 新增核查任务明细表
            InspectTaskMxProfile taskMxProfile = new InspectTaskMxProfile();
            BeanUtils.copyProperties(item,taskMxProfile);
            taskMxProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_TASK_MX)));
            taskMxProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
            taskMxProfile.setInspectResult(TlConstUtil.INSPECT_RESULT_CHECK);
            taskMxProfile.setChoiceFlag(TlConstUtil.INSPECT_TASK_MX_CHOICES);
            inspectTaskMxMapper.insertSelective(taskMxProfile);
        });

        //返回给前端展示
        if(dulpEntryId != null && StringUtils.isNotBlank(dulpEntryId.toString())){
            throw new BusinessException(ResultCode.INSPECT_RELEASE_DULP, dulpEntryId + "已经存在，不能再次创建核查任务。" +(inspectDatas.size() > countDulp[0] ? "其他选择的出口业务已成功创建核查任务。" :""));
        }
    }


    @Override
    public InspectTaskOpenVO inspectTaskOpen(InspectTaskOpenDTO dto) {
        InspectTaskOpenVO taskOpenVO = new InspectTaskOpenVO();
        //企业标识
        String nsrsbh = dto.getNsrsbh();
        //核查㞑
        Long inspectNo = dto.getInspectNo();
        //根据企业标识查询用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);


        InspectTaskOpenVO.InspectOpenNsrxxVO nsrxxVO = new InspectTaskOpenVO().new InspectOpenNsrxxVO();
        BeanUtils.copyProperties(nsrxx,nsrxxVO);

        // 校正联系人信息(联系人、联系电话、经营地址)
        correctLxrInfo(nsrxx);

        //退税计算方式代码转中文
        nsrxxVO.setTsjsfsName(commonService.tsjsfs2Name(nsrxxVO.getTsjsfs()));
        nsrxxVO.setLxr(nsrxx.getLxr());
        nsrxxVO.setLxrDh(nsrxx.getLxrDh());
        nsrxxVO.setJydz(nsrxx.getJydz());
        taskOpenVO.setNsrxx(nsrxxVO);

        //根据inspectNo查询核查任务主表
        InspectTaskProfile  taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
        InspectTaskProfile taskProfileRes = inspectTaskMapper.selectByPrimaryKey(taskProfileReq);

        InspectTaskOpenVO.InspectOpenExtraVO extraVO = new InspectTaskOpenVO().new InspectOpenExtraVO();
        if(taskProfileRes != null){
            taskOpenVO.setRange(taskProfileRes.getRange());
            extraVO.setRemark(taskProfileRes.getRemark());
        }

        //根据inspectNo查询核查任务明细表，inspectNo在edoc_inspect_task_mx中是唯一性索引
        InspectTaskMxProfile taskMxProfileReq = new InspectTaskMxProfile();
        taskMxProfileReq.setInspectNo(BigDecimal.valueOf(inspectNo));
        InspectTaskMxProfile taskMxProfileRes  = inspectTaskMxMapper.selectOne(taskMxProfileReq);
        if(taskMxProfileRes != null){
            //处理类型
            String procesType = commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_INSPECTMX_PROCESS_TUPE,taskMxProfileRes.getProcessType());
            extraVO.setProcessType(StringUtils.isNotBlank(procesType) ? procesType : "");
            //审核结果
            extraVO.setInspectResult(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_INSPECTMX_RESULT,taskMxProfileRes.getInspectResult()));
            //审核意见
            String resultState = taskMxProfileRes.getResultState();
            extraVO.setResultState(StringUtils.isNotBlank(resultState) ? resultState : "");
        }
        taskOpenVO.setExtra(extraVO);

        /**
         * 获取业务数据
         */
        InspectNoDTO inspectNoDTO = new InspectNoDTO();
        inspectNoDTO.setInspectNo(inspectNo);
        //直接调用已有的获取业务数据的方法
        InspectFinishPreVO inspectFinishPreVO = getInspectFinishPre(inspectNoDTO,false);
        InspectTaskOpenVO.InspectOpenBusinessVO businessVO = new InspectTaskOpenVO().new InspectOpenBusinessVO();
        BeanUtils.copyProperties(inspectFinishPreVO,businessVO);
        taskOpenVO.setBusiness(businessVO);
        return taskOpenVO;
    }

    @Override
    public List<InspectAvailableListVO> inspectAvailavleList(InspectAvailableListDTO dto) {
        String nsrsbh = dto.getNsrsbh();
        //申报业务种类
        String sbywzl = dto.getSbywzl();
        //获取可用的报关单池列表
        List<InspectAvailableListVO> availableListVOS = new ArrayList<>();
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if(nsrxx == null){
            throw new BusinessException("不存在税号=" + nsrsbh + "的信息。");
        }

        String djxh = nsrxx.getDjxh(); //登记序号
        if(com.tl.common.ext.utils.StringUtils.isEmpty(djxh)){
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            djxh = commonMapper.getDjxhByNsrsbh(nsrsbh, dbUserBjts);
            if(com.tl.common.ext.utils.StringUtils.isEmpty(djxh)){
                throw new BusinessException("税号=" + nsrsbh + "的登记序号为空。");
            }
        }
        //添加登记序号
        dto.setDjxh(djxh);

        // 外贸免退税的时候，查询条件申报批次不能为空
        if (TlConstUtil.SBYWBDM_WM_MTS.equals(sbywzl)){
            // 申报批次不能为空
            String sbpc = dto.getSbpc();
            if (StringUtils.isBlank(sbpc)){
                throw new BusinessException("申报批次不能为空");
            }
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        ICatalogStrategy catalogStrategy = CatalogStrategyContext.getStrategy(TlConstUtil.BJTS_VERSION_4JS);
        availableListVOS = catalogStrategy.inspectAvailableList(dto,sbywzl);

        // 如果查询出来是代理证明号,则转换为报关单
        if (availableListVOS != null && !CollectionUtils.isEmpty(availableListVOS)){
            for (InspectAvailableListVO item : availableListVOS){
                HgbgdInfo hgbgdInfo = recordTriggerService.getBgdData4(djxh,item.getEntryId());
                if (hgbgdInfo == null){
                    continue;
                }
                item.setEntryId(hgbgdInfo.getEntryId());
            }
        }
        return availableListVOS;
    }

    @Override
    public InspectAvailableSbpcsVO inspectAvailavleSbpcs(InspectAvailableSbpcsDTO dto) {
        InspectAvailableSbpcsVO availableSbpcsVO = new InspectAvailableSbpcsVO();

        List<String> sbpcsList = new ArrayList<>();

        String nsrsbh = dto.getNsrsbh();
        String sssq = dto.getSssq();
        String sbywzl = dto.getSbywzl();
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if(nsrxx == null){
            throw new BusinessException("不存在税号=" + nsrsbh + "的信息。");
        }

        String djxh = nsrxx.getDjxh(); //登记序号
        if(com.tl.common.ext.utils.StringUtils.isEmpty(djxh)){
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            djxh = commonMapper.getDjxhByNsrsbh(nsrsbh, dbUserBjts);
            if(com.tl.common.ext.utils.StringUtils.isEmpty(djxh)){
                logger.error("税号={}不存在登记序号",nsrsbh);
                throw new BusinessException("税号=" + nsrsbh + "的登记序号为空。");
            }
        }
        InspectServiceImpl proxy=(InspectServiceImpl) AopContext.currentProxy();
        sbpcsList = proxy.getSbpcsBySssqFromJs(djxh,sbywzl,sssq);

        if(CollectionUtils.isEmpty(sbpcsList)){
            return null;
        }
       List<InspectAvailableSbpcsVO.SbpcsVO> sbpcsVOS = new ArrayList<>();
        sbpcsList.stream().forEach(item -> {
            InspectAvailableSbpcsVO.SbpcsVO sbpcsVO = new InspectAvailableSbpcsVO().new SbpcsVO();
            sbpcsVO.setSbpc(item);
            sbpcsVOS.add(sbpcsVO);
        });
        availableSbpcsVO.setSbpcs(sbpcsVOS);
        return availableSbpcsVO;
    }

    /**
     * 根据所属时期获取申报批次列表(从金三系统)
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sssq 所属时期
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<String> getSbpcsBySssqFromJs(String djxh,String sbywzl,String sssq){
        return shxtMapper.getSbpcsBySssq(djxh,sbywzl,sssq);
    }

    /**
     * 生成线程池核查任务
     * @param inspectNo 核查序号
     */
    public void generateInspectTask(Long inspectNo){
        //根据核查序号获取相关的信息
        InspectTaskProfile profile = new InspectTaskProfile();
        profile.setInspectNo(BigDecimal.valueOf(inspectNo));
        InspectTaskProfile ret = inspectTaskMapper.selectByPrimaryKey(profile);
        if(ret == null){
            return;
        }
        //组装任务请求报文{tblname:edoc_inspect_task,mainid:inspectNo}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_TASK);
        taskReq.setMainid(inspectNo);
        taskReq.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT);
        //生成核查任务
        taskService.taskPush(TlConstUtil.TASK_INSPECT_GENERATE,ret.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));
    }

    @Transactional
    public int inspectTaskSave(InspectTaskSaveDTO dto) {
        InspectTaskProfile taskProfile = new InspectTaskProfile();
        taskProfile.setInspectNo(BigDecimal.valueOf(dto.getInspectNo()));
        taskProfile.setRange(dto.getRange());
        taskProfile.setRemark(dto.getRemark());
        return inspectTaskMapper.updateByPrimaryKeySelective(taskProfile);
    }

    @Transactional
    public void inspectTaskBack(InspectTaskBackDTO dto) {

        /**
         * 核查任务状态改为“已下达”，同时备注写入退回原因、清空上报时间
         * 特别注意：因为已下达和已退回使用了相同的status=1
         * 返回前端为了好区分，这里需要根据status=1和withdraw_count确定显示的中文名，
         * 当withdraw_count=0时，显示已下达，当withdraw_count>0时，显示已退回
         * 本质上退回是下达的一种形式
         */
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(dto.getInspectNo()));

        InspectTaskProfile taskProfileRes = inspectTaskMapper.selectByPrimaryKey(taskProfileReq);
        if(taskProfileRes == null){
            return;
        }
        String currentUser = commonService.getCurrentUser().getCzryMc();
        //校验是否有权操作
        checkOpRight(dto.getInspectNo(),taskProfileRes.getReleaser(),currentUser,TlConstUtil.OPNAME_BACK);
        //核查状态
        String status = taskProfileRes.getStatus();
        if(!TlConstUtil.INSPECT_STATUS_REPORT.equals(status)){
            throw new BusinessException("核查序号="  + dto.getInspectNo() + "的状态不是【" + TlConstUtil.INSPECT_STATUS_NAME_REPORT+ "】,不能退回。");
        }
        BeanUtils.copyProperties(taskProfileRes,taskProfileReq);
        //退回次数
        Integer withdrawCount = taskProfileRes.getWithdrawCount() == null ? 0 : taskProfileRes.getWithdrawCount();
        taskProfileReq.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_YES);
        taskProfileReq.setWithdrawCount(withdrawCount + 1); //退回次数+1
        taskProfileReq.setInspectState(dto.getRemark()); //核查任务主表的inspect_state作为退回原因
        taskProfileReq.setReportTime(null); //上报时间清空
        inspectTaskMapper.updateByPrimaryKey(taskProfileReq);

        //生成核查任务退回的线程池任务，交给线程池服务处理
        //组装任务请求报文{tblname:edoc_inspect_task,mainid:inspect_no,taskType:008}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_TASK);
        taskReq.setMainid(dto.getInspectNo());
        taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_BACK);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_BACK_GENERATE,taskProfileRes.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));

    }

    /**
     * 校验当前操作人是否可以操作
     * 通过当前操作人与下达人做比较
     * 核查退回、核查撤回、审核结束需要校验
     * @param releaser 下达人
     * @param currentUser 当前操作人
     */
    public void checkOpRight(Long inspectNo,String releaser,String currentUser,String opName){
        if(StringUtils.isBlank(releaser) || StringUtils.isBlank(currentUser)){
            return;
        }
        if(!releaser.equals(currentUser)){
            throw new BusinessException("核查序号【" + inspectNo + "】的下达人是" + releaser + ",您无权对该笔核查任务" + opName);
        }
    }

    /**
     * 核查任务撤回
     * 1、删除核查任务主表和明细表
     * 2、如果核查任务已上报，删除核查单证索引表和单证文件表
     * 3、生成核查任务撤回的线程池任务，交给线程池服务处理
     * @param dto InspectNoDTO
     */
    @Transactional
    public void inspectTaskWithdraw(InspectNoDTO dto, Boolean needCheck) {
        Long inspectNo = dto.getInspectNo();
        InspectTaskProfile taskProfileRequest = new InspectTaskProfile();
        taskProfileRequest.setInspectNo(BigDecimal.valueOf(inspectNo));

        InspectTaskProfile taskProfileResponse = inspectTaskMapper.selectByPrimaryKey(taskProfileRequest);
        if(taskProfileResponse == null){
            return;
        }

        //  //校验是否有权操作
        if (needCheck){
            String currentUser = commonService.getCurrentUser().getCzryMc();
            checkOpRight(dto.getInspectNo(),taskProfileResponse.getReleaser(),currentUser,TlConstUtil.OPNAME_WITHDRAW);
        }

        String nasrsbh = taskProfileResponse.getNsrsbh();
        //核查状态
        String status = taskProfileResponse.getStatus();
        //当核查状态为已审核时，不允许撤回
        if(TlConstUtil.INSPECT_STATUS_VERITY.equals(status) ){
            throw new BusinessException("核查序号="  + dto.getInspectNo() + "的状态是【" + TlConstUtil.INSPECT_STATUS_NAME_VERITY + "】,不能撤回。");
        }

       // 1、删除核查任务主表和明细表
        inspectTaskMapper.deleteByPrimaryKey(taskProfileRequest);

        InspectTaskMxProfile  taskMxProfileRequest = new InspectTaskMxProfile();
        taskMxProfileRequest.setInspectNo(BigDecimal.valueOf(inspectNo));
        InspectTaskMxProfile taskMxProfileResponse = inspectTaskMxMapper.selectOne(taskMxProfileRequest);
        inspectTaskMxMapper.delete(taskMxProfileRequest);

       // 2、如果核查任务已上报，删除核查单证索引表和单证文件表
        if(TlConstUtil.INSPECT_STATUS_REPORT.equals(status)){
            // 根据nsrshb+entryId查询单证索引表信息
            CatalogSecondProfile secondProfileRequest = new CatalogSecondProfile();
            secondProfileRequest.setNsrsbh(nasrsbh);
            secondProfileRequest.setEntryId(taskMxProfileResponse.getEntryId());
            List<CatalogSecondProfile> secondProfiles = catalogSecondMapper.select(secondProfileRequest);
            if(!CollectionUtils.isEmpty(secondProfiles)){
                secondProfiles.stream().forEach(second ->{
                    catalogSecondMapper.deleteByPrimaryKey(second);
                    if(second.getEdocId() != null){
                        CatalogFileProfile fileProfileRequest = new CatalogFileProfile();
                        fileProfileRequest.setEdocId(second.getEdocId());
                        fileProfileMapper.deleteByPrimaryKey(fileProfileRequest);
                    }
                });
            }
        }

        //3、生成核查任务撤回的线程池任务，交给线程池服务处理
        //组装任务请求报文{tblname:edoc_inspect_task,mainid:inspect_no,taskType:010}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_TASK);
        taskReq.setMainid(inspectNo);
        taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_WITHDRAW);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_WITHDRAW_GENERATE,nasrsbh, GsonUtils.getDefaultGson().toJson(taskReq));
    }

    /**
     *  删除核查任务表和明细表
     * @param inspectNo
     */
    public void delInspectTaskAndMx(Long inspectNo){
        // 1、删除核查任务主表和明细表
        InspectTaskProfile taskProfileRequest = new InspectTaskProfile();
        taskProfileRequest.setInspectNo(BigDecimal.valueOf(inspectNo));
        inspectTaskMapper.deleteByPrimaryKey(taskProfileRequest);

        InspectTaskMxProfile  taskMxProfileRequest = new InspectTaskMxProfile();
        taskMxProfileRequest.setInspectNo(BigDecimal.valueOf(inspectNo));
        inspectTaskMxMapper.delete(taskMxProfileRequest);
    }

    @Override
    public InspectViewStatusVO inspectViewStatus(InspectNoDTO dto) {
        InspectViewStatusVO viewStatusVO = new InspectViewStatusVO();
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(dto.getInspectNo()));
        InspectTaskProfile taskProfileRes = inspectTaskMapper.selectByPrimaryKey(taskProfileReq);

        if(taskProfileRes == null){
           throw new BusinessException("不存在核查任务。");
        }

        BeanUtils.copyProperties(taskProfileRes,viewStatusVO);

        /**
         * 处理联系人信息
         */
        //联系人
        String contacts = "";
        //联系电话
        String tel = "";
        //企业联系电话
        String address = "";

        //根据税号查询登记表中的联系人信息
        String nsrsbh = taskProfileRes.getNsrsbh();
        //根据税号查询登记表中的联系人信息
        ApplyProfile  applyProfileRes = applyService.getEdocApplyByNsrsbh(nsrsbh);

        //从tl_tssh下获取企业信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh,null);

        if(applyProfileRes != null){
            contacts = StringUtils.isNotBlank(applyProfileRes.getConcacts()) ?  applyProfileRes.getConcacts() : (nsrxx != null ? nsrxx.getLxr() : "");
            tel = StringUtils.isNotBlank(applyProfileRes.getTel()) ?  applyProfileRes.getTel() : (nsrxx != null ? nsrxx.getLxrDh() : "");
            address = StringUtils.isNotBlank(applyProfileRes.getAddress()) ?  applyProfileRes.getAddress() : (nsrxx != null ? nsrxx.getJydz() : "");
        }
        viewStatusVO.setContacts(contacts);
        viewStatusVO.setTel(tel);
        viewStatusVO.setAddress(address);

        /**
         * 处理核查类型
         */
        String rangeCode = taskProfileRes.getRange();

        viewStatusVO.setInspectRange(transferInspectRange(rangeCode));
        viewStatusVO.setInspectNo(dto.getInspectNo());

        return viewStatusVO;
    }

    /**
     * 转换核查类型代码为名称
     * @param rangeCode 核查类型代码（以逗号隔开）
     * @return 核查类型名称(以逗号隔开)
     */
    public String transferInspectRange(String rangeCode){
        String rangeName = "";
        if(StringUtils.isNotBlank(rangeCode)){
            List<String> nameList = new ArrayList<>();
            List<String> codeList = Arrays.asList(rangeCode.split(","));
            codeList.forEach(code ->{
                nameList.add((String)localCache.getValue(code,LocalCache.DZLX));
            });
            if(!CollectionUtils.isEmpty(nameList)){
                rangeName = nameList.stream().collect(Collectors.joining(","));
            }
        }
        return rangeName;
    }

    @Override
    public List<InspectReviewQueryVO> queryInspectReviewList(InspectReviewQueryDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        dto.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return inspectMapper.queryInspectReviewList(dto);
    }

    @Override
    public Long queryInspectReviewCount(InspectReviewQueryDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }

        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return inspectMapper.queryInspectReviewList_Stat(dto);
    }

    @Override
    public List<InspectTaskStatVO> queryInspectStatList(InspectTaskStatDTO dto) {
        List<InspectTaskStatVO> list = new ArrayList<>();
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        //设置已审核状态
        dto.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);

        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());

        //退税计算方式显示名称的行数
        int showLine = 0;
        for(Map inspectMap : inspectStatList){
            showLine++;
            InspectTaskStatVO inspectTaskStatVO = new InspectTaskStatVO();
            dto.setFlglcd((String)inspectMap.get("flglcd"));
            dto.setJsmode((String)inspectMap.get("jsmode"));

            //获取核查任务数(总数，无纸化总数)
            Map stat4Hcrw = inspectMapper.countInspectStat4Hcrw(dto);
            if(stat4Hcrw != null){
                stat4Hcrw = SnippetUtils.transformUpperCase(stat4Hcrw);
                //企业户数
                inspectTaskStatVO.setQyhs(((BigDecimal)stat4Hcrw.get("qyhs")).longValue());
                //	核查任务总数
                inspectTaskStatVO.setHcrwZs(((BigDecimal)stat4Hcrw.get("hcrw")).longValue());
            }

            //设置无纸化
            dto.setWzhbz(TlConstUtil.WZHBZ_YES);
            Map stat4HcrwWzy = inspectMapper.countInspectStat4Hcrw(dto);
            if(stat4HcrwWzy != null){
                stat4HcrwWzy = SnippetUtils.transformUpperCase(stat4HcrwWzy);
                //核查任务无纸化总数
                inspectTaskStatVO.setHcrwWzh(((BigDecimal)stat4HcrwWzy.get("hcrw")).longValue());
                //	核查任务无纸化占比
                if((BigDecimal.valueOf(inspectTaskStatVO.getHcrwZs()).compareTo(BigDecimal.ZERO) == 0)){
                    inspectTaskStatVO.setHcrwWZhZb(BigDecimal.ZERO);
                }else {
                    inspectTaskStatVO.setHcrwWZhZb(BigDecimal.valueOf(inspectTaskStatVO.getHcrwWzh()).multiply(HUNDRED).divide(BigDecimal.valueOf(inspectTaskStatVO.getHcrwZs()),2, RoundingMode.HALF_UP) );
                }
            }
            //重新设置无纸化标志
            dto.setWzhbz(null);

            //获取结论正常的户数、任务数
            dto.setInspectResult(TlConstUtil.INSPECT_TASK_RESULT_NORMAL);
            Map stat4Jlzc = inspectMapper.countInspectStat4Result(dto);
            if(stat4Jlzc != null){
                stat4Jlzc = SnippetUtils.transformUpperCase(stat4Jlzc);
                inspectTaskStatVO.setJlzcHs(((BigDecimal)stat4Jlzc.get("hs")).longValue());
                inspectTaskStatVO.setJlzcRws(((BigDecimal)stat4Jlzc.get("rws")).longValue());
            }

            //获取结论正常的户数、任务数
            dto.setInspectResult(TlConstUtil.INSPECT_TASK_RESULT_ERROR);
            Map stat4Jlyc = inspectMapper.countInspectStat4Result(dto);
            if(stat4Jlyc != null){
                stat4Jlyc = SnippetUtils.transformUpperCase(stat4Jlyc);
                inspectTaskStatVO.setJlycHs(((BigDecimal)stat4Jlyc.get("hs")).longValue());
                inspectTaskStatVO.setJlycRws(((BigDecimal)stat4Jlyc.get("rws")).longValue());
            }

            //重新设置核查结论为空
            dto.setInspectResult(null);
            inspectTaskStatVO.setGllb((String)inspectMap.get("flglcd"));
            //只有第一行和第五行显示退税方式名称
            if(showLine == 1 || showLine == 5){
                if(TlConstUtil.JSMODE_SC_CODE.equals(inspectMap.get("jsmode"))){
                    inspectTaskStatVO.setTsjsfs(TlConstUtil.JSMODE_SC_NAME);
                }else if(TlConstUtil.JSMODE_WM_CODE.equals(inspectMap.get("jsmode"))){
                    inspectTaskStatVO.setTsjsfs(TlConstUtil.JSMODE_WM_NAME);
                }
            }else if(showLine == 9){
                inspectTaskStatVO.setTsjsfs("合计：");
            }else {
                inspectTaskStatVO.setTsjsfs("");
            }
            list.add(inspectTaskStatVO);
        }
        return list;
    }

    @Override
    public List<InspectSeparateStatVO> queryInspectSeparateStatList(InspectSeparateStatDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        //设置已审核状态
        dto.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return inspectMapper.queryInspectSeparateStatList(dto);
    }

    @Override
    public InspectFinishPreVO getInspectFinishPre(InspectNoDTO dto,boolean checkOpRight) {
        InspectFinishPreVO finishPreVO =  inspectMapper.getInspectFinishPre(dto);
        if(finishPreVO == null){
            return null;
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        //获取核查任务的主要信息
        InspectFinishPreVO finishPreMainVO = inspectMapper.getInspectFinishPreMain(dto);
        if(finishPreMainVO != null){
            String currentUser = commonService.getCurrentUser().getCzryMc();
            if(checkOpRight){
                //校验是否有权操作
                checkOpRight(dto.getInspectNo(),finishPreMainVO.getReleaser(),currentUser,TlConstUtil.OPNAME_FINISH);

            }
            finishPreVO.setNsrsbh(finishPreMainVO.getNsrsbh());
            finishPreVO.setNsrmc(finishPreMainVO.getNsrmc());
            finishPreVO.setTsjsfs(finishPreMainVO.getTsjsfs());
            finishPreVO.setGllb(finishPreMainVO.getGllb());
            finishPreVO.setSbnypc(finishPreMainVO.getSbnypc());
            finishPreVO.setEntryId(finishPreMainVO.getEntryId());
            finishPreVO.setResultState(finishPreMainVO.getResultState());
            //审核意见
            String resultState = finishPreMainVO.getResultState();
            //如果审核意见为空，则从单证文件表中获取核查意见备注信息,以分号隔开
            if(StringUtils.isBlank(resultState)){
                //查询核查意见信息
                 List<InspectDzzsVO> inspectDzzsVOS = inspectMapper.getDzzsRemark(dto.getInspectNo());
                 if(!CollectionUtils.isEmpty(inspectDzzsVOS)){
                     List<String> remarks = new ArrayList<>();
                     inspectDzzsVOS.forEach(inspectDzzsVO -> {
                         //获取单证类型名称
                         String edocTypeName = (String)localCache.getValue(inspectDzzsVO.getEdocType(), LocalCache.DZLX);
                         //单证类型
                         String edocName = inspectDzzsVO.getEdocName();
                         //单证编号
                         String edocNo = inspectDzzsVO.getEdocNo();
                         //录入的核查备注意见(来源于单证助手)
                         String remarkDzzs = inspectDzzsVO.getRemark();

                         //如果备注内容为空，则退出
                         if(StringUtils.isBlank(remarkDzzs)){
                             return;
                         }
                         //组装单证核查意见=单证类型+单证名称+单证编号+录入的核查备注意见
                         StringBuffer remarkBuffer = new StringBuffer();
                         if(StringUtils.isNotBlank(edocTypeName)){
                             remarkBuffer.append(edocTypeName);
                         }
                        if(StringUtils.isNotBlank(edocName)){
                            remarkBuffer.append(TlConstUtil.IDENTIFIER_ROD).append(edocName);
                        }

                        if(StringUtils.isNotBlank(edocNo)){
                            remarkBuffer.append(TlConstUtil.IDENTIFIER_ROD).append(edocNo);
                        }
                        if(StringUtils.isNotBlank(remarkDzzs)){
                            remarkBuffer.append(TlConstUtil.IDENTIFIER_ROD).append(remarkDzzs);
                        }
                         remarks.add(remarkBuffer.toString());
                     });
                     if(!CollectionUtils.isEmpty(remarks)){
                         resultState = remarks.stream().filter((String item) -> StringUtils.isNotBlank(item)).collect(Collectors.joining(";"));
                     }
                 }
            }
            //赋值审核意见
            finishPreVO.setResultState(resultState);

            //处理出口业务数据
            EntryMainProfile mainProfileRequest = new EntryMainProfile();
            mainProfileRequest.setNsrsbh(finishPreMainVO.getNsrsbh());
            mainProfileRequest.setEntryId(finishPreMainVO.getEntryId());
            EntryMainProfile mainProfileResponse = mainProfileMapper.selectOne(mainProfileRequest);

            if(mainProfileResponse != null){
                BeanUtils.copyProperties(mainProfileResponse,finishPreVO);
            }else{
                HgbgdInfo hgbgdInfo = SpringContextUtil.getBean(RecordTriggerServiceImpl.class).getBgdData4(finishPreMainVO.getDjxh(),finishPreMainVO.getEntryId());
                if(hgbgdInfo != null){
                    hgbgdInfo.setCusTrafModeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_YSFS,hgbgdInfo.getCusTrafMode()),TlConstUtil.MAX_LENGTH_30));
                    hgbgdInfo.setSupvModeCodeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_MYFS,hgbgdInfo.getSupvModeCode()),TlConstUtil.MAX_LENGTH_30));
                    hgbgdInfo.setCusTradeNationCodeName(SnippetUtils.cutStringByU8(commonMapper.getGbNameByCode(hgbgdInfo.getCusTradeNationCode()),TlConstUtil.MAX_LENGTH_70));
                    hgbgdInfo.setTransModeName(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_CJFS,hgbgdInfo.getTransMode()));
                    BeanUtils.copyProperties(hgbgdInfo,finishPreVO);
                }
            }
        }
        return finishPreVO;
    }


    /**
     * 审核结束
     * 特别注意：核查任务主表和核查任务明细表，在最初设计的时候是主表可以对应多个明细表，即一次核查的任务可以包含多笔18位报关单/代理证明号
     * 主表中有核查结论inspect_result、核查时间inspect_time,明细表中有审核结论inspect_result，审核时间examine_time
     * 后来经过调整主表只对应一个明细，原有的主表的核查结束和明细表中每笔业务的审核合并成审核结束。
     * 如果按照最新的调整，那么主表的查结论inspect_result、核查时间inspect_time字段需要废弃
     * 但是由于很多功能用到了主表核查时间inspect_time以及核查结论inspect_result，比如说单证核查管理的查询、单证核查情况的查询、结果分类统计、结果分户统计。
     * 如果修改这些功能，需要改动大量的代码。为了适配这种情况，以最小的代价保证程序的稳定，
     * 在审核结束和审核撤回的时候需要对核查任务主表的核查结论inspect_result、核查时间inspect_time进行处理
     */
    @Override
    @Transactional
    public void inspectFinish(InspectFinishDTO dto) {
        //处理核查任务主表数据，修改状态为已审核、核查时间、核查说明
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        BeanUtils.copyProperties(dto,taskProfileReq);
        taskProfileReq.setInspectNo(BigDecimal.valueOf(dto.getInspectNo()));
        taskProfileReq.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        //核查任务主表核查时间对应明细表审核时间
        taskProfileReq.setInspectTime(CommonService.getCurrentTime());
        taskProfileReq.setInspectResult(transferInspectResultMx2Main(dto.getInspectResult()));
        inspectTaskMapper.updateByPrimaryKeySelective(taskProfileReq);

        //处理核查任务明细表，修改处理类型、审核结果、审核意见、审核时间
        InspectTaskMxProfile taskMxProfile = new InspectTaskMxProfile();
        Example example = new Example(InspectTaskMxProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("inspectNo",BigDecimal.valueOf(dto.getInspectNo()));
        taskMxProfile.setInspectResult(dto.getInspectResult());
        taskMxProfile.setProcessType(dto.getProcessType());
        taskMxProfile.setResultState(dto.getResultState());
        taskMxProfile.setInspector(commonService.getCurrentUser().getCzryMc());
        taskMxProfile.setExamineTime(CommonService.getCurrentTime());
        inspectTaskMxMapper.updateByExampleSelective(taskMxProfile,example);
    }

    /**
     * 转化核查结论
     * 核查任务明细表的审核结果inspect_result=1（通过）对应核查任务主表的核查结论inspect_result=10（核查正常）
     * 核查任务明细表的审核结果inspect_result=2（不通过）对应核查任务主表的核查结论inspect_result=20（核查异常）
     * @param inspectResultMx
     * @return
     */
    public static String transferInspectResultMx2Main(String inspectResultMx){
        if(StringUtils.isNotBlank(inspectResultMx)){
            return null;
        }
        if(TlConstUtil.INSPECT_RESULT_PASS.equals(inspectResultMx)){
            return TlConstUtil.INSPECT_TASK_RESULT_NORMAL_FULL;
        }else if(TlConstUtil.INSPECT_RESULT_REJECT.equals(inspectResultMx)){
            return TlConstUtil.INSPECT_TASK_RESULT_ERROR_FULL;
        }
        return null;
    }

    /**
     * 审核撤销
     * 1、核查任务主表的核查状态改为已上报，清空核查结论、核查时间、核查说明
     * 1、清空核查任务明细表的审核结果、处理类型、审核意见、审核人、审核时间
     * @param dto
     */
    public void inspectFinishWithdraw(InspectNoDTO dto) {
        //处理核查任务主表数据，修改状态为已上报，清空核查结论、核查时间、核查说明
        InspectTaskProfile taskProfileReq = new InspectTaskProfile();
        taskProfileReq.setInspectNo(BigDecimal.valueOf(dto.getInspectNo()));

        InspectTaskProfile taskProfileRes = inspectTaskMapper.selectByPrimaryKey(taskProfileReq);
        if(taskProfileRes == null){
            return;
        }

        String currentUser = commonService.getCurrentUser().getCzryMc();
        //校验是否有权操作
        checkOpRight(dto.getInspectNo(),taskProfileRes.getReleaser(),currentUser,TlConstUtil.OPNAME_FINISH_WITHDRAW);

        BeanUtils.copyProperties(taskProfileRes,taskProfileReq);
        taskProfileReq.setStatus(TlConstUtil.INSPECT_STATUS_REPORT);
        taskProfileReq.setInspectResult(null);
        taskProfileReq.setInspectTime(null);
        taskProfileReq.setInspectState(null);
        inspectTaskMapper.updateByPrimaryKey(taskProfileReq);

        //处理核查任务明细表,清空审核结果、处理类型、审核意见、审核人、审核时间
        inspectMapper.inspectTaskWithdraw(dto.getInspectNo(),TlConstUtil.INSPECT_RESULT_CHECK);
    }

    public DzbaClientCatalogFileVo getCatalogTree(InspectViewSecondDTO dto) {
        DzbaClientCatalogFileVo dzbaClientCatalogFileVo = new DzbaClientCatalogFileVo();

        //核查序号， 当type=daily时为日常审单核查业务序号 当type=year时为年度单证核查业务序号
        Long inspectNo = dto.getInspectNo();
        // 类型， 为空时代表老版，daily:日常审单核查 year:年度单证核查
        String type = dto.getType();
        String nsrsbh = ""; // 税号
        String entryId = ""; // 报关单号
        String sbywzl = ""; // 申报业务种类
        String sbnypc = ""; // 申报年月批次

        if (StringUtils.isBlank(type)){ // 老版(单证备案1.0)
            InspectQueryVO inspectQueryVO = inspectMapper.getNsrsbhEntryIdByInspectNo(inspectNo);
            if(inspectQueryVO == null){
                throw new BusinessException("核查序号【" + inspectNo +"】查询不到业务数据");
            }
            //税号
            nsrsbh = inspectQueryVO.getNsrsbh();
            //报关单/代理证明号
            entryId = inspectQueryVO.getEntryId();
            sbywzl = inspectQueryVO.getSbywzl();
            sbnypc = inspectQueryVO.getSbnypc();
        } else if (TlConsUtilV2.INSPECT_TYPE_DAILY.equals(type)){ // 日常审单核查任务
            ExamineBusinessProfile profile = new ExamineBusinessProfile();
            profile.setId(new BigDecimal(inspectNo));
            ExamineBusinessProfile ret = examineBusinessProfileMapper.selectByPrimaryKey(profile);
            if (ret == null) {
                throw new BusinessException("日常审单核查序号【" + inspectNo +"】查询不到业务数据");
            }
            //税号
            nsrsbh = ret.getNsrsbh();
            //报关单/代理证明号
            entryId = ret.getEntryId();
            sbywzl = ret.getSbywzl();
            sbnypc = ret.getSbnypc();
        } else if (TlConsUtilV2.INSPECT_TYPE_YEAR.equals(type)){
            InspectBusinessProfile profile = new InspectBusinessProfile();
            profile.setId(new BigDecimal(inspectNo));
            InspectBusinessProfile ret = inspectBusinessProfileMapper.selectByPrimaryKey(profile);
            if (ret == null) {
                throw new BusinessException("年度单证核查业务序号【" + inspectNo +"】查询不到业务数据");
            }

            //报关单/代理证明号
            entryId = ret.getEntryId();
            sbywzl = ret.getSbywzl();
            sbnypc = ret.getSbnypc();

            InspectProjectProfile projectProfile = new InspectProjectProfile();
            projectProfile.setId(ret.getProjectId());
            InspectProjectProfile projectRet = inspectProjectProfileMapper.selectByPrimaryKey(projectProfile);
            if (projectRet == null){
                throw new BusinessException("年度单证核查业务序号【" + inspectNo +"】查询不到项目数据");
            }
            //税号
            nsrsbh = projectRet.getNsrsbh();
        }
        // 如果需要的参数为空，抛出错误
        if (StringUtils.isBlank(nsrsbh) || StringUtils.isBlank(entryId) || StringUtils.isBlank(sbywzl) || StringUtils.isBlank(sbnypc)){
            throw new BusinessException("序号【" + inspectNo +"】查询不到数据");
        }

        // 校验报关单是否存在，不存在时新增
        checkExistEntryMain(nsrsbh,entryId,sbywzl,sbnypc,false,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);

        EntryMainProfile mainProfileRequest = new EntryMainProfile();
        mainProfileRequest.setNsrsbh(nsrsbh);
        mainProfileRequest.setEntryId(entryId);
        EntryMainProfile mainProfileResponse = mainProfileMapper.selectOne(mainProfileRequest);

        //根据备案业务主键查询业务信息
        if(mainProfileResponse != null){
            BeanUtils.copyProperties(mainProfileResponse,dzbaClientCatalogFileVo);
            dzbaClientCatalogFileVo.setBname(entryId);
        }else{
            throw new BusinessException("核查序号【" + inspectNo +"】不存在报关单/代理证明号=" + entryId + "的业务数据");
        }
        /**
         * 处理核查序号和显示模式
         */
        dzbaClientCatalogFileVo.setInspectNo(inspectNo);
        dzbaClientCatalogFileVo.setMode(StringUtils.isNotBlank(dto.getMode()) ? dto.getMode() : TlConstUtil.DZZS_MODE_VIEW);

        //根据税务机关代码获取数据库单证字典类型
        List<DmCatalog> list = (List<DmCatalog>) localCache.getValue(commonService.getCurrentUser().getSwjgDm(),LocalCache.CATALOG);

        //遍历单证字典，设置为文件目录
        List<DzbaClientCatalogFileVo.Catalog> voList = new ArrayList<>();

        //获取所有文件信息
        Example example = new Example(CatalogSecondProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andIsNotNull("edocId");
        criteria.andEqualTo("nsrsbh", nsrsbh);
        criteria.andEqualTo("entryId",entryId);
        List<CatalogSecondProfile> secondList = catalogSecondMapper.selectByExample(example);
        if(CollectionUtils.isEmpty(secondList)){
            //没有文件，目录结构为空
            return null;
        }

        list.forEach(dict->{
            //筛选移除一级目录
            if(dict.getCode().length()>1 && isExistFile(secondList,dict.getCode())){
                //单证标志 0-必备1-市县局要求必备2-非必备
                DzbaClientCatalogFileVo.Catalog vo = new DzbaClientCatalogFileVo.Catalog();
                vo.setId(dict.getCode());//字典代码
                vo.setType(TlConstUtil.CATALOG_TYPE_DICT);//文件夹
                vo.setPcode(dict.getPcode());
                vo.setTitle(dict.getName());
                vo.setReadonly(true);//只读，不可编辑
                voList.add(vo);
            }
        });

        //遍历单证类型字典，生成目录信息
        List<DzbaClientCatalogFileVo.Catalog> tree = getCatalogTree(voList,secondList);
        dzbaClientCatalogFileVo.setData(tree);
        return dzbaClientCatalogFileVo;
    }

    @Override
    public List<InspectTreeVO> inspectTree( InspectTreeDTO dto) {
        List<InspectTreeVO> inspectTreeVOs = new ArrayList<>();
        String nsrsbh = dto.getNsrsbh();
        List<InspectTreeDTO.InspectTreeEntryDTO>  treeEntryDTOS = dto.getEntryIds();
        if(CollectionUtils.isEmpty(treeEntryDTOS)){
            throw new BusinessException("报关单信息不能为空");
        }
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        // 退税计算方式
        String tsjsfs = nsrxx.getTsjsfs();

        // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
        String tsjsfsChg = dto.getTsjsfsChg();
        if (StringUtils.isNotBlank(tsjsfsChg)) {
            tsjsfs = tsjsfsChg;
        }

        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);

        // 判日常审单核查标识
        // 新增新增业务情况说明表、新增业务自查表
        boolean dailyFlag = StringUtils.isNotBlank(dto.getType()) && TlConsUtilV2.INSPECT_TYPE_DAILY.equals(dto.getType());
        // 新增业务情况说明表标识（预警表中出口商品/供应商）
        boolean xzywsmCheck = false;

        /**
         * 解决勾选多条报关单，但是页面中选择核查单证类型是针对这多条报关单的问题
         * 1、若企业为生产类型，且该报关单的业务类型为视同自产时，购货合同和进项凭证类型可选；若非视同自产时，不可勾选；
         * 2、核查任务下达时，市县必备单证默认勾选；若业务类型为虚拟报关时，出口报关单不可勾选
         *
         * 由于前端勾选的可能是多条报关单，而每一个报关单的业务类型，有些包含视同自产、虚拟报关单，有些不包含。页面上点击下一步出现的选择核查单证类型页面中，
         * 需要满足勾选多条报关时单证类型打钩和编辑状态。这里采用取最大集的方式，只要有一条包含视同自产，则默认所有的都包含，这样可以满足购货合同和进项凭证类型可勾选；
         * 只要有一条不包含虚拟报关单类型，则默认所有的都不包含，这样可以满足出口报关单可勾选。这样出现的选择核查单证类型页面可以满足那些不包含视同自产、虚拟报关单类型的。
         * 对于包含的在生成核查任务的时候进行逐条严格判断控制(参考)。
         *
         */

        //  是否所有的报关单的业务类型代码都包含视同自产(只要有一条包含视同自产，则默认所有的都包含  stzcCheck=true可以取最大合集)
        boolean stzcCheck = false;
        // 是否所有的报关单的业务类型代码都包含虚拟报关单类型（只要有一条不包含虚拟报关单类型，则默认所有的都不包含，xnbgdCheck=false可以取最大合集）
        boolean  xnbgdCheck = true;

        /**
         *  2022年9号公告，新增必备单证：出口合同（0103）和委托报关单据（0105），如果新版单证备案启用日期 T在报关单退税申报日期之前，则不必备
         *  对于在启用日期之前的报关单(出口合同（0103）和委托报关单据（0105）为非必备)，在创建核查任务和下达核查任务的时候再做严格刷选。
         */
        // 启用新版单证备案日期标志，默认不启用新版本，(只要有一条在启用日期T之后，则新增单证0103和0105都必备）
        boolean useNewVersionCheck = false;

        if(CollectionUtils.isEmpty(treeEntryDTOS)){
            stzcCheck = true;
            xnbgdCheck = false;
        }else {
            // 视同自产校验
            for(InspectTreeDTO.InspectTreeEntryDTO  inspectTreeEntryDTO: treeEntryDTOS ){
                String ywlxCode = inspectTreeEntryDTO.getYwlxCode();
                if(StringUtils.isBlank(ywlxCode)){
                    stzcCheck = false;
                    continue;
                }
                String[] ywlxCodeStrList = ywlxCode.split(",");
                for (String ywlxCodeStr : ywlxCodeStrList){
                    if (SnippetUtils.judgeArrContainElement(ckywlxStzcArr,ywlxCodeStr)){
                        stzcCheck = true;
                        break;
                    }else {
                        stzcCheck = false;
                    }
                }
                // 只要有一条包含视同自产，则默认所有的都包含  stzcCheck=true可以取最大合集
                if(stzcCheck){
                    break;
                }
            }

            // 虚拟报关校验
            for(InspectTreeDTO.InspectTreeEntryDTO  inspectTreeEntryDTO: treeEntryDTOS ){
                String ywlxCode = inspectTreeEntryDTO.getYwlxCode();
                if(StringUtils.isBlank(ywlxCode)){
                    xnbgdCheck = false;
                    break;
                }
                String[] ywlxCodeStrList = ywlxCode.split(",");
                for (String ywlxCodeStr : ywlxCodeStrList){
                    if (!SnippetUtils.judgeArrContainElement(ckywlxXnbgdArr,ywlxCodeStr)){
                        xnbgdCheck = false;
                    }else {
                        xnbgdCheck = true;
                        break;
                    }
                }
                // 只要有一条不包含虚拟报关单类型，则默认所有的都不包含，xnbgdCheck=false可以取最大合集
                if(!xnbgdCheck){
                    break;
                }
            }

            // 启用新版单证备案日期标志校验
            for(InspectTreeDTO.InspectTreeEntryDTO  inspectTreeEntryDTO: treeEntryDTOS ){
                Date sbrq = inspectTreeEntryDTO.getSbrq();
                // 如果申报日期为空，则默认新增单证出口合同（0103）和委托报关单据（0105）必备
                if(sbrq == null){
                    useNewVersionCheck = true;
                    break;
                }
                // 只要有一条报关单的申报日期在启用日期T之后，则新增单证0103和0105都必备
                if (sbrq.after(DateUtilSelf.strToDate(appProperties.getUseNewDzbaVersionDate(),DateUtilSelf.standard))){
                    useNewVersionCheck = true;
                    break;
                }
            }
        }

        // 日常审单核查
        if (dailyFlag){
            // 生成预警信息数据
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
            for(InspectTreeDTO.InspectTreeEntryDTO  inspectTreeEntryDTO: treeEntryDTOS ){
                String entryId = inspectTreeEntryDTO.getEntryId();
                if(StringUtils.isBlank(entryId)){
                    xzywsmCheck = false;
                    break;
                }
                /**
                 * 根据税号和报关单号查询是否存在预警指标为10101 新增商品  10201 新增供货商
                 *  如果存在，代表存在新增业务说明表
                 */
                int count = inspectDailyMapper.countYjXzywsm(nsrsbh,entryId);
                if (count > 0){
                    xzywsmCheck = true;
                } else {
                    String sbywzl = inspectTreeEntryDTO.getSbywzl();
                    String sbnypc = inspectTreeEntryDTO.getSbnypc();
                    /**
                     *  对于来源为审核助手调用，在创建业务前（尤其通过预警信息进入），审单核查时需要显示新增业务说明表和自查表，这里实时查询，用于显示
                     */
                    if (StringUtils.isNotBlank(sbywzl) && StringUtils.isNotBlank(sbnypc)){
                        // 查询是否有预警信息(新增商品、新增供货方
                        List<InspectYjxxProfile> itemList = inspectDailyService.generateInspectYjxx(nsrxx.getDjxh(),nsrdzdah,sbywzl,sbnypc,entryId);
                        if (!CollectionUtils.isEmpty(itemList)){
                            xzywsmCheck = true;
                        }
                    }
                }

                // 只要有一条存在新增业务情况说明表，xzywsmCheck=ture可以取最大合集
                if(xzywsmCheck){
                    break;
                }
            }
        }

        // 查询单证大类
        List<InspectTreeNodeVO> treeNodeVOS = inspectMapper.inspectTree(nsrxx.getSwjgdm(),"0");
        if(CollectionUtils.isEmpty(treeNodeVOS)){
            return null;
        }

        /**
         *  查看包含单证数据时，报关单是单笔
         */
        Map<String, List<CatalogSecondProfile>> edocTypeMap;
        if (dto.getIncludeFileFlag()) {
            String entryId = treeEntryDTOS.get(0).getEntryId();
            //获取所有文件信息
            Example example = new Example(CatalogSecondProfile.class);
            Example.Criteria criteria = example.createCriteria();
            criteria.andIsNotNull("edocId");
            criteria.andEqualTo("nsrsbh", nsrsbh);
            criteria.andEqualTo("entryId", entryId);
            List<CatalogSecondProfile> secondList = catalogSecondMapper.selectByExample(example);
            edocTypeMap = secondList.parallelStream().collect(Collectors.groupingBy(CatalogSecondProfile::getEdocType));

        } else {
            edocTypeMap = new HashMap<>();
        }

        boolean finalStzcCheck1 = stzcCheck;
        boolean finalXnbgdCheck1 = xnbgdCheck;
        boolean finalDailyFlag1 = dailyFlag;
        boolean finalXzywsmCheck1 = xzywsmCheck;
        boolean finalUseNewVersionCheck1 = useNewVersionCheck;
        treeNodeVOS.stream().forEach(treeNode -> {
            InspectTreeVO inspectTreeVO = new InspectTreeVO();
            List<InspectTreeVO.InspectTreeSubVO> inspectTreeSubVOS = new ArrayList();
            inspectTreeVO.setName(treeNode.getName());
            //备案单证默认已选，同时不能编辑
            if(treeNode.getValue().startsWith("01")){
                inspectTreeVO.setChecked(true);
                inspectTreeVO.setChkDisabled(true);
            }else{
                inspectTreeVO.setChecked(false);
                inspectTreeVO.setChkDisabled(false);
            }

            //查询单证大类下的单证类型
            List<InspectTreeNodeVO> treeNodeSubVOS = inspectMapper.inspectTree(nsrxx.getSwjgdm(),treeNode.getValue());
            if(CollectionUtils.isEmpty(treeNodeSubVOS)){
                return;
            }
            boolean finalStzcCheck = finalStzcCheck1;
            boolean finalXnbgdCheck = finalXnbgdCheck1;
            boolean finalDailyFlag = finalDailyFlag1;
            boolean finalXzywsmCheck = finalXzywsmCheck1;
            boolean finalUseNewVersionCheck = finalUseNewVersionCheck1;
            treeNodeSubVOS.stream().forEach(treeSubNode -> {
                InspectTreeVO.InspectTreeSubVO treeSubVO = new InspectTreeVO().new InspectTreeSubVO();
                treeSubVO.setName(treeSubNode.getName());
                treeSubVO.setValue(treeSubNode.getValue());

               // 是否必要(0:必备  1:市县区必备 2:非必备)
                String needFlag = treeSubNode.getNeedFlag();
                // 当时必备或者市县区必备时 默认已选，同时可以编辑
                if (TlConstUtil.INSPECT_NEEDFLAG_YES.equals(needFlag) || TlConstUtil.INSPECT_NEEDFLAG_CITY_YES.equals(needFlag)){
                    treeSubVO.setChecked(true);
                    treeSubVO.setChkDisabled(false);
                }else{
                    treeSubVO.setChecked(false);
                    treeSubVO.setChkDisabled(false);
                }

                // 0101:购货合同  0203：进货凭证    0201:报关单
                /**
                 * 1、若企业为生产类型，且该报关单的业务类型为视同自产时，购货合同和进项凭证类型可选；若非视同自产时，不可勾选；
                 */
                if(scqyCheck && (TlConstUtil.DZLX_GHHT.equals(treeSubNode.getValue()) || TlConstUtil.DZLX_JHPZ.equals(treeSubNode.getValue()))){
                    if (finalStzcCheck){ // 视同自产，默认不打勾，可勾选
                        treeSubVO.setChecked(false);
                        treeSubVO.setChkDisabled(false);
                    }else { // 非视同自产，默认不打勾，不可勾选
                        treeSubVO.setChecked(false);
                        treeSubVO.setChkDisabled(true);
                    }
                }

                /**
                 * 2、核查任务下达时，市县必备单证默认勾选；若业务类型为虚拟报关时，出口报关单不可勾选
                 */
                if(TlConstUtil.DZLX_BGD.equals(treeSubNode.getValue())){
                    if (finalXnbgdCheck){
                        treeSubVO.setChecked(false);
                        treeSubVO.setChkDisabled(true);
                    }
                }

                // 3、如果没有启用新版单证备案，则新增单证出口合同（0103）和委托报关单据（0105）非必备
                if (!finalUseNewVersionCheck && (TlConstUtil.DZLX_CKHT.equals(treeSubNode.getValue()) || TlConstUtil.DZLX_WTBGDJ.equals(treeSubNode.getValue()))){
                    treeSubVO.setChecked(false);
                    treeSubVO.setChkDisabled(false);
                }

                //  后续会根据不同的税务机关开启预警相关功能 todo
                // 日常审单核查：处理预警产生的新增业务情况说明表、新增业务自查表
                if (finalDailyFlag && (TlConstUtil.DZLX_XZYWSMB.equals(treeSubNode.getValue()) || TlConstUtil.DZLX_XZYWZCB.equals(treeSubNode.getValue()))){
                    // 如果预警中存在相关的数据,处理新增业务说明表（默认勾选，可编辑）、新增业务自查表（默认不勾选，可编辑）；否则不返回前端
                    if (finalXzywsmCheck){
                        // 新增业务说明表，如果预警中存在相关的数据，默认选择，可编辑；
                        if (TlConstUtil.DZLX_XZYWSMB.equals(treeSubNode.getValue())){
                            treeSubVO.setChecked(true);
                        } else if (TlConstUtil.DZLX_XZYWZCB.equals(treeSubNode.getValue())){ // 新增业务自查表,默认不选，并且可编辑
                            treeSubVO.setChecked(false);
                        }
                        treeSubVO.setChkDisabled(false);
                        inspectTreeSubVOS.add(treeSubVO);
                    }
                } else if (!TlConstUtil.DZLX_XZYWSMB.equals(treeSubNode.getValue()) && !TlConstUtil.DZLX_XZYWZCB.equals(treeSubNode.getValue())){
                    inspectTreeSubVOS.add(treeSubVO);
                }

                // ========== 物流信息勾选逻辑（0306）,这里任务中没有存储比较,待同步任务执行时实时查询数据更精准 ==========
                try{
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                    handleWlxxCheckboxLogic(treeSubNode, treeSubVO, treeEntryDTOS,nsrxx.getDjxh());
                }finally {
                    MultipleDataSourceHolder.clearDBType();
                }
                // ===========================================

                List<String> rangeList = new ArrayList<>();
                if (StringUtils.isNotBlank(dto.getRanges())) {
                    rangeList = Arrays.asList(dto.getRanges().split(","));
                }

                // 处理文件列表信息
                // 以实际勾选的单证类型为准（前端传递的ranges）
                if (!CollectionUtils.isEmpty(rangeList)
                        && rangeList.contains(treeSubNode.getValue())
                        && dto.getIncludeFileFlag()
                        && !edocTypeMap.isEmpty()) {
                    List<CatalogSecondProfile> secondList = edocTypeMap.get(treeSubNode.getValue());
                    if (!CollectionUtils.isEmpty(secondList)) {
                        List<InspectTreeVO.FileInfo> fileInfos = new ArrayList<>();
                        int fileIndex = 1; // 更清晰的变量命名
                        // 获取局端bjts同户名前缀
                        String dbUserBjts = appProperties.getDbUserBjts();
                        for (CatalogSecondProfile secondProfile : secondList) {
                            if (secondProfile != null && secondProfile.getEdocId() != null) {
                                Long edocId = secondProfile.getEdocId().longValue();
                                InspectTreeVO.FileInfo fileInfo = new InspectTreeVO().new FileInfo();
                                fileInfo.setNsrsbh(secondProfile.getNsrsbh());
                                fileInfo.setEdocId(edocId);

                                String title = treeSubNode.getName() + fileIndex++;

                                try {
                                    // 根据bizType和bizKey获取文件信息
                                    DocFileInfo docFileInfo = fileMapper.getDocFileInfoByBiz(TlConstUtil.BUSITYPE_INSPECT, edocId, dbUserBjts);
                                    if (docFileInfo != null) {
                                        title = docFileInfo.getTitle();
                                    }
                                } catch (Exception e) {
                                    // 记录日志，避免单个文件信息获取失败影响其他文件
                                    logger.error("获取文件信息失败，edocId: {}", edocId, e);
                                }

                                fileInfo.setTitle(title);
                                fileInfos.add(fileInfo);
                            }
                        }
                        treeSubVO.setFileInfos(fileInfos);

                        // 存在文件时，默认勾选
                        if (!CollectionUtils.isEmpty(fileInfos)) {
                            treeSubVO.setChecked(true);
                        }
                    }
                }

                inspectTreeVO.setItem(inspectTreeSubVOS);
            });
            inspectTreeVOs.add(inspectTreeVO);
        });
        return inspectTreeVOs;
    }

    @Override
    public List<NsrxxListVO> nsrxxList(InspectQybsDTO dto) {
        String dbUserTssh = appProperties.getDbUserTssh();
        return commonMapper.nsrxxList(dto.getQybs().toUpperCase(),commonService.getQxdm(), dbUserTssh);
    }

    @Override
    public List<InspectDistrictStatVO> queryInspectDistrictStatList() {
        List<InspectDistrictStatVO> districtStatVOS = new ArrayList<>();
        //获取登录人的税务机关代码
        String sjSwjgDm = commonService.getCurrentUser().getSwjgDm();
        //查询税务机关代码包含的税务机关信息
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        String dbUserTssh = appProperties.getDbUserTssh();
        swjgInfos.stream().forEach(item -> {
            String swjgDm = item.getSwjgDm();
            String qxdm = TlUtils.getPreSwjgdm(swjgDm);
            InspectDistrictStatVO inspectDistrictStatVO = new InspectDistrictStatVO();
            inspectDistrictStatVO.setSwjgDm(swjgDm);
            inspectDistrictStatVO.setDistrict(item.getSwjgSx());

            //获取出口企业户数(从金三获取)
            Long ckqyhs = inspectYearMapper.countAllSbHs(qxdm,null,null, dbUserTssh).longValue();
            //获取数字化备案户数
            Long djhs = inspectMapper.countDjhsBySwjgdm(qxdm,null,null, dbUserTssh);
            //获取已备案申报批次
            Long ybaSbpc = inspectMapper.countYbaSbpc(qxdm,null,null, dbUserBjts);
            //获取已核查业务笔数
            Long yhcYwbs = inspectMapper.countYhcYwbs(qxdm, dbUserBjts);
            inspectDistrictStatVO.setCkqyhs(ckqyhs);
            inspectDistrictStatVO.setDjhs(djhs);
            inspectDistrictStatVO.setYbaSbpc(ybaSbpc);
            inspectDistrictStatVO.setYhcYwbs(yhcYwbs);
            districtStatVOS.add(inspectDistrictStatVO);
        });
        /**
         * 处理合计信息
         */
        InspectDistrictStatVO inspectDistrictStatTotalVO = new InspectDistrictStatVO();
        inspectDistrictStatTotalVO.setDistrict("合计");
        inspectDistrictStatTotalVO.setCkqyhs(districtStatVOS.stream().mapToLong(InspectDistrictStatVO:: getCkqyhs).sum());
        inspectDistrictStatTotalVO.setDjhs(districtStatVOS.stream().mapToLong(InspectDistrictStatVO:: getDjhs).sum());
        inspectDistrictStatTotalVO.setYbaSbpc(districtStatVOS.stream().mapToLong(InspectDistrictStatVO:: getYbaSbpc).sum());
        inspectDistrictStatTotalVO.setYhcYwbs(districtStatVOS.stream().mapToLong(InspectDistrictStatVO:: getYhcYwbs).sum());
        districtStatVOS.add(inspectDistrictStatTotalVO);

        /**
         * 缓存登录人所属税务机关代码下的各地区单证备案情况统计信息,有效期2小时
         * 原因：查询数据库牵涉到金三，统计时间会比较长。在导出excel的时候，需要再次查询数据库，由于前端没有等待框效果，用户可能多次点击导出，增加服务器的压力，造成一些未知的错误。
         * 解决方案：采用redis缓存的方式，把查询的结果缓存起来，供导出excel的时候使用
         */
        RedisCacheManager.intance().getCache(TlConstUtil.CACHE_DISTRICT_STAT,7200).putObject(sjSwjgDm, districtStatVOS,new TypeToken<List<InspectDistrictStatVO>>(){}.getType());

        return districtStatVOS;
    }

    /**
     * @Description: 获取单证文件目录
     * @Param: [list] 单证类型字典，单证业务id
     * @return: java.util.List<com.tl.ztsoft.dzba.model.vo.DzbaClientCatalogFileVo.Catalog>
     * @Author: wl
     * @Date: 2021/3/19
     */
    public List<DzbaClientCatalogFileVo.Catalog> getCatalogTree(List<DzbaClientCatalogFileVo.Catalog> list, List<CatalogSecondProfile> secondList) {

        List<DzbaClientCatalogFileVo.Catalog> baseLists = new ArrayList<>();
        // 总菜单，出一级菜单，一级菜单没有父id，且包含文件节点
        for (DzbaClientCatalogFileVo.Catalog e : list) {
            if (e.getId().length() == 2) {
                baseLists.add(e);
            }
        }
        // 遍历一级菜单
        for (DzbaClientCatalogFileVo.Catalog e: baseLists) {
            // 将子元素 set进一级菜单里面
            e.setData( getCatalogChild(e,list,secondList) );
        }

        return baseLists;
    }


    /**
     * @Description: 获取单证目录子节点
     * @Param: [v, elements]
     * @return: java.util.List<com.tl.ztsoft.dzba.model.vo.DzbaClientCatalogFileVo.Catalog>
     * @Author: wl
     * @Date: 2021/3/19
     */
    private List<DzbaClientCatalogFileVo.Catalog> getCatalogChild(DzbaClientCatalogFileVo.Catalog v, List<DzbaClientCatalogFileVo.Catalog> elements,List<CatalogSecondProfile> secondList){
        List<DzbaClientCatalogFileVo.Catalog> childs = new ArrayList<>();
        for (DzbaClientCatalogFileVo.Catalog e : elements) {
            if (e.getPcode() != null && e.getPcode().equals(v.getId())) {
                // 子菜单的下级菜单
                childs.add(e);
            }
        }
        // 把子菜单的子菜单再循环一遍
        for (DzbaClientCatalogFileVo.Catalog e : childs) {
            // 继续添加子元素
            e.setData(getCatalogChild(e, elements, secondList));
        }

        //停下来的条件，如果没有子元素了，则停下来，获取单证文件
        if (childs.size() == 0) {
            List list = new ArrayList();
            for (CatalogSecondProfile secondProfile : secondList) {
                //属于当前子节点下的文件保存
                if(v.getId().equals(secondProfile.getEdocTypeSub())){
                    Long edocId = secondProfile.getEdocId().longValue();
                    String docUrl = ""; //文档url
                    String remark = "";//备注意见
                    //根据文件id获取文件路径
                    if(edocId != null){
                        FileViewPdfDTO dto = new FileViewPdfDTO();
                        dto.setBizKey(edocId);
                        dto.setBizType(TlConstUtil.BUSITYPE_INSPECT);
                        FileViewPdfVO vo = fileService.viewPdf(dto);
                        if(vo != null){
                            docUrl = vo.getFileUrl();
                        }
                        //根据edocId查询remark
                        CatalogFileProfile fileReq = new CatalogFileProfile();
                        fileReq.setEdocId(BigDecimal.valueOf(edocId));
                        CatalogFileProfile fileRes = fileProfileMapper.selectByPrimaryKey(fileReq);
                        if(fileRes != null){
                            remark = fileRes.getRemark();
                        }
                    }
                    DzbaClientFileVo fileVo = new DzbaClientFileVo();
                    fileVo.setTitle(v.getTitle());//单证名称
                    fileVo.setDocid(edocId);//单证id
                    fileVo.setDocUrl(docUrl);
                    fileVo.setType(TlConstUtil.CATALOG_TYPE_FILE);//type = file
                    fileVo.setState(secondProfile.getEdocState());//文件说明
                    fileVo.setCode(secondProfile.getEdocTypeSub());//文件类型
                    fileVo.setRemark(remark);
                    list.add(fileVo);
                }

            }
            return list;
        }
        return childs;
    }

    /**
     * @Description: 判断父节点下是否包含文件
     * @Param: [secondList, edocType]
     * @return: boolean
     * @Author: wl
     * @Date: 2021/4/20
     */
    private boolean isExistFile(List<CatalogSecondProfile> secondList,String edocType){
        boolean isExist = false;
        for (CatalogSecondProfile file : secondList) {
            //单证类型存在并且从第一位开始匹配
            if(file.getEdocTypeSub().contains(edocType) && file.getEdocTypeSub().indexOf(edocType) == 0){
                isExist = true;
                return isExist;
            }
        }

        return isExist;
    }

    /**
     * @Description: 处理物流信息勾选逻辑（0306）
     * @Description: 如果CKLLFX表中存在任一报关单记录，则自动勾选且不可取消
     * @Param: treeSubNode 单证类型节点
     * @Param: treeSubVO 树子节点VO
     * @Param: treeEntryDTOS 报关单DTO列表
     * @Date: 2026/9/21
     */
    private boolean handleWlxxCheckboxLogic(InspectTreeNodeVO treeSubNode,
                                            InspectTreeVO.InspectTreeSubVO treeSubVO,
                                            List<InspectTreeDTO.InspectTreeEntryDTO> treeEntryDTOS, String djxh) {

        String wlxxDictCode = TlConstUtil.DZLX_WLXX;
        if (wlxxDictCode.equals(treeSubNode.getValue())) {
            // 物流信息节点：判断CKLLFX表中是否存在任一报关单记录
            boolean hasWlxxRecord = false;
            if (treeEntryDTOS != null && !treeEntryDTOS.isEmpty()) {
                for (InspectTreeDTO.InspectTreeEntryDTO entryDTO : treeEntryDTOS) {
                    String entryId = entryDTO.getEntryId();
                    if (StringUtils.isNotBlank(entryId)) {
                        int count = inspectDailyMapper.countCkllfxByEntryId(entryId,djxh);
                        if (count > 0) {
                            hasWlxxRecord = true;
                            break;
                        }
                    }
                }
            }

            if (hasWlxxRecord) {
                // 有记录：自动勾选，且不可取消
                treeSubVO.setChecked(true);
                treeSubVO.setChkDisabled(true);
                return true;
            }
            // 不存在记录：默认不勾选，可人工勾选（保持默认false即可）
        }
        return false;
    }

    /**
     * @Description: 处理物流信息标记与推送逻辑（0306）
     * @Description: 根据noFileRanges判断是否勾选了物流信息，如果已勾选则：
     *               1. 推送已有的物流信息给企业端
     *               2. 如果CKLLFX表中无记录，则初始化一条空记录
     * @Param: businessChangeVO 业务变更VO
     * @Param: examineBusinessRet 核查业务记录
     * @Param: nsrxx 纳税人信息
     * @Date: 2026/9/23
     */
    private void handleWlxxPushLogic(BusinessChangeVO businessChangeVO,
                                     String range,String entryId,
                                    Nsrxx nsrxx) {
        String wlxxDictCode = TlConstUtil.DZLX_WLXX; // 物流信息字典代码

        // 判断noFileRanges中是否包含"物流信息"
        if (range != null
                && range.contains(wlxxDictCode)) {

            RangeSplitVO rangeSplitVO = inspectDailyService.splitRangeAndNoFileRanges(range);
            businessChangeVO.setRange(rangeSplitVO.getRange());
            businessChangeVO.setNoFileRanges(rangeSplitVO.getNoFileRanges());
            // 标记该报关单是否需要维护物流信息
            int count = inspectDailyMapper.countCkllfxByEntryId(entryId, nsrxx.getDjxh());

            // 如果CKLLFX表中有记录，则推送已有物流信息给企业端
            if (count > 0) {
                String djxh = nsrxx.getDjxh();
                WlxxVO wlxx = inspectDailyMapper.getCkllfxByEntryId(djxh, entryId, null);
                if (wlxx != null) {
                    businessChangeVO.setWlxx(wlxx);
                    logger.info("报关单[{}]存在物流信息，已推送至企业端", entryId);
                }else {
                    logger.info("报关单[{}]不存在物流信息，将初始化一条记录", entryId);
                    yjWlxxService.initCkllfxDataBgdwl(entryId, nsrxx);
                }
            } else {
                logger.info("报关单[{}]勾选了物流信息但CKLLFX表无记录，将新建记录", entryId);
                yjWlxxService.initCkllfxDataBgdwl(entryId, nsrxx);
            }
        }
    }

    private void handleWlxxBackLogic(InspectBackV2ChangeVO.BackV2ChangeVO backV2ChangeVO,
                                     ExamineBusinessProfile examineBusinessRet,
                                     Nsrxx nsrxx) {
        String wlxxDictCode = TlConstUtil.DZLX_WLXX; // 物流信息字典代码
        // 判断noFileRanges中是否包含"物流信息"
        if (examineBusinessRet.getRange() != null
                && examineBusinessRet.getRange().contains(wlxxDictCode)) {

            RangeSplitVO rangeSplitVO = inspectDailyService.splitRangeAndNoFileRanges(examineBusinessRet.getRange());
            backV2ChangeVO.setRange(rangeSplitVO.getRange());
            backV2ChangeVO.setNoFileRanges(rangeSplitVO.getNoFileRanges());
            // 标记该报关单是否需要维护物流信息
            int count = inspectDailyMapper.countCkllfxByEntryId(examineBusinessRet.getEntryId(), nsrxx.getDjxh());

            // 如果CKLLFX表中有记录，则推送已有物流信息给企业端
            if (count > 0) {
                String djxh = nsrxx.getDjxh();
                WlxxVO wlxx = inspectDailyMapper.getCkllfxByEntryId(djxh, examineBusinessRet.getEntryId(), null);
                if (wlxx != null) {
                    backV2ChangeVO.setWlxx(wlxx);
                    logger.info("报关单[{}]存在物流信息，已推送至企业端", examineBusinessRet.getEntryId());
                }
            } else {
                logger.info("报关单[{}]勾选了物流信息但CKLLFX表无记录，将新建记录", examineBusinessRet.getEntryId());
                yjWlxxService.initCkllfxDataBgdwl(examineBusinessRet.getEntryId(), nsrxx);
            }
        }else {
            backV2ChangeVO.setRange(examineBusinessRet.getRange());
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
