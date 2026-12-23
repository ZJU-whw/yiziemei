package com.tl.bjts.swgl.dzba.utils;

/**
 * @author : likun
 * @description : 系统参数常量
 * @date : 2024/6/14 19:42
 */
public class SysConst {
    //单证备案软件
    public static final String SOURCE_SERVICE_DZBA = "DZBA";
    // 电子税务局特色管理-通用
    public static final String SOURCE_SERVICE_TSGL_COMMON = "TSGL_COMMON";

    public static final String SOURCE_SERVICE_BJTS_QTYW = "BJTS_QTYW";
    //审核助手管理端
    public static final String SOURCE_SERVICE_MANAGER = "MANAGER";

    //与管理系统单证备案进行数据交互的路径
    public static final String GLXT_DZBA_URL = "/bjts/interchange";

    //与审核助手管理端服务交互的路径
    public static final String MANAGER_INTERCHANGE_URL = "/bjts/interchange";

    public final static String EMPTY_BIZID = "请求参数中业务标识不能为空";
    public final static String INVALID_BIZID = "无效的业务标识";
    public final static String NOT_SPECIAL_NSRSBH = "无权限";
    public static final String TABLE_MSBA = "dsf_declare_companyinfo"; //免税备案
    public static final String SEQUENCE_TSEYC = "DCB_TSZBCS_DDBDCKXQ"; // 退税额预测

    /**
     * 获取TL_ADMIN.SEQUENCE表的序列号
     */
    public static final String DATABASE_TL_ADMIN = "tl_admin";

    public static final String DATABASE_TL_BJTS = "tl_bjts";
    /**
     * 免税备案-备案状态
     */
    public final static String MSBA_APPROVATE_STATE_DOING = "01"; // 审核中
    public final static String MSBA_APPROVATE_STATE_SUCCESS = "02"; // 审核通过
    public final static String MSBA_APPROVATE_STATE_FAILURE = "03"; // 审核不通过
    public final static String FLAG_ZTYSY = "1"; // 来自易税云
    // 退税计算方式
    public final static String TSJSFS_SC = "1"; // 生产企业
    public final static String TSJSFS_WM = "2"; // 外贸企业

    public static final String WHETHER_NO = "N";

    public static final String CQWSB_SHZT_WSH = "0"; //审核状态未审核
    public static final String CQWSB_SHZT_PASS = "1"; //审核通过
    public static final String CQWSB_SHZT_NOTPASS = "2"; //审核状态未通过

    //企业确认状态
    public static final String CQWSB_QYQRZT_ZS = "1"; //1适用征税
    public static final String CQWSB_QYQRZT_MS = "2"; //2适用免税
    public static final String CQWSB_QYQRZT_DSB = "4"; //4待申报退税
    public final static String YES = "Y";
    public final static String NO = "N";
    // 默认申报状态代码
    public static final String SBZTDM_DEFAULT = "30";
    public static final String SBZTDM_TH = "40"; // 申报退回
    public static final String FAILURE_ZH = "失败";
    public static final String TRANSNO_LABEL = "_t";
    public static final String NSRSBH_LABEL = "nsrsbh";
    public static final String METHOD_LABEL = "method";


    /**----------------------------- inner-file copy start -----------------------------*/

    //通过fetchdata获取数据，包括宁波单证备案
    public static final String SOURCE_SERVICE_FETCH_DATA = "FETCH_DATA";
    // 电子税务局特色管理-通用
    public static final String SOURCE_SERVICE_TSGL_FILE = "TSGL_FILE";

    //与管理系统单证备案进行数据交互的路径
    public static final String STORETYPE_ALIYUN_OSS = "oss";
    public static final String STORETYPE_HUAWEIYUN_OBS = "obs";

    public static final String TABLE_DOC_FILEINFO = "doc_fileinfo_new";
    public static final String TABLE_SB_SBXX_HZ = "SB_SBXX_HZ";

    // 文件业务类型
    public final static String TYPE_INSPECT = "inspect"; // 核查任务
    public final static String TYPE_SBXX = "sbxx"; // 附件申报
    public final static String TYPE_SBXX_TEMP = "sbxx_temp"; // 附件申报
    // 文件格式
    public final static String FMCODE_PDF = "pdf";
    public static String FILE_TYPE_JPG = "jpg";
    public static String FILE_TYPE_PNG = "png";
    // 文件类型-正式
    public final static String FILETYPE_FORMAL = "1";

    public static final String CQWFB_FILE_TYPE = "cqwsb";
    // 文件标题默认分隔符
    public static final String ENCODE_TRANS_SPLIT = "#VORZV#";

    /**----------------------------- inner-file copy end -----------------------------*/


}
