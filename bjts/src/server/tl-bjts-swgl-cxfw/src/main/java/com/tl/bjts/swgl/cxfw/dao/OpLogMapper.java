package com.tl.bjts.swgl.cxfw.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.dto.common.OpLogDTO;

/**
 * 说明：操作留痕 Mapper
 * 说明：留痕表位于 TL_ADMIN，与业务表分属不同数据源，由实现层切换数据源
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface OpLogMapper {

    /**
     * 写入操作留痕记录
     * 注：所有可空参数必须显式指定 jdbcType，否则 MyBatis 默认以 JdbcType.OTHER 调 setNull，
     *     Oracle 驱动报“无效的列类型”（ORA-17003）
     */
    @Insert("INSERT INTO TL_ADMIN.SYS_OP_LOG "
            + "(LOGID, MODULE, OPTYPE, OP_DESC, OP_URI, CZRY_DM, CZRY_MC, SWJG_DM, "
            + "CONDITION_JSON, EXPORT_COLS, DATA_COUNT, START_TIME, END_TIME, COST_MS, "
            + "IP_ADDR, RESULT_FLAG, ERR_MSG, CREATE_TIME) "
            + "VALUES (SUBSTR(RAWTOHEX(SYS_GUID()), 1, 32), #{dto.module, jdbcType=VARCHAR}, #{dto.optype, jdbcType=VARCHAR}, "
            + "#{dto.opDesc, jdbcType=VARCHAR}, #{dto.opUri, jdbcType=VARCHAR}, #{dto.czryDm, jdbcType=VARCHAR}, #{dto.czryMc, jdbcType=VARCHAR}, #{dto.swjgDm, jdbcType=VARCHAR}, "
            + "#{dto.conditionJson, jdbcType=CLOB}, #{dto.exportCols, jdbcType=VARCHAR}, #{dto.dataCount, jdbcType=NUMERIC}, #{dto.startTime, jdbcType=TIMESTAMP}, "
            + "#{dto.endTime, jdbcType=TIMESTAMP}, #{dto.costMs, jdbcType=NUMERIC}, #{dto.ipAddr, jdbcType=VARCHAR}, #{dto.resultFlag, jdbcType=VARCHAR}, #{dto.errMsg, jdbcType=VARCHAR}, SYSDATE)")
    int insert(@Param("dto") OpLogDTO dto);
}
