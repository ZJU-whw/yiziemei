package com.tl.bjts.swgl.cxfw.service.bizjy;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.cxfw.conf.BizjyProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCommonResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiReviewBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiReviewRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncJobQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncJobResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCrossCheckBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCrossCheckRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjySyncRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjySyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyTaskResolveRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyTaskResolveResponse;
import com.tl.bjts.swgl.cxfw.utils.BizjyMockData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @description 便捷退税系统AI比对接口调用服务
 * <p>
 * 继承自BizjyRemoteService，负责与第三方AI比对接口的交互
 * Mock数据单独存放在BizjyMockData类中，保持业务类代码简洁
 * </p>
 * @author: mmf
 * @date: 2026-04-20
 **/
@Service
public class BizjyAiCompareRemoteService extends BizjyRemoteService {

    private static final Logger LOGGER = LoggerFactory.getLogger(BizjyAiCompareRemoteService.class);

    private static final Gson GSON = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .create();

    @Autowired
    private BizjyProperties bizjyProperties;

    /**
     * 触发AI比对
     *
     * @param projectSeq        项目序号
     * @param taxpayerId        纳税人识别号
     * @param externalRequestId 外部请求号（唯一标识）
     * @return AI比对响应结果
     * @throws BusinessException 业务异常
     */
    public BizjySyncResponse triggerAiCompare(String projectSeq, String taxpayerId, String externalRequestId) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】触发AI比对 - projectSeq: {}, taxpayerId: {}, externalRequestId: {}",
                    projectSeq, taxpayerId, externalRequestId);
            return BizjyMockData.createTriggerAiCompareMockData(projectSeq, taxpayerId, externalRequestId);
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/projects/" + projectSeq + "/sync";

            // 2. 构建请求体
            BizjySyncRequest request = new BizjySyncRequest();
            request.setTaxpayerId(taxpayerId);
            request.setTriggerLabel("ai_compare");
            request.setExternalRequestId(externalRequestId);

            // 3. 调用POST接口
            String responseJson = doPost(path, request);

            // 4. 解析响应
            BizjyCommonResponse<BizjySyncResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjySyncResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【AI比对触发失败】code: {}, message: {}", commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("AI比对触发失败: " + errorMsg);
            }

            LOGGER.info("【AI比对触发成功】jobId: {}, status: {}",
                    commonResponse.getData() != null ? commonResponse.getData().getJobId() : "null",
                    commonResponse.getData() != null ? commonResponse.getData().getStatus() : "null");

            return commonResponse.getData();

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【AI比对触发异常】", e);
            throw new BusinessException("AI比对触发异常: " + e.getMessage());
        }
    }

    /**
     * 查询任务状态
     * <p>
     * 用于辅助确认某个业务当前是否已经可以查询到结果。
     * </p>
     *
     * @param request 查询请求参数
     * @return 任务状态响应结果
     * @throws BusinessException 业务异常
     */
    public BizjyTaskResolveResponse resolveTask(BizjyTaskResolveRequest request) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】查询任务状态 - businessId: {}, projectSeq: {}, taxpayerId: {}",
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
            return BizjyMockData.createResolveTaskMockData(
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/tasks/resolve";

            // 2. 构建查询参数
            Map<String, String> params = new java.util.HashMap<>();
            params.put("business_id", request.getBusinessId());
            if (request.getTaxpayerId() != null && !request.getTaxpayerId().isEmpty()) {
                params.put("taxpayer_id", request.getTaxpayerId());
            }
            if (request.getProjectSeq() != null && !request.getProjectSeq().isEmpty()) {
                params.put("project_seq", request.getProjectSeq());
            }

            // 3. 调用GET接口
            String responseJson = doGet(path, params);

            // 4. 解析响应
            BizjyCommonResponse<BizjyTaskResolveResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjyTaskResolveResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【任务状态查询失败】code: {}, message: {}",
                        commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("任务状态查询失败: " + errorMsg);
            }

            BizjyTaskResolveResponse result = commonResponse.getData();
            LOGGER.info("【任务状态查询成功】taskId: {}, taskStatus: {}, businessId: {}",
                    result != null ? result.getTaskId() : "null",
                    result != null ? result.getTaskStatus() : "null",
                    result != null ? result.getBusinessId() : "null");

            return result;

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【任务状态查询异常】", e);
            throw new BusinessException("任务状态查询异常: " + e.getMessage());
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
     * @throws BusinessException 业务异常
     */
    public BizjyAiReviewBundleResponse getAiReviewBundle(BizjyAiReviewRequest request) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】获取智审详情 - businessId: {}, projectSeq: {}, taxpayerId: {}",
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
            return BizjyMockData.createAiReviewBundleMockData(
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/businesses/" + request.getBusinessId() + "/ai-review-bundle";

            // 2. 构建查询参数
            Map<String, String> params = buildQueryParams(request);

            // 3. 调用GET接口
            String responseJson = doGet(path, params);

            // 4. 解析响应
            BizjyCommonResponse<BizjyAiReviewBundleResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjyAiReviewBundleResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【智审详情查询失败】code: {}, message: {}",
                        commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("智审详情查询失败: " + errorMsg);
            }

            BizjyAiReviewBundleResponse result = commonResponse.getData();
            LOGGER.info("【智审详情查询成功】businessId: {}, itemsCount: {}",
                    request.getBusinessId(),
                    result != null && result.getItems() != null ? result.getItems().size() : 0);

            return result;

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【智审详情查询异常】", e);
            throw new BusinessException("智审详情查询异常: " + e.getMessage());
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
     * @throws BusinessException 业务异常
     */
    public BizjyCrossCheckBundleResponse getCrossCheckBundle(BizjyCrossCheckRequest request) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】获取跨单证比对 - businessId: {}, projectSeq: {}, taxpayerId: {}",
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
            return BizjyMockData.createCrossCheckBundleMockData(
                    request.getBusinessId(), request.getProjectSeq(), request.getTaxpayerId());
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/businesses/" + request.getBusinessId() + "/cross-check-bundle";

            // 2. 构建查询参数
            Map<String, String> params = buildCrossCheckQueryParams(request);

            // 3. 调用GET接口
            String responseJson = doGet(path, params);

            // 4. 解析响应
            BizjyCommonResponse<BizjyCrossCheckBundleResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjyCrossCheckBundleResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【跨单证比对查询失败】code: {}, message: {}",
                        commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("跨单证比对查询失败: " + errorMsg);
            }

            BizjyCrossCheckBundleResponse result = commonResponse.getData();
            LOGGER.info("【跨单证比对查询成功】businessId: {}, availableFieldsCount: {}",
                    request.getBusinessId(),
                    result != null && result.getAvailableFields() != null ? result.getAvailableFields().size() : 0);

            return result;

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【跨单证比对查询异常】", e);
            throw new BusinessException("跨单证比对查询异常: " + e.getMessage());
        }
    }

    /**
     * 构建智审详情查询参数
     */
    private Map<String, String> buildQueryParams(BizjyAiReviewRequest request) {
        Map<String, String> params = new java.util.HashMap<>();
        if (request.getTaxpayerId() != null && !request.getTaxpayerId().isEmpty()) {
            params.put("taxpayer_id", request.getTaxpayerId());
        }
        if (request.getProjectSeq() != null && !request.getProjectSeq().isEmpty()) {
            params.put("project_seq", request.getProjectSeq());
        }
        if (request.getIncludeDocuments() != null) {
            params.put("include_documents", String.valueOf(request.getIncludeDocuments()));
        }
        if (request.getIncludePreviewUrls() != null) {
            params.put("include_preview_urls", String.valueOf(request.getIncludePreviewUrls()));
        }
        if (request.getIncludeRawRules() != null) {
            params.put("include_raw_rules", String.valueOf(request.getIncludeRawRules()));
        }
        return params;
    }

    /**
     * 构建跨单证比对查询参数
     */
    private Map<String, String> buildCrossCheckQueryParams(BizjyCrossCheckRequest request) {
        Map<String, String> params = new java.util.HashMap<>();
        if (request.getTaxpayerId() != null && !request.getTaxpayerId().isEmpty()) {
            params.put("taxpayer_id", request.getTaxpayerId());
        }
        if (request.getProjectSeq() != null && !request.getProjectSeq().isEmpty()) {
            params.put("project_seq", request.getProjectSeq());
        }
        if (request.getIncludeTimeline() != null) {
            params.put("include_timeline", String.valueOf(request.getIncludeTimeline()));
        }
        if (request.getIncludePreviewUrls() != null) {
            params.put("include_preview_urls", String.valueOf(request.getIncludePreviewUrls()));
        }
        return params;
    }

    /**
     * 触发业务级同步
     * <p>
     * 用于仅对项目下某一笔业务发起定向同步，减少不必要的后续处理范围。
     * </p>
     *
     * @param projectSeq        项目序号
     * @param businessId         业务ID
     * @param taxpayerId         纳税人识别号
     * @param externalRequestId  外部请求号
     * @return 业务级同步响应结果
     * @throws BusinessException 业务异常
     */
    public BizjyBusinessSyncResponse syncBusiness(String projectSeq, String businessId, String taxpayerId, String externalRequestId) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】触发业务级同步 - projectSeq: {}, businessId: {}, taxpayerId: {}, externalRequestId: {}",
                    projectSeq, businessId, taxpayerId, externalRequestId);
            return BizjyMockData.createSyncBusinessMockData(projectSeq, businessId, taxpayerId);
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/projects/" + projectSeq + "/businesses/" + businessId + "/sync";

            // 2. 构建请求体
            BizjySyncRequest request = new BizjySyncRequest();
            request.setTaxpayerId(taxpayerId);
            request.setTriggerLabel("ai_compare");
            request.setExternalRequestId(externalRequestId);

            // 3. 调用POST接口
            String responseJson = doPost(path, request);

            // 4. 解析响应
            BizjyCommonResponse<BizjyBusinessSyncResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjyBusinessSyncResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【业务级同步触发失败】code: {}, message: {}",
                        commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("业务级同步触发失败: " + errorMsg);
            }

            LOGGER.info("【业务级同步触发成功】jobId: {}, status: {}, businessId: {}",
                    commonResponse.getData() != null ? commonResponse.getData().getJobId() : "null",
                    commonResponse.getData() != null ? commonResponse.getData().getStatus() : "null",
                    businessId);

            return commonResponse.getData();

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【业务级同步触发异常】", e);
            throw new BusinessException("业务级同步触发异常: " + e.getMessage());
        }
    }

    /**
     * 查询业务级同步状态
     * <p>
     * 用于查询某一次业务级同步请求当前的处理状态，并判断该业务是否已刷新到本次同步。
     * </p>
     *
     * @param query 查询参数
     * @return 业务级同步状态响应结果
     * @throws BusinessException 业务异常
     */
    public BizjyBusinessSyncJobResponse getBusinessSyncJobStatus(BizjyBusinessSyncJobQueryDTO query) {
        // Mock模式
        if (Boolean.TRUE.equals(bizjyProperties.getMockEnabled())) {
            LOGGER.info("【MOCK】查询业务级同步状态 - projectSeq: {}, businessId: {}, jobId: {}",
                    query.getProjectSeq(), query.getBusinessId(), query.getJobId());
            return BizjyMockData.createGetBusinessSyncJobStatusMockData(
                    query.getProjectSeq(), query.getBusinessId(), query.getTaxpayerId(),
                    query.getJobId(), bizjyProperties.getMockJobStatus());
        }

        try {
            // 1. 构建请求路径
            String path = "/api/v1/open/taxation/projects/" + query.getProjectSeq()
                    + "/businesses/" + query.getBusinessId()
                    + "/sync-jobs/" + query.getJobId();

            // 2. 构建查询参数
            Map<String, String> params = new java.util.HashMap<>();
            if (query.getTaxpayerId() != null && !query.getTaxpayerId().isEmpty()) {
                params.put("taxpayer_id", query.getTaxpayerId());
            }

            // 3. 调用GET接口
            String responseJson = doGet(path, params);

            // 4. 解析响应
            BizjyCommonResponse<BizjyBusinessSyncJobResponse> commonResponse = GSON.fromJson(
                    responseJson,
                    new TypeToken<BizjyCommonResponse<BizjyBusinessSyncJobResponse>>() {
                    }.getType());

            // 5. 检查响应状态
            if (commonResponse == null || commonResponse.getCode() == null || commonResponse.getCode() != 0) {
                String errorMsg = commonResponse != null ? commonResponse.getMessage() : "响应解析失败";
                LOGGER.error("【业务级同步状态查询失败】code: {}, message: {}",
                        commonResponse != null ? commonResponse.getCode() : "null", errorMsg);
                throw new BusinessException("业务级同步状态查询失败: " + errorMsg);
            }

            BizjyBusinessSyncJobResponse result = commonResponse.getData();
            LOGGER.info("【业务级同步状态查询成功】jobId: {}, refreshState: {}, refreshed: {}",
                    query.getJobId(),
                    result != null ? result.getRefreshState() : "null",
                    result != null ? result.getRefreshed() : "null");

            return result;

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("【业务级同步状态查询异常】", e);
            throw new BusinessException("业务级同步状态查询异常: " + e.getMessage());
        }
    }
}
