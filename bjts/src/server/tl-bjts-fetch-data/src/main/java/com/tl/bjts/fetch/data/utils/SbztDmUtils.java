package com.tl.bjts.fetch.data.utils;

/**
 * 申报状态代码
 * @author likun
 *
 */
public class SbztDmUtils {
    public static final String INIT = "20";   //已提交申报状态（云平台同步过来的最初状态）
    public static final String ZSSB_NET_TAX = "2A";//可以进行申报状态（网报方式）
    public static final String ZSSB_FILE_READIN = "2B";//可以进行申报状态（文件读入方式）
    public static final String ZSSB_FILE_THIRD = "2C";//（第三方接口服务，比如温州）
    public static final String ACCEPT = "21"; //申报通过(成功进入龙图审核系统)
    public static final String ENTER_SUCCESS = "30"; //申报成功(在审核系统中进行流转)
    public static final String FINAL_SUCCESS = "39"; //申报成功处理(成功最终的状态)
    public static final String BACK = "40"; //人工退回
    public static final String ERROR = "41"; //申报异常
    public static final String PRE_SUCCESS = "42"; //预审通过
    public static final String PRE_DOUBT = "43";//预审有疑点

}
