package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.RecordTriggerHisMapper;
import com.tl.bjts.swgl.dzba.dao.profile.DeclareWithdrawResultProfileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.EdocAutoTimeProfileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.TriggerResultProfileMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.model.bo.CktsTyYwblxxBO;
import com.tl.bjts.swgl.dzba.model.bo.NsrxxEdocApplyBO;
import com.tl.bjts.swgl.dzba.model.domain.EdocAutoTimeProfile;
import com.tl.bjts.swgl.dzba.model.domain.TriggerResultProfile;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordBaseInfo;
import com.tl.bjts.swgl.dzba.service.IRecordScheduleService;
import com.tl.bjts.swgl.dzba.service.IRecordService;
import com.tl.bjts.swgl.dzba.utils.DateUtilSelf;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV3;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tl.bjts.swgl.dzba.dao.ScheduleMapper;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author : likun
 * @description : 定时生成备案任务服务实现类
 * @date : 2024/7/9 11:13
 */
@Service
public class RecordScheduleServiceImpl implements IRecordScheduleService {
    private static final Logger LOGGER = LoggerFactory.getLogger(RecordScheduleServiceImpl.class);
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private AppProperties appProperties;
    @Autowired
    private RecordTriggerHisMapper triggerHisMapper;
    @Autowired
    private TriggerResultProfileMapper triggerResultProfileMapper;
    @Autowired
    private DeclareWithdrawResultProfileMapper withdrawResultProfileMapper;
    @Autowired
    private RecordTriggerServiceImpl recordTriggerService;
    @Autowired
    private EdocAutoTimeProfileMapper autoTimeProfileMapper;
    @Autowired
    private TPCommonService tpCommonService;
    @Autowired
    private IRecordService recordService;

    @Override
    public void generateBarwAndSbchrw() {
        /**
         *  获取上次处理时间
         *  首次处理的时候为空，从配置中心获取（为新版出口退税上线时间），否则从数据表中获取
         */
        Date dealTimeLast = null;
        EdocAutoTimeProfile query = new EdocAutoTimeProfile();
        query.setDealType(TlConsUtilV3.AUTO_TIME_TYPE_BARW_SBCHRW);
        EdocAutoTimeProfile result = autoTimeProfileMapper.selectOne(query);
        if (result != null && result.getDealTime() != null) {
            dealTimeLast = result.getDealTime();
        } else {
            dealTimeLast = TlDateUtils.parseString2Date(appProperties.getDealTimeForBarwAndSbchrw(), DateUtilSelf.standard);
        }

        /**
         *  获取当前处理时间
         *  以数据库时间为准
         */
        Date dealTimeCur = CommonService.getCurrentTime();

        /**
         *  初次处理的时候，获取金三数据表的处理时间间隔较大，一次提取数据量很大，存在隐患。
         *  这里拆分为最大间隔为1天，多次处理
         */
        while (dealTimeLast.before(dealTimeCur)) {
            Date next24HourMark = TlDateUtils.addDay(dealTimeLast, 1);
            if (next24HourMark.after(dealTimeCur)) {
                next24HourMark = dealTimeCur;
            }
            generateBarwAndSbchrwCore(dealTimeLast, next24HourMark, true);
            dealTimeLast = next24HourMark;
        }
    }

    /**
     *  生成备案任务和申报撤回任务核心方法
     * @param dealTimeLast 上次处理时间
     * @param dealTimeCur 当前处理时间
     * @param saveTimeFlag 是否更新处理时间,自动任务时更新，手工触发不更新
     */
    @Override
    public int generateBarwAndSbchrwCore(Date dealTimeLast, Date dealTimeCur, boolean saveTimeFlag) {
        LOGGER.info("处理时间起【{}】,处理时间止【{}】", TlDateUtils.format(dealTimeLast, DateUtilSelf.FULL), TlDateUtils.format(dealTimeCur, DateUtilSelf.FULL));
        /**
         * 从金三数据表获取业务办理信息数据列表
         *  限制条件：
         *    1、只获取生产免抵退税和外贸免退税
         *    2、主流程受理id=流程受理id,不考虑分流
         *    3、受理通知书日期非空
         *    4、修改（录入）日期在上次处理时间与当前处理时间之间
         *  额外条件
         *    对登记序号+所属时期+申报批次分组获取启动时间最晚的数据
         *  查询脚本在线上已经进行验证，执行时间在55秒左右
         */
        try {
            RecordScheduleServiceImpl proxy= (RecordScheduleServiceImpl) AopContext.currentProxy();
            List<CktsTyYwblxxBO> ywblxxList = proxy.listCktsTyYwblxx(dealTimeLast, dealTimeCur);
            if (CollectionUtils.isEmpty(ywblxxList)) {
                LOGGER.info("不存在满足条件的业务办理信息（金三）");
                return 0;
            }
            LOGGER.info("共获取满足条件的业务办理信息（金三）数据{}条", ywblxxList.size());
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("获取业务办理信息数据:{}", GsonUtils.getDefaultGson().toJson(ywblxxList));
            }

            /**
             * 1、作废标志为Y，生成申报撤回任务
             * 2、作废标志为N, 存在以下3种情况：
             *    2.1、 当存在edoc_record_task数据并且EDOC_RECORD_TRIGGER_RESULT中的lcslid和查询记录一致时，表示已经存在备案目录相关的数据，不做任何处理
             *    2.2、 当存在edoc_record_task数据并且EDOC_RECORD_TRIGGER_RESULT中的lcslid和查询记录不一致时，表示存在申报作废的数据，
             *          此时依次生成申报撤回任务和备案任务。这种情况能解决作废分流的问题
             *    2.3、 其他情况下生成备案任务
             */
            String dbUserTssh = appProperties.getDbUserTssh();
            String dbUserAdmin = appProperties.getDbUserAdmin();
            for (CktsTyYwblxxBO ywblxxBo : ywblxxList) {
                String djxh = ywblxxBo.getDjxh();
                try {
                    List<NsrxxEdocApplyBO> edocApplyBoList = scheduleMapper.getEdocApplyByDjxh(djxh, dbUserTssh, dbUserAdmin);
                    if (CollectionUtils.isEmpty(edocApplyBoList)) {
                        LOGGER.warn("登记序号：{}未开通备案单证，不生产备案任务", djxh);
                        continue;
                    }
                    NsrxxEdocApplyBO edocApplyBo = edocApplyBoList.get(0);
                    // 未开通备案单证，不生产备案任务，退出当前循环
                    if (!Objects.equals(TlConstUtil.APPLY_RESULT_PASS, edocApplyBo.getResult())) {
                        LOGGER.warn("登记序号：{}未开通备案单证，不生产备案任务", djxh);
                        continue;
                    }
                    // 业务主键，组成规则：税号|申报业务种类|所属时期|申报批次
                    String busikey = edocApplyBo.getNsrsbh() + TlConstUtil.IDENTIFIER_VERTICAL +
                            ywblxxBo.getSbywzl() + TlConstUtil.IDENTIFIER_VERTICAL +
                            ywblxxBo.getSsq() + TlConstUtil.IDENTIFIER_VERTICAL +
                            ywblxxBo.getSbpc();
                    LOGGER.info("------业务主键：{},开始处理------", busikey);
                    if (Objects.equals(TlConstUtil.WHETHER_YES, ywblxxBo.getZfbz())) {
                        if (saveTimeFlag) {
                            // 1、作废标志为Y，生成申报撤回任务
                            LOGGER.info("生产申报撤回任务");
                            // 生成申报撤回任务
                            judgeAndGenerateDeclareWithdraw(edocApplyBo.getNsrsbh(), busikey, ywblxxBo);
                        } else {
                            LOGGER.info("手工补偿不生产申报撤回任务");
                        }
                    } else {
                        // 2、作废标志为N, 存在以下3种情况：
                        // 获取备案任务数量
                        int countRecordTask = recordService.countRecordTaskByNsrsbhSbywzlSbnypc(edocApplyBo.getNsrsbh(), ywblxxBo.getSbywzl(), ywblxxBo.getSbnypc());
                        // 获取生成备案任务结果表数据
                        TriggerResultProfile triggerResult = recordTriggerService.getTriggerResultByBusikey(busikey);
                        // 2.1、 当存在edoc_record_task数据并且EDOC_RECORD_TRIGGER_RESULT中的lcslid和查询记录一致时，表示已经存在备案目录相关的数据，不做任何处理
                        if (countRecordTask > 0 && triggerResult != null && StringUtils.isNotBlank(triggerResult.getLcslid()) && Objects.equals(ywblxxBo.getLcslid(), triggerResult.getLcslid())) {
                            LOGGER.info("已存在备案任务，流程实例id未变化，不再生产备案触发任务");
                            continue;
                        } else if (countRecordTask > 0 && triggerResult != null && StringUtils.isNotBlank(triggerResult.getLcslid()) && !Objects.equals(ywblxxBo.getLcslid(), triggerResult.getLcslid())) {
                            if (saveTimeFlag) {
                                // 2.2、 当存在edoc_record_task数据并且EDOC_RECORD_TRIGGER_RESULT中的lcslid和查询记录不一致时，表示存在申报作废的数据，
                                // 此时依次生成申报撤回任务和备案任务。这种情况能解决作废分流的问题
                                LOGGER.info("已存在备案任务，流程实例id发生变化，依次生产申报撤回任务和备案触发任务");
                                // 生成申报撤回任务
                                judgeAndGenerateDeclareWithdraw(edocApplyBo.getNsrsbh(), busikey, ywblxxBo);
                                // 生成备案任务（延迟处理，保障先处理申报撤回任务）
                                judgeAndGenerateRecordTask(busikey, ywblxxBo.getLcslid(), true);
                            } else {
                                LOGGER.info("手工补偿已存在备案任务，流程实例id发生变化，不生产申报撤回任务和备案触发任务");
                            }
                        } else {
                            // 2.3、 其他情况下生成备案任务
                            LOGGER.info("生产备案触发任务");
                            // 生成备案任务
                            judgeAndGenerateRecordTask(busikey, ywblxxBo.getLcslid(), false);
                        }
                    }
                    LOGGER.info("------业务主键：{},处理结束------", busikey);
                } catch (Exception e) {
                    LOGGER.error("[djxh:{}]生产备案任务失败, 业务数据:{},错误信息", djxh, GsonUtils.getDefaultGson().toJson(ywblxxBo), e);
                }
            }
            return ywblxxList.size();
        } catch (Exception e) {
            LOGGER.error("生产备案任务失败：", e);
        } finally {
            if (saveTimeFlag) {
                // 更新处理时间
                saveEdocAutoTime(TlConsUtilV3.AUTO_TIME_TYPE_BARW_SBCHRW, dealTimeCur);
            }
        }
        return 0;
    }

    /**
     * 保存定时任务处理后时间
     * @param dealType 处理类型
     * @param dealTime 处理时间
     */
    private void saveEdocAutoTime(String dealType, Date dealTime) {
        EdocAutoTimeProfile query = new EdocAutoTimeProfile();
        query.setDealType(dealType);
        EdocAutoTimeProfile result = autoTimeProfileMapper.selectOne(query);
        if (result == null) {
            EdocAutoTimeProfile insertProfile = new EdocAutoTimeProfile();
            insertProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_AUTO_TIME)));
            insertProfile.setDealType(dealType);
            insertProfile.setDealTime(dealTime);
            autoTimeProfileMapper.insertSelective(insertProfile);
        } else {
            EdocAutoTimeProfile updateProfile = new EdocAutoTimeProfile();
            updateProfile.setId(result.getId());
            updateProfile.setDealTime(dealTime);
            autoTimeProfileMapper.updateByPrimaryKeySelective(updateProfile);
        }
    }

    /**
     *  判断并生产备案触发任务
     * @param busikey 业务主键
     * @param lcslid 流程实例id
     * @param delay 生成备案任务是否延迟标志  true/false
     */
    private void judgeAndGenerateRecordTask(String busikey, String lcslid, boolean delay) {
        /**
         *  判断并生产备案触发任务，然后交由已有的生成备案任务机制
         */
        String triggerHisFlag = triggerHisMapper.selectTriggerHisByBusikey(busikey, null);
        if (StringUtils.isBlank(triggerHisFlag)) {
            int count = 0;
            if (delay) {
                // 通过赋值提取标志，提取时间（当前时间）达到延迟处理的目的
                count = triggerHisMapper.insertTriggerJsDelay(busikey, CommonService.getTqbz(), lcslid, TlConsUtilV2.TRIGGER_JS_SOURCE_SCHEDULE);
            } else {
                count = triggerHisMapper.insertTriggerHis(busikey, lcslid, TlConsUtilV2.TRIGGER_JS_SOURCE_SCHEDULE);
            }
            if (count == 0) {
                LOGGER.warn("生产备案触发任务失败！");
            }
            LOGGER.info("生产备案触发任务成功");
        } else {
            LOGGER.info("备案触发任务已存在,不需要生成！");
        }
    }

    /**
     *  判断并生产申报撤回任务
     * @param nsrsbh 纳税人识别号
     * @param busikey 业务主键
     */
    private void judgeAndGenerateDeclareWithdraw(String nsrsbh, String busikey, CktsTyYwblxxBO ywblxx) {
        // 新版电子税务局出口退税正式上线时间至该定时轮询金三表正式上线期间的申报撤回任务不再生成，避免影响之前的备案任务
//        Date zfrq = ywblxx.getZfrq();
//        if (zfrq == null) {
//            LOGGER.info("生产申报撤回任务失败，作废时间为空");
//            return;
//        }
        /**
         *  判断并生产申报撤回任务，交由原有机制
         */
        RecordBaseInfo recordBaseInfo = new RecordBaseInfo();
        recordBaseInfo.setNsrsbh(nsrsbh);
        recordBaseInfo.setSbywzl(ywblxx.getSbywzl());
        recordBaseInfo.setSbnypc(ywblxx.getSsq() + TlConstUtil.IDENTIFIER_ROD + ywblxx.getSbpc());
        recordBaseInfo.setSbid(null);
        recordBaseInfo.setBusikey(busikey);
        int count = recordTriggerService.declarationWithdrawCore(recordBaseInfo, TlConsUtilV3.DECLARE_WITHDRAW_SJLY_SCHEDULE);
        if (count > 0) {
            LOGGER.info("生产申报撤回任务成功!");
        } else {
            LOGGER.info("不存在备案任务数据，不生成申报撤回任务!");
        }
    }

    /**
     *  获取纳税人的在处理时间之内的业务办理信息列表
     * @param dealTimeLast 上次处理时间
     * @param dealTimeCur 当前处理时间
     * @return 业务办理信息列表
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<CktsTyYwblxxBO> listCktsTyYwblxx(Date dealTimeLast, Date dealTimeCur) {
        return scheduleMapper.listCktsTyYwblxx(dealTimeLast, dealTimeCur);
    }
}
