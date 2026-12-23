package com.tl.bjts.fetch.data.utils;



public class ParamUtils {

    public static  final  String SC_SJLY_QYSQ = "1"; //撤单申请-数据来源（企业申请）
    public static  final  String SC_SJLY_XTTB = "2"; //撤单申请-数据来源（系统同步）

    public static  final  String SC_CLBZ_WCL = "0"; //撤单申请-处理标志（未处理）
    public static  final  String SC_CLBZ_YCDCL = "1"; //撤单申请-处理标志（已撤单处理）

    public static  final  String SC_TBBZ_DTB = "0"; //撤单申请-同步标志（待同步）
    public static  final  String SC_TBBZ_ZZTB = "1"; //撤单申请-同步标志（正在同步）
    public static  final  String SC_TBBZ_TBJS = "2"; //撤单申请-同步标志（同步结束）

    public static  final  String GDZS_BGD_FLAG_DCL = "0"; //关单助手-报关单状态-待处理
    public static  final  String GDZS_BGD_FLAG_KSB = "1"; //关单助手-报关单状态-可申报
    public static  final  String GDZS_BGD_FLAG_YSB = "2"; //关单助手-报关单状态-已申报
    public static  final  String GDZS_BGD_FLAG_YWC = "3"; //关单助手-报关单状态-已完成

    public static  final  String GDZS_BGD_CKRQ_BYZ = "0"; //关单助手-审核系统报关单和关单助手不一致
    public static  final  String GDZS_BGD_CKRQ_YZ = "1"; //关单助手-审核系统报关单和关单助手一致

    /**
     * 金三业务表名
     */

    public static  final  String CKTS_SB_MTS_TSJH_JGB = "CKTS_SB_MTS_TSJH_JGB"; // 外贸进货明细
    public static  final  String CKTS_SB_MTS_TSSB_JGB = "CKTS_SB_MTS_TSSB_JGB"; // 外贸出口明细
    public static  final  String CKTS_SB_MTS_TSJH_LB = "CKTS_SB_MTS_TSJH_LB"; // 外贸进货明细老表
    public static  final  String CKTS_SB_MTS_TSSB_LB = "CKTS_SB_MTS_TSSB_LB"; // 外贸出口明细老表

    /**
     * 标识符
     */
     public final static String IDENTIFIER_VERTICAL = "|";
    public final static String IDENTIFIER_UNDERLINE = "_";

    /**
     * 任务状态
     */
    public static final String RWZTDM_APPLY = "1"; // 1：申请
    public static final String RWZTDM_COMPLETE = "2";  // 2：完成
    public static final String RWZTDM_BACK = "3";  //3：退回
    public static final String RWZTDM_FINAL = "9";  //9：云平台入库完成（目前仅用于核销申报表的反馈）

    /**
     * 任务类型
     */
    public static final String RWLX_XZLSSBSJ = "5";  //  5：下载历史申报数据
    public static final String RWLX_HXFKSQ = "6";  // 6：核销反馈数据(反馈申请)
    public static final String RWLX_HXSBB = "7";  //  7：生成申报表
    /**
     * 同步类型代码
     */
    public final static String  TBLX_RWTXBToYun  = "RW_RWTXBToYun"; //向企业端同步任务提醒表
    public final static String  TBLX_HISSJFKTOYUN  = "hissjfkToYun"; //向企业端同步历史数据反馈信息
    public final static String  TBLX_JLJG_HXSBBTOYUN  = "SB_JLJG_HXSBB2018ToYun"; //向企业端同步核销申报表
    /**
     * 表名
     */
    public final static String  TABLE_SBHISSJFK  = "sb_his_sjfk"; //申报反馈表

    /**
     * 报文格式
     */
    public final static String  BWGS_HXFK  = "hxfk"; //核销反馈

    public final static String  BWGS_LSSBSJ  = "lssbsj"; //历史申报数据

    public final static Integer MAX_FBROWS  = 1000;//每个包的记录最大数

    /**
     * 返回代码
     */
    public final static String RETCODE_010 = "010";//从金三获取不到数据的代码

    /**
     * 是否标志
     */
    public static final String WHETHER_YES = "Y";
    public static final String WHETHER_NO = "N";

    /**
     *  下载历史申报数据表
     */
    public static final String TABLE_CKTS_SB_MDT_CKMX = "ckts_sb_mdt_ckmx"; // 生产免抵退明细表
    public static final String TABLE_CKTS_SB_MDT_HZB = "ckts_sb_mdt_hzb"; // 生产免抵退汇总表
    public static final String TABLE_CKTS_SB_MTS_CKMX = "ckts_sb_mts_ckmx"; // 外贸免退税出口明细表
    public static final String TABLE_CKTS_SB_MTS_JHMX = "ckts_sb_mts_jhmx"; // 外贸免退税进货明细表
    public static final String TABLE_CKTS_SBXX_SPJG = "ckts_sbxx_spjg"; // 审批结果表

    private ParamUtils(){

    }

}
