package com.tl.bjts.swgl.cxfw.service.impl;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.List;

import javax.annotation.Resource;

import com.tl.bjts.swgl.cxfw.model.YwlyYwlyZtEnum;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.YwryBaRpcMapper;
import com.tl.bjts.swgl.cxfw.dao.YwryBadrMapper;
import com.tl.bjts.swgl.cxfw.dao.YwryQueryMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.YwlyBglxEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyBaZtEnum;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaBgLsModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaZjdxModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrHandleDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntPickVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrPhotoVO;
import com.tl.bjts.swgl.cxfw.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryBadrService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaStatService;
import com.tl.bjts.swgl.cxfw.utils.YwlyUtils;
import com.tl.bjts.swgl.cxfw.utils.YwrySnapshotBuilder;

/**
 * 说明：备案确认管理（税务端待办工作台）业务服务实现
 * 说明：数据源统一为 TL_TSSH；办理动作为批量整体事务，单条失败整批回滚
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class YwryBadrServiceImpl implements YwryBadrService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryBadrServiceImpl.class);

    @Resource
    private YwryBadrMapper badrMapper;

    /**
     * 按企业筛选弹框的聚合 SQL 与菜单二企业视角同源，统一放在 YwryQueryMapper
     */
    @Resource
    private YwryQueryMapper queryMapper;

    @Resource
    private YwryBaRpcMapper baMapper;

    @Resource
    private YwryDaStatService daStatService;

    @Resource
    private AppProperties appProperties;

    /**
     * OSS 读取：证件照片实际文件存于 OSS，库中只存路径
     */
    @Resource
    private ALYunOssHandle ossHandle;

    @Resource
    private PlatformTransactionManager transactionManager;

    // ==================== 查询 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwryBadrCountVO countGroup(YwryBadrDTO dto) {
        dto.setZjhm(YwlyUtils.normalizeZjhm(dto.getZjhm()));
        dto.setYwyztList(YwlyYwlyZtEnum.splitCodes(dto.getYwyzt()));
        return badrMapper.queryGroupCount(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryBadrListVO> queryList(YwryBadrDTO dto) {
        dto.setYwyztList(YwlyYwlyZtEnum.splitCodes(dto.getYwyzt()));
        dto.setZjhm(YwlyUtils.normalizeZjhm(dto.getZjhm()));
        return badrMapper.queryBadrList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int countList(YwryBadrDTO dto) {
        return badrMapper.countBadrList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwryBadrListVO detail(BigDecimal baId, String qxdm) {
        return badrMapper.queryBadrDetail(baId, qxdm);
    }

    /**
     * 证件照片查看：读 OSS 图片并以 Base64 返回
     * 说明：先按辖区过滤校验备案记录，避免越权查看他人证件照片
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwryBadrPhotoVO photo(BigDecimal baId, String qxdm) {
        if (badrMapper.queryBadrDetail(baId, qxdm) == null) {
            throw new BusinessException("未查询到备案记录，或该记录不在当前主管退税机关辖区范围内");
        }
        YwryBaZjdxModel photo = badrMapper.queryBaPhotoByBaid(baId);
        if (photo == null || isBlank(photo.getOssPath())) {
            throw new BusinessException("该备案记录未上传证件照片");
        }
        byte[] data = ossHandle.getYunData(appProperties.getAlossBucketName(), photo.getOssPath());
        if (data == null || data.length == 0) {
            throw new BusinessException("证件照片读取失败，请联系企业重新上传");
        }
        YwryBadrPhotoVO vo = new YwryBadrPhotoVO();
        vo.setFileName(resolveFileName(photo.getOssPath()));
        vo.setContentType("png".equalsIgnoreCase(photo.getWjgs()) ? "image/png" : "image/jpeg");
        vo.setFileBase64(Base64.getEncoder().encodeToString(data));
        vo.setFileSize(photo.getWjdx() == null ? null : Integer.valueOf(photo.getWjdx().intValue()));
        vo.setUploadTime(YwlyUtils.formatDateTime(photo.getSxrq()));
        return vo;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryBadrEntVO> entList(String zjhm, String qxdm) {
        return badrMapper.queryEntList(zjhm, qxdm);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryBadrEntPickVO> entPick(YwryQueryDTO dto) {
        return queryMapper.queryEntPick(dto);
    }

    // ==================== 办理动作 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int confirm(final YwryBadrHandleDTO dto) {
        return txTemplate().execute(status -> doConfirm(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int returnBa(final YwryBadrHandleDTO dto) {
        return txTemplate().execute(status -> doReturn(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int accept(final YwryBadrHandleDTO dto) {
        return txTemplate().execute(status -> doAccept(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int reject(final YwryBadrHandleDTO dto) {
        return txTemplate().execute(status -> doReject(dto));
    }

    /**
     * 确认备案：待确认 -> 已备案
     */
    private int doConfirm(YwryBadrHandleDTO dto) {
        List<YwryBaModel> list = requireBaList(dto);
        for (YwryBaModel ba : list) {
            checkScope(ba, dto.getQxdm());
            if (!YwlyBaZtEnum.DAI_QUE_REN.getCode().equals(ba.getBazt())) {
                throw new BusinessException("【确认备案】仅待确认状态的记录可确认，" + recordTag(ba));
            }
            int rows = badrMapper.updateBaConfirm(ba.getBaid(), ba.getVersion(), dto.getCzryMc());
            if (rows == 0) {
                throw new BusinessException("【确认备案】记录状态已变更，请刷新后重试，" + recordTag(ba));
            }
            // 前驱指针：税务确认依附于最近一次提交快照记录
            insertBgls(ba, YwlyBglxEnum.SHOU_WU_QUE_REN.getCode(), dto, null, null,
                    selectLastSubmitSnapshotId(ba.getBaid()));
            daStatService.refreshByZjhm(ba.getZjhm());
        }
        return list.size();
    }

    /**
     * 税务主动回退：待确认/已备案 -> 未备案，由企业重新提交
     */
    private int doReturn(YwryBadrHandleDTO dto) {
        if (isBlank(dto.getHtyy())) {
            throw new BusinessException("【回退原因】不能为空");
        }
        List<YwryBaModel> list = requireBaList(dto);
        for (YwryBaModel ba : list) {
            checkScope(ba, dto.getQxdm());
            if (!YwlyBaZtEnum.DAI_QUE_REN.getCode().equals(ba.getBazt())
                    && !YwlyBaZtEnum.YI_BA_AN.getCode().equals(ba.getBazt())) {
                throw new BusinessException("【税务主动回退】仅待确认或已备案状态的记录可回退，" + recordTag(ba));
            }
            int rows = badrMapper.updateBaReturn(ba.getBaid(), ba.getVersion(), dto.getCzryMc(), dto.getHtyy());
            if (rows == 0) {
                throw new BusinessException("【税务主动回退】记录状态已变更，请刷新后重试，" + recordTag(ba));
            }
            // 主动回退视同终止并行的待回退待办（补充说明规则2）：存在待受理申请时终止并成链，避免待回退分组残留幽灵待办
            YwryBaBgLsModel apply = baMapper.selectLastReturnApply(ba.getBaid());
            BigDecimal linkId = null;
            if (apply != null && YwlyBglxEnum.SQZT_DAI_SHOU_LI.equals(apply.getSqzt())) {
                badrMapper.updateBglsAccept(apply.getBglsid(), dto.getCzryMc());
                linkId = apply.getBglsid();
            } else {
                // 无待受理申请：前驱指针指向最近一次提交快照记录
                linkId = selectLastSubmitSnapshotId(ba.getBaid());
            }
            insertBgls(ba, YwlyBglxEnum.SHUI_WU_ZHU_DONG_HUI_TUI.getCode(), dto, dto.getHtyy(), null, linkId);
            daStatService.refreshByZjhm(ba.getZjhm());
        }
        return list.size();
    }

    /**
     * 受理企业回退申请：回退申请置已受理，备案状态回到未备案
     * 说明：受理时须由税务端填写回退原因，备案主表与受理留痕均取本次填写的值；
     *      企业申请时填写的原因保留在回退申请记录（BGLX='02'）中，不被覆盖
     */
    private int doAccept(YwryBadrHandleDTO dto) {

        List<YwryBaModel> list = requireBaList(dto);
        for (YwryBaModel ba : list) {
            checkScope(ba, dto.getQxdm());
            YwryBaBgLsModel apply = requirePendingApply(ba, "【受理回退申请】");
            int rows = badrMapper.updateBglsAccept(apply.getBglsid(), dto.getCzryMc());
            if (rows == 0) {
                throw new BusinessException("【受理回退申请】回退申请状态已变更，请刷新后重试，" + recordTag(ba));
            }
            int baRows = badrMapper.updateBaReturn(ba.getBaid(), ba.getVersion(), dto.getCzryMc(), ba.getHtyy());
            if (baRows == 0) {
                throw new BusinessException("【受理回退申请】记录状态已变更，请刷新后重试，" + recordTag(ba));
            }
            insertBgls(ba, YwlyBglxEnum.SHOU_LI_HUI_TUI.getCode(), dto, ba.getHtyy(), null, apply.getBglsid());
            daStatService.refreshByZjhm(ba.getZjhm());
        }
        return list.size();
    }

    /**
     * 驳回企业回退申请：回退申请置已驳回，备案状态不变
     */
    private int doReject(YwryBadrHandleDTO dto) {
        if (isBlank(dto.getBhyy())) {
            throw new BusinessException("【驳回原因】不能为空");
        }
        List<YwryBaModel> list = requireBaList(dto);
        for (YwryBaModel ba : list) {
            checkScope(ba, dto.getQxdm());
            YwryBaBgLsModel apply = requirePendingApply(ba, "【驳回回退申请】");
            int rows = badrMapper.updateBglsReject(apply.getBglsid(), dto.getCzryMc(), dto.getBhyy());
            if (rows == 0) {
                throw new BusinessException("【驳回回退申请】回退申请状态已变更，请刷新后重试，" + recordTag(ba));
            }
            insertBgls(ba, YwlyBglxEnum.BO_HUI.getCode(), dto, null, dto.getBhyy(), apply.getBglsid());
        }
        return list.size();
    }

    // ==================== 公共方法 ====================

    /**
     * 取待办理的备案记录，并做批量上限与记录完整性校验
     */
    private List<YwryBaModel> requireBaList(YwryBadrHandleDTO dto) {
        if (dto == null || dto.getBaIds() == null || dto.getBaIds().isEmpty()) {
            throw new BusinessException("【备案ID】不能为空");
        }
        int maxSize = appProperties.getYwryBatchLimit();
        if (dto.getBaIds().size() > maxSize) {
            throw new BusinessException("单次办理不能超过" + maxSize + "条，当前" + dto.getBaIds().size() + "条");
        }
        List<YwryBaModel> list = baMapper.selectBaByIds(dto.getBaIds());
        if (list == null || list.size() != dto.getBaIds().size()) {
            throw new BusinessException("存在无效的备案记录，请刷新后重试");
        }
        return list;
    }

    /**
     * 辖区校验：仅允许操作本主管退税机关辖区内的记录
     */
    private void checkScope(YwryBaModel ba, String qxdm) {
        if (isBlank(qxdm)) {
            throw new BusinessException("当前操作员未配置主管退税机关，无法办理");
        }
        if (isBlank(ba.getSwjgdm()) || !ba.getSwjgdm().startsWith(qxdm)) {
            throw new BusinessException("该记录（" + recordTag(ba) + "）不在当前主管退税机关辖区范围内");
        }
    }

    /**
     * 取待受理的回退申请，无待受理申请时抛出异常
     */
    private YwryBaBgLsModel requirePendingApply(YwryBaModel ba, String prefix) {
        YwryBaBgLsModel apply = baMapper.selectLastReturnApply(ba.getBaid());
        if (apply == null || !YwlyBglxEnum.SQZT_DAI_SHOU_LI.equals(apply.getSqzt())) {
            throw new BusinessException(prefix + "无待受理的回退申请，" + recordTag(ba));
        }
        return apply;
    }

    /**
     * 记录标识：用于前端提示信息，取「企业税号 + 业务员证件号码」这类可读信息
     * 说明：备案ID 为内部自增序列，对前端用户不友好，提示文案中一律不使用
     */
    private String recordTag(YwryBaModel ba) {
        if (ba == null) {
            return "";
        }
        String nsrsbh = isBlank(ba.getNsrsbh()) ? "" : ba.getNsrsbh();
        String zjhm = isBlank(ba.getZjhm()) ? "" : ba.getZjhm();
        return "税号:" + nsrsbh + "，证件号码:" + zjhm;
    }

    /**
     * 写入变更历史，记录本次办理动作与关键字段快照
     */
    private void insertBgls(YwryBaModel ba, String bglx, YwryBadrHandleDTO dto,
                            String htyy, String bhyy, BigDecimal gblsid) {
        YwryBaBgLsModel model = new YwryBaBgLsModel();
        model.setBglsid(baMapper.nextBglsId());
        model.setBaid(ba.getBaid());
        model.setDjxh(ba.getDjxh());
        model.setZjhm(ba.getZjhm());
        model.setYwyxm(ba.getYwyxm());
        model.setBglx(bglx);
        model.setBgly(YwlyBglxEnum.BGLY_SHUI_WU);
        // 说明：SQZT 仅服务于「企业申请回退(BGLX=02)」行的状态跟踪，
        //      税务端写入的 03/04/05/06 行不携带申请状态，由被其处理的那条「02」行承载
        model.setHtyy(htyy);
        model.setBhyy(bhyy);
        model.setGjjyJson(YwrySnapshotBuilder.buildTaxJson(ba, dto.getCzryDm(), dto.getCzryMc()));
        model.setSjr(dto.getCzryDm());
        model.setSwjgdm(dto.getSwjgDm());
        model.setClr(dto.getCzryDm());
        model.setGblsid(gblsid);
        baMapper.insertBgls(model);
    }

    /**
     * 取最近一条提交快照记录的BGLSID，作为变更历史链的前驱指针
     * 说明：查不到时返回 null（如历史数据缺提交快照），不影响本次业务动作
     */
    private BigDecimal selectLastSubmitSnapshotId(BigDecimal baId) {
        YwryBaBgLsModel snapshot = baMapper.selectLastSubmitSnapshot(baId);
        return snapshot == null ? null : snapshot.getBglsid();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * 从 OSS 路径中截取文件名
     */
    private String resolveFileName(String ossPath) {
        if (isBlank(ossPath)) {
            return null;
        }
        int index = ossPath.lastIndexOf('/');
        return index < 0 ? ossPath : ossPath.substring(index + 1);
    }

    private TransactionTemplate txTemplate() {
        return new TransactionTemplate(transactionManager);
    }
}
