package com.tl.bjts.swgl.cxfw.biz;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.dto.common.OpLogDTO;
import com.tl.common.ext.utils.GsonUtils;

/**
 * 说明：操作留痕上下文
 * 说明：切面在进入方法前创建上下文，业务层在执行过程中补充查询条件、条数与导出列
 * 说明：切面在 finally 中读取上下文并清理，避免线程复用造成脏数据
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class OpLogContext {

    private static final ThreadLocal<OpLogDTO> HOLDER = new ThreadLocal<OpLogDTO>();

    /**
     * 创建上下文
     */
    public static OpLogDTO create() {
        OpLogDTO dto = new OpLogDTO();
        HOLDER.set(dto);
        return dto;
    }

    /**
     * 取当前上下文，无上下文时返回 null
     */
    public static OpLogDTO get() {
        return HOLDER.get();
    }

    /**
     * 清理上下文
     */
    public static void clear() {
        HOLDER.remove();
    }

    /**
     * 记录查询条件
     */
    public static void setCondition(Object condition) {
        OpLogDTO dto = HOLDER.get();
        if (dto != null && condition != null) {
            dto.setConditionJson(GsonUtils.getDefaultGson().toJson(condition));
        }
    }

    /**
     * 记录数据条数
     */
    public static void setDataCount(Integer count) {
        OpLogDTO dto = HOLDER.get();
        if (dto != null) {
            dto.setDataCount(count);
        }
    }

    /**
     * 记录导出列
     */
    public static void setExportCols(List<String> cols) {
        OpLogDTO dto = HOLDER.get();
        if (dto != null && cols != null) {
            StringBuilder sb = new StringBuilder();
            for (String col : cols) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(col);
            }
            dto.setExportCols(sb.toString());
        }
    }
}
