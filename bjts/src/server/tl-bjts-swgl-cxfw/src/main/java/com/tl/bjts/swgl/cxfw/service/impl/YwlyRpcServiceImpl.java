package com.tl.bjts.swgl.cxfw.service.impl;

import javax.annotation.Resource;

import com.tl.bjts.swgl.cxfw.model.BjtsRpcBaseRequest;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.*;
import com.tl.bjts.swgl.cxfw.service.ywly.RpcServiceAdpter;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.common.ext.utils.AnnoUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.BjtsBizCodeEnum;
import com.tl.bjts.swgl.cxfw.model.BjtsRpcResultCode;
import com.tl.bjts.swgl.cxfw.service.ywly.YwryBaService;
import com.tl.common.ext.utils.GsonUtils;

/**
 * 说明：企业端 RPC 业务分发实现
 * 说明：本类只负责"功能号 -> 处理方法"的路由，具体业务逻辑下沉到 YwryBaService
 * 作者：Mamf
 * 日期：2026-11-10
 */
@Service
public class YwlyRpcServiceImpl extends RpcServiceAdpter {

    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(YwlyRpcServiceImpl.class);

    @Resource
    private YwryBaService ywryBaService;

    @Override
    public String getBizPrefix() {
        return TlConst.BJTS_PREFIX_YWYBA;
    }


    @Override
    public String dispatch(BjtsBizCodeEnum bizCode, BjtsRpcBaseRequest baseRequest,String content) {
        // 1. 读取报文并解析外层信封（沿用项目统一的 getAndCheckParam 解析 + 注解校验方式）
        YwlyRpcRequest request = GsonUtils.getDefaultGson().fromJson(content, YwlyRpcRequest.class);
        TlBeanUtils.copyPropertiesIgnoreNull(baseRequest, request);
        AnnoUtil.checkParam(request);

        switch (bizCode) {
            case BA_SAVE:
                return save(request);
            case BA_SUBMIT:
                return submit(request);
            case BA_DELETE:
                return deleteBa(request);
            case BA_RETURN_APPLY:
                return returnApply(request);
            case BA_NON_CRITICAL_UPDATE:
                return nonCriticalUpdate(request);
            case BA_LIST:
                return list(request);
            case BA_COUNT:
                return count(request);
            case BA_DETAIL:
                return detail(request);
            case BA_CHECK_DUP:
                return checkDup(request);
            case BA_PHOTO_UPLOAD:
                return photoUpload(request);
            case BA_PHOTO_VIEW:
                return photoView(request);
            default:
                throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "不支持的功能号：" + bizCode.getCode());
        }
    }


    /**
     * BA_SAVE 保存备案（新增/修改暂存，支持批量）
     */
    private String save(YwlyRpcRequest request) {
        YwlyBaSaveDTO dto = parseContent(request, YwlyBaSaveDTO.class);
        return toJson(ywryBaService.save(request, dto));
    }

    /**
     * BA_SUBMIT 提交备案（支持批量）
     */
    private String submit(YwlyRpcRequest request) {
        YwlyBaIdListDTO dto = parseContent(request, YwlyBaIdListDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.submit(request, dto));
    }

    /**
     * BA_DELETE 删除备案（支持批量）
     */
    private String deleteBa(YwlyRpcRequest request) {
        YwlyBaIdListDTO dto = parseContent(request, YwlyBaIdListDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.deleteBa(request, dto));
    }

    /**
     * BA_RETURN_APPLY 申请回退（支持批量）
     */
    private String returnApply(YwlyRpcRequest request) {
        YwlyReturnApplyDTO dto = parseContent(request, YwlyReturnApplyDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.returnApply(request, dto));
    }

    /**
     * BA_NON_CRITICAL_UPDATE 修改非关键要素
     */
    private String nonCriticalUpdate(YwlyRpcRequest request) {
        YwlyNonCriticalUpdateDTO dto = parseContent(request, YwlyNonCriticalUpdateDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.nonCriticalUpdate(request, dto));
    }

    /**
     * BA_LIST 备案列表与场景计数查询
     */
    private String list(YwlyRpcRequest request) {
        YwlyBaListQueryDTO dto = parseContent(request, YwlyBaListQueryDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.list(request, dto));
    }

    /**
     * BA_COUNT 当前企业任务总体计数查询
     */
    private String count(YwlyRpcRequest request) {
        YwlyBaCountDTO dto = parseContent(request, YwlyBaCountDTO.class);
        return toJson(ywryBaService.count(request, dto));
    }

    /**
     * BA_DETAIL 备案详情查询
     */
    private String detail(YwlyRpcRequest request) {
        YwlyBaDetailDTO dto = parseContent(request, YwlyBaDetailDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.detail(request, dto));
    }

    /**
     * BA_CHECK_DUP 证件号码判重
     */
    private String checkDup(YwlyRpcRequest request) {
        YwlyCheckDupDTO dto = parseContent(request, YwlyCheckDupDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.checkDup(request, dto));
    }

    /**
     * BA_PHOTO_UPLOAD 证件照片上传/替换
     */
    private String photoUpload(YwlyRpcRequest request) {
        YwlyPhotoUploadDTO dto = parseContent(request, YwlyPhotoUploadDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.photoUpload(request, dto));
    }

    /**
     * BA_PHOTO_VIEW 证件照片查看
     */
    private String photoView(YwlyRpcRequest request) {
        YwlyPhotoViewDTO dto = parseContent(request, YwlyPhotoViewDTO.class);
        AnnoUtil.checkParam(dto);
        return toJson(ywryBaService.photoView(request, dto));
    }

    /**
     * 解析业务报文为对应的入参对象
     * 说明：content 为 JSON 字符串，解析失败统一归为参数校验失败
     */
    private <T> T parseContent(YwlyRpcRequest request, Class<T> clazz) {
        if (request == null || StringUtils.isBlank(request.getContent())) {
            throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "【业务报文】不能为空");
        }
        try {
            T dto = GsonUtils.getDefaultGson().fromJson(request.getContent(), clazz);
            if (dto == null) {
                throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "【业务报文】解析结果为空");
            }
            return dto;
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.warn("【企业端RPC】业务报文解析失败，bizCode={}", request.getBizCode(), e);
            throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "【业务报文】格式错误");
        }
    }

    /**
     * 业务结果转 JSON 字符串
     */
    private String toJson(Object result) {
        return GsonUtils.getDefaultGson().toJson(result);
    }
}
