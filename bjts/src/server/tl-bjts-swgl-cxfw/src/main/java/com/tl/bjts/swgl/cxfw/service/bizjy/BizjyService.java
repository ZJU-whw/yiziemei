package com.tl.bjts.swgl.cxfw.service.bizjy;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.conf.BizjyProperties;
import com.tl.bjts.swgl.cxfw.dao.InspectYearMapper;
import com.tl.bjts.swgl.cxfw.dao.InterfaceSendDataModelMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceSendDataModel;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.*;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceSendLogModel;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.ProjectBusinessQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.ProjectBusinessVO;
import com.tl.bjts.swgl.cxfw.service.InterfaceLogService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @description 便捷退税系统AI比对业务服务
 * @author: mmf
 * @date: 2026-04-20
 **/
@Service
public class BizjyService {

    private static final Logger LOGGER = LoggerFactory.getLogger(BizjyService.class);

    private static final Gson GSON = new Gson();

    /**
     * 业务代码 - AI比对同步
     */
    private static final String BIZ_CODE_AI_SYNC = "AI_COMPARE";
    private static final String BIZ_CODE_CROSS_CHECK = "CROSS_CHECK";
    private static final String BIZ_CODE_AI_REVIEW = "AI_REVIEW";
    private static final String BIZ_CODE_BUSINESS_SYNC = "BUSINESS_SYNC";

    @Resource
    private BizjyAiCompareRemoteService aiCompareRemoteService;
    @Resource
    private InterfaceLogService interfaceLogService;
    @Resource
    BizjyProperties bizjyProperties;
    @Resource
    private CommonService commonService;
    @Resource
    private InspectYearMapper inspectYearMapper;
    @Resource
    private InterfaceSendDataModelMapper interfaceSendDataModelMapper;

    /**
     * 触发AI比对
     * <p>
     * 调用前会先通过请求报文的Hash判断是否已存在相同请求，
     * 如果存在则使用相同的bizId，避免同一笔业务重复触发。
     * </p>
     *
     * @param requestBody 请求报文字符串（用于日志记录）
     * @return 第三方返回的响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjySyncResponse triggerAiCompare(BizjyAiCompareDTO dto, String requestBody) {

        String projectSeq = dto.getProjectSeq();
        String taxpayerId = dto.getTaxpayerId();


        LOGGER.info("【触发AI比对】projectSeq: {}, taxpayerId: {}", projectSeq, taxpayerId);

        // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
        String externalRequestId = UUID.randomUUID().toString();
        
        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        // 3. 查询是否存在已调用的记录（通过SIGN字段判断）
        InterfaceSendLogModel existingLog = findExistingLogBySign(requestHash, BIZ_CODE_AI_SYNC);
        // 4. 处理幂等逻辑
        if (existingLog != null) {
            if(TlConst.CLBZ_N.equals(existingLog.getClbz())){
                LOGGER.info("【触发AI比对】发现已存在记录，复用externalRequestId: {}", externalRequestId);
                externalRequestId = existingLog.getBizid();
            }else {
                return null;
            }
        } else {
            LOGGER.info("【触发AI比对】未发现已存在记录，使用新externalRequestId: {}", externalRequestId);
        }

        // 5. 调用远程接口
        BizjySyncResponse response ;
        try {
            if (existingLog == null) {
                saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_AI_SYNC);
            }
            // 调用AI比对远程服务
            response = aiCompareRemoteService.triggerAiCompare(projectSeq, taxpayerId, externalRequestId);

            updateRespLog(externalRequestId, new Gson().toJson(response),"1",parseISO8601ToDate(response.getAcceptedAt()));

            LOGGER.debug("【触发AI比对成功】jobId: {}, status: {}",
                    response != null ? response.getJobId() : "null",
                    response != null ? response.getStatus() : "null");

            return response;

        }catch (Exception e) {
            LOGGER.error("【触发AI比对异常】", e);
            updateLog(externalRequestId, "9");
            throw new BusinessException("AI比对触发异常: " + e.getMessage());
        }
    }

    /**
     * 将 ISO 8601 格式的日期字符串转换为 Java 的 Date 对象
     * 支持格式：2026-04-23T18:20:16+08:00、2026-04-23T10:20:16Z
     * @param dateString
     * @return
     */
    private static Date parseISO8601ToDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        try {
            // 使用支持时区偏移的格式化器解析
            java.time.ZonedDateTime zonedDateTime = java.time.ZonedDateTime.parse(dateString);
            return Date.from(zonedDateTime.toInstant());
        } catch (Exception e) {
            // 尝试使用 Instant 解析（处理标准 UTC 格式）
            try {
                java.time.Instant instant = java.time.Instant.parse(dateString);
                return Date.from(instant);
            } catch (Exception ex) {
                LOGGER.warn("【日期解析失败】dateString: {}", dateString, ex);
                return null;
            }
        }
    }


    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public void checkProject(String projectSeq,Long busid, String qxdm) {
        ProjectBusinessQueryDTO request = new ProjectBusinessQueryDTO();
        request.setId(Long.parseLong(projectSeq));
        request.setSwjgdm(qxdm);
        request.setBusid(busid);
        List<ProjectBusinessVO> businessVOS = inspectYearMapper.listProjectBusiness(request);
        if(CollectionUtils.isEmpty(businessVOS)){
            throw new BusinessException("项目不存在");
        }
    }

    /**
     * 重新触发AI比对
     * 该方法用于重新执行AI比对操作，与triggerAiCompare方法的主要区别在于：
     * 此方法不检查是否已存在相同的请求记录，而是强制创建新的请求。
     * 适用于需要重新执行比对的场景。
     *
     * @param dto AI比对请求DTO，包含项目序号和纳税人识别号等信息
     * @param requestBody 请求报文字符串，用于计算Hash值并记录日志
     * @return AI比对同步响应结果，包含任务ID和状态信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjySyncResponse reTriggerAiCompare(BizjyAiCompareDTO dto, String requestBody) {
        String projectSeq = dto.getProjectSeq();
        String taxpayerId = dto.getTaxpayerId();

        LOGGER.info("重新执行【AI比对】projectSeq: {}, taxpayerId: {}", projectSeq, taxpayerId);

        // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
        String externalRequestId = UUID.randomUUID().toString();

        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        // 3. 查询是否存在已调用的记录（通过SIGN字段判断）
        InterfaceSendLogModel existingLog = findExistingLogBySign(requestHash, BIZ_CODE_AI_SYNC);

        checkExistingLog(existingLog);

        // 5. 调用远程接口
        BizjySyncResponse response ;
        try {
            saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_AI_SYNC);
            // 调用AI比对远程服务
            response = aiCompareRemoteService.triggerAiCompare(projectSeq, taxpayerId, externalRequestId);

            updateRespLog(externalRequestId, new Gson().toJson(response),"1",parseISO8601ToDate(response.getAcceptedAt()));

            return response;

        } catch (Exception e) {
            // 其他异常，记录日志
            LOGGER.error("【触发AI比对异常】", e);
            updateLog(externalRequestId, "9");
            throw new BusinessException("AI比对调用异常: " + e.getMessage());
        }
    }


    /**
     * 查询任务状态
     * <p>
     * 用于辅助确认某个业务当前是否已经可以查询到结果。
     * 该接口不是主流程必调接口，主要用于联调确认和问题排查。
     * </p>
     *
     * @param request 查询请求参数
     * @return 任务状态响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyTaskResolveResponse resolveTask(BizjyTaskResolveRequest request) {
        LOGGER.info("【查询任务状态】businessId: {}, taxpayerId: {}, projectSeq: {}",
                request.getBusinessId(), request.getTaxpayerId(), request.getProjectSeq());
        try {
            // 调用远程服务查询任务状态
            BizjyTaskResolveResponse response = aiCompareRemoteService.resolveTask(request);

            LOGGER.info("【查询任务状态成功】taskId: {}, taskStatus: {}",
                    response != null ? response.getTaskId() : "null",
                    response != null ? response.getTaskStatus() : "null");

            return response;

        } catch (Exception e) {
            LOGGER.error("【查询任务状态异常】", e);
            throw new BusinessException("查询任务状态异常: " + e.getMessage());
        }
    }

    /**
     * 获取智审详情
     * <p>
     * 返回智审详情页面数据，可用于展示"比对结果"页面中的"智审详情"部分。
     * </p>
     *
     * @param request 查询请求参数
     * @return 智审详情响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyAiReviewBundleResponse getAiReviewBundle(BizjyAiReviewRequest request) {
        LOGGER.info("【获取智审详情】businessId: {}, taxpayerId: {}, projectSeq: {}",
                request.getBusinessId(), request.getTaxpayerId(), request.getProjectSeq());

        boolean isRefreshOperation = request.getIsRefreshOperation();

        request.setIsRefreshOperation(null);
        String requestBody = GSON.toJson(request);
        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        try {

            InterfaceSendLogModel existingLogBySign = findExistingLogBySign(requestHash, BIZ_CODE_AI_REVIEW);

            boolean isTaskCompleted = checkLocalBusinessLogStatus(request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());

            BizjyAiReviewBundleResponse response;
            /**
             * 如果任务已经完成从本地提取数据
             */
            if(isTaskCompleted && existingLogBySign!=null && !isRefreshOperation){
                LOGGER.info("任务已经执行完成，从本地数据库缓存获取数据：{}",existingLogBySign.getBizid());
                response  = getFromLocalRespData(existingLogBySign.getBizid(), BizjyAiReviewBundleResponse.class);
            }else {
                // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
                String externalRequestId;
                if(existingLogBySign==null){
                    externalRequestId = UUID.randomUUID().toString();
                    saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_AI_REVIEW);
                }else {
                    externalRequestId = existingLogBySign.getBizid();
                }
                // 调用远程服务获取智审详情
                response = aiCompareRemoteService.getAiReviewBundle(request);
                updateRespLog(externalRequestId, GSON.toJson(response),"1",new Date());
            }

            LOGGER.debug("【获取智审详情成功】businessId: {}, itemsCount: {}",
                    request.getBusinessId(),
                    response != null && response.getItems() != null ? response.getItems().size() : 0);

            return response;

        } catch (Exception e) {
            LOGGER.error("【获取智审详情异常】", e);
            throw new BusinessException("获取智审详情异常: " + e.getMessage());
        }
    }

    /**
     * 从本地数据库获取响应数据
     * @param bizid
     * @param clazz
     * @param <T>
     * @return
     */
    private <T> T  getFromLocalRespData(String  bizid, Class<T> clazz) {
        if (StringUtils.isEmpty(bizid)) {
            LOGGER.warn("【获取作业ID】bizid为空");
            return null;
        }
        InterfaceSendDataModel dataModel = interfaceSendDataModelMapper.selectByPrimaryKey(bizid);
        if (dataModel == null) {
            LOGGER.warn("【获取作业ID】未找到记录，bizId: {}", bizid);
            return null;
        }
        byte[] response = dataModel.getResponse();
        if(response != null){
            String resp = new String(response);
            return GSON.fromJson(resp, clazz);
        }else {
            return null;
        }
    }

    /**
     * 获取跨单证比对
     * <p>
     * 返回跨单证比对页面数据，可用于展示"比对结果"页面中的"跨单证比对"部分。
     * </p>
     *
     * @param request 查询请求参数
     * @return 跨单证比对响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyCrossCheckBundleResponse getCrossCheckBundle(BizjyCrossCheckRequest request) {
        LOGGER.info("【获取跨单证比对】businessId: {}, taxpayerId: {}, projectSeq: {}",
                request.getBusinessId(), request.getTaxpayerId(), request.getProjectSeq());

        boolean isRefreshOperation = request.getIsRefreshOperation();

        request.setIsRefreshOperation(null);
        String requestBody = GSON.toJson(request);
        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        try {

            InterfaceSendLogModel existingLogBySign = findExistingLogBySign(requestHash, BIZ_CODE_CROSS_CHECK);

            boolean isTaskCompleted = checkLocalBusinessLogStatus(request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());

            BizjyCrossCheckBundleResponse response;

            /**
             * 如果任务已经完成从本地提取数据
             */
            if(isTaskCompleted && existingLogBySign!=null && !isRefreshOperation){
                response  = getFromLocalRespData(existingLogBySign.getBizid(), BizjyCrossCheckBundleResponse.class);
            }else {
                // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
                String externalRequestId;
                if(existingLogBySign==null){
                    externalRequestId = UUID.randomUUID().toString();
                    saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_CROSS_CHECK);
                }else {
                    externalRequestId = existingLogBySign.getBizid();
                }
                // 调用远程服务获取跨单证比对
                response = aiCompareRemoteService.getCrossCheckBundle(request);
                updateRespLog(externalRequestId, GSON.toJson(response),"1",new Date());
            }

            LOGGER.info("【获取跨单证比对成功】businessId: {}, availableFieldsCount: {}",
                    request.getBusinessId(),
                    response != null && response.getAvailableFields() != null ? response.getAvailableFields().size() : 0);

            return response;

        } catch (Exception e) {
            LOGGER.error("【获取跨单证比对异常】", e);
            throw new BusinessException("获取跨单证比对异常: " + e.getMessage());
        }
    }

    private boolean checkLocalBusinessLogStatus(String businessId, String projectSeq, String taxpayerId) {

        BizjyBusinessSyncDTO syncModel = new BizjyBusinessSyncDTO();
        syncModel.setBusinessId(businessId);
        syncModel.setProjectSeq(projectSeq);
        syncModel.setTaxpayerId(taxpayerId);
        syncModel.setTriggerLabelPath("aicompare/business/sync");

        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(GSON.toJson(syncModel));

        // 3. 查询是否存在已调用的记录（通过SIGN字段判断）
        InterfaceSendLogModel existingLog = findExistingLogBySign(requestHash, BIZ_CODE_BUSINESS_SYNC);

        return existingLog!=null && existingLog.getClbz().equals(TlConst.CLBZ_COMPLETE);

    }

    /**
     * 重新触发业务级同步
     * <p>
     * 用于强制重新执行业务级同步操作，与syncBusiness方法的主要区别在于：
     * 此方法不检查是否已存在相同的请求记录，而是强制创建新的请求。
     * 适用于需要重新执行同步的场景。
     * </p>
     *
     * @param dto 业务级同步请求DTO
     * @param requestBody 请求报文字符串（用于日志记录）
     * @return 业务级同步响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyBusinessSyncResponse reTriggerBusinessSync(BizjyBusinessSyncDTO dto, String requestBody) {
        String projectSeq = dto.getProjectSeq();
        String businessId = dto.getBusinessId();
        String taxpayerId = dto.getTaxpayerId();

        LOGGER.info("重新执行【业务级同步】projectSeq: {}, businessId: {}, taxpayerId: {}",
                projectSeq, businessId, taxpayerId);

        // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
        String externalRequestId = UUID.randomUUID().toString();

        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        // 3. 查询是否存在已调用的记录（通过SIGN字段判断）
        InterfaceSendLogModel existingLog = findExistingLogBySign(requestHash, BIZ_CODE_BUSINESS_SYNC);

        // 4. 检查已存在记录并处理
        checkExistingLog4Business(existingLog,projectSeq,taxpayerId);

        // 5. 调用远程接口
        BizjyBusinessSyncResponse response;
        try {
            saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_BUSINESS_SYNC);
            // 调用业务级同步远程服务
            response = aiCompareRemoteService.syncBusiness(projectSeq, businessId, taxpayerId, externalRequestId);

            LOGGER.info("重新执行【业务级同步成功】jobId: {}, status: {}, businessId: {}",
                    response != null ? response.getJobId() : "null",
                    response != null ? response.getStatus() : "null",
                    businessId);

            updateRespLog(externalRequestId, new Gson().toJson(response), "1", parseISO8601ToDate(response.getAcceptedAt()));

            return response;

        } catch (Exception e) {
            LOGGER.error("重新执行【业务级同步异常】", e);
            updateLog(externalRequestId, "9");
            throw new BusinessException("业务级同步重新触发异常: " + e.getMessage());
        }
    }

    private void checkExistingLog4Business(InterfaceSendLogModel existingLog, String projectSeq, String taxpayerId) {

        if (existingLog == null || TlConst.CLBZ_COMPLETE.equals(existingLog.getClbz())) {
            return;
        }else {
            String jobid = getTaskId(existingLog.getBizid());
            BizjyBusinessSyncResponse jobStatus = checkBusinessJobStatus(existingLog.getBizid(), projectSeq, taxpayerId, jobid, existingLog.getBizid());
            if(!TlConst.JOB_STATUS_COMPLETED.equals(jobStatus.getStatus()) && !isExpired(existingLog.getReqtime(), bizjyProperties.getSyncTimeout())){
                throw new BusinessException("任务正在执行中，请等待完成再试");
            }
        }
    }

    /**
     * 触发业务级同步
     * <p>
     * 用于仅对项目下某一笔业务发起定向同步，减少不必要的后续处理范围。
     * </p>
     *
     * @param dto 请求参数
     * @param requestBody 请求报文字符串（用于日志记录）
     * @return 业务级同步响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyBusinessSyncResponse syncBusiness(BizjyBusinessSyncDTO dto, String requestBody) {
        String projectSeq = dto.getProjectSeq();
        String businessId = dto.getBusinessId();
        String taxpayerId = dto.getTaxpayerId();

        LOGGER.info("【触发业务级同步】projectSeq: {}, businessId: {}, taxpayerId: {}", projectSeq, businessId, taxpayerId);


        // 1. 生成externalRequestId（作为唯一的请求号，存入BIZID字段）
        String externalRequestId = UUID.randomUUID().toString();

        // 2. 计算请求报文的Hash值（用于幂等判断，存入SIGN字段）
        String requestHash = calculateHash(requestBody);

        // 3. 查询是否存在已调用的记录（通过SIGN字段判断）
        InterfaceSendLogModel existingLog = findExistingLogBySign(requestHash, BIZ_CODE_BUSINESS_SYNC);

        // 4. 处理幂等逻辑
        // 如果存在已调用的记录，则根据记录状态处理。
        // 如果记录状态为0（代表任务未正确得到处理），则返回记录中的上一次的请求ID继续提交。否则，使用记录中的externalRequestId进行查询任务执行状态。
        if (existingLog != null) {
            externalRequestId = existingLog.getBizid();
            if (TlConst.CLBZ_N.equals(existingLog.getClbz())) {
                LOGGER.info("【触发业务级同步】发现已存在记录，复用externalRequestId: {}", externalRequestId);
            }else if (TlConst.CLBZ_COMPLETE.equals(existingLog.getClbz())) {
                LOGGER.info("【触发业务级同步】本地已经执行完成,BIZID: {}", externalRequestId);
                String jobid = getTaskId(externalRequestId);
                BizjyBusinessSyncResponse bizjyBusinessSyncResponse = new BizjyBusinessSyncResponse();
                bizjyBusinessSyncResponse.setJobId(jobid);
                return bizjyBusinessSyncResponse;
            } else {
                String jobid = getTaskId(existingLog.getBizid());
                return checkBusinessJobStatus(businessId,projectSeq,taxpayerId,jobid,externalRequestId);
            }
        } else {
            LOGGER.info("【触发业务级同步】未发现已存在记录，使用新externalRequestId: {}", externalRequestId);
        }

        // 5. 调用远程接口
        BizjyBusinessSyncResponse response;
        try {
            if (existingLog == null) {
                saveLog(externalRequestId, requestHash, requestBody, "0", BIZ_CODE_BUSINESS_SYNC);
            }
            // 调用业务级同步远程服务
            response = aiCompareRemoteService.syncBusiness(projectSeq, businessId, taxpayerId, externalRequestId);

            LOGGER.debug("【触发业务级同步成功】jobId: {}, status: {}, businessId: {}",
                    response != null ? response.getJobId() : "null",
                    response != null ? response.getStatus() : "null",
                    businessId);

            updateRespLog(externalRequestId, new Gson().toJson(response),"1",parseISO8601ToDate(response.getAcceptedAt()));

            return response;

        } catch (Exception e) {
            LOGGER.error("【触发业务级同步异常】", e);
            updateLog(externalRequestId, "9");
            throw new BusinessException("业务级同步触发异常: " + e.getMessage());
        }
    }

    /**
     * 检查业务同步作业状态并更新日志
     * <p>
     * 根据 jobId 调用远程接口查询状态。
     * 如果满足条件（status=completed && refreshState=ready && completedAt > acceptedAt），
     * 则将日志记录的 clbz 设置为 2（代表任务已完成）。
     * </p>
     *  @param businessId
     * @param projectSeq
     * @param taxpayerId
     * @param jobid
     * @param bizid
     */
    private BizjyBusinessSyncResponse checkBusinessJobStatus(String businessId, String projectSeq, String taxpayerId, String jobid, String bizid) {

        BizjyBusinessSyncResponse bizjyBusinessSyncResponse = new BizjyBusinessSyncResponse();
        bizjyBusinessSyncResponse.setJobId(jobid);
        try {
            LOGGER.debug("【查询业务执行状态】jobid: {}", jobid);
    
            //构建查询参数并调用 getBusinessSyncJobStatus
            BizjyBusinessSyncJobQueryDTO query = new BizjyBusinessSyncJobQueryDTO();
            query.setJobId(jobid);
            query.setProjectSeq(projectSeq);
            query.setBusinessId(businessId);
            query.setTaxpayerId(taxpayerId);
    
            BizjyBusinessSyncJobResponse jobResponse = getBusinessSyncJobStatus(query);
    
            // 4. 判断是否满足完成条件
            BizjyBusinessSyncJobResponse.JobInfo jobInfo = jobResponse.getJob();
            String status = jobInfo != null ? jobInfo.getStatus() : null;
            String refreshState = jobResponse.getRefreshState();
            String completedAt = jobInfo != null ? jobInfo.getCompletedAt() : null;
            String acceptedAt = jobInfo != null ? jobInfo.getAcceptedAt() : null;
    
            LOGGER.info("【查询业务执行状态，返回结果】当前状态 - jobId: {}, status: {}, refreshState: {}, completedAt: {}, acceptedAt: {}",
                    jobid, status, refreshState, completedAt, acceptedAt);
    
            // 判断条件：status=completed && refreshState=ready && completedAt > acceptedAt
            boolean isCompleted = TlConst.JOB_STATUS_COMPLETED.equals(status);
            boolean isReady = TlConst.REFRESH_STATE_READY.equals(refreshState);
            boolean isTimeValid = isCompletedTimeAfter(completedAt, acceptedAt);

            if (isCompleted && isReady && isTimeValid) {
                LOGGER.info("【任务执行完成】:准备更新日志，bizId: {}", bizid);
                updateLog(bizid, TlConst.CLBZ_COMPLETE);
                bizjyBusinessSyncResponse.setStatus(TlConst.JOB_STATUS_COMPLETED);
            }
        } catch (Exception e) {
            LOGGER.error("【查询业务执行状态】:异常，bizId: {}", bizid, e);
        }
        return bizjyBusinessSyncResponse;
    }
    
    /**
     * 判断完成时间是否晚于受理时间
     *
     * @param completedAt 完成时间（ISO8601格式）
     * @param acceptedAt 受理时间（ISO8601格式）
     * @return true 如果 completedAt > acceptedAt
     */
    private boolean isCompletedTimeAfter(String completedAt, String acceptedAt) {
        if (completedAt == null || acceptedAt == null) {
            return false;
        }
        try {
            // 使用 ZonedDateTime 解析支持时区偏移的时间格式
            java.time.ZonedDateTime completed = java.time.ZonedDateTime.parse(completedAt);
            java.time.ZonedDateTime accepted = java.time.ZonedDateTime.parse(acceptedAt);
            return completed.toInstant().isAfter(accepted.toInstant());
        } catch (Exception e) {
            LOGGER.warn("【时间比较异常】completedAt: {}, acceptedAt: {}", completedAt, acceptedAt, e);
            return false;
        }
    }


    private String getTaskId(String bizid) {
        if (bizid == null || bizid.isEmpty()) {
            LOGGER.warn("【获取作业ID】bizid为空");
            return null;
        }
        String jobid = null;

        InterfaceSendDataModel dataModel = interfaceSendDataModelMapper.selectByPrimaryKey(bizid);
        if (dataModel == null) {
            LOGGER.warn("【获取作业ID】未找到记录，bizId: {}", bizid);
            return null;
        }
        byte[] response = dataModel.getResponse();
        if(response != null){
            String resp = new String(response);
            BizjyBusinessSyncResponse syncResponse = GSON.fromJson(resp, BizjyBusinessSyncResponse.class);
            jobid =  syncResponse.getJobId();
        }
        return jobid;
    }

    /**
     * 查询业务级同步状态
     * <p>
     * 用于查询某一次业务级同步请求当前的处理状态，并判断该业务是否已刷新到本次同步。
     * </p>
     *
     * @param query 查询参数
     * @return 业务级同步状态响应结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BizjyBusinessSyncJobResponse getBusinessSyncJobStatus(BizjyBusinessSyncJobQueryDTO query) {
        LOGGER.debug("【查询业务级同步状态】projectSeq: {}, businessId: {}, jobId: {}, taxpayerId: {}",
                query.getProjectSeq(), query.getBusinessId(), query.getJobId(), query.getTaxpayerId());

        try {
            // 调用远程服务查询业务级同步状态
            BizjyBusinessSyncJobResponse response = aiCompareRemoteService.getBusinessSyncJobStatus(query);

            LOGGER.info("【查询任务执行状态】jobId: {}, refreshState: {}, refreshed: {}",
                    query.getJobId(),
                    response != null ? response.getRefreshState() : "null",
                    response != null ? response.getRefreshed() : "null");

            return response;

        } catch (Exception e) {
            LOGGER.error("【查询业务级同步状态异常】", e);
            throw new BusinessException("查询业务级同步状态异常: " + e.getMessage());
        }
    }



    /**
     * 通过请求报文Hash查询已存在的日志记录
     * <p>
     * 根据请求报文的Hash值查询最近一次调用记录，
     * 如果存在则复用externalRequestId避免重复触发。
     * </p>
     *
     * @param requestHash 请求报文的Hash值
     * @return 已存在的日志记录，如果没有则返回null
     */
    private InterfaceSendLogModel findExistingLogBySign(String requestHash,String bizcode) {
        try {
            LOGGER.debug("【查询已存在日志】requestHash: {}", requestHash);

            Example example = new Example(InterfaceSendLogModel.class);
            example.setOrderByClause("TIMESTAMP DESC");

            Example.Criteria criteria = example.createCriteria();
            criteria.andEqualTo("bizcode", bizcode);
            criteria.andIsNotNull("timestamp");
            criteria.andEqualTo("sign", requestHash); // 通过SIGN字段匹配

            // 查询最近一条记录
            InterfaceSendLogModel existingLog = interfaceLogService.selectOneByExample(example);

            if (existingLog != null) {
                LOGGER.debug("【查询已存在日志】找到记录 bizId: {}, clbz: {}, timestamp: {}",
                        existingLog.getBizid(),
                        existingLog.getClbz(),
                        existingLog.getTimestamp());
            } else {
                LOGGER.debug("【查询已存在日志】未找到已存在的调用记录");
            }

            return existingLog;
        } catch (Exception e) {
            LOGGER.warn("【查询已存在日志异常】", e);
            return null;
        }
    }

    /**
     * 保存日志记录
     *
     * @param bizId 唯一请求号（externalRequestId）
     * @param requestHash 请求报文的Hash值
     * @param requestData 请求报文
     * @param clbz 处理标志（1=成功，0=失败）
     */
    private void saveLog(String bizId, String requestHash, String requestData, String clbz,String bizcode) {
        try {

            ApiBizMsg requestBody = new ApiBizMsg();
            requestBody.setAppId(bizjyProperties.getAppId());
            requestBody.setBizId(bizId);
            requestBody.setBizCode(bizcode);
            requestBody.setReqtime(new Date());
            requestBody.setSign(requestHash);
            requestBody.setContent(requestData);
            requestBody.setTimestamp(String.valueOf(System.currentTimeMillis()));

            interfaceLogService.saveSendLog(new Date(),requestBody,clbz);

            LOGGER.info("【保存日志记录】bizId: {}, sign: {}, clbz: {}", bizId, requestHash, clbz);
        } catch (Exception e) {
            LOGGER.error("【保存日志记录异常】", e);
        }finally {
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        }
    }

    private void updateRespLog(String bizId,String respJson, String isOk,Date respTime) {
        try {
            String successFlag = isOk.equals("1") ? "0" : "1";
            interfaceLogService.updateLogResponseDate(bizId, respJson, successFlag,respTime);
        } catch (Exception e) {
            LOGGER.error("【更新日志记录异常】", e);
        }finally {
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        }
    }

    /**
     * 更新日志记录
     */

    private void updateLog(String bizId, String clbz) {
        try {
            InterfaceSendLogModel logModel = new InterfaceSendLogModel();
            logModel.setClbz(clbz);

            interfaceLogService.updateByBizid(bizId, logModel);

            LOGGER.debug("【更新日志记录】bizId: {}, clbz: {}", bizId, clbz);
        } catch (Exception e) {
            LOGGER.error("【更新日志记录异常】", e);
        }
    }

    /**
     * 计算字符串的MD5 Hash值
     *
     * @param input 输入字符串
     * @return MD5 Hash值（32位十六进制）
     */
    private String calculateHash(String input) {
        try {
            if (input == null || input.isEmpty()) {
                return String.valueOf(System.currentTimeMillis());
            }

            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));

            // 转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : digest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            LOGGER.error("【计算请求报文Hash异常】", e);
            // 异常时返回时间戳
            return String.valueOf(System.currentTimeMillis());
        }
    }


    private void checkExistingLog(InterfaceSendLogModel existingLog) {
        if (existingLog == null || TlConst.CLBZ_COMPLETE.equals(existingLog.getClbz())) {
            return;
        }
        if (!isExpired(existingLog.getReqtime(), bizjyProperties.getSyncTimeout())) {
            throw new BusinessException("任务尚未执行完成，请稍后再试");
        }
    }

    /**
     * 判断指定时间是否超过指定分钟数
     *
     * @param reqTime 请求时间
     * @param minutes 过期分钟数
     * @return true表示已过期，false表示未过期
     */
    private boolean isExpired(Date reqTime, int minutes) {
        if (reqTime == null) {
            return false;
        }
        long reqTimeMillis = reqTime.getTime();
        long nowMillis = System.currentTimeMillis();
        long diffMinutes = (nowMillis - reqTimeMillis) / (60 * 1000);
        return diffMinutes > minutes;
    }


}
