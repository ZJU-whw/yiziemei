package com.tl.bjts.swgl.cxfw.service.ywly;

import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaCountDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaDetailDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaIdListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaListQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaSaveDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyCheckDupDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyNonCriticalUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyPhotoUploadDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyPhotoViewDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyReturnApplyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyRpcRequest;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBatchResultDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaDetailResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaListResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyCheckDupResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyPhotoVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyPhotoViewResultVO;

/**
 * 说明：业务员备案业务服务（企业端 RPC 业务实现层）
 * 说明：所有方法的数据源均为 TL_TSSH，由实现类上的 @TargetDataSource 切换
 * 说明：批量类接口单条失败不中断批次，失败项写入 failList
 * 作者：Mamf
 * 日期：2026-11-10
 */
public interface YwryBaService {

    /**
     * BA_SAVE 保存备案（新增 / 修改暂存），支持批量
     */
    YwlyBatchResultDTO save(YwlyRpcRequest request, YwlyBaSaveDTO dto);

    /**
     * BA_SUBMIT 提交备案，支持批量
     */
    YwlyBatchResultDTO submit(YwlyRpcRequest request, YwlyBaIdListDTO dto);

    /**
     * BA_DELETE 删除备案，支持批量
     */
    YwlyBatchResultDTO deleteBa(YwlyRpcRequest request, YwlyBaIdListDTO dto);

    /**
     * BA_RETURN_APPLY 申请回退，支持批量
     */
    YwlyBatchResultDTO returnApply(YwlyRpcRequest request, YwlyReturnApplyDTO dto);

    /**
     * BA_NON_CRITICAL_UPDATE 修改非关键要素（手机号、备注、跟单员）
     */
    YwlyBaVO nonCriticalUpdate(YwlyRpcRequest request, YwlyNonCriticalUpdateDTO dto);

    /**
     * BA_LIST 备案列表与场景计数查询
     */
    YwlyBaListResultVO list(YwlyRpcRequest request, YwlyBaListQueryDTO dto);

    /**
     * BA_COUNT 当前企业任务总体计数查询
     * 说明：只按企业范围统计各状态任务数，不受 BA_LIST 列表筛选条件影响
     */
    YwlyBaCountVO count(YwlyRpcRequest request, YwlyBaCountDTO dto);

    /**
     * BA_DETAIL 备案详情查询
     */
    YwlyBaDetailResultVO detail(YwlyRpcRequest request, YwlyBaDetailDTO dto);

    /**
     * BA_CHECK_DUP 证件号码判重
     */
    YwlyCheckDupResultVO checkDup(YwlyRpcRequest request, YwlyCheckDupDTO dto);

    /**
     * BA_PHOTO_UPLOAD 证件照片上传 / 替换
     */
    YwlyPhotoVO photoUpload(YwlyRpcRequest request, YwlyPhotoUploadDTO dto);

    /**
     * BA_PHOTO_VIEW 证件照片查看
     */
    YwlyPhotoViewResultVO photoView(YwlyRpcRequest request, YwlyPhotoViewDTO dto);
}
