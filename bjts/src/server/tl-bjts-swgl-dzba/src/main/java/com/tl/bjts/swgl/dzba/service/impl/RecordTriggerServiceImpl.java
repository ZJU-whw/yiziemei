package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.dao.RecordTriggerHisMapper;
import com.tl.bjts.swgl.dzba.dao.RecordTriggerMapper;
import com.tl.bjts.swgl.dzba.dao.profile.*;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.*;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessDB;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskReq;
import com.tl.bjts.swgl.dzba.model.domain.trigger.*;
import com.tl.bjts.swgl.dzba.model.dto.notice.NoticeDTO;
import com.tl.bjts.swgl.dzba.service.INoticeService;
import com.tl.bjts.swgl.dzba.service.IRecordTriggerService;
import com.tl.bjts.swgl.dzba.service.IShxtService;
import com.tl.bjts.swgl.dzba.service.ITaskService;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.CatalogStrategyContext;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.ICatalogStrategy;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.utils.DateTimeUtils;
import com.tl.common.utils.SpringContextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @描述: 触发产生备案任务、申报撤回任务服务实现类
 * @作者: likun
 * @时间: 2021/3/18 18:15
 */
@Service
public class RecordTriggerServiceImpl  implements IRecordTriggerService{
    private Logger logger = LoggerFactory.getLogger(RecordTriggerServiceImpl.class);

    @Autowired
    AppProperties appProperties;
    @Autowired
    RecordTriggerMapper triggerMapper;
    @Autowired
    RecordTriggerHisMapper triggerHisMapper;
    @Autowired
    RecordTaskProfileMapper taskProfileMapper;
    @Autowired
    CatalogFirstProfileMapper firstProfileMapper;
    @Autowired
    IndexRangeProfileMapper rangeProfileMapper;
    @Autowired
    EntryMainProfileMapper mainProfileMapper;
    @Autowired
    CommonMapper commonMapper;
    @Autowired
    CommonService commonService;
    @Autowired
    TPCommonService tpCommonService;
    @Autowired
    ITaskService taskService;
    @Autowired
    INoticeService noticeService;
    @Autowired
    TriggerResultProfileMapper resultProfileMapper;
    @Autowired
    private DeclareWithdrawResultProfileMapper withdrawResultProfileMapper;

    @Deprecated
    @SuppressWarnings("已停止使用")
    @Override
    public void recordTrigger() {
        RecordTriggerServiceImpl proxy=(RecordTriggerServiceImpl) AopContext.currentProxy();
        List<RecordTriggerLock> triggerList = null; //
        try {
            //锁定待首次查询的数据
            Map<String, Object> param = new HashMap<String, Object>();
            param.put("tqbz", UUID.randomUUID().toString());
            param.put("rn", appProperties.getRecordTriggerLimit()); //每次最大提取数据
            param.put("tqsjBefore", appProperties.getRecordTriggerTqsjBefore());

            //提取锁定的任务(采用乐观锁)
            triggerList = triggerMapper.recordTriggerList(param);
            //锁定的任务为空，退出
            if(CollectionUtils.isEmpty(triggerList)){
                return;
            }
            logger.info("触发器任务共提取{}条任务",triggerList.size());
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            triggerList.forEach((RecordTriggerLock triggerLock) ->{
                if(recordTriggerLock(triggerLock)){
                    //删除备案任务触发表标志，默认删除
                    Boolean delFlag = true;
                    Long sbid = triggerLock.getSbid();
                    //触发器任务类型
                    String triggerType = triggerLock.getType();
                    String bz = null;
                    logger.info("start-触发器任务-处理sbid={}-类型={}的任务",sbid,transferTriggerType(triggerType));
                    try {
                        //获取单证备案任务基础信息
                        RecordBaseInfo recordBaseInfo = triggerMapper.getRecordTaskInfo(sbid, dbUserBjts);
                        if(recordBaseInfo != null){
                            //生成备案任务
                            /**
                             * 生成触发任务表(金三)，交由它生成备案任务
                             * 修改前：直接生成备案任务表-数据的来源为tl_bjts下的ckts_**_lsb表中的数据
                             * 修改后：从金三系统表中取数
                             * 修改原因：通过sbid从tl_bjts下的ckts_**_lsb中取数，可能获取不到
                             */
                            String nsrsbh = recordBaseInfo.getNsrsbh();
                            // 如果没有，则触发同步历史备案任务
                            String busikey = nsrsbh + TlConstUtil.IDENTIFIER_VERTICAL + recordBaseInfo.getSbywzl() + TlConstUtil.IDENTIFIER_VERTICAL + recordBaseInfo.getSssq() + TlConstUtil.IDENTIFIER_VERTICAL + recordBaseInfo.getSbpc();
                            if(TlConstUtil.TRIGGER_TYPE_GEN_RECORD.equals(triggerType)){
                                if(triggerHisMapper.selectTriggerHisByBusikey(busikey,TlConsUtilV2.TRIGGER_JS_SOURCE_BJTS) == null){
                                    int count = triggerHisMapper.insertTriggerHis(busikey, null, TlConsUtilV2.TRIGGER_JS_SOURCE_BJTS);
                                    if (count == 0){
                                        logger.warn("sbid={} call trigger,generate jsTrigger failure，busikey={}",sbid,busikey);
                                        throw new BusinessException("生成edoc_record_trigger_js表数据失败，busikey=" + busikey);
                                    }
                                    logger.info("sbid={} call trigger,generate jsTrigger success，busikey={}",sbid,busikey);
                                }else {
                                    logger.info("sbid={} call trigger,generate jsTrigger,already exist，busikey={}",sbid,busikey);
                                }
                            }else if(TlConstUtil.TRIGGER_TYPE_DEC_WITHDRAW.equals(triggerType)){ //申报撤回
                                recordBaseInfo.setBusikey(busikey);
                                proxy.declarationWithdrawCore(recordBaseInfo, TlConsUtilV3.DECLARE_WITHDRAW_SJLY_TRIGGER);
                            }
                        }else{
                            throw new BusinessException(String.format("根据申报id{}从汇总表查询的数据为空",sbid));
                        }
                    }catch (BusinessException e){
                        logger.error("BusinessException-sbid={}-类型={}调用触发器任务服务出错-{}",sbid,transferTriggerType(triggerType),e.getMsg());
                        bz = e.getMsg();
                        delFlag = false;
                    }catch (Exception e){
                        logger.error("Exception-sbid={}-类型={}-调用触发器任务服务出错-{}",sbid,transferTriggerType(triggerType),e);
                        bz = e.toString();
                        delFlag = false;
                    }finally {
                        /**
                         * 处理成功，删除触发表数据；
                         * 处理失败，记录出错原因到备注中，tqcs加1
                         */
                        if(delFlag){
                            triggerMapper.deleteBySbid(sbid);
                        }else {
                            RecordTriggerLock  updateErr = new RecordTriggerLock();
                            updateErr.setSbid(sbid);
                            updateErr.setTqcs(triggerLock.getTqcs() + 1);
                            updateErr.setBz(SnippetUtils.cutStringByU8(bz,TlConstUtil.MAX_LENGTH_500));
                            triggerMapper.updateTriggerBySbid(updateErr);
                        }
                        logger.info("end-触发器任务-处理sbid={}-类型={}的任务，结果={}",sbid,transferTriggerType(triggerType),delFlag ? "成功" : "失败");
                    }
                }
            });
        }catch (Exception e){
            logger.error("调用触发器任务服务出错-{}",e);
        }
    }

    /**
     * 锁定待处理的产生备案任务的触发数据
     * @param taskLock RecordTriggerHisLock
     * @return true:锁定成功  false:锁定事变
     */
    public boolean recordTriggerLock(RecordTriggerLock taskLock) {
        //设置提取标志
        taskLock.setCurrentTqbz( CommonService.getTqbz());
        if(triggerMapper.rerordTriggerLock(taskLock) > 0){
            logger.info("触发器任务-处理sbid={}-类型={}的任务,锁定成功",taskLock.getSbid(),transferTriggerType(taskLock.getType()));
            return true;
        }
        logger.info("触发器任务-处理sbid={}-类型={}的任务,锁定失败",taskLock.getSbid(),transferTriggerType(taskLock.getType()));
        return false;
    }

    /**
     * 获取总金额、总税额
     * 根据备案业务数据计算总金额、总税额
     * @param recordFirsts  单证备案业务数据
     * @return 总金额、总税额
     */
    public RecordJeSeTotal getJeSeTotal(List<RecordFirst> recordFirsts){
        if(CollectionUtils.isEmpty(recordFirsts)){
            return null;
        }
        RecordJeSeTotal recordJeSeTotal = new RecordJeSeTotal();
        recordJeSeTotal.setJeTotal(recordFirsts.stream().map(RecordFirst :: getJe).reduce(BigDecimal.ZERO,BigDecimal :: add));
        recordJeSeTotal.setSeTotal(recordFirsts.stream().map(RecordFirst :: getSe).reduce(BigDecimal.ZERO,BigDecimal :: add));
        return recordJeSeTotal;
    }

    /**
     * 转换触发器任务类型代码为中文说明
     * @param triggerType 触发器任务类型代码
     * @return 中文说明
     */
    public String transferTriggerType(String triggerType){
        if(StringUtils.isEmpty(triggerType)){
            return null;
        }
        if(TlConstUtil.TRIGGER_TYPE_GEN_RECORD.equals(triggerType)){
            return TlConstUtil.TRIGGER_TYPE_GEN_RECORD_NAME;
        }else if(TlConstUtil.TRIGGER_TYPE_DEC_WITHDRAW.equals(triggerType)){
            return TlConstUtil.TRIGGER_TYPE_DEC_WITHDRAW_NAME;
        }
        return null;
    }

    @Override
    public void recordTriggerHis() {
        RecordTriggerServiceImpl proxy=(RecordTriggerServiceImpl) AopContext.currentProxy();
        List<RecordTriggerHisLock> triggerHisList = null;
        try {
            //锁定待首次查询的数据
            Map<String, Object> param = new HashMap<String, Object>();
            param.put("tqbz", UUID.randomUUID().toString());
            param.put("rn", appProperties.getRecordTriggerLimit()); //每次最大提取数据
            param.put("tqsjBefore", appProperties.getRecordTriggerTqsjBefore());

            //提取锁定的任务(采用乐观锁)
            triggerHisList = triggerHisMapper.recordTriggerList(param);
            //锁定的任务为空，退出
            if(CollectionUtils.isEmpty(triggerHisList)){
                return;
            }
            logger.info("触发产生备案任务(金三)共提取{}条任务",triggerHisList.size());
            // 最大提取次数，默认是10次
            final Integer[] tqcsMax = {appProperties.getRecordTriggerTqcsMax()};
            triggerHisList.forEach((RecordTriggerHisLock triggerHisLock) ->{
                if(recordTriggerHisLock(triggerHisLock)){
                    String bz = null;
                    //删除备案任务触发表标志，默认删除
                    Boolean delFlag = true;
                    //业务主键busikey（命名规则：纳税人识别号|申报业务种类代码|所属时期|申报批次）
                    String busikey = triggerHisLock.getBusikey();
                    // 提取次数
                    Integer tqcs = triggerHisLock.getTqcs() == null ? 0 : triggerHisLock.getTqcs();
                    // 数据来源   0:bjts触发产生  1:同步历史备案任务 2:定时轮询金三数据表
                    String sjly = triggerHisLock.getSjly();
                    // 特殊情况，比如金三中无数据(由于同步问题)，是否需要重试，默认不重试
                    Boolean tryFlag = false;
                    try {
                        String[] busikeyArr = busikey.split("\\|");
                        String nsrsbh = busikeyArr[0]; //税号
                        String sbywzl = busikeyArr[1]; //申报业务种类
                        String sssq = busikeyArr[2]; //所属时期
                        String sbpc = StringUtils.isEmpty(busikeyArr[3]) ? "001" : busikeyArr[3]; //申报批次
                        // 获取局端bjts同户名前缀
                        String dbUserBjts = appProperties.getDbUserBjts();

                        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
                        if(nsrxx == null){
                            throw new BusinessException(1004,"根据税号" + nsrsbh + "未获取到纳税人");
                        }
                        String djxh = nsrxx.getDjxh(); //登记序号
                        if(StringUtils.isEmpty(djxh)){
                            djxh = commonMapper.getDjxhByNsrsbh(nsrsbh, dbUserBjts);
                            if(StringUtils.isEmpty(djxh)){
                                throw new BusinessException("根据税号" + nsrsbh + "未获取到登记序号");
                            }
                        }

                        // 金三查询参数组合(命名规范：登记序号|所属时期|申报批次)
                        String jsCombo= "";
                        jsCombo = djxh + TlConstUtil.IDENTIFIER_VERTICAL + sssq +  TlConstUtil.IDENTIFIER_VERTICAL + sbpc;
                        logger.info("start-触发产生备案任务(金三)-busikey={}的任务",busikey);

                        //获取单证备案任务基础信息
                        RecordJs recordJs = null;
                        recordJs = proxy.queryYwblxxByDjxhSssqSbpc(djxh,sbywzl,sssq,sbpc);
                        if(recordJs != null){
                            RecordBaseInfo recordBaseInfo = new RecordBaseInfo();
                            recordBaseInfo.setBusikey(busikey);
                            recordBaseInfo.setNsrmc(nsrxx.getNsrmc());
                            recordBaseInfo.setNsrsbh(nsrxx.getNsrsbh());
                            recordBaseInfo.setSbywzl(sbywzl);
                            recordBaseInfo.setSbnypc(sssq.concat(TlConstUtil.IDENTIFIER_ROD ).concat(String.format("%03d", Integer.parseInt(sbpc))));
                            recordBaseInfo.setSwjgDm(nsrxx.getSwjgdm());
                            recordBaseInfo.setSbrq(recordJs.getSbrq());
                            recordBaseInfo.setSlrq(recordJs.getSlrq());
                            ICatalogStrategy catalogStrategy = CatalogStrategyContext.getStrategy(TlConstUtil.BJTS_VERSION_4JS);
                            //获取单证备案业务数据
                            List<RecordFirst> recordFirsts = catalogStrategy.generateCatalogFirstV2(jsCombo,sbywzl,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);
                            //获取总金额、总税额(从明细中获取)
                            RecordJeSeTotal recordJeSeTotal = getJeSeTotal(recordFirsts);
                            //单证备案任务核心处理(方法调用在同一个类中，被调用方法使用事务，调用方要使用代理，否则被调用方法的事务会失效)
                            proxy.recordFirstCore(recordBaseInfo,recordJeSeTotal,recordFirsts,sjly);

                            /**
                             * 通过bjts触发器产生的备案数据，并且数据为空（原因可能由于金三数据同步有延迟、或者为零申报）
                             *  需要再次尝试
                             */
                            if (recordJeSeTotal == null  || CollectionUtils.isEmpty(recordFirsts) ){
                                tryFlag = true;
                                delFlag = false;
                                bz = "金三中无数据或为零申报";
                                logger.warn("触发产生备案任务(金三)业务表中无数据或为零申报,busikey={}",busikey);
                            }

                            // 零申报记录日志
                            if (recordJeSeTotal != null && (BigDecimal.ZERO.compareTo(recordJeSeTotal.getJeTotal()) == 0)
                                    && (BigDecimal.ZERO.compareTo(recordJeSeTotal.getSeTotal()) == 0)){
                                delFlag = false;
                                bz = "数据为零申报，不需要生成备案任务";
                                logger.info("触发产生备案任务(金三)数据为零申报，不需要生成备案任务,busikey={}",busikey);
                            }
                        }else{
                            // 金三业务办理信息表中没有数据或者数据已经作废，这里日志进行记录，同时也代表处理成功
                            logger.warn("触发产生备案任务(金三)业务办理信息表无数据或已作废,busikey={}",busikey);
                            throw new BusinessException(ResultCode.BIZ_SBXXHZ_NOT_EXIST_JSXT);
                        }
                    }catch (BusinessException e){
                        logger.error("BusinessException-busikey={}-调用触发产生备案任务(金三)服务出错-{}",busikey,e.getMsg());
                        bz = e.getMsg();
                        delFlag = false;
                        /**
                         *  代码code = 1003 代表根据登记序号、所属时期、申报批次从金三查询的数据为空
                         *  可能由于金三数据库ogg同步的问题，造成查询不到数据，针对该错误，设置重试次数，允许再次进行处理
                         */
                        if (e.getCode() == 1003){
                            tryFlag = true;
                        }
                        /**
                         *  代码code=1004 代表根据税号没有获取到纳税人信息
                         *  可能由于tl_tssh.glxt_bb_shxt_djxx表全量同步，造成没有数据，设置重试次数，允许再次进行处理
                         */
                        if (e.getCode() == 1004){
                            tryFlag = true;
                        }
                    }catch (Exception e){
                        bz = e.toString();
                        delFlag = false;
                        // 未知错误的时候，允许最大的重试次数为5次，防止因为网络异常等造成的问题，每次提取递增10分钟
                        tryFlag = true;
                        tqcsMax[0] = 5;
                        logger.error("Exception-busikey={}-调用触发产生备案任务(金三)服务出错-{}",busikey,e);
                    }finally {
                        // 提取次数+1
                        tqcs = tqcs + 1;
                        // 需要重试，并且提取次数(重试次数小于最大的提取次数，则再次提取)
                        if (tryFlag && tqcs <= tqcsMax[0]){
                            bz = SnippetUtils.cutStringByU8(bz,TlConstUtil.MAX_LENGTH_500);
                            triggerHisMapper.updateTqcsBzByBusikey(busikey,tqcs,bz);
                        }else if (!tryFlag  || (tryFlag && tqcs > tqcsMax[0])){ // 不需要重试 或者(需要重试，并且重试次数已经超过最大提取次数)
                            /**
                             * 删除触发表数据；
                             * 把处理结果写入触发结果表中
                             */
                            TriggerResultProfile resultProfileRequest = new TriggerResultProfile();
                            resultProfileRequest.setBusikey(busikey);
                            TriggerResultProfile resultProfileResponse = resultProfileMapper.selectOne(resultProfileRequest);
                            Boolean insertFlag = false;
                            if(delFlag){
                                resultProfileRequest.setCljg(TlConsUtilV2.TRIGGER_RESULT_SUCCESS);
                                resultProfileRequest.setMsg(TlConstUtil.NOTE_SUCCESS);
                            }else {
                                resultProfileRequest.setCljg(TlConsUtilV2.TRIGGER_RESULT_FAILURE);
                                resultProfileRequest.setMsg( SnippetUtils.cutStringByU8(bz,TlConstUtil.MAX_LENGTH_3000)); // 失败原因
                            }
                            resultProfileRequest.setXgsj(new Date());
                            if (resultProfileResponse == null){
                                resultProfileRequest.setCjsj(new Date());
                                insertFlag = true;
                            }
                            resultProfileRequest.setSjly(sjly);
                            resultProfileRequest.setLcslid(triggerHisLock.getLcslid());
                            // 处理触发任务后置功能
                            proxy.dealTriggerAfter(resultProfileRequest,insertFlag);
                        }
                        logger.info("end-触发产生备案任务(金三)-busikey={}的任务，第{}次提取处理，结果={}",busikey,tqcs,delFlag ? "成功" : "失败");
                    }
                }
            });
        }catch (Exception e){
            logger.error("调用触发产生备案任务(金三)服务出错-{}",e);
        }
    }

    /**
     * 锁定待处理的产生备案任务的触发数据-金三
     * @param taskLock RecordTriggerHisLock
     * @return true:锁定成功  false:锁定事变
     */
    public boolean recordTriggerHisLock(RecordTriggerHisLock taskLock) {
        //设置提取标志
        taskLock.setCurrentTqbz( CommonService.getTqbz());
        if(triggerHisMapper.rerordTriggerHisLock(taskLock) > 0){
            logger.info("触发产生备案任务(金三)-busikey={}的任务,锁定成功",taskLock.getBusikey());
            return true;
        }
        logger.info("触发产生备案任务(金三)-busikey={}的任务,锁定失败",taskLock.getBusikey());
        return false;
    }

    /**
     * 处理触发任务后置功能
     * 1、删除触发表数据；
     * 2、把处理结果写入触发结果表中
     * @param profile  触发任务结果数据
     * @param insertFlag 是否新增标志
     */
    @Transactional(rollbackFor = {Exception.class,BusinessException.class})
    public void dealTriggerAfter(TriggerResultProfile profile, boolean insertFlag){
        // 1、删除触发表数据；
        triggerHisMapper.deleteByBusikey(profile.getBusikey());

        // 2、把处理结果写入触发结果表中
        if (insertFlag){
            resultProfileMapper.insertSelective(profile);
        } else {
            resultProfileMapper.updateByPrimaryKeySelective(profile);
        }
    }

    @Override
    public  List<String> addRecordTrigger(String nsrsbh,Date recordTimeStart,Date recordTimeEnd) {
        RecordTriggerServiceImpl proxy=(RecordTriggerServiceImpl) AopContext.currentProxy();
        //业务主键（命名规则：纳税人识别号|申报业务种类代码|所属时期|申报批次）
        List<String> busikeyList = new ArrayList<>();
        if(recordTimeStart == null){
            logger.error("税号{}资格申请参数：获取备案任务起始时间为空。",nsrsbh);
            return null;
        }
        if(recordTimeEnd == null){
            logger.error("税号{}资格申请参数：获取备案任务截止时间为空。",nsrsbh);
            return null;
        }

        //截止日期加一天（解决截止日期那天查询不出的问题）
        recordTimeEnd = DateTimeUtils.addDay(recordTimeEnd,1);

        //根据税号获取电子档案号
        Nsrxx nsrxx  = commonService.getNsrxx(nsrsbh);
        if(nsrxx == null){
            logger.error("税号{}在tl_tssh中不存在用户信息。",nsrsbh);
            return null;
        }

        String djxh = nsrxx.getDjxh();
        if(StringUtils.isEmpty(djxh)){
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            djxh = commonMapper.getDjxhByNsrsbh(nsrsbh, dbUserBjts);
            if(StringUtils.isEmpty(djxh)){
                logger.error("税号{}不存在登记序号",nsrsbh);
                return null;
            }
        }

        List<RecordJs> recordJsList = proxy.queryYwblxxByDjxhSbsj(djxh,recordTimeStart,recordTimeEnd);
        if(CollectionUtils.isEmpty(recordJsList)){
            return null;
        }
        for(RecordJs recordJs : recordJsList ){
            if(org.apache.commons.lang3.StringUtils.isBlank(recordJs.getSssq()) || "null".equals(recordJs.getSssq()) ){
                logger.warn("税号{}生成触发备案任务(从金三获取)-所属期为空,请求数据(djxh={}-同步时间起={}-同步时间止={});金三返回数据={}",nsrsbh,djxh,recordTimeStart,recordTimeEnd,recordJs.toString());
                continue;
            }
            //业务主键（命名规则：纳税人识别号|申报业务种类代码|所属时期|申报批次）
            String busikey = nsrsbh + TlConstUtil.IDENTIFIER_VERTICAL + recordJs.getSbywzl() + TlConstUtil.IDENTIFIER_VERTICAL + recordJs.getSssq() + TlConstUtil.IDENTIFIER_VERTICAL + recordJs.getSbpc();
            busikeyList.add(busikey);
            if(triggerHisMapper.selectTriggerHisByBusikey(busikey, TlConsUtilV2.TRIGGER_JS_SOURCE_SYNC) == null){
                logger.info("税号{}生成触发备案任务(从金三获取)-{}",nsrsbh, busikey);
                triggerHisMapper.insertTriggerHis(busikey, recordJs.getLcslid(), TlConsUtilV2.TRIGGER_JS_SOURCE_SYNC);
            }
        }
        return busikeyList;
    }

    /**
     * 生成出口业务明细数据
     * @param nsrsbh  纳税人识别号
     * @param djxh  登记序号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param includeGcb 查询结果是否包含过程表
     * @param includeDlzm 查询结果是否包含代理证明号
     */
    public void generateEntryMain(String nsrsbh, String djxh, String sbywzl, String sbnypc,
                                  String includeGcb, String includeDlzm) {
        try {
            //封装生成业务数据需要的请求参数busikey
            // 对于从金三取数是：纳税人识别号|申报业务种类代码|所属时期|申报批次，
            // 对于从tl_bjts用户取数是：sbid|登记序号
            String busikey = "";
            List<RecordFirst> recordFirsts = new ArrayList<>();
            //处理申报年月批次
            String [] sbnypcArr = sbnypc.split("-");
            //所属时期
            String sssq = sbnypcArr[0];
            //申报批次
            String sbpc = sbnypcArr[1];

            busikey = djxh + TlConstUtil.IDENTIFIER_VERTICAL + sssq +  TlConstUtil.IDENTIFIER_VERTICAL + sbpc;
            ICatalogStrategy catalogStrategy = CatalogStrategyContext.getStrategy(TlConstUtil.BJTS_VERSION_4JS);
            // 采用单证备案1.0版本生成出口业务数据
            //  recordFirsts = catalogStrategy.generateCatalogFirst(busikey,sbywzl);
            // 采用单证备案2.0版本生成出口业务数据
            recordFirsts = catalogStrategy.generateCatalogFirstV2(busikey,sbywzl,includeGcb,includeDlzm);

            if(recordFirsts == null || com.tl.common.ext.utils.CollectionUtils.isEmpty(recordFirsts)){
                logger.info("生成出口业务明细数据-税号={}-登记序号={}-申报业务种类={}-申报年月批次={}-busikey={}没有出口业务数据",nsrsbh,djxh,sbywzl,sbnypc,busikey);
                return;
            }
            Date currentDate = CommonService.getCurrentTime();
            //循环处理
            recordFirsts.stream().forEach(item -> {
                //根据纳税人识别号+报关单号查询是否存在数据,不存在，执行新增；存在，执行更新
                EntryMainProfile entryMainProfileReq = new EntryMainProfile();
                entryMainProfileReq.setNsrsbh(nsrsbh);
                entryMainProfileReq.setEntryId(item.getEntryId());
                EntryMainProfile entryMainProfileRes = mainProfileMapper.selectOne(entryMainProfileReq);

                BeanUtils.copyProperties(item,entryMainProfileReq);
                entryMainProfileReq.setUptime(currentDate);
                entryMainProfileReq.setSbywzl(sbywzl);
                if(entryMainProfileRes == null){
                    entryMainProfileReq.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_ENTRY_MAIN)));
                    entryMainProfileReq.setCrtime(currentDate);
                    mainProfileMapper.insertSelective(entryMainProfileReq);
                }else{
                    entryMainProfileReq.setId(entryMainProfileRes.getId());
                    mainProfileMapper.updateByPrimaryKeySelective(entryMainProfileReq);
                }
            });
        }catch (Exception e){
            logger.error("生成出口业务明细数据-税号={}-登记序号={}-申报业务种类={}-申报年月批次={}出错err={}",nsrsbh,djxh,sbywzl,sbnypc,e);
        }
    }

    @Override
    public TriggerResultProfile getTriggerResultByBusikey(String busikey) {
        TriggerResultProfile query = new TriggerResultProfile();
        query.setBusikey(busikey);
        return resultProfileMapper.selectByPrimaryKey(query);
    }

    /**
     * 单证备案任务核心处理
     * 1、生成备案任务表edoc_record_task数据
     * 2、生成备案业务数据，对应edoc_catalog_first表
     * 3、生成出口业务明细数据，对应edoc_entry_main表
     * 4、生成任务记录(任务请求参数格式为{tblname:edoc_record_task，mainid:备案任务表的主键})
     * 5、生成单证备案类型范围表
     * 6、生成消息提醒推送到电子税务局企业端
     *
     * @param recordBaseInfo 基础信息，包括年月批次、申报业务种类等
     * @param recordJeSeTotal  金额税额总数
     * @param recordFirsts 备案业务
     * @param source  调用数据来源   0:bjts触发产生  1:同步历史备案任务
     */
    @Transactional(rollbackFor = {Exception.class,BusinessException.class})
    public void recordFirstCore(RecordBaseInfo recordBaseInfo,RecordJeSeTotal recordJeSeTotal,List<RecordFirst> recordFirsts,String source){
        if( recordJeSeTotal == null  || CollectionUtils.isEmpty(recordFirsts)  ||
                (recordJeSeTotal != null && (BigDecimal.ZERO.compareTo(recordJeSeTotal.getJeTotal()) == 0)  && (BigDecimal.ZERO.compareTo(recordJeSeTotal.getSeTotal()) == 0)) ){
            //查询出来的业务数据为空，比如生产免抵退零申报，对于同步历史备案任务，此时需要向任务池表(rwgl_external中写入一条task_type=003，并且task_status=9已经结束的任务，
            // 目的是判断task_type=002的监控对应的task_type=003是否已经处理完毕（前提是rwgl_external表中必须写入所有task_type=003的数据）。当对应的ask_type=003都已经处理完毕后，才自动关闭task_type=002，详细的判断逻辑在
            // RecordServiceImpl.java中的263行处)
            if (TlConsUtilV2.TRIGGER_JS_SOURCE_SYNC.equals(source)){
                taskService.insertTaskRecord(recordBaseInfo.getNsrsbh(),recordBaseInfo.getBusikey());
            }
            return;
        }

        //备案序号
        String baxh = null;
        //备案任务主键
        Long recordTaskId = null;
        //备案状态
        String bazt = TlConstUtil.RECORD_BAZT_TODO;
        Date currentDate = CommonService.getCurrentTime();
        String nsrsbh = recordBaseInfo.getNsrsbh();
        //根据nsrsbh、sbywzl、sbnypc查询是否已经存在备案任务的数据
        RecordTaskProfile recordTaskReq = new RecordTaskProfile();
        recordTaskReq.setNsrsbh(nsrsbh);
        recordTaskReq.setSbywzl(recordBaseInfo.getSbywzl());
        recordTaskReq.setSbnypc(recordBaseInfo.getSbnypc());
        int recordTaskCount = taskProfileMapper.selectCount(recordTaskReq);
        if(recordTaskCount == 0){ //新增
            recordTaskId = tpCommonService.nextVal(TlConstUtil.TABLE_RECORD_TASK);
            baxh = UUID.randomUUID().toString();
        }else{
            List<RecordTaskProfile> recordTaskRes = taskProfileMapper.select(recordTaskReq);
            if(!CollectionUtils.isEmpty(recordTaskRes)) {
                RecordTaskProfile recordTaskSingle = recordTaskRes.get(0);
                recordTaskId = recordTaskSingle.getId().longValue();
                baxh = recordTaskSingle.getBaxh();
                bazt = recordTaskSingle.getBazt();
            }
        }

        //1、处理备案任务表edoc_record_task
        RecordTaskProfile recordTaskProfile = new RecordTaskProfile();
        BeanUtils.copyProperties(recordBaseInfo,recordTaskProfile);
        recordTaskProfile.setId(BigDecimal.valueOf(recordTaskId));
        recordTaskProfile.setBaxh(baxh);
        recordTaskProfile.setBazt(bazt);
        recordTaskProfile.setJeTotal(recordJeSeTotal.getJeTotal());
        recordTaskProfile.setSeTotal(recordJeSeTotal.getSeTotal());
        recordTaskProfile.setBaqx(org.apache.commons.lang3.time.DateUtils.addDays(currentDate, appProperties.getDeadLineDays())); // 备案期限
        recordTaskProfile.setSbqx(org.apache.commons.lang3.time.DateUtils.addDays(currentDate, appProperties.getDeadLineDays())); //上报期限
        // 增加应备案业务笔数
        recordTaskProfile.setCkywbs(recordFirsts.size());
        if(recordTaskCount == 0){
            recordTaskProfile.setCreatTime(currentDate);
            taskProfileMapper.insertSelective(recordTaskProfile);
        }else{
            taskProfileMapper.updateByPrimaryKeySelective(recordTaskProfile);
        }

        //2、生成备案业务数据，对应edoc_catalog_first表
        //3、生成出口业务明细数据，对应edoc_entry_main表
        if(!CollectionUtils.isEmpty(recordFirsts)){
            String finalBaxh = baxh;
            //根据纳税人识别号和备案序号删除备案业务表
            CatalogFirstProfile firstDelete  = new CatalogFirstProfile();
            firstDelete.setNsrsbh(recordBaseInfo.getNsrsbh());
            firstDelete.setBaxh(finalBaxh);
            firstProfileMapper.delete(firstDelete);

            //循环处理
            recordFirsts.stream().forEach(item -> {
                //新增生成备案业务数据
                CatalogFirstProfile firstProfile  = new CatalogFirstProfile();
                BeanUtils.copyProperties(item,firstProfile);
                firstProfile.setBaxh(finalBaxh);
                firstProfile.setNsrsbh(recordBaseInfo.getNsrsbh());
                firstProfile.setSbnypc(recordBaseInfo.getSbnypc());
                firstProfile.setSbrq(recordBaseInfo.getSbrq());
                firstProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_CATALOG_FIRST)));
                firstProfileMapper.insertSelective(firstProfile);

                //处理出口业务明细数据
                //根据纳税人识别号+报关单号查询是否存在数据,不存在，执行新增；存在，执行更新
                EntryMainProfile entryMainProfileReq = new EntryMainProfile();
                entryMainProfileReq.setNsrsbh(nsrsbh);
                entryMainProfileReq.setEntryId(item.getEntryId());
                EntryMainProfile entryMainProfileRes = mainProfileMapper.selectOne(entryMainProfileReq);

                BeanUtils.copyProperties(item,entryMainProfileReq);
                entryMainProfileReq.setUptime(currentDate);
                entryMainProfileReq.setSbywzl(recordBaseInfo.getSbywzl());
                if(entryMainProfileRes == null){
                    entryMainProfileReq.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_ENTRY_MAIN)));
                    entryMainProfileReq.setCrtime(currentDate);
                    mainProfileMapper.insertSelective(entryMainProfileReq);
                }else{
                    entryMainProfileReq.setId(entryMainProfileRes.getId());
                    entryMainProfileReq.setCrtime(entryMainProfileRes.getCrtime());
                    mainProfileMapper.updateByPrimaryKey(entryMainProfileReq);
                }
            });
        }

        //4、生成任务记录
        //组装任务请求报文{tblname:edoc_record_task,mainid:recordTaskId,sbid:申报id}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_RECORD_TASK);
        taskReq.setMainid(recordTaskId);
        taskReq.setSbid(recordBaseInfo.getSbid());
        taskReq.setBusikey(recordBaseInfo.getBusikey());
        taskService.taskPush(TlConstUtil.TASK_RECORD_GENERATE,recordBaseInfo.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));

        //5、生成单证备案类型范围表
        Date sbrq = recordBaseInfo.getSbrq();
        // 启用新版单证备案日期标志，默认不启用新版本，(只要有一条在启用日期T之后，则新增单证0103和0105都必备）
        boolean useNewVersionCheck = false;
        // 如果申报日期为空，则默认新增单证出口合同（0103）和委托报关单据（0105）必备
        if(sbrq == null){
            useNewVersionCheck = true;
        }
        // 只要有一条报关单的申报日期在启用日期T之后，则新增单证0103和0105都必备
        if (sbrq.after(DateUtilSelf.strToDate(appProperties.getUseNewDzbaVersionDate(),DateUtilSelf.standard))){
            useNewVersionCheck = true;
        }

        /**
         *  先根据备案序号删除单证类型索引表,然后新增
         */
        IndexRangeProfile delRange = new IndexRangeProfile();
        delRange.setBaxh(baxh);
        rangeProfileMapper.delete(delRange);

        List<CatalogIndexRange> rangeList = commonMapper.indexRangeTemplateList(recordBaseInfo.getSwjgDm());
        if(!CollectionUtils.isEmpty(rangeList)){
            String finalBaxh1 = baxh;
            boolean finalUseNewVersionCheck = useNewVersionCheck;
            rangeList.stream().forEach(item -> {
                IndexRangeProfile indexRangeProfile = new IndexRangeProfile();
                BeanUtils.copyProperties(item,indexRangeProfile);
                indexRangeProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INDEX_RANGE)));
                indexRangeProfile.setBaxh(finalBaxh1);
                indexRangeProfile.setNsrsbh(recordBaseInfo.getNsrsbh());
                indexRangeProfile.setCrtime(currentDate);

                /**
                 *  如果没有启用新版单证备案
                 */
                if (!finalUseNewVersionCheck) {
                    // 新增单证出口合同（0103）和委托报关单据（0105）非必备
                    if ( TlConstUtil.DZLX_CKHT.equals(item.getEdocType()) ||
                            TlConstUtil.DZLX_WTBGDJ.equals(item.getEdocType())) {
                        indexRangeProfile.setEdocFlag(TlConstUtil.INSPECT_NEEDFLAG_NO);
                    }
                    // 出口货物装货单（0102）必备
                    if (TlConstUtil.DZLX_CKHWZH.equals(item.getEdocType())) {
                        indexRangeProfile.setEdocFlag(TlConstUtil.INSPECT_NEEDFLAG_YES);
                    }
                }
                rangeProfileMapper.insertSelective(indexRangeProfile);
            });
        }
        //发送通知（老电局便捷退税停用，于2024-11-22取消发送）
//        if(recordTaskCount == 0){
//            //6、生成消息提醒推送到电子税务局企业端
//            NoticeDTO noticeDTO = new NoticeDTO();
//            Long noticeId = tpCommonService.nextVal(TlConstUtil.TABLE_FG_NOTICE_QY_MAIN);
//            //获取税务机关简称
//            String swjgmc = commonService.getSwjgJcBySwjgDm(recordBaseInfo.getSwjgDm());
//            noticeDTO.setNoticeId(noticeId);
//            // title  eg:您的202201-001批次单证备案任务已于2022-03-15创建，请按时处理。
//            noticeDTO.setTitle(String.format("%s,您的%s批次单证备案任务已于%s创建，请按时处理。",recordBaseInfo.getNsrmc(), recordBaseInfo.getSbnypc(), DateUtilSelf.format(currentDate,DateUtilSelf.standard)));
//            noticeDTO.setReleaseUser(swjgmc);
//            noticeDTO.setReleaseSwjg(swjgmc);
//            noticeDTO.setReleaseTime(currentDate);
//            noticeDTO.setQybj(TlConstUtil.WHETHER_YES);
//            noticeDTO.setNsrdzdahSet(recordBaseInfo.getNsrdzdah().toString());
//            noticeDTO.setContent("您提交的"  + CommonService.swywbDm2Name(recordBaseInfo.getSbywzl()) + "(" + recordBaseInfo.getSbnypc() +")已经成功受理，请按有关政策文件规定，完成本次申报出口货物的单证备案工作");
//            noticeService.publishNotice2Yun(noticeDTO);
//        }
    }

    /**
     * 申报撤回核心方法
     * 生成任务记录(任务请求参数格式为{tblname:edoc_record_task，mainid:备案任务表的主键})
     * @param recordBaseInfo
     * @param sbchSjly 申报撤回数据来源
     */
    @Transactional(rollbackFor = {Exception.class,BusinessException.class})
    public int declarationWithdrawCore(RecordBaseInfo recordBaseInfo, String sbchSjly){
        //备案任务主键
        Long recordTaskId = null;
        //根据nsrsbh、sbywzl、sbnypc查询是否已经存在备案任务的数据
        RecordTaskProfile recordTaskReq = new RecordTaskProfile();
        recordTaskReq.setNsrsbh(recordBaseInfo.getNsrsbh());
        recordTaskReq.setSbywzl(recordBaseInfo.getSbywzl());
        recordTaskReq.setSbnypc(recordBaseInfo.getSbnypc());
        int recordTaskCount = taskProfileMapper.selectCount(recordTaskReq);
        if (recordTaskCount == 0) {
            logger.warn("不存在备案任务数据，不生成申报撤回任务");
              return 0;
        } else {
            List<RecordTaskProfile> recordTaskRes = taskProfileMapper.select(recordTaskReq);
            if(!CollectionUtils.isEmpty(recordTaskRes)) {
                RecordTaskProfile recordTaskSingle = recordTaskRes.get(0);
                recordTaskId = recordTaskSingle.getId().longValue();
            }
        }

        //组装任务请求报文{tblname:edoc_record_task,mainid:recordTaskId,sbid:申报id}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_RECORD_TASK);
        taskReq.setMainid(recordTaskId);
        taskReq.setSbid(recordBaseInfo.getSbid());
        taskService.taskPush(TlConstUtil.TASK_DECLARATION_WITHDRAW_GENERATE,recordBaseInfo.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));

        /**
         *  保存撤回申报任务结果表
         */
        DeclareWithdrawResultProfile resultQuery = new DeclareWithdrawResultProfile();
        resultQuery.setBusikey(recordBaseInfo.getBusikey());
        DeclareWithdrawResultProfile result = withdrawResultProfileMapper.selectByPrimaryKey(resultQuery);
        if (result == null) {
            result = new DeclareWithdrawResultProfile();
            result.setBusikey(recordBaseInfo.getBusikey());
            result.setSjly(sbchSjly);
            result.setCjsj(new Date());
            result.setXgsj(new Date());
            return withdrawResultProfileMapper.insertSelective(result);
        } else {
            result.setSjly(sbchSjly);
            result.setXgsj(new Date());
            return withdrawResultProfileMapper.updateByPrimaryKeySelective(result);
        }
    }

    /**
     *  备案业务数据增加
     * @param recordFirst 备案业务
     * @param hgbgdInfo 报关单数据
     */
    public void recordFirstAddHgbgdInfo(RecordFirst recordFirst, HgbgdInfo hgbgdInfo){
        BeanUtils.copyProperties(hgbgdInfo,recordFirst);
        //处理从字典代码查询字典名称
        recordFirst.setCusTrafModeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_YSFS,recordFirst.getCusTrafMode()),TlConstUtil.MAX_LENGTH_30));
        recordFirst.setSupvModeCodeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_MYFS,recordFirst.getSupvModeCode()),TlConstUtil.MAX_LENGTH_30));
        recordFirst.setCusTradeNationCodeName(SnippetUtils.cutStringByU8(commonMapper.getGbNameByCode(recordFirst.getCusTradeNationCode()),TlConstUtil.MAX_LENGTH_70));
    }

    /**
     *  校验并处理字典表中文长度
     *  包括生产销售单位社会信用代码、运输方式名称、/贸易方式名称、贸易国别(地区)名称
     * @param businessDB
     */
    public void correctDictNameLength(InspectBusinessDB businessDB){
        //处理从字典代码查询字典名称
        businessDB.setCusTrafModeName(SnippetUtils.cutStringByU8(businessDB.getCusTrafModeName(),TlConstUtil.MAX_LENGTH_30));
        businessDB.setSupvModeCodeName(SnippetUtils.cutStringByU8(businessDB.getSupvModeCodeName(),TlConstUtil.MAX_LENGTH_30));
        businessDB.setCusTradeNationCodeName(SnippetUtils.cutStringByU8(businessDB.getCusTradeNationCodeName(),TlConstUtil.MAX_LENGTH_70));
    }

    /**
     * 获取报关单相关的数据
     * @param bgdh 18位报关单号
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public HgbgdInfo getBgdData3(String bgdh){
        return ((IShxtService)SpringContextUtil.getBean(IShxtService.class)).getBgdDataBjts3(bgdh);
    }

    /**
     * 根据登记序号，所属时期、申报批次查询金三业务信息数据
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sssq 所属时期
     * @param sbpc 申报批次
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public RecordJs queryYwblxxByDjxhSssqSbpc(String djxh,String sbywzl,String sssq,String sbpc){
        return triggerHisMapper.queryYwblxxByDjxhSssqSbpc(djxh,sbywzl,sssq,Integer.valueOf(sbpc));
    }

    /**
     * 根据登记序号、申报时间获取业务主键信息(生产免抵退、外贸免退税)
     * @param djxh 登记序号
     * @param recordTimeStart 所属时期
     * @param recordTimeEnd 申报批次
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public  List<RecordJs> queryYwblxxByDjxhSbsj(String djxh,Date recordTimeStart,Date recordTimeEnd){
        return  triggerHisMapper.queryYwblxxByDjxhSbsj(djxh,recordTimeStart,recordTimeEnd);
    }

    /**
     * 获取报关单相关的数据
     * 从报关单表中获取数据，如果获取不到，则从代理证明号表中获取
     * @param djxh 金三登记序号
     * @param entryId 18位报关单号/代理证明号码
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public HgbgdInfo getBgdData4(String djxh,String entryId){
        try{
            // 从金三报关单表中获取数据
            HgbgdInfo hgbgdInfo = ((IShxtService)SpringContextUtil.getBean(IShxtService.class)).getBgdDataBjts4(djxh,entryId);
            // 如果取不到数据，则从代理证明号表中取数据
            if (hgbgdInfo == null){
                hgbgdInfo = ((IShxtService)SpringContextUtil.getBean(IShxtService.class)).getBgdDataBjts4FromDlzm(djxh,entryId);
                // 赋值代理证明号
                if (hgbgdInfo != null){
                    hgbgdInfo.setDlzmh(entryId);
                }
            }
            if (hgbgdInfo == null){
                logger.warn("获取报关单相关的数据为空，参数[登记序号={}-entryId={}]。");
            }
            return hgbgdInfo;
        }catch (Exception e){
            logger.error("获取报关单相关的数据出错,登记序号={}-报关单/代理证明号={}-错误信息-err={}",djxh,entryId ,e);
            throw new BusinessException("获取报关单相关的数据出错");
        }
    }
}
