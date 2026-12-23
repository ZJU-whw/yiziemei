package com.tl.bjts.swgl.cxfw.utils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * @Description: 自定义常量
 * @Author Neo Lin
 * @Date  2018/4/24 16:24
 */
public class TlConst {

    public static final String SYSPARAM_YQCS = "yqcs";
    public static final String SWSHZT_WSH = "0";
    public static final String SWSHZT_PASS = "1";
    public static final String SWSHZT_NO_PASS = "2";

    /**
     * 征免税类型 W - 文库调整 0 - 退税 1- 征税 2 - 免税
     */
    public static final String ZMTBZ_WKTZ = "W";
    public static final String ZMTBZ_TS = "0";
    public static final String ZMTBZ_ZS = "1";
    public static final String ZMTBZ_MS = "2";

    public static final String QYQRZT_NOT_CONFIRM = "0";
    public static final String QYQRZT_ZS = "1";
    public static final String QYQRZT_MS = "2";
    public static final String QYQRZT_YSB = "3";
    public static final String QYQRZT_DSB = "4";
    public static final String QYQRZT_FXSYW = "5";

    /**
     * 机审状态
     */
    public static final String JS_ZT_WSH = "0";
    public static final String JS_ZT_SHTG = "1";
    public static final String JS_ZT_SHYYD = "2";

    public static final String ZMSJY_DM_ZS = "1";
    public static final String ZMSJY_DM_MS = "2";

    /**
     * 进货凭证号标志
     */
    public static final String JHPZHBZ_Y = "有";
    public static final String JHPZHBZ_N = "无";

    /**
     * 是否进项转出
     */
    public static final String NSHXZCBZ_Y = "是";
    public static final String NSHXZCBZ_N = "否";

    /**
     * 是否开具出口发票
     */
    public static final String CKFPBZ_Y = "是";
    public static final String CKFPBZ_N = "否";

    /**
     * 进货凭证凭证配型代码
     */
    public static final String JHPZ_FPPZDM_ZP = "01";
    public static final String JHPZ_FPPZDM_PP = "02";

    /**
     * 进货凭证发票用途
     */
    public static final String JHPZ_FPYT_DK = "1";
    public static final String JHPZ_FPYT_TS = "2";

    /**
     * 全电发票代码
     */
    public static final String FPDM_QUFP = "全电发票";

    /**
     * 系统审核人员
     */
    public static final String SHRY_SYSTEM = "SYSTEM";

    public static final String YQWSB_ZMS_WQR = "1"; //依职权处理征税或免税，企业未确认的状态操作标识
    public static final String YQWSB_ZDSH_TASK = "3"; //过滤自动审核任务条件范围标识
    public static final String MX_QUERY_QYFZ = "2"; //按企业分组
    public static final String MX_QUERY = "3"; //按明细查询标识
    public static final String DQ_ALL_FLAG = "DQ_GLY";//所有国家的DQ标识符
    public static final String DQ_GJ_FLAG = "DQ_GJ";//追加在经济体末尾的国家标识
    public static final String CLBZ_N = "0"; //初始状态
    public static final String CLBZ_RESP = "1"; //接口正确响应请求信息
    public static final String CLBZ_COMPLETE = "2"; //已经AI审核完成

    /**
     * 业务同步作业状态
     */
    public static final String JOB_STATUS_PENDING = "pending"; //作业等待中
    public static final String JOB_STATUS_RUNNING = "running"; //作业执行中
    public static final String JOB_STATUS_COMPLETED = "completed"; //作业已完成
    public static final String JOB_STATUS_PARTIAL = "partial"; //部分完成
    public static final String JOB_STATUS_FAILED = "failed"; //作业失败

    /**
     * 业务刷新状态
     */
    public static final String REFRESH_STATE_REFRESHING = "refreshing"; //刷新中
    public static final String REFRESH_STATE_READY = "ready"; //已刷新完成
    public static final String REFRESH_STATE_PARTIAL = "partial"; //部分刷新
    public static final String REFRESH_STATE_FAILED = "failed"; //刷新失败
    public static final String BJTS_PREFIX_YWYBA = "BA_";
    public static long serverId = 10;

    private TlConst() {
    }
    public static final String AUTHORCACHE = "tl-swgl-author";
    public static final String ADMIN = "admin";
    public static final String USER = "u";

    /**
     * 业务员备案-查询角色（列表、详情、导出）
     */
    public static final String ROLE_YWRY_QUERY = "YWRYCX";

    /**
     * 业务员备案-办理角色（确认、回退、受理、驳回）
     */
    public static final String ROLE_YWRY_HANDLE = "YWRYCZ";

    /**
     * 案件信息共享库-独立权限角色（案件信息传递、共享库查询全部接口统一鉴权）
     */
    public static final String ROLE_AJGX = "czy";

    /**
     * 案件信息(传递)状态：0初始创建 1区县局修改 2区县局上报 3地市局审核退回 4地市局审核通过并上报 5省二分局复核退回 6省二分局复核确认
     */
    public static final String AJXXZT_INIT = "0";
    public static final String AJXXZT_QXJ_EDIT = "1";
    public static final String AJXXZT_QXJ_SUBMIT = "2";
    public static final String AJXXZT_DSJ_RETURN = "3";
    public static final String AJXXZT_DSJ_PASS = "4";
    public static final String AJXXZT_SJ_RETURN = "5";
    public static final String AJXXZT_SJ_CONFIRM = "6";

    /**
     * 骗税手法「其他手法」代码（字典 AJ_PSSF=5，此时 QTSF 必填）
     */
    public static final String PSSF_OTHER = "5";

    public static final String TSJSFSDM_SC = "1"; //退税计算方式代码 -生产
    public static final String TSJSFSDM_WM = "2"; //退税计算方式代码 -外贸

    public static final String SWJG_TREE_THREE = "3"; //税务机关树(3级)
    public static final String SWJG_TREE_FOUR = "4";//税务机关树(4级)

    /**
     * 申报信息查询，不用的企业
     */
    public static final String SBXXCX_SCQY = "10"; //生产企业
    public static final String SBXXCX_WMQY = "20"; //外贸企业
    public static final String SBXXCX_WZFQY = "30"; //外综服企业
    public static final String SBXXCX_FWMYQY = "40"; //服务贸易企业
    public static final String SBXXCX_QTQY = "50"; //其他企业

    /**
     * 申报业务表
     */
    public static final String SBYWB_A0301001 = "A0301001"; //外贸免退税申报
    public static final String SBYWB_A0305001 = "A0305001"; //生产免抵退申报
    public static final String SBYWB_A0302001 = "A0302001"; //出口非自产货物消费税退税申报
    public static final String SBYWB_A0303001 = "A0303001"; //出口已使用过的设备退税申报
    public static final String SBYWB_A0304001 = "A0304001"; //购进自用货物退税申报

    /**
     * 态势感知-定时任务-频次策略
     */
    public final static String TSGZ_SCHEDULE_SLOW = "1"; //定时任务间隔长(适用于要求刷新频次很慢的业务)
    public final static String TSGZ_SCHEDULE_FAST = "2"; //定时任务间隔短(适用于要求刷新频次很快的业务)

    /**
     * 态势感知-定时任务-频次策略
     */
    public final static Map<String,String> TSGZ_SCHEDULE_MAP = new HashMap<String,String>(){{
        put("1","低频次");
        put("2","高频次");
    }};

    /**
     * 是否标志
     */
    public static final String YES = "Y";
    public static final String NO = "N";

    /**
     * 态势感知，区域：
     * A-退免税办理情况
     * B-绩效管理
     * C-地图
     * D-风险管理
     * E-内控情况
     * F-一号开放工程
     */
    public static final String AREA_A = "A";
    public static final String AREA_B = "B";
    public static final String AREA_C = "C";
    public static final String AREA_D = "D";
    public static final String AREA_E = "E";
    public static final String AREA_F = "F";

    /**
     * 态势感知，屏幕层级：
     * 1-首页大屏
     * 2-子屏
     */
    public static final String SCREEN_LEVEL_FIRST = "1";
    public static final String SCREEN_LEVEL_SECOND = "2";

    /**
     * 态势感知-一号开放工程-业务类型对应的tableSeq
     */
    public static final int YWLX_WZF = 1; //外综服
    public static final String YWLX_WZF_ZW = "外综服"; //外综服
    public static final int YWLX_KJDS6 = 2; //跨境电商（9610）
    public static final String YWLX_KJDS6_ZW = "跨境电商（9610）"; //跨境电商（9610）
    public static final int YWLX_KJDS7 = 3; //跨境电商（9710）
    public static final String YWLX_KJDS7_ZW = "跨境电商（9710）"; //跨境电商（9710）
    public static final int YWLX_KJDS8 = 4; //跨境电商（9810）
    public static final String YWLX_KJDS8_ZW = "跨境电商（9810）"; //跨境电商（9810）
    public static final int YWLX_KJDS8_SDQY = 15; //跨境电商（9810）
    public static final String YWLX_KJDS8_ZW_SDQY = "跨境电商（9810）试点企业"; //跨境电商（9810）试点企业
    public static final int YWLX_FWMY = 5; //服务贸易
    public static final String YWLX_FWMY_ZW = "服务贸易"; //服务贸易
    public static final int YWLX_LJTS = 6; //离境退税
    public static final String YWLX_LJTS_ZW = "离境退税"; //离境退税
    public static final int YWLX_GCSB = 7; //国产设备
    public static final String YWLX_GCSB_ZW = "国产设备"; //国产设备
    public static final int YWLX_SDQ = 8; //水电气退税
    public static final String YWLX_SDQ_ZW = "水电气退税"; //水电气退税
    public static final int YWLX_SCCG = 9; //市场采购（免税）
    public static final String YWLX_SCCG_ZW = "市场采购（免税）"; //市场采购（免税）
    public static final int YWLX_ESC = 10; //二手车出口
    public static final String YWLX_ESC_ZW = "二手车出口"; //二手车出口
    public static final int YWLX_XNY = 11; //新能源汽车
    public static final String YWLX_XNY_ZW = "新能源汽车"; //新能源汽车
    public static final int YWLX_LDZ = 12; //锂电子蓄电池
    public static final String YWLX_LDZ_ZW = "锂电子蓄电池"; //锂电子蓄电池
    public static final int YWLX_TYN = 13; //太阳能电池
    public static final String YWLX_TYN_ZW = "太阳能电池"; //太阳能电池
    public static final int YWLX_QYG = 14; //启运港
    public static final String YWLX_QYG_ZW = "启运港退税"; //启运港

    /**
     * 内控风险点树结构根目录名称
     */
    public static final String TREE_ROOT = "内控风险指标";

    /**
     * 更多标志
     */
    public static final String MORE_FLAG = "1";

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

    public static final String BUSITYPE_INSPECT = "inspect"; //核查资料上报
}
