package com.tl.bjts.swgl.dzba.utils;

/**
 * @author : likun
 * @description : 业务常量类
 * @date : 2024/6/14 20:21
 */
public class BizConst {
    // 文件上传
    public static final String FILE_UPLOAD = "file.upload";
    // 文件删除
    public static final String FILE_DELETE = "file.delete";
    // 上传文件-生成备案目录信息
    public static final String FILE_UPLOAD_CATALOG = "file.upload.catalog";
    // 删除文件-删除备案目录信息
    public static final String FILE_DELETE_CATALOG = "file.delete.catalog";
    // 文件下载
    public static final String FILE_DOWNLOAD = "file.download";
    // 文件更新
    public static final String FILE_UPDATE = "file.update";
    //文件删除
    public static final String FILE_DELETE_BYID = "file.deleteById";
    // 免税备案-推送数据
    public static final String MSBA_DATA_PUSH = "msba.data.push";
    // 免税备案-同步备案结果
    public static final String MSBA_SYNC_RESULT = "msba.sync.result";
    // 以下为退税额预测
    public static final String TSEYC_SAVE = "tseyc.save"; // 保存退税额预测上报信息
    public static final String TSEYC_SBTSE_GET = "tseyc.sbtse.get"; // 获取申报退税额
    // 同步实际退税信息
    public static final String API_SYNC_STSXX = "api.sync.stsxx";
    // 同步下户信息
    public static final String API_SYNC_XHXX = "api.sync.xhxx";
    // 以下为微信公众号
    public static final String GS_HLV_GET = "gs.hlv.get"; // 获取税务端汇率
    // 以下为出口企业信息采集
    public static final String CKQYXXCJ_SUBMIT = "ckqyxxcj.submit"; //出口企业信息采集-报送
    // 以下为管理系统日常管理接口
    public static final String RCGL_CQWSB_QUERY = "rcgl.cqwsb.query"; //长期未申报数据查询接口
    public static final String RCGL_CQWSB_SUBMIT = "rcgl.cqwsb.submit"; //长期未申报数据提交接口
    public static final String RCGL_CQWSB_YSBCHECK = "rcgl.cqwsb.ysbcheck"; //长期未申报数据校验
    public static final String RCGL_CQWSB_CX_CKFPRQ = "rcgl.cqwsb.get.ckfprq"; //征税场景获取出口发票日期
    public static final String RCGL_CQWSB_CX_JXFPXX = "rcgl.cqwsb.get.jxfpxx"; //免税场景获取进项发票信息
    public static final String RCGL_CQWSB_FJFILE = "rcgl.cqwsb.fjfile"; //附件查询
    public static final String BIZ_CQWSB_SUMARY = "rcgl.cqwsb.sumary"; //长期未申报数据摘要信息
    // 以下是附件申报功能
    public static final String FJSB_QUERY_TASK = "fjsb.task.query"; //查询需附件上传的任务
    public static final String ADJUST_SBXX_FILE = "ckts.adjust.sbxx.file";//调整申报信息汇总和文件信息表
    public static final String BJTS_MQ_SYNCFILE_BIZID="bjts_mq_syncfile"; //同步文件

    public static final String DZBA_MESSAGE_UPLOAD = "dzba.message.upload"; //文件上传
    public static final String DZBA_MESSAGE_DOWNLOAD = "dzba.message.download"; //文件下载
    public static final String DZBA_MESSAGE_UPDATE = "dzba.message.update"; //文件更新
    public static final String DZBA_MESSAGE_DELETE= "dzba.message.delete"; //文件删除
    public static final String HEARHEAT_CHECK= "heartbeat.check"; //心跳检测

    public static final String BJTS_CXFW = "BJTS.CXFW"; // 便捷退税到查询服务的通用入口
}
