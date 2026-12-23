package com.tl.bjts.swgl.glfw.biz.schedule;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.conf.MyAppConfig;
import com.tl.bjts.swgl.glfw.service.ExtraService;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 退税指标测算-统计局端数据
 *   统计1：【全部】审核系统，统计上个月实际申报出口销售额和免抵额、应退税额。SYSB_CKE、SYSB_MDE、SYSB_TSE
     统计2：【全部】审核系统，统计截止到月初前近六个月内出口的未申报报关单KSB_CKE统计3：
     统计3：【外贸】审核系统，截止到月初，近六个月内收到的未申报进项发票WSB_JXFPSE
     统计4：【生产】底帐系统，上月的专票销项税额SYKP_XXSE
     统计5：【生产】底帐系统，上月的专票进项税额SYKP_JXSE
     统计6：【生产】底帐系统，所属期为上月的已认证抵扣税额SYKP_RZDK
     统计7：【生产】审核系统，上个月已审批的免抵退已退税额MDTYTSE
     统计8：【生产】金三系统，上个征期增值税报表的期末留抵税额SQLDSE
     计算：本月期末留底测算值QMLDSE，公式待定。
 * 作者：李坤
 * 时间：2020-06-06完成统计1、2； 2020-06-30 增加统计3、4、5、6、7、8
 */
@Component
public class TszbcsSchedule {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    ExtraService extraService;

    @Autowired
    AppProperties appProperties;

    /**
     * 退税指标测算局端统计
     * 每月初1号-凌晨2点从审核系统、金三系统、电子抵账系统获取相关数据
     */
    @Scheduled(cron = "0 0 2 1 * ?")
    public void tszbcsJdtlStat() {
        if(!MyAppConfig.isTaskClosed) {
            Long startTime = System.currentTimeMillis();
            logger.info("退税指标测算局端统计：开始处理！");
            try {
                extraService.scheduleTszbcsStat();
            } catch (Exception e) {
                logger.error("税指标测算局端统计出错:{}", e);
            }finally {
                Long endTime = System.currentTimeMillis();
                logger.info("退税指标测算局端统计结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
            }
        }
    }

    /**
     * 退税指标测算局端统计
     * (用于执行自定义定时任务-需要重启服务)
     * 从审核系统中获取可申报出口额、已申报出口额、申报免抵额、申报退税额
     */
    @Scheduled(cron="${app.tszbcsTimelySchedule}")
    public void tszbcsJdtlStatAnytime() {
        if(!MyAppConfig.isTaskClosed) {
            if (appProperties.getTszbcsTimelyOpen().equals("Y")) {
                Long startTime = System.currentTimeMillis();
                logger.info("退税指标测算局端统计：开始处理！");
                try {
                    extraService.scheduleTszbcsStat();
                } catch (Exception e) {
                    logger.error("税指标测算局端统计出错:{}", e);
                }finally {
                    Long endTime = System.currentTimeMillis();
                    logger.info("退税指标测算局端统计结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
                }
            }
        }
    }
}
