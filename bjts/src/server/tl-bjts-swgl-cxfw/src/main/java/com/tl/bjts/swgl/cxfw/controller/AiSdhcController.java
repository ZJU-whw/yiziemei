package com.tl.bjts.swgl.cxfw.controller;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiCompareDTO;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiReviewBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiReviewRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncDTO;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncJobQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncJobResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCrossCheckBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCrossCheckRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjySyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyTaskResolveRequest;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyTaskResolveResponse;
import com.tl.bjts.swgl.cxfw.service.bizjy.BizjyService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * @description 审单核查AI审核接口控制器
 * @author: mmf
 * @date: 2026-04-20
 **/
@RequestMapping("aisdhc")
@RestController
public class AiSdhcController extends TLBaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AiSdhcController.class);

    private static final Gson GSON = new Gson();

    @Resource
    private BizjyService bizjyService;
    @Resource
    CommonService commonService;

    /**
     * 触发AI比对
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/trigger")
    public SimpleResult triggerAiCompare(HttpServletRequest request)  {
        LOGGER.info("【触发AI比对接口】开始处理请求");

        SimpleResult rtn = new SimpleResult();
        try {
            // 1. 获取请求参数
            BizjyAiCompareDTO dto = getAndCheckParam(request.getInputStream(), BizjyAiCompareDTO.class);

            dto.setTriggerLabelPath("aicompare/trigger");

            // 3. 获取请求报文（用于日志记录）
            String requestBody = GSON.toJson(dto);

            bizjyService.checkProject(dto.getProjectSeq(),null,commonService.getQxdm());

            // 4. 调用服务触发AI比对
            BizjySyncResponse response = bizjyService.triggerAiCompare(dto, requestBody);

            // 5. 返回结果
            rtn.setData(response);
            LOGGER.info("【触发AI比对接口】处理成功，jobId: {}", response != null ? response.getJobId() : "null");

        } catch (BusinessException e) {
            LOGGER.error("【触发AI比对接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【触发AI比对接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }

        return rtn;
    }

    /**
     * 重新提交触发AI比对
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/retrigger")
    public SimpleResult reTriggerAiCompare(HttpServletRequest request)  {
        LOGGER.info("重新提交【AI比对】...");

        SimpleResult rtn = new SimpleResult();
        try {
            // 1. 获取请求参数
            BizjyAiCompareDTO dto = getAndCheckParam(request.getInputStream(), BizjyAiCompareDTO.class);

            dto.setTriggerLabelPath("aicompare/trigger");

            // 3. 获取请求报文（用于日志记录）
            String requestBody = GSON.toJson(dto);

            // 4. 调用服务触发AI比对
            BizjySyncResponse response = bizjyService.reTriggerAiCompare(dto, requestBody);

            // 5. 返回结果
            rtn.setData(response);
            LOGGER.info("重新提交【AI比对】处理成功，jobId: {}", response != null ? response.getJobId() : "null");

        } catch (BusinessException e) {
            LOGGER.error("重新提交【AI比对】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("重新提交【AI比对】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }

        return rtn;
    }

    /**
     * 查询任务状态
     * <p>
     * 用于辅助确认某个业务当前是否已经可以查询到结果。
     * 该接口不是主流程必调接口，主要用于联调确认和问题排查。
     * </p>
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/resolve")
    public SimpleResult resolveTask(HttpServletRequest request) {
        LOGGER.info("【查询任务状态接口】开始处理请求");

        SimpleResult<BizjyTaskResolveResponse> rtn = new SimpleResult<>();
        try {
            // 1. 获取请求参数
            BizjyTaskResolveRequest dto = getAndCheckParam(request.getInputStream(), BizjyTaskResolveRequest.class);

            // 2. 调用服务查询任务状态
            BizjyTaskResolveResponse response = bizjyService.resolveTask(dto);

            // 3. 返回结果
            rtn.setData(response);
            LOGGER.info("【查询任务状态接口】处理成功，taskId: {}, taskStatus: {}",
                    response != null ? response.getTaskId() : "null",
                    response != null ? response.getTaskStatus() : "null");

        } catch (BusinessException e) {
            LOGGER.error("【查询任务状态接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【查询任务状态接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }
        return rtn;
    }

    /**
     * 获取智审详情
     * <p>
     * 返回智审详情页面数据，可用于展示"比对结果"页面中的"智审详情"部分。
     * </p>
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @PostMapping("aicompare/view")
    public SimpleResult getAiReviewBundle(HttpServletRequest request) {

        SimpleResult<BizjyAiReviewBundleResponse> rtn = new SimpleResult<>();
        try {
            // 1. 获取请求参数
            BizjyAiReviewRequest dto = getAndCheckParam(request.getInputStream(), BizjyAiReviewRequest.class);

            dto.setTriggerLabelPath("aicompare/view");

            bizjyService.checkProject(dto.getProjectSeq(),Long.valueOf(dto.getBusinessId()),commonService.getQxdm());

            // 2. 调用服务获取智审详情
            BizjyAiReviewBundleResponse response = bizjyService.getAiReviewBundle(dto);

            // 3. 返回结果
            rtn.setData(response);
            LOGGER.info("【获取智审详情接口】处理成功，businessId: {}",
                    dto.getBusinessId());

        } catch (BusinessException e) {
            LOGGER.error("【获取智审详情接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【获取智审详情接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }
        return rtn;
    }

    /**
     * 获取跨单证比对
     * <p>
     * 返回跨单证比对页面数据，可用于展示"比对结果"页面中的"跨单证比对"部分。
     * </p>
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @PostMapping("aicompare/crosscheck")
    public SimpleResult getCrossCheckBundle(HttpServletRequest request) {

        SimpleResult<BizjyCrossCheckBundleResponse> rtn = new SimpleResult<>();
        try {
            // 1. 获取请求参数
            BizjyCrossCheckRequest dto = getAndCheckParam(request.getInputStream(), BizjyCrossCheckRequest.class);

            dto.setTriggerLabelPath("aicompare/view");

            // 2. 调用服务获取跨单证比对
            BizjyCrossCheckBundleResponse response = bizjyService.getCrossCheckBundle(dto);

            // 3. 返回结果
            rtn.setData(response);
            LOGGER.info("【获取跨单证比对接口】处理成功，businessId: {}",
                    dto.getBusinessId());

        } catch (BusinessException e) {
            LOGGER.error("【获取跨单证比对接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【获取跨单证比对接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }
        return rtn;
    }

    /**
     * 重新提交业务级同步
     * <p>
     * 用于强制重新执行业务级同步操作，与syncBusiness方法的主要区别在于：
     * 此方法不检查是否已存在相同的请求记录，而是强制创建新的请求。
     * 适用于需要重新执行同步的场景。
     * </p>
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/business/retrigger")
    public SimpleResult reTriggerBusinessSync(HttpServletRequest request) {

        SimpleResult rtn = new SimpleResult();
        try {
            // 1. 获取请求参数
            BizjyBusinessSyncDTO dto = getAndCheckParam(request.getInputStream(), BizjyBusinessSyncDTO.class);

            dto.setTriggerLabelPath("aicompare/business/sync");

            // 2. 获取请求报文（用于日志记录）
            String requestBody = GSON.toJson(dto);

            bizjyService.checkProject(dto.getProjectSeq(),Long.parseLong(dto.getBusinessId()),commonService.getQxdm());

            // 3. 调用服务重新触发业务级同步
            BizjyBusinessSyncResponse response = bizjyService.reTriggerBusinessSync(dto, requestBody);

            // 4. 返回结果
            rtn.setData(response);
            LOGGER.info("重新提交【业务级同步】处理成功，jobId: {}, businessId: {}",
                    response != null ? response.getJobId() : "null",
                    dto.getBusinessId());

        } catch (BusinessException e) {
            LOGGER.error("提交审核异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("提交审核未知异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }

        return rtn;
    }

    /**
     * 触发业务级同步
     * <p>
     * 用于对项目下某一笔业务发起定向同步。
     * </p>
     *
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/business/sync")
    public SimpleResult syncBusiness(HttpServletRequest request) {

        SimpleResult rtn = new SimpleResult();
        try {
            // 1. 获取请求参数
            BizjyBusinessSyncDTO dto = getAndCheckParam(request.getInputStream(), BizjyBusinessSyncDTO.class);

            dto.setTriggerLabelPath("aicompare/business/sync");

            // 2. 获取请求报文（用于日志记录）
            String requestBody = GSON.toJson(dto);

            bizjyService.checkProject(dto.getProjectSeq(),Long.parseLong(dto.getBusinessId()),commonService.getQxdm());

            BizjyBusinessSyncResponse response = bizjyService.syncBusiness(dto, requestBody);
            // 3. 调用服务触发业务级同步

            // 4. 返回结果
            rtn.setData(response);
            LOGGER.info("【触发业务级同步接口】处理成功，jobId: {}, businessId: {}",
                    response != null ? response.getJobId() : "null",
                    dto.getBusinessId());

        } catch (BusinessException e) {
            LOGGER.error("【触发业务级同步接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【触发业务级同步接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }

        return rtn;
    }

    /**
     * 查询业务级同步状态
     * <p>
     * 用于查询某一次业务级同步请求当前的处理状态，并判断该业务是否已刷新到本次同步。
     * </p>
     * @param request HTTP请求
     * @return 操作结果
     */
    @RequestMapping("aicompare/business/queryStatus")
    public SimpleResult getBusinessSyncJobStatus(HttpServletRequest request) {

        SimpleResult<BizjyBusinessSyncJobResponse> rtn = new SimpleResult<>();
        try {
            // 1. 获取请求参数
            BizjyBusinessSyncJobQueryDTO dto = getAndCheckParam(request.getInputStream(), BizjyBusinessSyncJobQueryDTO.class);

            // 2. 调用服务查询业务级同步状态
            BizjyBusinessSyncJobResponse response = bizjyService.getBusinessSyncJobStatus(dto);

            // 3. 返回结果
            rtn.setData(response);
            LOGGER.info("【查询业务级同步状态接口】处理成功，jobId: {}, refreshState: {}",
                    dto.getJobId(),
                    response != null ? response.getRefreshState() : "null");

        } catch (BusinessException e) {
            LOGGER.error("【查询业务级同步状态接口】业务异常: {}", e.getMessage());
            rtn.setResultCode(ResultCode.APP_BIZ_ERROR);
            rtn.setMsg(e.getMessage());
        } catch (Exception e) {
            LOGGER.error("【查询业务级同步状态接口】系统异常", e);
            rtn.setResultCode(ResultCode.SERVICE_ERROR);
            rtn.setMsg("系统异常: " + e.getMessage());
        }
        return rtn;
    }

}
