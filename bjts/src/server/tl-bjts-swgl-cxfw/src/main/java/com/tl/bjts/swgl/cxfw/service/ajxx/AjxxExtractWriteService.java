package com.tl.bjts.swgl.cxfw.service.ajxx;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;

/**
 * 说明：案件信息传递单「提取入库」写入服务（数据源 TLTSSH）
 * 说明：按 JCAJXXUUID 幂等——不存在则新增初始状态0，存在则仅更新 JARQ；单条失败不影响整批
 * 作者：Mamf
 * 日期：2026-11-27
 */
public interface AjxxExtractWriteService {

    /** 将提取结果增量写入传递单表，返回成功处理（新增+更新）条数 */
    int saveExtracted(List<RcglAjxxcdModel> list);
}
