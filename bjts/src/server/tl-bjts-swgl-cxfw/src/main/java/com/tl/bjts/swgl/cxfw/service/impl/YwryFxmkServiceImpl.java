package com.tl.bjts.swgl.cxfw.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.tl.bjts.swgl.cxfw.dao.YwryFxmkMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.YwryFxmkLsModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryFxmkModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkReleaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLookupVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLsVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaStatService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryFxmkService;
import com.tl.bjts.swgl.cxfw.utils.YwlyUtils;
import com.tl.common.ext.utils.GsonUtils;

/**
 * 说明：风险名库（税务端第四个菜单）业务服务实现
 * 说明：数据源统一 TL_TSSH；写操作整体事务，成功后刷新该业务员的 DA.FXMKSL
 * 说明：录入即生效、修改/撤销仅限本机关录入的有效记录，撤销统一 FXZT='3'，全程写 YWRY_FXMK_LS 留痕
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class YwryFxmkServiceImpl implements YwryFxmkService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryFxmkServiceImpl.class);

    /**
     * 风险类型「其他」，此时风险情况描述必填
     */
    private static final String FXLX_OTHER = "4";

    /**
     * 标注期限默认月数
     */
    private static final short DEFAULT_BZQX = 12;

    /**
     * 操作类型（字典 YWY_CZLX）：1新增 2修改 5撤销
     */
    private static final String CZLX_ADD = "1";
    private static final String CZLX_UPDATE = "2";
    private static final String CZLX_RELEASE = "5";

    /**
     * 有效状态：撤销（与 Mapper updateFxmkRelease 中 SET FXZT='3' 保持一致）
     */
    private static final String FXZT_RELEASED = "3";

    /**
     * 变更字段在缺失一侧的占位值，保证 xgqnr / xghnr 的 key 集合一致
     */
    private static final JsonPrimitive EMPTY_VALUE = new JsonPrimitive("");

    @Resource
    private YwryFxmkMapper fxmkMapper;

    @Resource
    private YwryDaStatService daStatService;

    @Resource
    private PlatformTransactionManager transactionManager;

    // ==================== 查询 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryFxmkListVO> queryList(FxmkQueryDTO dto) {
        List<YwryFxmkListVO> persons = fxmkMapper.queryFxmkPersonList(dto);
        if (persons == null || persons.isEmpty()) {
            return persons;
        }
        List<String> zjhmList = new ArrayList<String>();
        for (YwryFxmkListVO p : persons) {
            if (p.getZjhm() != null) {
                zjhmList.add(p.getZjhm());
            }
        }
        Map<String, List<YwryFxmkRowVO>> grouped = new HashMap<String, List<YwryFxmkRowVO>>();
        if (!zjhmList.isEmpty()) {
            List<YwryFxmkRowVO> rows = fxmkMapper.queryFxmkRowsByZjhmList(zjhmList);
            if (rows != null) {
                for (YwryFxmkRowVO row : rows) {
                    List<YwryFxmkRowVO> bucket = grouped.get(row.getZjhm());
                    if (bucket == null) {
                        bucket = new ArrayList<YwryFxmkRowVO>();
                        grouped.put(row.getZjhm(), bucket);
                    }
                    bucket.add(row);
                }
            }
        }
        for (YwryFxmkListVO p : persons) {
            List<YwryFxmkRowVO> details = grouped.get(p.getZjhm());
            p.setDetails(details == null ? new ArrayList<>() : details);
        }
        return persons;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryFxmkLookupVO> lookup(String zjhm, String qxdm) {
        if (isBlank(zjhm)) {
            throw new BusinessException("【证件号码】不能为空");
        }
        List<YwryFxmkLookupVO> ents = fxmkMapper.lookupBaByZjhm(zjhm, qxdm);
        if (ents == null || ents.isEmpty()) {
            throw new BusinessException("该证件号码在本机关辖区无已备案记录，不可录入风险名库");
        }
        return ents;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryFxmkLsVO> history(String zjhm) {
        if (isBlank(zjhm)) {
            throw new BusinessException("【证件号码】不能为空");
        }
        List<YwryFxmkLsVO> list = fxmkMapper.queryFxmkLsByZjhm(zjhm);
        if (list == null || list.isEmpty()) {
            return list;
        }
        for (YwryFxmkLsVO ls : list) {
            // 裁剪前先留存完整后值快照：前端「记录」列需要风险类型 / 标注期限 / 有效状态等记录摘要，
            // 而 xgqnr / xghnr 裁剪后只保留本次实际发生变更的字段，取不到这些摘要
            ls.setRecordSnapshot(ls.getXghnr());
            trimChangedSnapshot(ls);
        }
        return list;
    }

    // ==================== 写操作 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int add(final FxmkSaveDTO dto) {
        return txTemplate().execute(status -> doAdd(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int update(final FxmkSaveDTO dto) {
        return txTemplate().execute(status -> doUpdate(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int release(final FxmkReleaseDTO dto) {
        return txTemplate().execute(status -> doRelease(dto));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int expireAndRefresh() {
        return fxmkMapper.expireOverdueFxmk();
    }

    /**
     * 新增：校验本辖区已备案且选定单一企业，身份要素以备案库权威带出，录入即生效
     */
    private int doAdd(FxmkSaveDTO dto) {
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        if (isBlank(dto.getNsrsbh())) {
            throw new BusinessException("【备案企业】不能为空，请从带出企业清单中选定单一企业");
        }
        if (isBlank(dto.getFxlx())) {
            throw new BusinessException("【风险类型】不能为空");
        }
        if (FXLX_OTHER.equals(dto.getFxlx()) && isBlank(dto.getFxms())) {
            throw new BusinessException("风险类型为「其他」时【风险情况描述】不能为空");
        }
        List<YwryFxmkLookupVO> ents = fxmkMapper.lookupBaByZjhm(dto.getZjhm(), dto.getQxdm());
        if (ents == null || ents.isEmpty()) {
            throw new BusinessException("该证件号码在本机关辖区无已备案记录，不可录入风险名库");
        }
        YwryFxmkLookupVO ent = null;
        for (YwryFxmkLookupVO e : ents) {
            if (dto.getNsrsbh().equals(e.getNsrsbh())) {
                ent = e;
                break;
            }
        }
        if (ent == null) {
            throw new BusinessException("所选备案企业不属于该证件号码在本辖区的已备案企业，不可录入");
        }

        Date ks = YwlyUtils.parseDate(dto.getFxksrq());
        if (ks == null) {
            throw new BusinessException("【标注期限起】不能为空");
        }
        short bzqx = dto.getBzqx() == null ? DEFAULT_BZQX : dto.getBzqx().shortValue();
        Date js = YwlyUtils.parseDate(dto.getFxjsrq());
        if (js == null) {
            js = addMonths(ks, bzqx);
        }

        YwryFxmkModel model = new YwryFxmkModel();
        model.setFxmkid(fxmkMapper.nextFxmkId());
        model.setZjhm(ent.getZjhm());
        model.setYwyxm(ent.getYwyxm());
        model.setZjlx(ent.getZjlx());
        model.setBaqybs(ent.getNsrsbh());
        model.setNsrmc(ent.getQymc());
        model.setSwjgdm(dto.getSwjgDm());
        model.setFxlx(dto.getFxlx());
        model.setFxms(dto.getFxms());
        model.setBzqx(bzqx);
        model.setFxksrq(ks);
        model.setFxjsrq(js);
        model.setFxzt("1");
        model.setLrr(dto.getCzryMc());
        int rows = fxmkMapper.insertFxmk(model);

        insertLs(model.getFxmkid(), model.getZjhm(), CZLX_ADD, null, buildSnapshot(model),
                null, dto.getCzryDm(), dto.getSwjgDm());

        daStatService.refreshByZjhm(model.getZjhm());
        return rows;
    }

    /**
     * 修改：仅本机关录入的有效记录可改，业务员身份与备案企业不随修改变动
     */
    private int doUpdate(FxmkSaveDTO dto) {
        if (isBlank(dto.getFxmkid())) {
            throw new BusinessException("【风险记录ID】不能为空");
        }
        if (isBlank(dto.getFxlx())) {
            throw new BusinessException("【风险类型】不能为空");
        }
        if (FXLX_OTHER.equals(dto.getFxlx()) && isBlank(dto.getFxms())) {
            throw new BusinessException("风险类型为「其他」时【风险情况描述】不能为空");
        }
        BigDecimal fxmkid = new BigDecimal(dto.getFxmkid());
        YwryFxmkModel old = fxmkMapper.selectFxmkById(fxmkid,dto.getSwjgDm());
        if (old == null) {
            throw new BusinessException("未查询到风险记录，请刷新后重试");
        }
        if (!"1".equals(old.getFxzt())) {
            throw new BusinessException("仅有效状态的风险记录可修改");
        }

        //requireSameOrg(old, dto.getSwjgDm(), "修改");

        Date ks = YwlyUtils.parseDate(dto.getFxksrq());
        if (ks == null) {
            throw new BusinessException("【标注期限起】不能为空");
        }
        short bzqx = dto.getBzqx() == null ? (old.getBzqx() == null ? DEFAULT_BZQX : old.getBzqx())
                : dto.getBzqx().shortValue();
        Date js = YwlyUtils.parseDate(dto.getFxjsrq());
        if (js == null) {
            js = addMonths(ks, bzqx);
        }

        YwryFxmkModel updated = new YwryFxmkModel();
        updated.setFxmkid(fxmkid);
        updated.setZjhm(old.getZjhm());
        updated.setYwyxm(old.getYwyxm());
        updated.setZjlx(old.getZjlx());
        updated.setBaqybs(old.getBaqybs());
        updated.setNsrmc(old.getNsrmc());
        updated.setSwjgdm(old.getSwjgdm());
        updated.setFxlx(dto.getFxlx());
        updated.setFxms(dto.getFxms());
        updated.setBzqx(bzqx);
        updated.setFxksrq(ks);
        updated.setFxjsrq(js);
        // 修改不涉及有效状态，但快照需与实际记录保持一致，否则前后快照字段集合不一致，
        // 比对时会被误判为「有效状态被变更」
        updated.setFxzt(old.getFxzt());
        int rows = fxmkMapper.updateFxmk(updated);
        if (rows == 0) {
            throw new BusinessException("风险记录状态已变更，请刷新后重试");
        }

        insertLs(fxmkid, old.getZjhm(), CZLX_UPDATE, buildSnapshot(old), buildSnapshot(updated),
                null, dto.getCzryDm(), dto.getSwjgDm());

        daStatService.refreshByZjhm(old.getZjhm());
        return rows;
    }

    /**
     * 解除/撤销：一期单一动作，FXZT 置 3，仅本机关录入的有效记录可操作
     */
    private int doRelease(FxmkReleaseDTO dto) {
        if (isBlank(dto.getFxmkid())) {
            throw new BusinessException("【风险记录ID】不能为空");
        }
        if (isBlank(dto.getJcyy())) {
            throw new BusinessException("【解除/撤销原因】不能为空");
        }
        BigDecimal fxmkid = new BigDecimal(dto.getFxmkid());
        YwryFxmkModel old = fxmkMapper.selectFxmkById(fxmkid, dto.getSwjgDm());
        if (old == null) {
            throw new BusinessException("未查询到风险记录，请刷新后重试");
        }
        if (!"1".equals(old.getFxzt())) {
            throw new BusinessException("仅有效状态的风险记录可撤销");
        }

        //requireSameOrg(old, dto.getSwjgDm(), "撤销");

        int rows = fxmkMapper.updateFxmkRelease(fxmkid, dto.getJcyy(), dto.getCzryMc());
        if (rows == 0) {
            throw new BusinessException("风险记录状态已变更，请刷新后重试");
        }

        insertLs(fxmkid, old.getZjhm(), CZLX_RELEASE, buildSnapshot(old),
                buildSnapshot(buildReleasedModel(old)),
                dto.getJcyy(), dto.getCzryDm(), dto.getSwjgDm());

        daStatService.refreshByZjhm(old.getZjhm());
        return rows;
    }

    // ==================== 公共方法 ====================

    /**
     * 跨机关维护限制：仅本机关录入的记录可修改/撤销
     */
    private void requireSameOrg(YwryFxmkModel old, String swjgDm, String action) {
        if (isBlank(swjgDm) || !swjgDm.equals(old.getSwjgdm())) {
            throw new BusinessException("仅本主管退税机关录入的风险记录可" + action + "，异地录入记录只读");
        }
    }

    /**
     * 写操作留痕
     */
    private void insertLs(BigDecimal fxmkid, String zjhm, String czlx, String xgqnr, String xghnr,
                          String czyy, String czr, String cjjgdm) {
        YwryFxmkLsModel ls = new YwryFxmkLsModel();
        ls.setLsid(fxmkMapper.nextLsId());
        ls.setFxmkid(fxmkid);
        ls.setZjhm(zjhm);
        ls.setCzlx(czlx);
        ls.setXgqnr(xgqnr);
        ls.setXghnr(xghnr);
        ls.setCzyy(czyy);
        ls.setCzr(czr);
        ls.setCjjgdm(cjjgdm);
        fxmkMapper.insertFxmkLs(ls);
    }

    /**
     * 关键字段快照（差异留痕 JSON），供历史浮窗逐字段对照
     */
    private String buildSnapshot(YwryFxmkModel m) {
        Map<String, Object> snap = new LinkedHashMap<String, Object>();
        snap.put("fxlx", m.getFxlx());
        snap.put("fxms", m.getFxms());
        snap.put("bzqx", m.getBzqx());
        snap.put("fxksrq", YwlyUtils.formatDate(m.getFxksrq()));
        snap.put("fxjsrq", YwlyUtils.formatDate(m.getFxjsrq()));
        snap.put("baqybs", m.getBaqybs());
        snap.put("nsrmc", m.getNsrmc());
        snap.put("fxzt", m.getFxzt());
        return GsonUtils.getDefaultGson().toJson(snap);
    }

    /**
     * 构造撤销后的记录副本：仅有效状态由 1 变为 3，其余字段保持不变
     * 说明：撤销留痕必须带「变更后」快照，否则快照裁剪时全部字段都会被判为发生变更、
     *      后值统一填空串，前端历史浮窗的「变更后」列会整列显示为空
     */
    private YwryFxmkModel buildReleasedModel(YwryFxmkModel old) {
        YwryFxmkModel released = new YwryFxmkModel();
        released.setFxmkid(old.getFxmkid());
        released.setZjhm(old.getZjhm());
        released.setYwyxm(old.getYwyxm());
        released.setZjlx(old.getZjlx());
        released.setBaqybs(old.getBaqybs());
        released.setNsrmc(old.getNsrmc());
        released.setSwjgdm(old.getSwjgdm());
        released.setFxlx(old.getFxlx());
        released.setFxms(old.getFxms());
        released.setBzqx(old.getBzqx());
        released.setFxksrq(old.getFxksrq());
        released.setFxjsrq(old.getFxjsrq());
        released.setFxzt(FXZT_RELEASED);
        return released;
    }

    /**
     * 在起始日期上加标注期限月数
     */
    private Date addMonths(Date from, short months) {
        Calendar c = Calendar.getInstance();
        c.setTime(from);
        c.add(Calendar.MONTH, months);
        return c.getTime();
    }

    // ==================== 留痕变更比对 ====================

    /**
     * 留痕快照裁剪：xgqnr / xghnr 只保留本次实际发生变更的字段
     * 说明：xgqnr 取变更字段的变更前值，xghnr 取变更字段的变更后值，两侧 key 集合严格一致，
     *      前端遍历任一侧的 key 即可得到变更字段清单，逐 key 对照渲染「变更前 / 变更后」
     * 说明：新增留痕只存后值快照（xgqnr 各字段为空串）；修改留痕前后值均存；
     *      撤销留痕前后值均存，仅有效状态由 1 变为 3，其余字段两侧取值相同会被裁掉
     *      一侧缺失该字段时计为变更（新增 / 清空），两侧都缺失的字段无实质内容，不计入
     */
    private void trimChangedSnapshot(YwryFxmkLsVO ls) {
        JsonObject before = parseSnapshot(ls.getXgqnr());
        JsonObject after = parseSnapshot(ls.getXghnr());
        if (before == null || after == null) {
            // 快照解析失败，保留原始内容，避免覆盖已有数据
            return;
        }
        JsonObject beforeChanged = new JsonObject();
        JsonObject afterChanged = new JsonObject();
        Set<String> keys = new LinkedHashSet<String>();
        keys.addAll(before.keySet());
        keys.addAll(after.keySet());
        for (String key : keys) {
            JsonElement beforeValue = before.get(key);
            JsonElement afterValue = after.get(key);
            // 判定依据是「是否含有效内容」而非「key 是否存在」：库表空串与 null 语义等价，
            // 若按 key 存在性判定，一侧为 null 一侧为空串会被误判为变更，
            // 前端会展示出内容完全相同的变更行
            boolean beforeHas = hasContent(beforeValue);
            boolean afterHas = hasContent(afterValue);
            if (beforeHas && afterHas) {
                // 两侧都有内容：取值相同则未变更
                if (sameValue(beforeValue, afterValue)) {
                    continue;
                }
            } else if (!beforeHas && !afterHas) {
                // 两侧皆无内容：无实质变化
                continue;
            }
            beforeChanged.add(key, beforeHas ? beforeValue : EMPTY_VALUE);
            afterChanged.add(key, afterHas ? afterValue : EMPTY_VALUE);
        }
        ls.setXgqnr(GsonUtils.getDefaultGson().toJson(beforeChanged));
        ls.setXghnr(GsonUtils.getDefaultGson().toJson(afterChanged));
    }

    /**
     * 解析快照 JSON，解析失败时返回 null，由调用方决定保留原始内容
     * 说明：用 JsonObject 树解析，保留数值的原始字面量（12 不会被展开成 12.0）
     */
    private JsonObject parseSnapshot(String json) {
        if (json == null || json.trim().length() == 0) {
            return new JsonObject();
        }
        try {
            JsonObject snapshot = GsonUtils.getDefaultGson().fromJson(json, JsonObject.class);
            return snapshot == null ? new JsonObject() : snapshot;
        } catch (Exception e) {
            LOGGER.warn("解析风险名库留痕快照失败: {}", json, e);
            return null;
        }
    }

    /**
     * 快照值转字符串，空值统一转空字符串，用于比较两侧取值是否相同
     */
    private String text(JsonElement value) {
        if (value == null || value.isJsonNull()) {
            return "";
        }
        try {
            return value.getAsString();
        } catch (Exception e) {
            return value.toString();
        }
    }

    /**
     * 快照值是否含有效内容：null、空串、纯空白均视为无内容
     */
    private boolean hasContent(JsonElement value) {
        if (value == null || value.isJsonNull()) {
            return false;
        }
        return text(value).trim().length() > 0;
    }

    /**
     * 比较两个快照值是否相同，空值统一按空字符串比对
     */
    private boolean sameValue(JsonElement one, JsonElement other) {
        return text(one).trim().equals(text(other).trim());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private TransactionTemplate txTemplate() {
        return new TransactionTemplate(transactionManager);
    }
}
