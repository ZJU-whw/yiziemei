package com.tl.bjts.swgl.glfw.utils;


import java.util.HashMap;
import java.util.Map;

/**
 * 自定以常量
 */
public class TlConst {

    private TlConst() {
    }
    public static final String AUTHORCACHE = "tl-swgl-author";
    public static final String ADMIN = "admin";
    public static final String USER = "u";
    public static  final String SQID_PER="com.tl.bjts.swgl.glfw.dao.ShxtMapper";

    public static final String gateWayTopic = "TL_BJTS_GATEWAY";//网关服务 rocketmq的topic
    public static final String gateWayTag = "GATEWAY_TAG";//网关服务

    public static String glDMgtTopic = "TL_BJTS_API";//内网管理平台 的topic
    public static String glDMgtTag = "INNERMGT_REQ_TAG";//内网管理平台 的tag

    public static String TSJSFS_SC = "1"; //退税计算方式代码 生产
    public static String TSJSFS_WM = "2"; //退税计算方式代码 外贸

    public static String TSJSFS_SC_NAME = "生产"; //退税计算方式代码 生产
    public static String TSJSFS_WM_NAME = "外贸"; //退税计算方式代码 外贸

    public static String YWYBA_BAZT_0 = "0"; //未备案
    public static String YWYBA_BAZT_1 = "1"; //备案中
    public static String YWYBA_BAZT_2 = "2"; //已备案
    public static String YWYBA_BAZT_3 = "3"; //备案退回


    /**
     * 操作标识：1-新增，2-修改
     */
    public static String OPERATION_INSERT = "1"; //新增
    public static String OPERATION_UPDATE = "2"; //修改

    /**
     * 数据项配置：数据类型 (1字符型/2数值型/3日期型/4逻辑型)
     */
    public static Map<String,String> DATA_TYPE = new HashMap<String,String>(){{
        put("1","字符型");
        put("2","数值型");
        put("3","日期型");
        put("4","逻辑型");
    }};

    /**
     * 数据项配置：数据格式 (0默认/1金额/2整数/3百分比)
     */
    public static Map<String,String> SHOW_FORMAT = new HashMap<String,String>(){{
        put("0","默认");
        put("1","金额");
        put("2","整数");
        put("3","百分比");
    }};

    /**
     * 数据项配置：有效标志 (Y-有效，N-无效)
     */
    public static Map<String,String> YXBZ = new HashMap<String,String>(){{
        put("Y","有效");
        put("N","无效");
    }};

    /**
     * 是否-YN (Y-是，N-否)
     */
    public static Map<String,String> SHI_FOU_YN = new HashMap<String,String>(){{
        put("Y","是");
        put("N","否");
    }};

    /**
     * 指标配置：适用企业（1-生产，2-外贸）
     */
    public static Map<String,String> APPLY_QY = new HashMap<String,String>(){{
        put("0","通用");
        put("1","生产");
        put("2","外贸");
    }};

    /**
     * 业务员查询：性别
     */
    public static Map<String,String> YWY_SEX = new HashMap<String,String>(){{
        put("1","男");
        put("2","女");
    }};

    /**
     * 业务员查询：业务员状态
     */
    public static Map<String,String> YWY_STATUS = new HashMap<String,String>(){{
        put("1","在职");
        put("0","离职");
    }};

    /**
     * 业务员查询：业务员来源(1他人介绍、2招聘、3企业法人/投资方/实际管理人、4其他)
     */
    public static Map<String,String> YWY_SOURCE = new HashMap<String,String>(){{
        put("1","他人介绍");
        put("2","招聘");
        put("3","企业法人/投资方/实际管理人");
        put("4","其他");
    }};

    /**
     * 业务员查询：备案状态(0未备案、1备案中（税务端待确认）、2已备案（税务端已确认）、3备案退回)
     */
    public static Map<String,String> YWY_BAZT = new HashMap<String,String>(){{
        put("0","未备案");
        put("1","备案中");
        put("2","已备案");
        put("3","备案退回");
    }};

    /**
     * 业务员查询：证件类型  201居民身份证 208护照 210港澳通行证 213 台湾通行证
     */
    public static Map<String,String> YWY_ZJLX = new HashMap<String,String>(){{
        put("201","居民身份证");
        put("208","护照");
        put("210","港澳通行证");
        put("213","台湾通行证");
    }};





    /**
     * 单次导出最大数量
     */
    public static int EXCEL_MAX_NUM = 99999;


    /**
     * 健康码颜色
     */
    public static String COLOR_GREEN = "1"; //绿色
    public static String COLOR_YELLOW = "2"; //黄色
    public static String COLOR_RED = "3"; //红色


    /**
     * 启用标志-YN (Y-启用，N-注销)
     */
    public static Map<String,String> QYBZ_YN = new HashMap<String,String>(){{
        put("启用","Y");
        put("注销","N");
    }};


    /**
     * 项目状态  0项目新建  1初始化完成  2筛选中  3筛选结束
     */
    public static String XM_STATUS_ZERO = "0";
    public static String XM_STATUS_ONE = "1";
    public static String XM_STATUS_TWO = "2";
    public static String XM_STATUS_THREE = "3";

    /**
     * 退税额预测表的序列号名称
     */
    public static final String SYQUENCY_TSEYC = "DCB_TSZBCS_DDBDCKXQ";

    /**
     * 退税额预测_局端统计标记
     */
    public static final String TSEYC_JDTJ_FLAG_DTJ = "0";//待统计
    public static final String TSEYC_JDTJ_FLAG_TJWC = "1";//统计完成
    public static final String TSEYC_JDTJ_FLAG_TJSB = "2";//统计失败

    /**
     * 线程池种类代码
     */
    public static final String THREAD_POOL_BASE = "1";//基础线程池
}

