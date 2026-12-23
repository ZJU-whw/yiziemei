package com.tl.bjts.swgl.cxfw.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;

/**
 * 说明：案件信息传递单「金三提取」Mapper（数据源 JSXT，由 AjxxExtractQueryService 切换）
 * 说明：以 HX_JC.JC_SWCLJDS 为驱动扫描出口骗税两书，按 JCAJXXUUID/DJXH/SSWFXWDJUUID 关联其余 6 表
 * 说明：仅取数不落库，产出一行一案件的 RcglAjxxcdModel（不含 CJRQ/AJXXZT，由写入侧赋值）
 * 作者：Mamf
 * 日期：2026-11-27
 */
public interface AjxxJsxtMapper {

    /** 扫描最近 lookbackDays 日新增、命中出口骗税口径的处理决定书，关联提取传递单主体字段 */
    List<RcglAjxxcdModel> selectExtractList(@Param("lookbackDays") int lookbackDays);
}
