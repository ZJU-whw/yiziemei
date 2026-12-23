package com.tl.bjts.swgl.cxfw.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import javax.annotation.Resource;

import com.tl.bjts.swgl.cxfw.dao.YwryBaBgLsModelMapper;
import com.tl.bjts.swgl.cxfw.dao.YwryBaModelMapper;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaStatService;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.AnnoUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.conf.YwlyRpcProperties;
import com.tl.bjts.swgl.cxfw.dao.YwryBaRpcMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.YwlyBaZtEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyBglxEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyCjqdEnum;
import com.tl.bjts.swgl.cxfw.model.BjtsRpcResultCode;
import com.tl.bjts.swgl.cxfw.model.YwlySceneEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyQygllxEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyYwlyLyEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyYwlyZtEnum;
import com.tl.bjts.swgl.cxfw.model.YwlyZjlxEnum;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaBgLsModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaGdyModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaZjdxModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaCountDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaDetailDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaIdListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaInfoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaListQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaSaveDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBatchFailDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBatchResultDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBatchSuccessDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyCheckDupDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyGdyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyNonCriticalUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyPhotoUploadDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyPhotoViewDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyReturnApplyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyRpcRequest;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaDetailResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaListResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyChangeHistoryVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyCheckDupResultVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyGdyVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyLastReturnVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyPhotoVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyPhotoViewResultVO;
import com.tl.bjts.swgl.cxfw.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.cxfw.service.ywly.YwryBaService;
import com.tl.bjts.swgl.cxfw.utils.YwlyPhotoWatermarkUtil;
import com.tl.bjts.swgl.cxfw.utils.YwlyUtils;
import com.tl.bjts.swgl.cxfw.utils.YwrySnapshotBuilder;

/**
 * 说明：业务员备案业务服务实现（企业端 RPC 业务实现层）
 * 说明：数据源统一为 TL_TSSH；批量接口单条独立事务，单条失败不中断批次
 * 说明：企业登记序号库表列已改为 NUMBER(20)，对外契约仍为字符串，
 *      信封取值直接取自服务端企业信息查询结果，不做二次加工
 * 作者：Mamf
 * 日期：2026-11-10
 */
@Service
public class YwryBaServiceImpl implements YwryBaService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryBaServiceImpl.class);

    /** 默认批量上限 */
    private static final int DEFAULT_BATCH_MAX_SIZE = 100;
    /** 默认分页条数 */
    private static final int DEFAULT_PAGE_SIZE = 20;
    /** 默认分页上限 */
    private static final int DEFAULT_PAGE_MAX_SIZE = 500;
    /** 照片水印文案 */
    private static final String WATERMARK_TEXT = "仅限业务员备案使用";

    @Resource
    private YwryBaRpcMapper baMapper;

    @Resource
    private YwlyRpcProperties rpcProperties;

    @Resource
    private ALYunOssHandle ossHandle;

    @Resource
    private AppProperties appProperties;

    @Resource
    private YwryBaModelMapper ywryBaModelMapper;

    @Resource
    private PlatformTransactionManager transactionManager;

    // ==================== BA_SAVE ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBatchResultDTO save(YwlyRpcRequest request, YwlyBaSaveDTO dto) {
        List<YwlyBaInfoDTO> list = dto == null ? null : dto.getList();
        if (list == null || list.isEmpty()) {
            throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "【备案信息列表】不能为空");
        }
        int maxSize = rpcProperties.getBatchMaxSize() > 0 ? rpcProperties.getBatchMaxSize() : DEFAULT_BATCH_MAX_SIZE;
        if (list.size() > maxSize) {
            throw new BusinessException(BjtsRpcResultCode.BATCH_OVER_LIMIT.getCode(),
                    "单次提交不能超过" + maxSize + "条，当前" + list.size() + "条");
        }

        YwlyBatchResultDTO result = new YwlyBatchResultDTO();
        for (int i = 0; i < list.size(); i++) {
            int index = i + 1;
            Long baId = null;
            YwlyBaInfoDTO info=list.get(i);
            try {
                checkBaInfo(info);
                // 修改场景由入参中的备案ID标识，新增场景不传备案ID
                Long existBaId = parseOptionalBaId(info.getBaId());
                baId = existBaId;
                final Long currentId = existBaId;
                SaveResult saveResult = txTemplate().execute(status -> doSave(request, info, currentId));
                baId = saveResult.getBaId();
                result.addSuccess(new YwlyBatchSuccessDTO(index, baId, Long.valueOf(saveResult.getVersion()), info.getYwyxm(), info.getZjhm()));
            } catch (BusinessException e) {
                result.addFail(new YwlyBatchFailDTO(index, baId, info.getYwyxm(), info.getZjhm(), e.getCode(), e.getMsg()));
            }
        }
        return result;
    }

    /**
     * 单条保存（新增或修改暂存）
     */
    private SaveResult doSave(YwlyRpcRequest request, YwlyBaInfoDTO info, Long existBaId) {
        String djxh = request.getDjxh();
        String zjhm = YwlyUtils.normalizeZjhm(info.getZjhm());

        if (existBaId == null) {
            YwryBaModel dup = baMapper.selectBaByDjxhZjhm(djxh, zjhm);
            if (dup != null) {
                throw new BusinessException(BjtsRpcResultCode.ZJHM_DUPLICATE.getCode(), "证件号码已存在备案记录");
            }
            YwryBaModel model = new YwryBaModel();
            model.setBaid(baMapper.nextBaId());
            model.setDjxh(djxh);
            model.setNsrsbh(request.getNsrsbh());
            model.setQymc(request.getQyMc());
            model.setSwjgdm(request.getSwjgdm());
            fillBaInfo(model, info, zjhm);
            model.setBazt(YwlyBaZtEnum.WEI_BA_SHOU.getCode());
            model.setBacs(0);
            model.setCjqd(YwlyCjqdEnum.QI_YE_DUAN.getCode());
            model.setVersion(1);
            baMapper.insertBa(model);
            saveGdyList(model.getBaid(), info.getGdyList());
            return new SaveResult(model.getBaid(), 1);
        }

        BigDecimal baId = parseBaId(existBaId.toString());
        if (info.getVersion() == null) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【版本号】不能为空");
        }
        YwryBaModel old = requireBa(request, baId);
        // 待确认、已备案状态下关键要素只读，须由税务端回退后方可变更
        if (YwlyBaZtEnum.DAI_QUE_REN.getCode().equals(old.getBazt())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "待确认状态不允许修改，请等待税务端确认");
        }
        if (YwlyBaZtEnum.YI_BA_AN.getCode().equals(old.getBazt())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "已备案状态关键要素不允许修改，如需变更请先发起回退申请；手机号码、备注等非关键要素请使用非关键要素修改功能");
        }
        // 证件号码在备案次数大于0（发生过提交）后永久只读，回退亦不恢复
        if (!zjhm.equals(old.getZjhm()) && old.getBacs() != null && old.getBacs() > 0) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "该记录已提交过备案，证件号码不允许修改");
        }
        if (!zjhm.equals(old.getZjhm())) {
            YwryBaModel dup = baMapper.selectBaByDjxhZjhm(djxh, zjhm);
            if (dup != null && !dup.getBaid().equals(baId)) {
                throw new BusinessException(BjtsRpcResultCode.ZJHM_DUPLICATE.getCode(), "证件号码已存在备案记录");
            }
        }

        YwryBaModel model = new YwryBaModel();
        model.setBaid(baId);
        model.setQymc(request.getQyMc());
        fillBaInfo(model, info, zjhm);
        int rows = baMapper.updateBa(model, info.getVersion());
        if (rows == 0) {
            throw buildWriteConflict(baId, YwlyBaZtEnum.WEI_BA_SHOU.getCode());
        }
        if (info.getGdyList() != null) {
            baMapper.deleteGdyByBaid(baId);
            saveGdyList(baId, info.getGdyList());
        }
        // 暂存不写变更历史：只有提交后的状态才记录
        return new SaveResult(baId, info.getVersion() + 1);
    }

    /**
     * 填充备案主体的业务字段
     */
    private void fillBaInfo(YwryBaModel model, YwlyBaInfoDTO info, String zjhm) {
        model.setYwyxm(info.getYwyxm());
        model.setZjlx(info.getZjlx());
        model.setZjhm(zjhm);
        model.setSjhm(info.getSjhm());
        model.setGzrqKs(YwlyUtils.parseDate(info.getGzrqKs()));
        model.setGzrqJz(YwlyUtils.parseDate(info.getGzrqJz()));
        model.setYwyzt(info.getYwyzt());
        model.setZyckcp(info.getZyckcp());
        model.setHtqtbz(info.getHtqtbz());
        model.setSjjfbz(info.getSjjfbz());
        model.setGzzfbz(info.getGzzfbz());
        model.setYwyly(info.getYwyly());
        model.setQtlysm(info.getQtlysm());
        model.setBz(info.getBz());
    }

    // ==================== BA_SUBMIT ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBatchResultDTO submit(YwlyRpcRequest request, YwlyBaIdListDTO dto) {
        List<String> baIds = dto == null ? null : dto.getBaIds();
        checkBatchSize(baIds);
        YwlyBatchResultDTO result = new YwlyBatchResultDTO();
        for (int i = 0; i < baIds.size(); i++) {
            int index = i + 1;
            Long baId = null;
            try {
                final Long currentId = parseBaId(baIds.get(i)).longValue();
                baId = currentId;
                SubmitResult submitResult = txTemplate().execute(status -> doSubmit(request, currentId));
                result.addSuccess(new YwlyBatchSuccessDTO(index, baId, Long.valueOf(submitResult.getVersion()),
                        submitResult.getYwy(), submitResult.getZjhm()));
            } catch (BusinessException e) {
                result.addFail(buildFailItem(index, baId, e.getCode(), e.getMsg()));
            } catch (Exception e) {
                LOGGER.error("【企业端RPC】提交备案失败，index={}", index, e);
                result.addFail(buildFailItem(index, baId,
                        BjtsRpcResultCode.SYSTEM_ERROR.getCode(), BjtsRpcResultCode.SYSTEM_ERROR.getMsg()));
            }
        }
        return result;
    }

    @Resource
    private YwryDaStatService daStatService;

    /**
     * 单条提交备案
     */
    private SubmitResult doSubmit(YwlyRpcRequest request, Long baId) {
        BigDecimal id = new BigDecimal(baId);
        YwryBaModel model = requireBa(request, id);

        YwlyBaInfoDTO info=new YwlyBaInfoDTO();
        TlBeanUtils.copyPropertiesIgnoreNull(model,info);
        checkBaInfo(info);

        if (!YwlyBaZtEnum.WEI_BA_SHOU.getCode().equals(model.getBazt())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "当前状态为" + YwlyBaZtEnum.getNameByCode(model.getBazt()) + "，不允许提交");
        }
        if (baMapper.countZjdxByBaid(id) <= 0) {
            throw new BusinessException(BjtsRpcResultCode.PHOTO_MISSING.getCode(),
                    "证件照片未上传或不符合要求，请先上传证件照片");
        }

        int rows = baMapper.updateBaSubmit(id, model.getVersion(), request.getOperator());
        if (rows == 0) {
            throw buildWriteConflict(id, YwlyBaZtEnum.WEI_BA_SHOU.getCode());
        }
        model.setBazt(YwlyBaZtEnum.DAI_QUE_REN.getCode());
        model.setBacs(model.getBacs() + 1);
        model.setTjr(request.getOperator());
        model.setVersion(model.getVersion() + 1);
        // '01'提交快照：首次提交为链起点（无前驱）；被税务回退后重新提交时，挂在上轮回退记录之下
        writeChangeHistory(request, model, YwlyBglxEnum.TI_JIAO.getCode(), null, null,
                selectLastReturnRecordId(id));

        daStatService.refreshByZjhm(model.getZjhm());

        return new SubmitResult(model.getVersion(), model.getYwyxm(), model.getZjhm());
    }

    // ==================== BA_DELETE ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBatchResultDTO deleteBa(YwlyRpcRequest request, YwlyBaIdListDTO dto) {
        List<String> baIds = dto == null ? null : dto.getBaIds();
        checkBatchSize(baIds);
        YwlyBatchResultDTO result = new YwlyBatchResultDTO();
        // 删除前置校验：全部满足"未备案且备案次数为0且创建渠道为企业端"才执行，任一条不满足则整体终止
        List<DeleteCheckItem> checkItems = new ArrayList<DeleteCheckItem>();
        boolean allPass = true;
        for (int i = 0; i < baIds.size(); i++) {
            DeleteCheckItem item = checkDeleteItem(request, baIds.get(i), i + 1);
            checkItems.add(item);
            if (!item.isPass()) {
                allPass = false;
            }
        }
        if (!allPass) {
            for (DeleteCheckItem item : checkItems) {
                if (item.isPass()) {
                    result.addFail(buildFailItem(item.getIndex(), item.getBaId(),
                            BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                            "勾选记录中存在不满足删除条件的记录，本次批量删除已整体终止"));
                } else {
                    result.addFail(buildFailItem(item.getIndex(), item.getBaId(),
                            item.getErrorCode(), item.getErrorMsg()));
                }
            }
            return result;
        }
        for (DeleteCheckItem item : checkItems) {
            try {
                final Long currentId = item.getBaId();
                DeleteResult deleteResult = txTemplate().execute(status -> doDelete(request, currentId));
                // OSS 文件在事务提交后再清理，避免事务回滚导致库记录指向已删除的文件
                if (StringUtils.isNotBlank(deleteResult.getOssPath())) {
                    ossHandle.deleteObject(appProperties.getAlossBucketName(), deleteResult.getOssPath());
                }
                result.addSuccess(new YwlyBatchSuccessDTO(item.getIndex(), item.getBaId(), null,
                        deleteResult.getYwy(), deleteResult.getZjhm()));
            } catch (BusinessException e) {
                result.addFail(buildFailItem(item.getIndex(), item.getBaId(), e.getCode(), e.getMsg()));
            } catch (Exception e) {
                LOGGER.error("【企业端RPC】删除备案失败，index={}", item.getIndex(), e);
                result.addFail(buildFailItem(item.getIndex(), item.getBaId(),
                        BjtsRpcResultCode.SYSTEM_ERROR.getCode(), BjtsRpcResultCode.SYSTEM_ERROR.getMsg()));
            }
        }
        return result;
    }

    /**
     * 单条删除备案：主体、跟单员、照片一并删除，变更历史保留
     * 说明：仅删除库记录，返回待清理的 OSS 路径与删除前的业务员信息，由调用方在事务提交后清理
     */
    private DeleteResult doDelete(YwlyRpcRequest request, Long baId) {
        BigDecimal id = new BigDecimal(baId);
        YwryBaModel model = requireBa(request, id);
        checkDeletable(model);
        YwryBaZjdxModel photo = baMapper.selectZjdxByBaid(id);
        baMapper.deleteZjdxByBaid(id);
        baMapper.deleteGdyByBaid(id);
        // 删除 SQL 本身带状态限定，影响行数为0说明记录状态已被并发改动，未被删除
        int rows = baMapper.deleteBaById(id);
        if (rows == 0) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "记录状态已变更，不满足删除条件，未执行删除");
        }
        return new DeleteResult(photo == null ? null : photo.getOssPath(), model.getYwyxm(), model.getZjhm());
    }

    /**
     * 删除前置校验：仅"未备案且备案次数为0且创建渠道为企业端"的记录可删除
     * 说明：待备任务（税务端创建）与已提交过（备案次数大于0）的记录一律不可删除
     */
    private void checkDeletable(YwryBaModel model) {
        if (!YwlyBaZtEnum.WEI_BA_SHOU.getCode().equals(model.getBazt())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "当前状态为" + YwlyBaZtEnum.getNameByCode(model.getBazt()) + "，不允许删除");
        }
        if (model.getBacs() != null && model.getBacs().intValue() > 0) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "备案次数大于0（已提交过），不允许删除");
        }
        if (!YwlyCjqdEnum.QI_YE_DUAN.getCode().equals(model.getCjqd())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "创建渠道为" + YwlyCjqdEnum.getNameByCode(model.getCjqd()) + "，不允许删除");
        }
    }

    /**
     * 删除前置校验（单条），供批量整体判定使用
     */
    private DeleteCheckItem checkDeleteItem(YwlyRpcRequest request, String rawBaId, int index) {
        DeleteCheckItem item = new DeleteCheckItem(index);
        try {
            Long baId = parseBaId(rawBaId).longValue();
            item.setBaId(baId);
            YwryBaModel model = baMapper.selectBaById(new BigDecimal(baId));
            if (model == null || !StringUtils.equals(request.getDjxh(), model.getDjxh())) {
                item.fail(BjtsRpcResultCode.RECORD_NOT_FOUND.getCode(),
                        BjtsRpcResultCode.RECORD_NOT_FOUND.getMsg());
                return item;
            }
            checkDeletable(model);
            item.setPass(true);
        } catch (BusinessException e) {
            item.fail(e.getCode(), e.getMsg());
        } catch (Exception e) {
            LOGGER.error("【企业端RPC】删除前置校验失败，index={}", index, e);
            item.fail(BjtsRpcResultCode.SYSTEM_ERROR.getCode(), BjtsRpcResultCode.SYSTEM_ERROR.getMsg());
        }
        return item;
    }

    // ==================== BA_RETURN_APPLY ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBatchResultDTO returnApply(YwlyRpcRequest request, YwlyReturnApplyDTO dto) {
        List<String> baIds = dto == null ? null : dto.getBaIds();
        checkBatchSize(baIds);
        if (dto == null || StringUtils.isBlank(dto.getHtyy())) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【回退原因】不能为空");
        }
        YwlyBatchResultDTO result = new YwlyBatchResultDTO();
        for (int i = 0; i < baIds.size(); i++) {
            int index = i + 1;
            Long baId = null;
            try {
                final Long currentId = parseBaId(baIds.get(i)).longValue();
                baId = currentId;
                YwryBaModel applied = txTemplate().execute(status -> doReturnApply(request, currentId, dto.getHtyy()));
                result.addSuccess(new YwlyBatchSuccessDTO(index, baId, null,
                        applied.getYwyxm(), applied.getZjhm()));
            } catch (BusinessException e) {
                result.addFail(buildFailItem(index, baId, e.getCode(), e.getMsg()));
            } catch (Exception e) {
                LOGGER.error("【企业端RPC】申请回退失败，index={}", index, e);
                result.addFail(buildFailItem(index, baId,
                        BjtsRpcResultCode.SYSTEM_ERROR.getCode(), BjtsRpcResultCode.SYSTEM_ERROR.getMsg()));
            }
        }
        return result;
    }

    /**
     * 单条申请回退：仅写变更历史，主表状态由税务端受理后变更
     * 说明：返回申请回退的业务员信息，供批量回执回填姓名与证件号码
     */
    private YwryBaModel doReturnApply(YwlyRpcRequest request, Long baId, String htyy) {
        BigDecimal id = new BigDecimal(baId);
        YwryBaModel model = requireBa(request, id);
        if (!YwlyBaZtEnum.YI_BA_AN.getCode().equals(model.getBazt()) && !YwlyBaZtEnum.DAI_QUE_REN.getCode().equals(model.getBazt())) {
            throw new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                    "当前状态为" + YwlyBaZtEnum.getNameByCode(model.getBazt()) + "，不允许申请回退");
        }
        if (baMapper.countPendingReturnApply(id) > 0) {
            throw new BusinessException(BjtsRpcResultCode.RETURN_APPLY_EXISTS.getCode(),
                    BjtsRpcResultCode.RETURN_APPLY_EXISTS.getMsg());
        }
        YwryBaModel ywryBaModel = new YwryBaModel();
        ywryBaModel.setBaid(new BigDecimal(baId));
        ywryBaModel.setHtyy(htyy);
        ywryBaModelMapper.updateByPrimaryKeySelective(ywryBaModel);
        // 前驱指针：本次回退申请依附于最近一次提交快照记录
        writeChangeHistory(request, model, YwlyBglxEnum.QI_YE_HUI_TUI.getCode(),
                YwlyBglxEnum.SQZT_DAI_SHOU_LI, htyy, selectLastSubmitSnapshotId(id));
        return model;
    }

    // ==================== BA_NON_CRITICAL_UPDATE ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBaVO nonCriticalUpdate(YwlyRpcRequest request, YwlyNonCriticalUpdateDTO dto) {
        if (dto == null || StringUtils.isBlank(dto.getBaId())) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【备案ID】不能为空");
        }
        if (dto.getVersion() == null) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【版本号】不能为空");
        }
        BigDecimal baId = parseBaId(dto.getBaId());
        requireBa(request, baId);
        final YwlyNonCriticalUpdateDTO param = dto;
        txTemplate().execute(status -> {
            int rows = baMapper.updateBaNonCritical(baId, param.getSjhm(), param.getBz(), param.getVersion());
            if (rows == 0) {
                throw buildWriteConflict(baId, null);
            }
            if (param.getGdyList() != null) {
                baMapper.deleteGdyByBaid(baId);
                saveGdyList(baId, param.getGdyList());
            }
            return null;
        });
        YwryBaModel latest = baMapper.selectBaById(baId);
        return toBaVO(latest);
    }

    // ==================== BA_LIST ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBaListResultVO list(YwlyRpcRequest request, YwlyBaListQueryDTO dto) {
        if (YwlySceneEnum.getByCode(dto.getScene()) == null) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(), "【场景】取值不合法：" + dto.getScene());
        }
        // 企业范围由信封带入，外部传入无效
        dto.setDjxh(request.getDjxh());
        // 业务员状态多值：不传即不过滤全部状态；"在职"由前端用英文逗号拼接两个大代码
        dto.setYwyztList(YwlyYwlyZtEnum.splitCodes(dto.getYwyzt()));

        int pageNo = dto.getPageNo() == null || dto.getPageNo() < 1 ? 1 : dto.getPageNo();
        int pageSize = dto.getPageSize() == null || dto.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : dto.getPageSize();
        int pageMaxSize = rpcProperties.getPageMaxSize() > 0
                ? rpcProperties.getPageMaxSize() : DEFAULT_PAGE_MAX_SIZE;
        if (pageSize > pageMaxSize) {
            pageSize = pageMaxSize;
        }

        PageHelper.startPage(pageNo, pageSize);
        List<YwlyBaVO> rows = baMapper.queryBaList(dto);
        PageInfo<YwlyBaVO> pageInfo = new PageInfo<>(rows);
        for (YwlyBaVO row : rows) {
            fillBaNames(row);
        }

        YwlyBaCountVO count = baMapper.querySceneCount(dto);

        YwlyBaListResultVO result = new YwlyBaListResultVO();
        result.setPage(pageNo);
        result.setRecords(pageInfo.getTotal());
        result.setTotal(pageInfo.getPages());
        result.setRows(rows);
        result.setTjInfo(count);
        return result;
    }

    // ==================== BA_COUNT ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBaCountVO count(YwlyRpcRequest request, YwlyBaCountDTO dto) {
        // 企业范围由信封带入，统计口径不受 BA_LIST 列表筛选条件影响
        YwlyBaCountVO count = baMapper.queryCompanyTaskCount(request.getDjxh());
        if (count == null) {
            count = new YwlyBaCountVO();
            count.setAll(0);
        }
        return count;
    }

    // ==================== BA_DETAIL ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyBaDetailResultVO detail(YwlyRpcRequest request, YwlyBaDetailDTO dto) {

        BigDecimal baId = parseBaId(dto.getBaId());
        YwryBaModel model = requireBa(request, baId);

        YwlyBaDetailResultVO result = new YwlyBaDetailResultVO();
        YwlyBaVO base = toBaVO(model);
        fillBaNames(base);
        base.setGdyCount(baMapper.countGdyByBaid(baId));
        base.setHasPhoto(baMapper.countZjdxByBaid(baId) > 0);
        // 超期信息：与列表出参同一口径（数据库 SYSDATE 为基准）
        YwlyBaVO overdueInfo = baMapper.queryOverdueInfo(baId);
        if (overdueInfo != null) {
            base.setOverdue(overdueInfo.getOverdue());
            base.setOverdueDays(overdueInfo.getOverdueDays());
        }
        result.setBase(base);

        List<YwlyGdyVO> gdyList = new ArrayList<YwlyGdyVO>();
        for (YwryBaGdyModel gdy : baMapper.queryGdyList(baId)) {
            YwlyGdyVO gdyVO = new YwlyGdyVO();
            gdyVO.setXm(gdy.getXm());
            gdyVO.setZjlx(gdy.getZjlx());
            gdyVO.setZjhm(gdy.getZjhm());
            gdyVO.setSjhm(gdy.getSjhm());
            gdyList.add(gdyVO);
        }
        result.setGdyList(gdyList);

        YwryBaZjdxModel photo = baMapper.selectZjdxByBaid(baId);
        result.setPhoto(photo == null ? null : toPhotoVO(photo));

        YwryBaBgLsModel lastReturn = baMapper.selectLastReturnApply(baId);
        if (lastReturn != null) {
            YwlyLastReturnVO lastReturnVO = new YwlyLastReturnVO();
            lastReturnVO.setHtyy(lastReturn.getHtyy());
            lastReturnVO.setHtSj(YwlyUtils.formatDateTime(lastReturn.getSjsj()));
            result.setLastReturn(lastReturnVO);
        }

        List<YwlyChangeHistoryVO> historyList = new ArrayList<YwlyChangeHistoryVO>();
        for (YwryBaBgLsModel item : baMapper.queryChangeHistory(baId)) {
            YwlyChangeHistoryVO historyVO = new YwlyChangeHistoryVO();
            historyVO.setBglx(item.getBglx());
            historyVO.setBglxName(YwlyBglxEnum.getNameByCode(item.getBglx()));
            historyVO.setBgly(item.getBgly());
            historyVO.setBglyName(YwlyBglxEnum.getBglyName(item.getBgly()));
            historyVO.setSjsj(YwlyUtils.formatDateTime(item.getSjsj()));
            historyVO.setSjr(item.getSjr());
            historyVO.setHtyy(item.getHtyy());
            historyVO.setBhyy(item.getBhyy());
            historyVO.setSqzt(item.getSqzt());
            historyVO.setSqztName(YwlyBglxEnum.getSqztName(item.getSqzt()));
            // 处理时间/处理人：仅「企业申请回退」行有值（税务端受理或驳回时回写）
            historyVO.setClSj(YwlyUtils.formatDateTime(item.getClSj()));
            historyVO.setClr(item.getClr());
            historyList.add(historyVO);
        }
        result.setChangeHistory(historyList);
        return result;
    }

    // ==================== BA_CHECK_DUP ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyCheckDupResultVO checkDup(YwlyRpcRequest request, YwlyCheckDupDTO dto) {

        String zjhm = YwlyUtils.normalizeZjhm(dto.getZjhm());
        YwryBaModel model = baMapper.selectBaByDjxhZjhm(request.getDjxh(), zjhm);

        YwlyCheckDupResultVO result = new YwlyCheckDupResultVO();
        List<YwlyBaVO> recordList = new ArrayList<YwlyBaVO>();
        if (model != null) {
            YwlyBaVO vo = toBaVO(model);
            fillBaNames(vo);
            recordList.add(vo);
        }
        result.setDuplicate(Boolean.valueOf(model != null));
        result.setRecordList(recordList);
        return result;
    }

    // ==================== BA_PHOTO_UPLOAD ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyPhotoVO photoUpload(YwlyRpcRequest request, YwlyPhotoUploadDTO dto) {
        BigDecimal baId = parseBaId(dto.getBaId());
        YwryBaModel model = requireBa(request, baId);
        String djxh = request.getDjxh();

        byte[] raw = decodeBase64(dto.getFileBase64());
        if (raw == null || raw.length == 0) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【文件内容】Base64 解码失败");
        }
        String format = resolveFormat(dto.getFileName(), raw);

        //添加水印由企业端进行处理
        byte[] watermarked = YwlyPhotoWatermarkUtil.addWatermark(raw, format, WATERMARK_TEXT);
        // 服务端缺少字体或图形环境异常时降级为原图上传，不阻断业务流程
        boolean hasWatermark = watermarked != null;
        if (!hasWatermark) {
            watermarked = raw;
        }

        String ossKey = "ywly/ba/" + djxh + "/" + model.getBaid() + "/"
                + UUID.randomUUID().toString().replace("-", "") + "." + format;
        String bucket = ossHandle.putObject(ossKey, watermarked, 0, watermarked.length);
        if (bucket == null) {
            throw new BusinessException(BjtsRpcResultCode.SYSTEM_ERROR.getCode(), "证件照片上传失败，请稍后重试");
        }

        PhotoResult photoResult;
        try {
            final String key = ossKey;
            final int fileSize = watermarked.length / 1024 + 1;
            final Date now = new Date();
            photoResult = txTemplate().execute(status -> {
                YwryBaZjdxModel old = baMapper.selectZjdxByBaid(baId);
                String oldPath = old == null ? null : old.getOssPath();
                // 先删后插，保证同一备案同一时刻只有一条照片记录
                baMapper.deleteZjdxByBaid(baId);
                YwryBaZjdxModel photo = new YwryBaZjdxModel();
                photo.setZjdxid(baMapper.nextZjdxId());
                photo.setBaid(baId);
                photo.setDjxh(djxh);
                photo.setZjhm(model.getZjhm());
                photo.setOssPath(key);
                photo.setWjgs(format);
                photo.setWjdx(Long.valueOf(fileSize));
                photo.setSydjxh(djxh);
                photo.setSxrq(now);
                photo.setScr(request.getOperator());
                photo.setYxbz("1");
                baMapper.insertZjdx(photo);
                return new PhotoResult(photo, oldPath);
            });
        } catch (Exception e) {
            // 库事务失败时清理已上传的 OSS 文件，避免残留
            ossHandle.deleteObject(bucket, ossKey);
            throw e;
        }
        if (photoResult != null && StringUtils.isNotBlank(photoResult.getOldOssPath())) {
            ossHandle.deleteObject(bucket, photoResult.getOldOssPath());
        }

        YwlyPhotoVO photoVO = toPhotoVO(photoResult.getPhoto());
        photoVO.setHasWatermark(true);
        return photoVO;
    }

    // ==================== BA_PHOTO_VIEW ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwlyPhotoViewResultVO photoView(YwlyRpcRequest request, YwlyPhotoViewDTO dto) {
        if (dto == null || (StringUtils.isBlank(dto.getBaId()) && StringUtils.isBlank(dto.getZjxId()))) {
            throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(),
                    "【备案ID】与【证件对象ID】不能同时为空");
        }
        YwryBaZjdxModel photo;
        if (StringUtils.isNotBlank(dto.getBaId())) {
            BigDecimal baId = parseBaId(dto.getBaId());
            requireBa(request, baId);
            photo = baMapper.selectZjdxByBaid(baId);
        } else {
            photo = baMapper.selectZjdxById(parseBaId(dto.getZjxId()));
            if (photo != null && !StringUtils.equals(request.getDjxh(), photo.getDjxh())) {
                photo = null;
            }
        }
        if (photo == null) {
            throw new BusinessException(BjtsRpcResultCode.PHOTO_MISSING.getCode(),
                    BjtsRpcResultCode.PHOTO_MISSING.getMsg());
        }
        byte[] data = ossHandle.getYunData(appProperties.getAlossBucketName(), photo.getOssPath());
        if (data == null || data.length == 0) {
            throw new BusinessException(BjtsRpcResultCode.PHOTO_MISSING.getCode(), "证件照片读取失败，请重新上传");
        }
        YwlyPhotoViewResultVO result = new YwlyPhotoViewResultVO();
        result.setFileName(resolveFileName(photo));
        result.setContentType("png".equals(photo.getWjgs()) ? "image/png" : "image/jpeg");
        result.setFileBase64(java.util.Base64.getEncoder().encodeToString(data));
        return result;
    }

    // ==================== 内部公共方法 ====================

    /**
     * 校验并规整单条备案信息
     */
    private YwlyBaInfoDTO checkBaInfo(YwlyBaInfoDTO info) {

        try {
            AnnoUtil.checkParam(info);
        } catch (TlBusinessException e) {
            throw new BusinessException(e.getCode(), e.getSubMsg());
        }
        if (StringUtils.isEmpty(YwlyZjlxEnum.getNameByCode(info.getZjlx()))) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【证件类型】取值不合法：" + info.getZjlx());
        }
        if (!YwlyYwlyZtEnum.isValid(info.getYwyzt())) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【业务员状态】取值不合法：" + info.getYwyzt());
        }
        if (StringUtils.isEmpty(YwlyYwlyLyEnum.getNameByCode(info.getYwyly()))) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【业务员来源】取值不合法：" + info.getYwyly());
        }
        // 长度保护，超长直接拒绝，避免库层截断
        checkLength(info.getYwyxm(), 100, "【业务员姓名】");
        checkLength(YwlyUtils.normalizeZjhm(info.getZjhm()), 40, "【证件号码】");
        checkLength(info.getSjhm(), 20, "【手机号码】");
        checkLength(info.getZyckcp(), 500, "【主要出口产品】");
        checkLength(info.getHtqtbz(), 2, "【是否签订劳动合同】");
        checkLength(info.getSjjfbz(), 2, "【是否代缴社保】");
        checkLength(info.getGzzfbz(), 2, "【是否发放工资】");
        checkLength(info.getQtlysm(), 200, "【其他来源说明】");
        checkLength(info.getBz(), 1000, "【备注】");
        // 日期格式校验
        if (StringUtils.isNotBlank(info.getGzrqKs()) && YwlyUtils.parseDate(info.getGzrqKs()) == null) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【工作日期起】格式不正确，应为 yyyy-MM-dd");
        }
        if (StringUtils.isNotBlank(info.getGzrqJz()) && YwlyUtils.parseDate(info.getGzrqJz()) == null) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "【工作日期止】格式不正确，应为 yyyy-MM-dd");
        }
        return info;
    }

    /**
     * 长度校验
     */
    private void checkLength(String value, int maxLength, String label) {
        if (StringUtils.isBlank(value)) {
            return;
        }
        if (value.trim().length() > maxLength) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    label + "长度不能超过" + maxLength + "个字符");
        }
    }

    /**
     * 保存跟单员，同一备案内证件号码不可重复
     */
    private void saveGdyList(BigDecimal baId, List<YwlyGdyDTO> gdyList) {
        if (gdyList == null) {
            return;
        }
        List<String> zjhms = new ArrayList<String>();
        for (YwlyGdyDTO gdy : gdyList) {
            if (gdy == null || StringUtils.isBlank(gdy.getXm())) {
                throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【跟单员姓名】不能为空");
            }
            String zjhm = YwlyUtils.normalizeZjhm(gdy.getZjhm());
            if (StringUtils.isNotBlank(zjhm)) {
                if (zjhms.contains(zjhm)) {
                    throw new BusinessException(BjtsRpcResultCode.GDY_ZJHM_DUPLICATE.getCode(),
                            "跟单员证件号码重复：" + zjhm);
                }
                zjhms.add(zjhm);
            }
            YwryBaGdyModel model = new YwryBaGdyModel();
            model.setGdyid(baMapper.nextGdyId());
            model.setBaid(baId);
            model.setXm(gdy.getXm());
            model.setZjlx(gdy.getZjlx());
            model.setZjhm(zjhm);
            model.setSjhm(gdy.getSjhm());
            baMapper.insertGdy(model);
        }
    }

    /**
     * 写入变更历史：每条记录存变更后关键要素全量快照
     * 说明：gblsid 为前驱指针，指向本条变更所依附的上一笔变更记录
     *      提交快照首次提交取 null，被税务回退后重新提交时指向最近的「03」「05」记录
     */
    private void writeChangeHistory(YwlyRpcRequest request, YwryBaModel model, String bglx,
                                    String sqzt, String htyy, BigDecimal gblsid) {
        if (model == null) {
            return;
        }
        YwryBaBgLsModel history = new YwryBaBgLsModel();
        history.setBglsid(baMapper.nextBglsId());
        history.setBaid(model.getBaid());
        history.setDjxh(request.getDjxh());
        history.setZjhm(model.getZjhm());
        history.setYwyxm(model.getYwyxm());
        history.setBglx(bglx);
        history.setBgly(YwlyBglxEnum.BGLY_QI_YE);
        history.setSqzt(sqzt);
        history.setHtyy(htyy);
        history.setGjjyJson(YwrySnapshotBuilder.buildEntJson(model));
        // 业务流水号与 Redis 幂等键同源，存企业端原始流水号，可反查回企业端
        // 说明：变更历史表 BIZID 不建唯一约束，批量场景同一流水号可对应多条记录（每个备案一条）
        history.setBizid(request.getBizId());
        history.setSjr(request.getOperator());
        history.setSwjgdm(request.getSwjgdm());
        history.setGblsid(gblsid);
        baMapper.insertBgls(history);
    }

    /**
     * 取最近一条提交快照记录的BGLSID，作为变更历史链的前驱指针
     * 说明：查不到时返回 null（如历史数据缺提交快照），不影响本次业务动作
     */
    private BigDecimal selectLastSubmitSnapshotId(BigDecimal baId) {
        YwryBaBgLsModel snapshot = baMapper.selectLastSubmitSnapshot(baId);
        return snapshot == null ? null : snapshot.getBglsid();
    }

    /**
     * 取最近一条税务侧回退记录（'03'受理回退 或 '05'税务主动回退）的BGLSID
     * 说明：备案状态被打回未备案只可能由这两类记录造成，企业端重新提交时本次提交快照依附于它；
     *      首次提交时无此类记录，返回 null
     */
    private BigDecimal selectLastReturnRecordId(BigDecimal baId) {
        YwryBaBgLsModel record = baMapper.selectLastReturnRecord(baId);
        return record == null ? null : record.getBglsid();
    }

    /**
     * 查询并校验记录归属
     */
    private YwryBaModel requireBa(YwlyRpcRequest request, BigDecimal baId) {
        YwryBaModel model = baMapper.selectBaById(baId);
        if (model == null || !StringUtils.equals(request.getDjxh(), model.getDjxh())) {
            throw new BusinessException(BjtsRpcResultCode.RECORD_NOT_FOUND.getCode(),
                    BjtsRpcResultCode.RECORD_NOT_FOUND.getMsg());
        }
        return model;
    }

    /**
     * 写操作影响行数为 0 时的错误判定
     * 说明：SQL 层已带状态限定，0 行既可能是“状态被并发改动”也可能是“版本号不一致”，回查当前状态区分后给出准确错误码
     * 说明：expectedBazt 为 null 表示该操作不限定状态（如非关键要素修改），直接判为版本冲突
     */
    private BusinessException buildWriteConflict(BigDecimal baId, String expectedBazt) {
        if (expectedBazt != null) {
            YwryBaModel latest = baMapper.selectBaById(baId);
            if (latest != null && !expectedBazt.equals(latest.getBazt())) {
                return new BusinessException(BjtsRpcResultCode.STATUS_NOT_ALLOW.getCode(),
                        "当前状态为" + YwlyBaZtEnum.getNameByCode(latest.getBazt()) + "，不允许该操作");
            }
        }
        throw new TlBusinessException(BjtsRpcResultCode.VERSION_CONFLICT.getCode(),
                BjtsRpcResultCode.VERSION_CONFLICT.getMsg());
    }

    /**
     * 构造批量失败项回执：姓名与证件号从库表实时补全
     * 说明：记录已被删除或不属于当前企业时查不到，相应字段留空
     */
    private YwlyBatchFailDTO buildFailItem(Integer index, Long baId, Integer errorCode, String errorMsg) {
        YwryBaModel model = baId == null ? null : baMapper.selectBaById(new BigDecimal(baId));
        return new YwlyBatchFailDTO(index, baId,
                model == null ? null : model.getYwyxm(),
                model == null ? null : model.getZjhm(),
                errorCode, errorMsg);
    }

    /**
     * 批量入参数量校验
     */
    private void checkBatchSize(List<String> baIds) {
        if (baIds == null || baIds.isEmpty()) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【备案ID列表】不能为空");
        }
        int maxSize = rpcProperties.getBatchMaxSize() > 0 ? rpcProperties.getBatchMaxSize() : DEFAULT_BATCH_MAX_SIZE;
        if (baIds.size() > maxSize) {
            throw new BusinessException(BjtsRpcResultCode.BATCH_OVER_LIMIT.getCode(),
                    "单次提交不能超过" + maxSize + "条，当前" + baIds.size() + "条");
        }
    }

    /**
     * 解析备案ID
     */
    private BigDecimal parseBaId(String baId) {
        if (StringUtils.isBlank(baId)) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_EMPTY.getCode(), "【备案ID】不能为空");
        }
        try {
            return new BigDecimal(baId.trim());
        } catch (NumberFormatException e) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(), "【备案ID】格式不正确");
        }
    }

    /**
     * 解析可选的备案ID：为空表示新增场景，返回 null
     */
    private Long parseOptionalBaId(String baId) {
        if (StringUtils.isBlank(baId)) {
            return null;
        }
        return parseBaId(baId).longValue();
    }

    /**
     * Base64 解码，兼容带 data:image 前缀的写法
     */
    private byte[] decodeBase64(String fileBase64) {
        String value = fileBase64.trim();
        int index = value.indexOf("base64,");
        if (index > 0) {
            value = value.substring(index + "base64,".length());
        }
        try {
            return java.util.Base64.getDecoder().decode(value);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * 解析照片格式，仅允许 jpg / png
     */
    private String resolveFormat(String fileName, byte[] data) {
        String format = null;
        if (StringUtils.isNotBlank(fileName) && fileName.contains(".")) {
            format = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
        }
        if ("jpeg".equals(format)) {
            format = "jpg";
        }
        if (!"jpg".equals(format) && !"png".equals(format)) {
            format = detectFormat(data);
        }
        if (!"jpg".equals(format) && !"png".equals(format)) {
            throw new BusinessException(BjtsRpcResultCode.FIELD_FORMAT_ERROR.getCode(),
                    "证件照片仅支持 jpg、png 格式");
        }
        return format;
    }

    /**
     * 按文件头识别图片格式
     */
    private String detectFormat(byte[] data) {
        if (data != null && data.length > 3
                && (data[0] & 0xFF) == 0x89 && data[1] == 0x50 && data[2] == 0x4E && data[3] == 0x47) {
            return "png";
        }
        if (data != null && data.length > 2 && (data[0] & 0xFF) == 0xFF && (data[1] & 0xFF) == 0xD8) {
            return "jpg";
        }
        return "";
    }

    /**
     * 从 OSS 路径中截取文件名
     */
    private String resolveFileName(YwryBaZjdxModel photo) {
        String path = photo.getOssPath();
        if (StringUtils.isBlank(path)) {
            return null;
        }
        int index = path.lastIndexOf('/');
        return index < 0 ? path : path.substring(index + 1);
    }

    /**
     * 备案主体转出参
     */
    private YwlyBaVO toBaVO(YwryBaModel model) {
        YwlyBaVO vo = new YwlyBaVO();
        if (model == null) {
            return vo;
        }

        TlBeanUtils.copyPropertiesIgnoreNull(model, vo);
        vo.setBaId(model.getBaid() == null ? null : Long.valueOf(model.getBaid().longValue()));
        vo.setGzrqKs(YwlyUtils.formatDate(model.getGzrqKs()));
        vo.setGzrqJz(YwlyUtils.formatDate(model.getGzrqJz()));
        vo.setBasj(YwlyUtils.formatDateTime(model.getBasj()));
        vo.setTjSj(YwlyUtils.formatDateTime(model.getTjSj()));
        vo.setHtSj(YwlyUtils.formatDateTime(model.getHtSj()));
        vo.setRwjzsj(YwlyUtils.formatDate(model.getRwjzsj()));

        vo.setBzt(model.getBazt());
        vo.setQyMc(model.getQymc());

        // 超期信息：默认非待备任务不超期，具体值由列表 SQL / 详情查询覆盖
        vo.setOverdue(Boolean.FALSE);
        vo.setOverdueDays(0);

        // 创建时间：与列表出参保持同一格式（yyyy-MM-dd HH:mm:ss）
        vo.setCjsj(YwlyUtils.formatDateTime(model.getCjsj()));
        vo.setQrSj(YwlyUtils.formatDateTime(model.getQrSj()));
        return vo;
    }

    /**
     * 填充出参中的枚举中文名
     */
    private void fillBaNames(YwlyBaVO vo) {
        if (vo == null) {
            return;
        }
        vo.setZjlxName(YwlyZjlxEnum.getNameByCode(vo.getZjlx()));
        vo.setYwyztName(YwlyYwlyZtEnum.getNameByCode(vo.getYwyzt()));
        vo.setYwylyName(YwlyYwlyLyEnum.getNameByCode(vo.getYwyly()));
        vo.setBztName(YwlyBaZtEnum.getNameByCode(vo.getBzt()));
        vo.setCjqdName(YwlyCjqdEnum.getNameByCode(vo.getCjqd()));
        vo.setQygllxName(YwlyQygllxEnum.getNameByCode(vo.getQygllx()));
        vo.setSqztName(YwlyBglxEnum.getSqztName(vo.getSqzt()));
        // 处理方式与变更来源：均由列表 SQL 推导，此处只补中文名
        vo.setClztName(YwlyBglxEnum.getNameByCode(vo.getClzt()));
        vo.setBglyName(YwlyBglxEnum.getBglyName(vo.getBgly()));
    }

    /**
     * 照片记录转出参
     */
    private YwlyPhotoVO toPhotoVO(YwryBaZjdxModel photo) {
        YwlyPhotoVO vo = new YwlyPhotoVO();
        vo.setZjxId(photo.getZjdxid() == null ? null : Long.valueOf(photo.getZjdxid().longValue()));
        vo.setFileName(resolveFileName(photo));
        vo.setFileSize(photo.getWjdx() == null ? null : Integer.valueOf(photo.getWjdx().intValue()));
        vo.setUploadTime(YwlyUtils.formatDateTime(photo.getSxrq()));
        vo.setHasWatermark(Boolean.TRUE);
        return vo;
    }

    private TransactionTemplate txTemplate() {
        return new TransactionTemplate(transactionManager);
    }

    // ==================== 内部结果对象 ====================

    /**
     * 保存结果
     */
    private static class SaveResult {
        private final Long baId;
        private final Integer version;

        SaveResult(BigDecimal baId, Integer version) {
            this.baId = baId == null ? null : Long.valueOf(baId.longValue());
            this.version = version;
        }

        Long getBaId() {
            return baId;
        }

        Integer getVersion() {
            return version;
        }
    }

    /**
     * 提交结果
     */
    private static class SubmitResult {
        private final Integer version;
        private final String ywy;
        private final String zjhm;

        SubmitResult(Integer version, String ywy, String zjhm) {
            this.version = version;
            this.ywy = ywy;
            this.zjhm = zjhm;
        }

        Integer getVersion() {
            return version;
        }

        String getYwy() {
            return ywy;
        }

        String getZjhm() {
            return zjhm;
        }
    }

    /**
     * 照片上传结果
     */
    private static class PhotoResult {
        private final YwryBaZjdxModel photo;
        private final String oldOssPath;

        PhotoResult(YwryBaZjdxModel photo, String oldOssPath) {
            this.photo = photo;
            this.oldOssPath = oldOssPath;
        }

        YwryBaZjdxModel getPhoto() {
            return photo;
        }

        String getOldOssPath() {
            return oldOssPath;
        }
    }

    /**
     * 删除结果
     */
    private static class DeleteResult {
        private final String ossPath;
        private final String ywy;
        private final String zjhm;

        DeleteResult(String ossPath, String ywy, String zjhm) {
            this.ossPath = ossPath;
            this.ywy = ywy;
            this.zjhm = zjhm;
        }

        String getOssPath() {
            return ossPath;
        }

        String getYwy() {
            return ywy;
        }

        String getZjhm() {
            return zjhm;
        }
    }

    /**
     * 批量删除前置校验结果
     */
    private static class DeleteCheckItem {
        private final int index;
        private Long baId;
        private boolean pass;
        private int errorCode;
        private String errorMsg;

        DeleteCheckItem(int index) {
            this.index = index;
        }

        void fail(int errorCode, String errorMsg) {
            this.pass = false;
            this.errorCode = errorCode;
            this.errorMsg = errorMsg;
        }

        int getIndex() {
            return index;
        }

        Long getBaId() {
            return baId;
        }

        void setBaId(Long baId) {
            this.baId = baId;
        }

        boolean isPass() {
            return pass;
        }

        void setPass(boolean pass) {
            this.pass = pass;
        }

        int getErrorCode() {
            return errorCode;
        }

        String getErrorMsg() {
            return errorMsg;
        }
    }
}
