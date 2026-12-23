package com.tl.bjts.swgl.dzba.utils;

/**
 * @描述: 常量
 * @作者: likun
 * @时间: 2022/1/28 16:45
 */
public class TlConsUtilV2 {

    /**
     * 日常审单核查-模式
     */
    public final static String INSPECT_DAILY_STATUSMODE_RW = "1";  // 任务模式
    public final static String INSPECT_DAILY_STATUSMODE_HC = "2"; // 核查模式


    /**
     * 日常审单核查-任务模式状态代码
     */
    public final static String INSPECT_DAILY_STATUS_ZB = "10";  // 在办
    public final static String INSPECT_DAILY_STATUS_BJ = "20"; // 已办结

    /**
     * 日常审单核查-任务模式状态说明文字
     */
    public final static String INSPECT_DAILY_STATUS_ZB_CN = "在办";
    public final static String INSPECT_DAILY_STATUS_BJ_CN = "已办结";

    /**
     * 备案类型
     */
    public final static String INSPECT_BALX_SZH= "0"; // 数字化备案
    public final static String INSPECT_BALX_ZZ= "1"; // 纸质备案

    /**
     * 审核结论代码
     */
    public final static String EXAMINE_RESULT_SUCCESS = "0"; // 暂未发现问题
    public final static String EXAMINE_RESULT_FAILURE = "1"; // 检查有问题

    /**
     * 审核结论名称
     */
    public final static String EXAMINE_RESULT_NAME_SUCCESS = "暂未发现问题";
    public final static String EXAMINE_RESULT_NAME_FAILURE = "检查有问题";

    /**
     * 作废类型
     */
    public final static String VOID_FLAG_WZF = "0"; // 未作废
    public final static String VOID_FLAG_YZF = "1"; // 已作废

    /**
     * 核查种类
     */
    public final static String INSPECT_TYPE_DAILY = "daily"; // 日常审单核查
    public final static String INSPECT_TYPE_YEAR = "year"; // 年度单证核查

    /**
     * 年度单证核查项目状态
     */
    public final static String PROJECT_STATUS_CJ = "0"; // 创建
    public final static String PROJECT_STATUS_SH = "1"; // 审核
    public final static String PROJECT_STATUS_FH = "2"; // 复核
    public final static String PROJECT_STATUS_FF = "3"; // 发放
    public final static String PROJECT_STATUS_JA = "9"; // 结案

    /**
     * 项目抽取用户数据来源
     */
    public final static String PROJECT_SOURCE_APPOINT = "0"; // 指定
    public final static String PROJECT_SOURCE_RANDOM= "1"; // 随机

    /**
     * 年度单证核查-查询类型
     */
    public final static String INSPECT_YEAR_QUERY_SH = "sh"; // 审核
    public final static String INSPECT_YEAR_QUERY_FH= "fh"; // 复核

    /**
     * 年度单证核查-查看文件类型
     */
    public final static String VIEW_FILE_TYPE_NOTICE = "10"; // 税务事项通知书
    public final static String VIEW_FILE_TYPE_REPORT= "20"; // 核查项目报告

    /**
     * 年度单证核查-回证标志
     */
    public final static String RECEIPT_FLAG_NO = "0"; // 未回证
    public final static String RECEIPT_FLAG_YES = "1"; // 已回证

    public final static String TAX_NOTICE_CONTENT = "依据:国家税务总局关于发布《出口业务增值税和消费税退（免）税管理办法》的公告" +
            "(国家税务总局公告2026年第5号)第四十五条。根据以上文件规定，出口企业应在%s前，收齐所申报退（免）税货物的备案单证以备核查，" +
            "现请你单位准备好%s%s批次备案单证配合核查,详情请见税务事项通知书附件。";

    /**
     * 年度单证核查-配置参数类型
     */
    public final static String INSPECT_CONFIG_QYCCBL = "01"; // 企业抽查比例
    public final static String INSPECT_CONFIG_CKYWCCBL = "02"; // 出口业务抽查比例
    public final static String INSPECT_CONFIG_ZDYWCCS = "03"; // 最大业务抽查数
    public final static String INSPECT_CONFIG_SPDM = "04"; // 意向商品代码
    public final static String INSPECT_CONFIG_MYJDQMZ = "05"; // 敏感贸易国家及地区
    public final static String INSPECT_CONFIG_FOBQD = "06"; // fob价起点

    public final static String INSPECT_CONFIG_QYCCBL_NAME = "企业抽查比例"; // 企业抽查比例
    public final static String INSPECT_CONFIG_CKYWCCBL_NAME = "出口业务抽查比例"; // 出口业务抽查比例
    public final static String INSPECT_CONFIG_ZDYWCCS_NAME = "最大抽查业务数"; // 最大业务抽查数
    public final static String INSPECT_CONFIG_SPDM_NAME = "意向商品代码"; // 意向的商品代码
    public final static String INSPECT_CONFIG_MYJDQMZ_NAME = "敏感贸易国"; // 敏感贸易国家及地区
    public final static String INSPECT_CONFIG_FOBQD_NAME = "FOB价起点"; // fob价起点

    /**
     * 预警代码
     */
    public final static String YJXX_TYPE_101 = "101";
    public final static String YJXX_TYPE_102 = "102";

    /**
     * 预警指标代码
     */
    public final static String YJXX_ZBCODE_XXSP = "10101"; // 新增商品
    public final static String YJXX_ZBCODE_XXGHF = "10201"; // 新增供货方

    /**
     *  项目结论
     */
    public final static String PROJECT_RESULT_HG = "1"; // 合格
    public final static String PROJECT_RESULT_ZGHHG = "2"; // 整改后合格
    public final static String PROJECT_RESULT_BHG = "3"; // 不合格

    /**
     *  存储类型
     */
    public final static String INSPECT_STORE_SWSXTZS = "001"; // 税务事项通知书

    /**
     *  生产备案任务-触发处理结果
     */
    public final static String TRIGGER_RESULT_SUCCESS = "0"; // 成功
    public final static String TRIGGER_RESULT_FAILURE = "1"; // 失败

    /**
     * 金三触发产生备案任务，数据来源   0:bjts触发产生  1:同步历史备案任务
     */
    public final static String TRIGGER_JS_SOURCE_BJTS = "0"; // bjts触发产生
    public final static String TRIGGER_JS_SOURCE_SYNC = "1";  //同步历史备案任务
    public final static String TRIGGER_JS_SOURCE_SCHEDULE = "2";  //定时轮询金三数据库

    /**
     *  查看文件的模式
     */
    public final static String FILE_VIEW_OSS = "oss"; // oss，直接从oss获取
    public final static String FILE_VIEW_LOCAL= "local"; // local:从oss获取文件后，存入本地服务器，然后从本地获取

    /**
     *  与审核助手交互功能号
     */
    public final static String SZHZ_FUNCNO_STATE_CHECK = "100"; // 校验出口业务审单核查状态
    public final static String SZHZ_FUNCNO_INSPECT_VIEW = "101"; // 查看日常审单核查业务
    public final static String SZHZ_FUNCNO_BUSINESS_LIST = "102"; // 获取出口业务数据
    public final static String SZHZ_FUNCNO_INSPECT_RANGE = "103"; // 获取单证核查类型树(单证类型核查范围)
    public final static String SZHZ_FUNCNO_INSPECT_GENERATE = "104"; // 生成日常审单核查任务
    public final static String SZHZ_FUNCNO_INSPECT_RELEASE = "105"; // 下达日常审单核查任务
    public final static String SZHZ_FUNCNO_GLXT_LOGIN_CHECK = "111"; // 校验管理系统登录状态

    /**
     *  探测获取同步任务
     */
    public final static String TASK_SYNC_PROB_RECORD = "1"; // 同步备案任务
    public final static String TASK_SYNC_PROB_INSPECT = "2"; // 老版单证核查
    public final static String TASK_SYNC_PROB_DAILY = "3"; // 日常审单核查
    public final static String TASK_SYNC_PROB_YEAR = "4"; // 年度单证核查

    public final static String LABEL_SHZS = "shzs";
    public final static String LABEL_RETCODE_ERR = "100";
    public final static String CACHE_DICT_DZXX = "dictDzxx";

    /**
     *  核查类型
     */
    public final static String HCLX_DAILY = "1"; // 日常审单核查
    public final static String HCLX_YEAR = "2"; // 年度单证核查

}
