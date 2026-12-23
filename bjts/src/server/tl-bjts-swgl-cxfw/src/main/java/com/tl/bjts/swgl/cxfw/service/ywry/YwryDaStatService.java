package com.tl.bjts.swgl.cxfw.service.ywry;

/**
 * 说明：业务员档案统计刷新服务
 * 说明：统计口径为固化数据，写入 YWRY_DA，列表侧直接查询档案表
 * 说明：本服务不单独开启事务，加入调用方事务；定时任务侧由调用方单独控制事务边界
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryDaStatService {

    /**
     * 刷新指定证件号码的业务员档案统计
     *
     * @param zjhm 证件号码
     */
    void refreshByZjhm(String zjhm);

    /**
     * 全量刷新（定时任务兜底用），按证件号码游标分批处理
     *
     * @return 本次刷新的业务员人数
     */
    int refreshAll();
}
