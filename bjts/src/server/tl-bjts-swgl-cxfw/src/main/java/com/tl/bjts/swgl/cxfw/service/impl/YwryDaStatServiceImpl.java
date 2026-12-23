package com.tl.bjts.swgl.cxfw.service.impl;

import java.math.BigDecimal;
import java.util.List;

import javax.annotation.Resource;

import com.tl.bjts.swgl.cxfw.dao.YwryBaModelMapper;
import com.tl.bjts.swgl.cxfw.model.YwlyQygllxEnum;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.tl.bjts.swgl.cxfw.dao.YwryBadrMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryDaStatVO;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaStatService;

/**
 * 说明：业务员档案统计刷新服务实现
 * 说明：统计结果固化到 YWRY_DA，列表侧直接查询档案表，保证页面间口径一致
 * 说明：三员关联为单向口径，以企业为主体判断关联企业是否落在同一业务员的备案集合内
 * 说明：是否跨地市按备案企业主管机关代码 SWJGDM 前5位（地市维度）去重计数判定
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Service
public class YwryDaStatServiceImpl implements YwryDaStatService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryDaStatServiceImpl.class);

    /** 单批处理人数 */
    private static final int BATCH_SIZE = 200;

    @Resource
    private YwryBadrMapper badrMapper;

    @Resource
    private YwryBaModelMapper ywryBaModelMapper;

    @Resource
    private PlatformTransactionManager transactionManager;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void refreshByZjhm(String zjhm) {
        if (zjhm == null || zjhm.trim().isEmpty()) {
            return;
        }
        YwryDaStatVO stat = badrMapper.queryYwryDaStat(zjhm);
        if (stat == null) {
            return;
        }
        int glqysl = stat.getGlqysl() == null ? 0 : stat.getGlqysl();
        int sygsl = stat.getSygsl() == null ? 0 : stat.getSygsl();
        int ybgsl = glqysl - sygsl;
        int fxmksl = stat.getFxmksl() == null ? 0 : stat.getFxmksl();
        badrMapper.upsertYwryDa(zjhm, stat.getYwyxm(), stat.getZjlx(), glqysl, sygsl, ybgsl, fxmksl,
                stat.getZugzksj(), stat.getSfbasj(), stat.getZjbgsj(), stat.getSbywsj(), stat.getZjywsj(),
                stat.getSfcds());

        /**
         * 更新备案表企业三元关联类型字段
         */
        YwryBaModel ywryBaModel = new YwryBaModel();
        ywryBaModel.setZjhm(zjhm);
        List<YwryBaModel> baModelList = ywryBaModelMapper.select(ywryBaModel);
        for (YwryBaModel baModel : baModelList) {
            String djxh = baModel.getDjxh();
            int cnt = badrMapper.selectSygls(new BigDecimal(djxh),zjhm);

            YwryBaModel p = new YwryBaModel();
            p.setBaid(baModel.getBaid());
            if(cnt>0){
                p.setQygllx(YwlyQygllxEnum.SAN_YUAN_GUAN_LIAN.getCode());
            }else {
                p.setQygllx(YwlyQygllxEnum.YI_BAN_GUAN_LIAN.getCode());
            }
            ywryBaModelMapper.updateByPrimaryKeySelective(p);
        }
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int refreshAll() {
        int total = 0;
        String lastZjhm = null;
        while (true) {
            List<String> batch = badrMapper.queryDistinctZjhmPage(lastZjhm, BATCH_SIZE);
            if (batch == null || batch.isEmpty()) {
                break;
            }
            for (String zjhm : batch) {
                final String current = zjhm;
                try {
                    new TransactionTemplate(transactionManager).execute(status -> {
                        refreshByZjhm(current);
                        return null;
                    });
                    total++;
                } catch (Exception e) {
                    LOGGER.error("【业务员档案统计】刷新失败，证件号码={}", current, e);
                }
                lastZjhm = zjhm;
            }
            if (batch.size() < BATCH_SIZE) {
                break;
            }
        }
        return total;
    }
}
