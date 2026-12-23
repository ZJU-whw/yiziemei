package com.tl.bjts.swgl.cxfw.utils;

import java.util.LinkedHashMap;
import java.util.Map;

import com.tl.bjts.swgl.cxfw.model.domain.YwryBaModel;
import com.tl.common.ext.utils.GsonUtils;

/**
 * 说明：备案关键要素全量快照构建器（企业端与税务端共用）
 * 说明：变更历史页依赖 GJJY_JSON 还原任意时刻状态，两端要素必须完全一致，
 *      否则税务端办理过的版本在差异对照时会被误判为"要素未变更"
 * 说明：共 15 个关键要素 + 备案次数，其中 sjhm（手机号码）取自 YWRY_BA.SJHM
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwrySnapshotBuilder {

    /**
     * 关键要素快照字段名，与变更历史页 12 要素一一对应
     */
    public static final String KEY_YWYXM = "ywyxm";
    public static final String KEY_ZJLX = "zjlx";
    public static final String KEY_ZJHM = "zjhm";
    public static final String KEY_SJHM = "sjhm";
    public static final String KEY_GZRQKS = "gzrqKs";
    public static final String KEY_GZRQJZ = "gzrqJz";
    public static final String KEY_YWYZT = "ywyzt";
    public static final String KEY_ZYCKCP = "zyckcp";
    public static final String KEY_HTQTBZ = "htqtbz";
    public static final String KEY_SJJFBZ = "sjjfbz";
    public static final String KEY_GZZFBZ = "gzzfbz";
    public static final String KEY_YWYLY = "ywyly";
    public static final String KEY_QTLYSM = "qtlysm";
    public static final String KEY_BAZT = "bazt";
    public static final String KEY_BACS = "bacs";

    private YwrySnapshotBuilder() {
    }

    /**
     * 构建关键要素全量快照：15 个关键要素 + 备案次数
     * 说明：LinkedHashMap 保证 JSON 字段顺序稳定，便于人工比对
     */
    public static Map<String, Object> build(YwryBaModel model) {
        Map<String, Object> snapshot = new LinkedHashMap<String, Object>();
        snapshot.put(KEY_YWYXM, model.getYwyxm());
        snapshot.put(KEY_ZJLX, model.getZjlx());
        snapshot.put(KEY_ZJHM, model.getZjhm());
        snapshot.put(KEY_SJHM, model.getSjhm());
        snapshot.put(KEY_GZRQKS, YwlyUtils.formatDate(model.getGzrqKs()));
        snapshot.put(KEY_GZRQJZ, YwlyUtils.formatDate(model.getGzrqJz()));
        snapshot.put(KEY_YWYZT, model.getYwyzt());
        snapshot.put(KEY_ZYCKCP, model.getZyckcp());
        snapshot.put(KEY_HTQTBZ, model.getHtqtbz());
        snapshot.put(KEY_SJJFBZ, model.getSjjfbz());
        snapshot.put(KEY_GZZFBZ, model.getGzzfbz());
        snapshot.put(KEY_YWYLY, model.getYwyly());
        snapshot.put(KEY_QTLYSM, model.getQtlysm());
        snapshot.put(KEY_BAZT, model.getBazt());
        snapshot.put(KEY_BACS, model.getBacs());
        return snapshot;
    }

    /**
     * 企业端快照：仅关键要素（企业提交备案时写入变更历史）
     */
    public static String buildEntJson(YwryBaModel model) {
        return GsonUtils.getDefaultGson().toJson(build(model));
    }

    /**
     * 税务端快照：关键要素之外追加企业维度与操作人信息（追加而非替换）
     */
    public static String buildTaxJson(YwryBaModel model, String czryDm, String czryMc) {
        Map<String, Object> snapshot = build(model);
        snapshot.put("baId", model.getBaid());
        snapshot.put("nsrsbh", model.getNsrsbh());
        snapshot.put("qymc", model.getQymc());
        snapshot.put("swjgdm", model.getSwjgdm());
        snapshot.put("czryDm", czryDm);
        snapshot.put("czryMc", czryMc);
        return GsonUtils.getDefaultGson().toJson(snapshot);
    }
}
