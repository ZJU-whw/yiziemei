package com.tl.bjts.swgl.cxfw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.dao.RcglAjxxcdMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxExtractWriteService;

/**
 * 说明：案件信息传递单「提取入库」写入服务实现（数据源 TLTSSH）
 * 说明：逐条按 JCAJXXUUID 判存在——不存在 insertInitial(状态0)，存在 updateJarqOnly(仅 JARQ)
 * 说明：无整体事务，单条异常仅记录并跳过，不影响整批
 * 作者：Mamf
 * 日期：2026-11-27
 */
@Service
public class AjxxExtractWriteServiceImpl implements AjxxExtractWriteService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AjxxExtractWriteServiceImpl.class);

    @Resource
    private RcglAjxxcdMapper ajxxcdMapper;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int saveExtracted(List<RcglAjxxcdModel> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        int inserted = 0;
        int updated = 0;
        int skipped = 0;
        for (RcglAjxxcdModel m : list) {
            String uuid = m == null ? null : m.getJcajxxuuid();
            try {
                if (StringUtils.isBlank(uuid)) {
                    skipped++;
                    continue;
                }
                RcglAjxxcdModel exist = ajxxcdMapper.selectById(uuid);
                if (exist == null) {
                    ajxxcdMapper.insertInitial(m);
                    inserted++;
                } else {
                    ajxxcdMapper.updateJarqOnly(uuid, m.getJarq());
                    updated++;
                }
            } catch (Exception e) {
                LOGGER.error("案件传递单提取入库失败 uuid={}:{}", uuid, e.toString());
                skipped++;
            }
        }
        LOGGER.info("案件传递单提取入库完成：新增={} 更新JARQ={} 跳过={}", inserted, updated, skipped);
        return inserted + updated;
    }
}
