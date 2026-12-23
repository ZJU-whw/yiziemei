package com.tl.bjts.swgl.cxfw.service.ajxx;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;

/**
 * 说明：案件信息传递单「金三提取」查询服务（数据源 JSXT）
 * 说明：与写入服务分属不同数据源，须由调度类分别独立调用（同类自调 @TargetDataSource 不生效）
 * 作者：Mamf
 * 日期：2026-11-27
 */
public interface AjxxExtractQueryService {

    /** 扫描最近3日新增、命中出口骗税口径的处理决定书，关联提取传递单主体字段 */
    List<RcglAjxxcdModel> extract();
}
