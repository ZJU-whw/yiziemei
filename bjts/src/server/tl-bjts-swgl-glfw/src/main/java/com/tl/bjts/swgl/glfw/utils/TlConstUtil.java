package com.tl.bjts.swgl.glfw.utils;

/**
 * @Author：Mamf
 * @Date: 2018/8/27.
 * @Description:
 */
public class TlConstUtil {

    public static final String SUPPORT_EXCHANGE   = "bjts.support.exchange";
    public static final String NEW_RESPONSEKEY = "bjts.support.routingkey.response";

    public static final String RRAIN_MAIN ="train_main";//税务发送培训通知（主表）
    public static final String RRAIN_MAIN_DEL ="train_main_del";//税务发送删除培训通知（主表）
    public static final String RRAIN_WEIXIN_TICKET = "train_weixin_ticket";//培训通知返回微信ticket
    public static final String RRAIN_APPLY = "train_apply";//培训通知报名回执表
    public static final String RRAIN_SIGNUP = "train_signup";//培训通知签到回执表
    public static final String RRAIN_SIGNUP_NOCODE = "train_signup_nocode";//培训通知签到回执表(无签到码)

    public static final String RRAIN_SIGN_FLAG_NO ="0";  //签到状态 未签到
    public static final String RRAIN_SIGN_FLAG_YES ="1";  //签到状态 已签到

    public static final String NOTICE_TYPE_QF = "1";//通知类型-群发
    public static final String NOTICE_TYPE_DX= "2";//通知类型-定向

    public static final String NOTICE_QYBJ_BJ = "0";//通知启用标记-编辑
    public static final String NOTICE_QYBJ_FB= "1";//通知启用标记-发布
    public static final String NOTICE_QYBJ_CX = "2";//通知启用标记-撤销

    public static final String NOTICE_UPFILE_NO = "0";//通知是否存在附件-不存在
    public static final String NOTICE_UPFILE_YES = "1";//通知是否存在附件-存在
	
	    public static final String CANCELFXFLAG_GO = "1";//撤单放行表 放行标志-放行
    public static final String CANCELFXFLAG_GOANDWARN = "2";//撤单放行表 放行标志-放行+提醒
    public static final String CANCELFXFLAG_REFUSE = "3";//撤单放行表 放行标志-拒绝放行

    public static final String CANCEL_SJLY_ZDTB= "1";//撤单 数据来源-自动同步
    public static final String CANCEL_SJLY_RGLR = "2";//撤单 数据来源-人工录入

    public static  final  String SC_TBBZ_DTB = "0"; //撤单申请-同步标志（待同步）
    public static  final  String SC_TBBZ_ZZTB = "1"; //撤单申请-同步标志（正在同步）
    public static  final  String SC_TBBZ_TBJS = "2"; //撤单申请-同步标志（同步结束）

    public static  final String QY_IMPORT_TYPE="1"; //导入企业通知
    public static  final String SW_IMPORT_TYPE="2"; //导入税务通知

    public static  final String SHFHFZ_GWXXBOX_TMP="1"; //审核分户分组-获取岗位下的操作人下拉框 -从临时表获取
    public static  final String SHFHFZ_GWXXBOX_FORMAL="2"; //审核分户分组-获取岗位下的操作人下拉框 -从正式表获取

    public static  final String GwXX_SLG="SH01"; //岗位信息，申报受理岗
    public static  final String GwXX_SHG="SH02"; //岗位信息，审核岗
    public static  final String GwXX_FSG="SH03"; //岗位信息，复审岗
    public static  final String GwXX_HZG="SH04"; //岗位信息，核准岗
    public static  final String GwXX_FFG="SH05"; //岗位信息，发放岗

    public static  final String TSZBCS_SBBZ_WSB = "0"; //退税指标测算-上报标志：未上报
    public static  final String TSZBCS_SBBZ_YSB = "1"; //退税指标测算-上报标志：已上报

    public static  final String SRTHS_QDBZ_WSC = "0"; //收入退还书-清单标志-未生成
    public static  final String SRTHS_QDBZ_YSC = "1"; //收入退还书-清单标志-已生成

    public static  final String TKTZS_QDBZ_WSC = "0"; //调库通知书-清单标志-未生成
    public static  final String     TKTZS_QDBZ_YSC = "1"; //调库通知书-清单标志-已生成

    public static  final String TKTZS_ZFBZ_WSC = "0"; //调库通知书-作废标志-未生成
    public static  final String TKTZS_ZFBZ_YSC = "1"; //调库通知书-作废标志-已生成

    public static final String SF4YES = "Y"; //是
    public static final String SF4NO = "N"; //否

    /**
     * 退税计划维护 生效标志
     */
    public static final String TSJH_SXBZ_WSX = "0"; //尚未生效
    public static final String TSJH_SXBZ_YSX = "1"; //已生效

    public static final String SRTHS_QDCXLX_KSC = "0"; //尚未生效
    public static final String SRTHS_QDCXLX_ZHSC = "1"; //尚未生效
    private TlConstUtil() {
    }
}
