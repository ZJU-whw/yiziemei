package com.tl.bjts.swgl.cxfw.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import com.tl.bjts.swgl.cxfw.model.YwlyYwlyZtEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.dao.YwryBadrMapper;
import com.tl.bjts.swgl.cxfw.dao.YwryQueryMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryHistoryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryEntVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryHistoryVO;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryQueryService;
import com.tl.bjts.swgl.cxfw.utils.YwlyUtils;
import com.tl.bjts.swgl.cxfw.utils.YwrySnapshotBuilder;
import com.tl.common.ext.utils.GsonUtils;

/**
 * 说明：备案情况查询（税务端第二个菜单）业务服务实现
 * 说明：纯查询菜单，不含任何写操作；两个视角的查询条件互不叠加
 * 说明：orderSql 由前端列头排序下传，SQL 层为 ${} 拼接，故在业务层按白名单解析后再下发
 * 说明：登记序号查询条件统一在业务层规整为纯数字串，避免库层 TO_NUMBER 转换时报 ORA-01722
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class YwryQueryServiceImpl implements YwryQueryService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryQueryServiceImpl.class);

    /**
     * 企业视角排序白名单：前端列名 -> SQL 别名
     * 说明：别名统一全大写无下划线，与 Mapper XML 中的列别名完全一致
     */
    private static final Map<String, String> ENT_ORDER_COLS = buildOrderCols(
            "nsrsbh", "NSRSBH", "qymc", "QYMC", "swjgmc", "SWJGMC", "flgldj", "FLGLDJ",
            "qylx", "QYLX", "lrs", "LRS", "ybs", "YBS", "dqr", "DQR", "wbs", "WBS",
            "lzs", "LZS", "bhs", "BHS");

    /**
     * 业务员视角排序白名单：前端列名 -> SQL 别名
     */
    private static final Map<String, String> BA_ORDER_COLS = buildOrderCols(
            "qymc", "QYMC", "nsrsbh", "NSRSBH", "swjgmc", "SWJGMC", "ywyxm", "YWYXM",
            "zjlx", "ZJLX", "zjhm", "ZJHM", "bazt", "BAZT", "basj", "BASJ",
            "gzrqks", "GZRQKS", "gzrqjz", "GZRQJZ", "ywyzt", "YWYZT");

    /**
     * 参与差异标注的关键要素，共 11 个（证件号码不参与标注）
     */
    private static final List<String> DIFF_KEYS = Collections.unmodifiableList(Arrays.asList(
            YwrySnapshotBuilder.KEY_YWYXM, YwrySnapshotBuilder.KEY_ZJLX, YwrySnapshotBuilder.KEY_SJHM,
            YwrySnapshotBuilder.KEY_GZRQKS, YwrySnapshotBuilder.KEY_GZRQJZ,
            YwrySnapshotBuilder.KEY_ZYCKCP, YwrySnapshotBuilder.KEY_HTQTBZ,
            YwrySnapshotBuilder.KEY_SJJFBZ, YwrySnapshotBuilder.KEY_GZZFBZ,
            YwrySnapshotBuilder.KEY_YWYZT, YwrySnapshotBuilder.KEY_YWYLY));

    @Resource
    private YwryQueryMapper queryMapper;

    @Resource
    private YwryBadrMapper badrMapper;

    // ==================== 企业视角 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryQueryEntVO> queryEntList(YwryQueryDTO dto) {
        dto.setOrderSql(resolveOrderSql(dto.getOrderSql(), ENT_ORDER_COLS));
        return queryMapper.queryEntList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int countEntList(YwryQueryDTO dto) {
        dto.setDjxh(resolveQueryDjxh(dto.getDjxh()));
        return queryMapper.countEntList(dto);
    }

    // ==================== 业务员视角 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryQueryBaVO> queryBaList(YwryQueryDTO dto) {
        dto.setYwyztList(YwlyYwlyZtEnum.splitCodes(dto.getYwyzt()));
        dto.setOrderSql(resolveOrderSql(dto.getOrderSql(), BA_ORDER_COLS));
        return queryMapper.queryBaList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int countBaList(YwryQueryDTO dto) {
        dto.setDjxh(resolveQueryDjxh(dto.getDjxh()));
        return queryMapper.countBaList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public YwryBadrListVO detail(BigDecimal baId, String qxdm) {
        return badrMapper.queryBadrDetail(baId, qxdm);
    }

    // ==================== 变更历史 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public Map<String, Object> queryHistory(YwryQueryHistoryDTO dto) {
        dto.setDjxh(resolveQueryDjxh(dto.getDjxh()));
        List<YwryQueryHistoryVO> rows = queryMapper.queryHistoryList(dto);
        fillHistoryRows(rows);
        Map<String, Object> data = new LinkedHashMap<String, Object>();
        data.put("ywyxm", rows.isEmpty() ? "" : rows.get(0).getYwyxm());
        data.put("zjhm", dto.getZjhm());
        data.put("bgzs", queryMapper.countHistoryVersion(dto));
        data.put("glqysl", queryMapper.countHistoryEnt(dto));
        data.put("rows", rows);
        return data;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwryQueryBaVO> queryHistoryEntList(YwryQueryHistoryDTO dto) {
        dto.setDjxh(resolveQueryDjxh(dto.getDjxh()));
        return queryMapper.queryHistoryEntList(dto);
    }

    // ==================== 下拉字典 ====================

    @Override
    public List<Map<String, String>> queryFlgldj() {
        List<SysDict> dicts = queryMapper.queryFlgldjDict();
        List<Map<String, String>> list = new ArrayList<Map<String, String>>();
        if (dicts == null) {
            return list;
        }
        for (SysDict dict : dicts) {
            Map<String, String> item = new LinkedHashMap<String, String>();
            item.put("code", dict.getDcode());
            item.put("name", dict.getDname());
            list.add(item);
        }
        return list;
    }

    // ==================== 公共方法 ====================

    /**
     * 规整查询条件中的企业登记序号
     * 说明：库表列已改为 NUMBER(20)，Mapper 层过滤条件统一用 TO_NUMBER 转换，
     *      前端传入的登记序号必须是纯数字串，否则到库层会报 ORA-01722；
     *      未填写（空串或纯空白）时保持不填语义，不参与过滤
     */
    private String resolveQueryDjxh(String djxh) {
        if (djxh == null || djxh.trim().length() == 0) {
            return null;
        }
        String normalized = YwlyUtils.normalizeDjxh(djxh);
        if (normalized == null) {
            throw new BusinessException("【企业登记序号】格式不正确，只能填写数字");
        }
        return normalized;
    }

    /**
     * 解析前端下传的排序片段
     * 说明：格式为「列名 [ASC|DESC]」，多个用逗号分隔；列名不在白名单内直接报错，
     *      避免非法内容被 ${} 拼进 SQL
     */
    private String resolveOrderSql(String orderSql, Map<String, String> whitelist) {
        if (orderSql == null || orderSql.trim().length() == 0) {
            return null;
        }
        String[] items = orderSql.split(",");
        List<String> parts = new ArrayList<String>();
        for (String item : items) {
            String it = item.trim();
            if (it.length() == 0) {
                continue;
            }
            String[] seg = it.split("\\s+");
            String col = seg[0];
            String dir = seg.length > 1 ? seg[1].toUpperCase() : "ASC";
            String alias = whitelist.get(col.toLowerCase());
            if (alias == null) {
                throw new BusinessException("【备案情况查询】不支持的排序字段：" + col);
            }
            if (!"ASC".equals(dir) && !"DESC".equals(dir)) {
                dir = "ASC";
            }
            parts.add(alias + " " + dir + " NULLS LAST");
        }
        if (parts.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(part);
        }
        return sb.toString();
    }

    /**
     * 解析排序白名单：成对的「前端列名, SQL 别名」
     */
    private static Map<String, String> buildOrderCols(String... pairs) {
        Map<String, String> cols = new LinkedHashMap<String, String>();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            cols.put(pairs[i], pairs[i + 1]);
        }
        return Collections.unmodifiableMap(cols);
    }

    /**
     * 回填变更历史版本行：要素值、版本号与差异标记
     * 说明：要素值取自变更历史表的快照 JSON；版本号按「同一企业各自成链」编号，1 = 最新；
     *      差异基准为同企业的上一版本（时间上更早的一版），最旧一版无基准故全部为 false
     */
    private void fillHistoryRows(List<YwryQueryHistoryVO> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        List<Map<String, Object>> snapshots = new ArrayList<Map<String, Object>>(rows.size());
        for (YwryQueryHistoryVO row : rows) {
            Map<String, Object> snapshot = parseSnapshot(row.getGjjyJson());
            snapshots.add(snapshot);
            fillElements(row, snapshot);
        }
        // 版本号：同一企业的版本独立成链，最早一版为第 1 版，逐版递增，最新一版为末版
        // 说明：列表行序仍为最新在前（SJSJ DESC），故此处按倒序遍历编号，与行序方向相反
        // 说明：先统计各企业的版本总数，用于判定哪一行是最新一版
        Map<String, Integer> totalByEnt = new HashMap<String, Integer>();
        for (YwryQueryHistoryVO row : rows) {
            String djxh = row.getDjxh();
            Integer total = totalByEnt.get(djxh);
            totalByEnt.put(djxh, Integer.valueOf(total == null ? 1 : total.intValue() + 1));
        }
        Map<String, Integer> versionCounter = new HashMap<String, Integer>();
        for (int i = rows.size() - 1; i >= 0; i--) {
            YwryQueryHistoryVO row = rows.get(i);
            String djxh = row.getDjxh();
            Integer current = versionCounter.get(djxh);
            int version = current == null ? 1 : current.intValue() + 1;
            versionCounter.put(djxh, Integer.valueOf(version));
            row.setVersion(Integer.valueOf(version));
            Integer total = totalByEnt.get(djxh);
            row.setIsLatest(Boolean.valueOf(total != null && version == total.intValue()));
        }
        // 差异标记：倒序遍历，维护同企业更早一版的快照作为比对基准
        Map<String, Map<String, Object>> olderSnapshotByEnt = new HashMap<String, Map<String, Object>>();
        for (int i = rows.size() - 1; i >= 0; i--) {
            YwryQueryHistoryVO row = rows.get(i);
            Map<String, Object> older = olderSnapshotByEnt.get(row.getDjxh());
            Map<String, Boolean> diff = new LinkedHashMap<String, Boolean>();
            for (String key : DIFF_KEYS) {
                boolean changed = false;
                if (older != null) {
                    changed = !sameValue(snapshots.get(i).get(key), older.get(key));
                }
                diff.put(key, Boolean.valueOf(changed));
            }
            row.setDiff(diff);
            olderSnapshotByEnt.put(row.getDjxh(), snapshots.get(i));
        }
    }

    /**
     * 用快照回填版本行的各关键要素
     */
    private void fillElements(YwryQueryHistoryVO row, Map<String, Object> snapshot) {
        row.setYwyxm(text(snapshot.get(YwrySnapshotBuilder.KEY_YWYXM)));
        row.setZjlx(text(snapshot.get(YwrySnapshotBuilder.KEY_ZJLX)));
        row.setZjhm(text(snapshot.get(YwrySnapshotBuilder.KEY_ZJHM)));
        row.setSjhm(text(snapshot.get(YwrySnapshotBuilder.KEY_SJHM)));
        row.setGzrqKs(text(snapshot.get(YwrySnapshotBuilder.KEY_GZRQKS)));
        row.setGzrqJz(text(snapshot.get(YwrySnapshotBuilder.KEY_GZRQJZ)));
        row.setZyckcp(text(snapshot.get(YwrySnapshotBuilder.KEY_ZYCKCP)));
        row.setHtqtbz(text(snapshot.get(YwrySnapshotBuilder.KEY_HTQTBZ)));
        row.setSjjfbz(text(snapshot.get(YwrySnapshotBuilder.KEY_SJJFBZ)));
        row.setGzzfbz(text(snapshot.get(YwrySnapshotBuilder.KEY_GZZFBZ)));
        row.setYwyzt(text(snapshot.get(YwrySnapshotBuilder.KEY_YWYZT)));
        row.setYwyly(text(snapshot.get(YwrySnapshotBuilder.KEY_YWYLY)));
        row.setBacs(number(snapshot.get(YwrySnapshotBuilder.KEY_BACS)));
    }

    /**
     * 解析快照 JSON，解析失败时返回空快照，不影响该版本其余字段展示
     */
    private Map<String, Object> parseSnapshot(String json) {
        Map<String, Object> snapshot = new LinkedHashMap<String, Object>();
        if (json == null || json.trim().length() == 0) {
            return snapshot;
        }
        try {
            Map<?, ?> raw = GsonUtils.getDefaultGson().fromJson(json, Map.class);
            if (raw != null) {
                for (Map.Entry<?, ?> entry : raw.entrySet()) {
                    snapshot.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
        } catch (Exception e) {
            LOGGER.warn("解析变更历史关键要素快照失败: {}", json, e);
        }
        return snapshot;
    }

    /**
     * 快照值转字符串，空值统一转空字符串
     */
    private String text(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    /**
     * 快照值转整数
     */
    private Integer number(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return Integer.valueOf(((Number) value).intValue());
        }
        try {
            return Integer.valueOf(String.valueOf(value));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 比较两个快照值是否相同，空值统一按空字符串比对
     */
    private boolean sameValue(Object one, Object other) {
        return text(one).equals(text(other));
    }
}
