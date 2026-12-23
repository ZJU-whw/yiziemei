package com.tl.bjts.swgl.dzba.utils;

/**
 * @Author：Mamf
 * @Date: 2018/8/27.
 * @Description:
 */
public class TlConstUtil {
    public static final String AUTHORCACHE = "tl-swgl-author";
    public static final String USER = "u";

    /**
     * 业务id对应
     */
    public static final String NSRXX_GET = "dzba.nsrxx.get"; //获取纳税人信息
    public static final String APPLY_COMMIT = "dzba.apply.commit"; //资格申请提交
    public static final String TASK_RECORD = "dzba.task.record"; //获取单证备案任务
    public static final String TASK_RECORD_SYNC = "dzba.task.record.sync"; //同步历史单证备案任务
    public static final String RECORD_SUBMIT = "dzba.record.submit"; //单证备案目录报送
    public static final String RECORD_WITHDRAW = "dzba.record.withdraw"; //备案任务的撤销
    public static final String RECORD_ELIMINATE = "dzba.record.eliminate"; //单证备案目录剔除
    public static final String TASK_INSPECT = "dzba.task.inspect";//获取单证核查任务
    public static final String INSPECT_SUBMIT = "dzba.inspect.submit"; //核查资料报送
    public static final String TASK_RESULT = "dzba.task.result";//根据任务id获取响应结果
    public static final String INSPECT_BACK = "dzba.inspect.back";//获取核查退回的任务
    public static final String INSPECT_WITHDRAW = "dzba.inspect.withdraw";//获取核查撤回的任务
    public static final String DECLARATION_WITHDRAW = "dzba.declaration.withdraw";//获取申报撤回的任务
    public static final String TSGZ_GET = "dzba.tsgz.get";//获取态势感知数据(来自于外网)
    public static final String  TSGZ_GET_TJBB = "dzba.tsgz.tjbb.get";//获取态势感知数据-统计报表（商品分布情况、海关分布情况、监管方式情况、贸易国家分布情况）
    public static final String DZBA_SYNC_PROB = "dzba.sync.probe";//探测获取同步任务
    public static final String DZBA_APPLY_UPDATE = "dzba.apply.update";// 更新单证备案登记表信息（联系人）

    public static final String TASK_RECORD_GENERATE = "task.record.generate";//生成单证备案任务
    public static final String TASK_INSPECT_GENERATE = "task.inspect.generate";//生成单证核查任务
    public static final String TASK_INSPECT_BACK_GENERATE = "task.inspect.back.generate";//生成单证核查退回任务
    public static final String TASK_INSPECT_WITHDRAW_GENERATE = "task.inspect.withdraw.generate";//生成单证核查撤回任务
    public static final String TASK_DECLARATION_WITHDRAW_GENERATE = "task.declaration.withdraw.generate";//生成申报撤回任务

    // 以下为单证备案2.0
    public static final String TASK_INSPECT_DAILY = "dzba.inspect.daily.task";//获取日常审单核查任务
    public static final String INSPECT_DAILY_BACK = "dzba.inspect.daily.back";//获取日常审单核查退回的任务
    public static final String INSPECT_DAILY_WITHDRAW = "dzba.inspect.daily.withdraw";//获取日常审单核查作废的任务
    public static final String TASK_INSPECT_YEAR = "dzba.inspect.year.task";//获取年度单证核查任务
    public static final String INSPECT_YEAR_BACK = "dzba.inspect.year.back";//获取年度单证核查退回的任务
    public static final String INSPECT_YEAR_WITHDRAW = "dzba.inspect.year.withdraw";//获取年度单证核查作废的任务
    public static final String INSPECT_YEAR_ISSUE = "dzba.inspect.year.issue";//获取年度单证核查任务发放结果
    public static final String INSPECT_YEAR_RECEIPT = "dzba.inspect.year.receipt";//年度单证核查-企业上传回证
    public static final String TASK_INSPECT_DAILY_GENERATE = "task.inspect.daily.generate";//生成日常审单核查任务
    public static final String TASK_INSPECT_DAILY_WITHDRAW_GENERATE = "task.inspect.daily.withdraw.generate";//生成日常审单核查作废任务
    public static final String TASK_INSPECT_DAILY_BACK_GENERATE = "task.inspect.daily.back.generate";//生成日常审单核查退回任务
    public static final String TASK_INSPECT_YEAR_GENERATE = "task.inspect.year.generate";//生成年度单证核查任务
    public static final String TASK_INSPECT_YEAR_WITHDRAW_GENERATE = "task.inspect.year.withdraw.generate";//生成年度单证核查作废任务
    public static final String TASK_INSPECT_YEAR_BACK_GENERATE = "task.inspect.year.back.generate";//生成年度单证核查退回任务
    public static final String TASK_INSPECT_YEAR_ISSUE_GENERATE = "task.inspect.year.issue.generate";//生成年度单证核查发放结果

    /**
     * 表名常量
     */
    public static final String TABLE_RWGL_EXTERNAL = "rwgl_external"; //任务管理表(外部)
    public static final String TABLE_EDOC_APPLY = "edoc_apply"; //资格申请表
    public static final String TABLE_RECORD_TASK = "edoc_record_task"; //备案任务表
    public static final String TABLE_CATALOG_FIRST = "edoc_catalog_first"; //备案目录主表
    public static final String TABLE_INDEX_RANGE = "edoc_index_range"; //单证类型索引范围表
    public static final String TABLE_INSPECT_TASK = "edoc_inspect_task"; //核查任务主表
    public static final String TABLE_INSPECT_TASK_MX = "edoc_inspect_task_mx"; //核查任务子表
    public static final String TABLE_FG_NOTICE_QY_MAIN = "fg_notice_qy_main"; //企业通知主表
    public static final String TABLE_FG_NOTICE_QY_ATTACH = "fg_notice_qy_attach"; //企业通知附件表
    public static final String TABLE_EDOC_INSPECT_NOTICE = "edoc_inspect_notice"; //核查任务-税务通知书
    public static final String TABLE_EDOC_ENTRY_MAIN = "edoc_entry_main"; //出口业务明细表

    // 以下为单证备案2.0的表
    public static final String TABLE_EXAMINE_BUSINESS = "edoc_examine_business"; //日常审单核查业务表
    public static final String TABLE_INSPECT_BUSINESS = "edoc_inspect_business"; //年度单证核查业务表
    public static final String TABLE_INSPECT_PROJECT = "edoc_inspect_project"; //年度单证核查项目表
    public static final String TABLE_INSPECT_INTENTION = "edoc_inspect_intention"; //单证核查项目意向关系表
    public static final String TABLE_INSPECT_SUMMARY = "edoc_inspect_summary"; //单证核查汇总表
    public static final String TABLE_INSPECT_CONFIGURE = "edoc_inspect_configure"; //年度单证核查-参数配置表
    public static final String TABLE_INSPECT_YJXX = "edoc_yjxx_data"; //日常审单核查预警信息表
    public static final String TABLE_INSPECT_STORE = "edoc_store"; //单证备案存储大对象表
    public static final String TABLE_INSEPCT_BACK = "edoc_inspect_back"; // 核查任务退回表
    public static final String TABLE_INSEPCT_BACK_INDEX = "edoc_inspect_back_index"; // 核查任务退回索引表
    public static final String TABLE_CATALOG_SECOND = "edoc_catalog_second"; //备案目录索引表
    public static final String TABLE_EDOC_FILE_INFO = "edoc_file_info"; //备案目录文件表
    public static final String TABLE_EDOC_AUTO_TIME = "edoc_auto_time"; // 定时任务处理时间表

    /**
     * 备案任务状态
     */
    public static final String RECORD_BAZT_TODO = "1"; //待备案

    public static final String RECORD_BAZT_DOING = "2"; //备案中
    public static final String RECORD_BAZT_FINISH = "3"; //备案完成

    /**
     * 资格申请状态
     */
    public static final String APPLY_RESULT_APPLIED = "1";//已申请
    public static final String APPLY_RESULT_PASS = "2";//已通过
    public static final String APPLY_RESULT_REJECT = "3";//已拒绝

    /**
     * 核查任务状态代码
     */
    public static final String INSPECT_STATUS_RELEASE_NOT = "0";//未下达
    public static final String INSPECT_STATUS_RELEASE_YES= "1";//已下达（已退回）
    public static final String INSPECT_STATUS_ACCEPT= "2";//企业已收讫（退回已收讫）
    public static final String INSPECT_STATUS_REPORT = "3";//已上报
    public static final String INSPECT_STATUS_VERITY = "4";//已审核

    /**
     * 核查任务状态名称
     */
    public static final String INSPECT_STATUS_NAME_RELEASE_NOT = "未下达";//未下达
    public static final String INSPECT_STATUS_NAME_CREAT = "创建";//创建
    public static final String INSPECT_STATUS_NAME_RELEASE_YES= "已下达";//已下达
    public static final String INSPECT_STATUS_NAME_BACK= "已退回";//已退回
    public static final String INSPECT_STATUS_NAME_ACCEPT= "（企业）已收讫";//（企业）已收讫
    public static final String INSPECT_STATUS_NAME_REPORT = "已上报";//已上报
    public static final String INSPECT_STATUS_NAME_VERITY = "已审核";//已审核

    public static final String INSPECT_STATUS_NAME_RELEASE_YES_TSGL= "未处理";

    /**
     * 核查结果
     */
    public static final String INSPECT_RESULT_CHECK = "0";//待审核
    public static final String INSPECT_RESULT_PASS= "1";//通过
    public static final String INSPECT_RESULT_REJECT = "2";//不通过

    /**
     * 任务类型
     */
    public static final String TASKTYPE_APPLY_COMMIT = "001";//资格申请提交
    public static final String TASKTYPE_TASK_RECORD_SYNC = "002";//同步历史单证备案任务
    public static final String TASKTYPE_TASK_RECORD = "003";//获取单证备案任务
    public static final String TASKTYPE_RECORD_SUBMIT = "004";//单证备案目录报送
    public static final String TASKTYPE_TASK_INSPECT = "005";//获取单证核查任务
    public static final String TASKTYPE_INSPECT_SUBMIT = "006";//核查资料报送
    public static final String TASKTYPE_RECORD_WITHDRAW = "007";//备案任务的撤销
    public static final String TASKTYPE_INSPECT_BACK = "008";//获取单证核查退回的任务
    public static final String TASKTYPE_DECLARATION_WITHDRAW = "009";//申报撤回
    public static final String TASKTYPE_INSPECT_WITHDRAW = "010";//获取单证核查撤回的任务

    /**
     *  单证备案2.0
     */
    public static final String TASKTYPE_TASK_INSPECT_DAILY = "011";//获取日常审单核查任务
    public static final String TASKTYPE_INSPECT_DAILY_WITHDRAW = "012";//获取日常审单核查作废任务
    public static final String TASKTYPE_INSPECT_DAILY_BACK = "013";//获取日常审单核查退回任务
    public static final String TASKTYPE_TASK_INSPECT_YEAR = "014";//获取年度单证核查任务
    public static final String TASKTYPE_INSPECT_YEAR_WITHDRAW = "015";//获取年度单证核查作废任务
    public static final String TASKTYPE_INSPECT_YEAR_BACK = "016";//获取年度单证核查退回任务
    public static final String TASKTYPE_INSPECT_YEAR_ISSUE = "017";//获取年度单证核查任务发放结果
    public static final String TASKTYPE_INSPECT_YEAR_RECEIPT = "018";//年度单证核查上传单证

    /**
     * 任务状态
     */
    public static final String TASK_STATUS_TODO = "0";//待处理
    public static final String TASK_STATUS_DOING = "1";//处理中
    public static final String TASK_STATUS_FAILURE = "2";//处理失败
    public static final String TASK_STATUS_SUCCESS = "9";//处理成功（结束）

    /**
     * 是否标志
     */
    public static final String WHETHER_YES = "Y";
    public static final String WHETHER_NO = "N";

    /**
     * 是否标志
     */
    public static final String WHETHER_NUMBER_YES = "1";
    public static final String WHETHER_NUMBER_NO = "0";

    /**
     * 任务处理后返回代码
     */
    public static final String TASKRES_CODE_SUCCESS = "000";
    public static final String TASKRES_CODE_ERROR = "001";

    /**
     * 便捷退税大版本
     */
    public static final String BJTS_VERSION_3 = "3.0";
    public static final String BJTS_VERSION_4 = "4.0";
    public static final String BJTS_VERSION_4JS = "4.0JS";

    /**
     * 申报业务表
     */
    public static final String SBYWBDM_SC_MDT = "A0305001"; //生产免抵退税
    public static final String SBYWBDM_WM_MTS = "A0301001"; //外贸免退税
    public static final String SBYWBDM_WZF_DBTS = "A0310001"; //外综服代办退税


    public static final String SBYWBDM_SC_MDT_NAME = "生产免抵退税"; //生产免抵退税
    public static final String SBYWBDM_WM_MTS_NAME = "外贸免退税"; //外贸免退税
    public static final String SBYWBDM_WZF_DBTS_NAME = "外综服代办退税"; //外综服代办退税

    /**
     * 最大长度
     */
    public final static Integer MAX_LENGTH_30 = 30;
    public final static Integer MAX_LENGTH_50 = 50;
    public final static Integer MAX_LENGTH_70 = 70;
    public final static Integer MAX_LENGTH_75 = 75;
    public final static Integer MAX_LENGTH_200 = 200;
    public final static Integer MAX_LENGTH_255 = 255;
    public final static Integer MAX_LENGTH_500 = 500;

    public final static Integer MAX_LENGTH_1000 = 1000;
    public final static Integer MAX_LENGTH_3000 = 3000;

    public final static String INVALID_BIZID = "无效的业务";
    public final static String TQCS_MAX_LIMIT = "超过最大的提取次数";
    public final static String SUPPLY_INSPECT = "补充核查资料报送，初始化任务%s";

    /**
     * 业务类型
     */
    public static final String BUSITYPE_APPLY = "apply"; //资格申请表
    public static final String BUSITYPE_INSPECT = "inspect"; //核查资料上报
    public static final String BUSITYPE_RECEIPT = "receipt"; //年度单证核查-上传回证

    /**
     * 文件相关的内容
     */
    public static  final String FILE_CLBZ_DOWNLOADING = "0";//正在下载的pdf 处理标志
    public static  final String FILE_CLBZ_DOWNLOAD_COMPLETE = "1";//已经下载的pdf 处理标志

    public static final String ROOTPATH_ALIAS = "root1"; //文件逻辑路径别名
    public static final String FILE_SUFFIX_PDF = ".pdf"; //文件名后缀为pdf

    /**
     * 核查任务中核查结论
     */
    public static final String INSPECT_TASK_RESULT_NORMAL = "1"; //核查正常，以1开头
    public static final String INSPECT_TASK_RESULT_ERROR = "2"; //核查异常，以2开头

    /**
     * 核查任务中核查结论(具体)
     */
    public static final String INSPECT_TASK_RESULT_NORMAL_FULL = "10"; //核查正常
    public static final String INSPECT_TASK_RESULT_ERROR_FULL = "20"; //核查异常

    /**
     * 无纸化标志
     */
    public static final String WZHBZ_YES = "1"; //无纸化

    /**
     * 字典代码
     */
    public static final String DICT_TYPE_JSMODE = "jsMode"; //退税计算方式

    /**
     * 退税方式
     */
    public static final String JSMODE_SC_CODE = "1";
    public static final String JSMODE_WM_CODE = "2";
    public static final String JSMODE_MS_CODE = "3";
    public static final String JSMODE_QT_CODE = "9";
    public static final String JSMODE_SC_NAME = "生产免抵退";
    public static final String JSMODE_WM_NAME = "外贸免退税";

    public static final String JSMODE_SC_NAME_FULL = "免抵退";
    public static final String JSMODE_WM_NAME_FULL = "免退税";
    public static final String JSMODE_MS_NAME_FULL = "免税";
    public static final String JSMODE_QT_NAME_FULL = "其他";

    /**
     * 同步类型代码
     */
    public static final String TBLX_NOTICEMAIN_TO_YUN = "NoticeMainToYun2.0"; //消息
    public static final String TBLX_NOTICEATTACH_TO_YUN = "NoticeAttachToYun2.0"; //消息附件

    /**
     * 核查类型代码
     */
    public static final String INSPECT_TYPE_HC = "1"; //核查
    public static final String INSPECT_TYPE_SD = "2"; //审单

    /**
     * 核查类型名称
     */
    public static final String INSPECT_TYPE_HC_NAME = "核查"; //核查
    public static final String INSPECT_TYPE_SD_NAME = "审单"; //审单

    /**
     * 通知标题
     */
    public static final String NOTICE_TITLE_RECORD_GENERATE = "出口退(免)货物单证备案业务提醒";//单证备案生成任务提醒
    public static final String NOTICE_TITLE_INSPECT_RELEASE = "出口退(免)货物单证备案税务事项通知书(单证核查)提醒";//核查任务下达
    public static final String NOTICE_TITLE_INSPECT_YEAR = "出口退(免)货物单证备案税务事项通知书(年度单证核查)提醒";//年度单证核查立项

    /**
     * 核查任务-可选报关单池与已选报关单进行交互方式
     */
    public static final String INSPECT_TASK_MX_POOLS = "0"; //可选
    public static final String INSPECT_TASK_MX_CHOICES = "1"; //已选

    /**
     * 文件类型
     */
    public static final String FILE_TYPE_PDF = "pdf";

    /**
     * 核查 税务通知书 文书类型
     */
    public static final String INSPECT_NOTICE_WSLX_DZHC = "1"; // 单证核查(1.0版本)
    public static final String INSPECT_NOTICE_WSLX_DZSD = "2"; // 单证审单
    public static final String INSPECT_NOTICE_WSLX_NDDZHC = "3"; // 年度单证核查

    public static final String INSPECT_NOTICE_WSLX_DZHC_NAME = "单证核查";
    public static final String INSPECT_NOTICE_WSLX_DZSD_NAME = "单证审单";
    public static final String INSPECT_NOTICE_WSLX_NDDZHC_NAME = "年度单证核查";

    /**
     * 核查 税务通知书  初始化文书编号（同一个税务机关代码+文书类型+年度）
     */
    public static final String INSPECT_NOTICE_BH_INIT = "0001";

    /**
     * 字典代码
     */
    public static final String SYSDICT_YSFS = "ysfs"; //运输方式
    public static final String SYSDICT_MYFS = "myfs"; //贸易方式
    public static final String SYSDICT_CJFS = "cjfs"; //成交方式
    public static final String SYSDICT_INSPECTMX_RESULT = "inspectmx_result"; //核查任务明细表中的核查结果
    public static final String SYSDICT_INSPECTMX_PROCESS_TUPE = "inspectmx_process_type";//核查任务明细表中的处理类型

    /**
     * 展示树不同的数据类型
     */
    public static final String CATALOG_TYPE_DICT = "dict";
    public static final String CATALOG_TYPE_FILE = "file";

    /**
     * 标识符
     */
    public final static String IDENTIFIER_ROD = "-";
    public final static String IDENTIFIER_DOUBLE_QUOT = ":";
    public final static String IDENTIFIER_VERTICAL = "|";
    public final static String IDENTIFIER_WHITESPACE = " ";

    /**
     * 管理类别
     */
    public final static String GLLB_A = "A";
    public final static String GLLB_B = "B";
    public final static String GLLB_C = "C";
    public final static String GLLB_D = "D";

    /**
     * 管理类别中文
     */
    public final static String GLLB_A_NAME = "一类";
    public final static String GLLB_B_NAME = "二类";
    public final static String GLLB_C_NAME = "三类";
    public final static String GLLB_D_NAME = "四类";

    /**
     * 申报种类
     */
    public final static String SBZL_TSSB = "TSSB";// 退税申报
    public final static String SBZL_DZBA = "DZBA";// 证明业务
    public final static String SBZL_ZGBA = "ZGBA";// 备案业务
    public final static String SBZL_QTYW = "QTYW";// 其他业务

    /**
     * 备案新增、变更、注销
     */
    public final static String BAXZZX_ADD = "add";
    public final static String BAXZZX_DEL = "del";
    public final static String BAXZZX_MODIFY = "modify";

    /**
     * 态势感知-定时任务-频次策略
     */
    public final static String TSGZ_SCHEDULE_SLOW = "1"; //定时任务间隔长(适用于要求刷新频次很慢的业务)
    public final static String TSGZ_SCHEDULE_FAST = "2"; //定时任务间隔短(适用于要求刷新频次很快的业务)

    public final static String TSGZ_SCHEDULE_SLOW_NAME = "低频次"; //定时任务间隔长(适用于要求刷新频次很慢的业务)
    public final static String TSGZ_SCHEDULE_FAST_NAME = "高频次"; //定时任务间隔短(适用于要求刷新频次很快的业务)

    /**
     * 单证助手某些功能是否可以编辑，比如核查备注意见
     */
    public final static String DZZS_MODE_EDIT = "edit"; //编辑模式
    public final static String DZZS_MODE_VIEW = "view"; //查看模式

    /**
     * 触发器任务代码
     */
    public final static String TRIGGER_TYPE_GEN_RECORD = "10"; //生成备案任务
    public final static String TRIGGER_TYPE_DEC_WITHDRAW = "20"; //申报撤回

    /**
     * 触发器任务中文
     */
    public final static String TRIGGER_TYPE_GEN_RECORD_NAME = "生成备案任务"; //生成备案任务
    public final static String TRIGGER_TYPE_DEC_WITHDRAW_NAME = "生成申报撤回任务"; //申报撤回

    /**
     * 调用触发器核心服务来源
     */
    public final static String TRIGGER_CORE_BJTS = "bjts"; //来源于便捷退税触发器产生
    public final static String TRIGGER_CORE_JSXT = "jsxt"; //来源于同步历史备案任务，从金三系统中获取

    /**
     * 核查单证类型必备标志
     * 是否必要(0:必备  1:市县区必备 2:非必备)
     */
    public final static String INSPECT_NEEDFLAG_YES = "0"; //必备
    public final static String INSPECT_NEEDFLAG_CITY_YES = "1"; //市县区必备
    public final static String INSPECT_NEEDFLAG_NO = "2"; // 非必备

    /**
     * 单证类型
     */
    public final static String DZLX_GHHT = "0101"; // 购货合同
    public final static String DZLX_CKHWZH = "0102"; // 出口货物装货单
    public final static String DZLX_CKHT = "0103"; // 出口合同
    public final static String DZLX_WTBGDJ = "0105"; // 委托报关单据
    public final static String DZLX_BGD = "0201"; // 报关单
    public final static String DZLX_JHPZ = "0203"; // 进货凭证

    public final static String DZLX_XZYWSMB = "0307"; // 新增业务情况说明表
    public final static String DZLX_XZYWZCB = "0308"; // 新增业务自查表

    public final static String DZLX_WLXX = "0309"; // 物流信息
    public final static String DZLX_QTXGZL = "0305"; // 其他相关资料
    public final static String DZLX_HWYSDLCL = "0310"; // 货物运输代理资料（仅核查场景使用，备案任务目录模板排除，别名 hwysdlcl 与易税云对齐）

    /**
     * 资源下载类型
     */
    public final static String DOWNLOAD_TYPE_DZZS = "1"; // 单证助手
    public final static String DOWNLOAD_TYPE_SHZS = "2"; // 审核助手

    /**
     * 报关单、代理证明
     */
    public final static String ENTRY_TYPE_BGD = "1"; // 报关单
    public final static String ENTRY_TYPE_DLZM = "2"; // 代理证明

    /**
     * 线程池任务名称
     */
    public final static String TASK_TYPE_NAME_003 = "获取单证备案任务";

    /**
     * 说明文字
     */
    public final static String MESSAGE_NOT_EXIST_DATA = "不存在金额或者报关单/代理证明数据";
    public final static String MESSAGE_INSPECT_SBCH = "该笔业务已申报撤回";

    public final static String OPNAME_BACK = "退回";
    public final static String OPNAME_WITHDRAW = "删除";
    public final static String OPNAME_FINISH = "审核结束";
    public final static String OPNAME_FINISH_WITHDRAW = "审核撤销";
    public final static String OPNAME_WITHDRAW2 = "作废";
    public final static String OPNAME_EXAMINE = "审核";
    public final static String OPNAME_SAVE = "保存";
    public final static String OPNAME_RELEASE = "下达";

    public final static String NOTE_SUCCESS = "Success";

    /**
     * redis缓存的key
     */
    public final static String CACHE_DISTRICT_STAT = "districtStat"; // 各地区单证备案情况统计
    public final static String CACHE_INSPECT_YEAR_STAT = "inspectYearStat"; // 年度单证核查工作考核统计
    public final static String CACHE_SPREAD_STAT = "spreadStat"; // 各地区单证备案推广情况统计
    public final static String CACHE_OUTCOME_STAT = "outcomeStat"; // 备案单证数字化管理成果统计
    public final static String CACHE_ANALYSIS_STAT = "analysisStat"; // 备案单证数字化管理情况分析
    public final static String CACHE_APPLY_NOT = "applyNot"; // 未开通数字化单证备案企业查询

    public static final String SWJG_TREE_THREE = "3"; //税务机关树(3级)
    public static final String SWJG_TREE_FOUR = "4";//税务机关树(4级)

    /** 审单核查情况（分户）统计 - 查询条件 - 核查情况 - 未核查 */
    public static final String INSPECT_STATV2_WHC  = "0";
    /** 审单核查情况（分户）统计 - 查询条件 - 核查情况 - 已核查 */
    public static final String INSPECT_STATV2_YHC  = "1";

    public static final String EDOC_FLAG_BB = "1"; // 单证必备标志-必备

    public static final String FLAG_YES = "1";
    public static final String FLAG_NO = "0";

    public static final String KONG_LABEL = "空";
    /**
     * http头信息
     */
    public static final String HTTP_HRADER_USERAGENT_NAME = "User-Agent";
    public static final String HTTP_HRADER_USERAGENT_VALUE = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/89.0.4389.90 Safari/537.36";
    public static final String RPC_FLAG = "API接口";
    public static final String WLXXLY_DM_HC = "3"; //物流信息来源代码，3-单证核查申报

    public static final String WLLX_HW = "10"; //物流运输类型 10-货物 20 -快递
    public static final String WLLX_KD = "20"; //物流运输类型 10-货物 20 -快递
    public static final String WLLY_BZ_KD = "60"; //物流来源标志 50-货物 60 -快递（企业端上报映射）
    public static final String WLLY_BZ_HW = "50"; //物流来源标志 50-货物 60 -快递（企业端上报映射）

    private TlConstUtil() {
    }
}
