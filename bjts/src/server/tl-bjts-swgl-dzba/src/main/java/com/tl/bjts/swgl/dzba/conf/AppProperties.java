package com.tl.bjts.swgl.dzba.conf;

import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2019-05-22
 **/
@Component
@ConfigurationProperties(
        prefix = "app"
)
@RefreshScope
public class AppProperties {
    /**
     * 以下为文件相关的配置
     */
    private String serverHost = "";//服务器相对路径
    private String  urlBase="/dzba/static/";//对应文件存储目录的逻辑目录
    private String fileDir = "/home/tonlan/file/"; // 下载文件地址
    private String attachPath = "attach"; //存储的附件

    private Long ExportDataSize = 20000L;//支持导出excel最大的记录数
    private Integer deadLineDays = 15;//下达任务截止当前系统时间之后的默认日期

    private String cxfwRpcUrl = "http://bjts.swgl.cxfw/cxfw/bjts/rpc/invoke";

    /**
     * 资格申请自动审核
     */
    private String applyAutoOpen = "Y"; //是否开启
    private String applyAutoSwjgdmSet = "13301010000,13301020000"; //开启的自动审核的税务机关代码集合(以逗号隔开)

    //数据交互任务服务相关参数
    private Integer taskCorePoolSize = 2;  //处理任务线程数目
    private Integer taskSleep = 5;  //处理任务出错时休眠时间（秒）
    private Integer taskCscs = 10; //处理任务出错时重试次数
    private Integer taskLimit = 1; //处理任务每次提取的记录数
    private Integer taskTqsjBefore = 10; //处理任务提取标志已赋值，超过一定时间（分钟），重新提取
    private Integer tqcsMax = 900000;//最大提取次数，超过该次数，不再处理任务，同时记录任务备注
    private Integer taskDelay = 1;//对于已经提取的任务，再次提取延迟的时间（秒），避免类似于核查资料上报监控是否已经上传完毕，短时间内多次提取

    //触发产生备案任务相关参数
    private String  cornRecordTrigger = "*/30 * * * * ?"; //(默认间隔周期30秒) 对备案任务触发表进行定时处理
    private Integer recordTriggerSleep = 5; //生成备案任务定时服务无任务或出错时休眠时间（秒）
    private Integer recordTriggerLimit = 10; //生成备案任务定时服务每次提取的记录数
    private Integer recordTriggerTqsjBefore = 10; //生成备案任务定时服务提取标志已赋值，超过一定时间（分钟），重新提取
    private Integer recordTriggerTqcsMax = 10; // 处理备案任务失败时，最大的处理次数

    //便捷退税版本，金三并库前为3.0，并库后历史备案业务数据从金三获取位4.0-js,从tl_bjts取数是4.0
    private String bjtsVersion = "4.0";


    /**
     * 阿里云OSS配置
     */
    private String alossEndpoint = "http://oss-cn-hangzhou.aliyuncs.com";  //阿里云对象存储参数endpoint
    private String alossBucketName = "zjsw-bjts"; //阿里云对象存储参数bucketName
    private String alossAccessKeySecret = "VP03u7UFkpeYGwmljnfI3BDgiToajW"; //阿里云对象存储参数accessKeySecret
    private String alossAccessKeyId = "LTAIdIdzbftJkSka"; //阿里云对象存储参数accessKeyId

    /**
     * 是否开启任务线程池操作
     */
    private String openTaskPool = "Y";

    /**
     * 当切换到编辑退税4.0版本后，是否从4.0版本的审核系统读取相关的数据，
     * 因为公司环境没有4.0的审核系统数据库，公司测试环境nacos中可以设置为N,即从tl_bjts用户下的表获取数据
     * 生产环境不用配置,默认为Y
     * 开发和测试环境配置为N
     */
    private String getDataFromBjts4 = "Y";

    /**
     * 以下为核查税务事项通知书pdf模板
     */
    private String inspectPdfMain = "D:\\work\\environment\\template\\swgl\\dzba\\inspect\\inspectMain.pdf"; //税务通知书主表
    private String inspectPdfSub = "D:\\work\\environment\\template\\swgl\\dzba\\inspect\\inspectSub.pdf";//税务通知书出口报关单清单

    /**
     * 定时清除线程池任务并备份到历史表
     */
    //定时时间
    private String cornClearTask = "0 0 1 * * ?";
    //清除线程池任务：距离当前时间（天）之前创建的、已经成功处理的任务，备份到历史表，同时当前表的数据删除。
    private Integer clearTaskDaysBefore = -15;

    /**
     * 下载文档助手的路径地址
     */
    private String docViewDownload = "http://80.12.136.131/dzba/static/ztDocView.rar";

    /**
     * 下载审核助手的路径地址
     */
    private String shzsDownloadPath = "http://80.12.136.131/dzba/static/ztDocView.rar";

    /**
     * 定时清除上传的文件
     */
    //定时时间
    private String cornClearFile = "0 0 2 * * ?";
    //清除上传的文件：距离当前时间（天）之前，比如设置为-90，代表清理3个月前那一天的数据。
    private Integer clearFileDaysBefore = -90;

    /**
     * 以下为态势感知配置
     */
    // 是否开启态势感知
    private String tsgzOpen = "Y";
    //是否开启抽取指定的税务机关代码开关
    private String tsgzOpenDirectSwjg = "N";
    //抽取指定的税务机关代码集合(以逗号隔开)，当tsgzOpenDirectSwjg=Y时,有效
    private String tsgzOpenSwjgdmSet = "";
    //态势感知抽取数据定时任务(低频次)
    private String cornTsgzCollectSlow = "0 0 */10 * * ?";
    //态势感知抽取数据定时任务(高频次)
    private String cornTsgzCollectFast = "0 0 */1 * * ?";

    //以下参数用于态势感知定时抽取服务开启高频次(包含2)、低频次(包含1，默认都执行低频次)
    //如有只执行低频次定时任务，只配置1；如果只执行高频次定时任务，只配置2；如果既执行低频次又执行高频，则配置12
    // 企业登记户数
    private String tsgzDjhs = "1";
    //近12周登记户数变动趋势
    private String tsgzDjBdqs = "1";
    //备案当前情况
    private String tsgzBaDqqk = "1";
    //备案变动趋势
    private String tsgzBaBdqs = "1";
    //按退税方式统计
    private String tsgzBaTsfstj = "1";
    //单证核查情况
    private String tsgzHcQktj = "1";
    //按业务分类退税情况统计
    private String tsgzCktsYwflqk = "1";
    //近6个月退税变动趋势
    private String tsgzCktsBdqs = "1";
    //按分类管理统计
    private String tsgzFlgltj = "1";
    //业务办理情况统计
    private String tsgzQtYwblqktj = "1";
    //近6个月新增注销备案企业
    private String tsgzQtBaxzzx = "1";
    //本年累计新增、变更、注销企业信息
    private String tsgzQtBaxx = "1";

    /**
     * 以下为单证备案2.0版本的配置
     */
    // 显示申报年月批次的行数
    private Integer showSbnypcLine = 10;
    private Integer dailyOverdule = 15;// 日常审单核查逾期时间 天数
    private Integer maxYwbsCollect = 100; // 最大抽取业务笔数
    private BigDecimal fobqd = new BigDecimal(10000); // fob价起点
    private Integer deadLineDays4Year = 60; // 年度单证核查项目期限，系统当前时间向后延展天数
    private Integer maxYwbsApprove = 200; // 立项时允许的最大业务笔数，超过该笔数，给予提示

    /**
     *  以下为文件加签盖章的信息
     */
    private String signOpen = "Y"; // 是否开启文件加签盖章功能
    private String signUrl = "http://80.16.71.243:8002/DzswjServiceSignPdf/signfile/singlebyfix.do"; // 加签盖章的请求服务url
    private Integer signPageIndex = 1; // 加签盖章的页码索引
    private Integer signUlx = 350; // 加签盖章横坐标
    private Integer signUly = 200; // 加签盖章纵坐标

    /**
     *  以下为查看文件信息
     */
    // 查看文件的模式，oss，直接从oss获取，  local:从oss获取文件后，存入本地服务器，然后从本地获取，多台负载的时候，配置成oss
    private String fileViewMode = "local";
    // 从oss获取文件的路径
    private String fileViewOssUrl = "https://ztfsexport.oss-cn-hangzhou.aliyuncs.com/";

    /**
     *  以下为单证助手获取参数
     */
    private Integer minSpaceProportion = 90; // 最小空间比例阈值(百分比)
    private Integer minSpace = 2097152; // 最小空间阈值 返回的单位为KB   2G
    private Integer clearSpaceProportion = 75; // 清理目标比例阈值(百分比)
    private Integer clearSpace = 10485760; // 清理目标阈值 返回的单位为KB    10G

    private String dbUserBjts = "tl_bjts."; // 局端bjts用户名
    private String dbUserTssh = "tl_tssh."; // 局端tssh用户名
    private String dbUserAdmin = "tl_admin."; // 局端admin用户名

    /**
     * 启用新版本单证备案时间，在该时间之后，新增单证类型出口合同（0103）和委托报关单据（0105）必备
     */
    private String useNewDzbaVersionDate = "2022-06-01";

    /**
     *  生成备案任务和申报撤回任务处理时间
     */
    private String dealTimeForBarwAndSbchrw = "2024-06-23";

    /**
     *  开始生成申报撤回任务的日期时间
     */
    private String sbchrwStartForSchedule = "2024-07-13";

    /**
     *  补偿备案任务和申报撤回任务天数（向前推的天数）
     */
    private Integer barwAndSbchrwCompensateDays = -2;

    /**
     * 指定的税号集合
     */
    public static String specialNsrsbhSet = "9133010871548570XB";

    // 审核助手管理端路径
    private String managerUrl = "http://80.64.64.9/mng";

    // 长期未申报中使用
    public int sumaryMonth = 5;

    /**
     *单笔业务上传的最大附件数量
     */
    private int fileUploadMaxNum = 50;

    public String getCxfwRpcUrl() {
        return this.cxfwRpcUrl;

    }

    public void setCxfwRpcUrl(String cxfwRpcUrl) {
        this.cxfwRpcUrl = cxfwRpcUrl;
    }

    public int getFileUploadMaxNum() {
        return this.fileUploadMaxNum;
    }

    public void setFileUploadMaxNum(int fileUploadMaxNum) {
        this.fileUploadMaxNum = fileUploadMaxNum;
    }

    public int getSumaryMonth() {
        return this.sumaryMonth;

    }

    public void setSumaryMonth(int sumaryMonth) {
        this.sumaryMonth = sumaryMonth;
    }


    public String getOpenTaskPool() {
        return openTaskPool;
    }

    public void setOpenTaskPool(String openTaskPool) {
        this.openTaskPool = openTaskPool;
    }

    public String getUrlBase() {
        return urlBase;
    }

    public void setUrlBase(String urlBase) {
        this.urlBase = urlBase;
    }

    public String getFileDir() {
        if(!StringUtils.endsWith(fileDir,"/")){
            return fileDir+"/";
        }
        return fileDir;
    }

    /**
     * 所有的附件信息
     * @return
     */
    public String getAttach(){
        if(!StringUtils.endsWith(attachPath,"/")){
            return getFileDir() + attachPath+"/";
        }
        return getFileDir() + attachPath  ;
    }

    public void setFileDir(String fileDir) {
        this.fileDir = fileDir;
    }

    public Integer getTaskCorePoolSize() {
        return taskCorePoolSize;
    }

    public void setTaskCorePoolSize(Integer taskCorePoolSize) {
        this.taskCorePoolSize = taskCorePoolSize;
    }

    public Integer getTaskSleep() {
        return taskSleep;
    }

    public void setTaskSleep(Integer taskSleep) {
        this.taskSleep = taskSleep;
    }

    public Integer getTaskCscs() {
        return taskCscs;
    }

    public void setTaskCscs(Integer taskCscs) {
        this.taskCscs = taskCscs;
    }

    public Integer getTaskLimit() {
        return taskLimit;
    }

    public void setTaskLimit(Integer taskLimit) {
        this.taskLimit = taskLimit;
    }

    public Integer getTaskTqsjBefore() {
        return taskTqsjBefore;
    }

    public void setTaskTqsjBefore(Integer taskTqsjBefore) {
        this.taskTqsjBefore = taskTqsjBefore;
    }

    public Long getExportDataSize() {
        return ExportDataSize;
    }

    public void setExportDataSize(Long exportDataSize) {
        ExportDataSize = exportDataSize;
    }

    public Integer getDeadLineDays() {
        return deadLineDays;
    }

    public void setDeadLineDays(Integer deadLineDays) {
        this.deadLineDays = deadLineDays;
    }

    public String getCornRecordTrigger() {
        return cornRecordTrigger;
    }

    public void setCornRecordTrigger(String cornRecordTrigger) {
        this.cornRecordTrigger = cornRecordTrigger;
    }

    public Integer getRecordTriggerSleep() {
        return recordTriggerSleep;
    }

    public void setRecordTriggerSleep(Integer recordTriggerSleep) {
        this.recordTriggerSleep = recordTriggerSleep;
    }

    public Integer getRecordTriggerLimit() {
        return recordTriggerLimit;
    }

    public void setRecordTriggerLimit(Integer recordTriggerLimit) {
        this.recordTriggerLimit = recordTriggerLimit;
    }

    public Integer getRecordTriggerTqsjBefore() {
        return recordTriggerTqsjBefore;
    }

    public void setRecordTriggerTqsjBefore(Integer recordTriggerTqsjBefore) {
        this.recordTriggerTqsjBefore = recordTriggerTqsjBefore;
    }

    public String getBjtsVersion() {
        return bjtsVersion;
    }

    public void setBjtsVersion(String bjtsVersion) {
        this.bjtsVersion = bjtsVersion;
    }

    public String getAlossEndpoint() {
        return alossEndpoint;
    }

    public void setAlossEndpoint(String alossEndpoint) {
        this.alossEndpoint = alossEndpoint;
    }

    public String getAlossBucketName() {
        return alossBucketName;
    }

    public void setAlossBucketName(String alossBucketName) {
        this.alossBucketName = alossBucketName;
    }

    public String getAlossAccessKeySecret() {
        return alossAccessKeySecret;
    }

    public void setAlossAccessKeySecret(String alossAccessKeySecret) {
        this.alossAccessKeySecret = alossAccessKeySecret;
    }

    public String getAlossAccessKeyId() {
        return alossAccessKeyId;
    }

    public void setAlossAccessKeyId(String alossAccessKeyId) {
        this.alossAccessKeyId = alossAccessKeyId;
    }

    public String getAttachPath() {
        return attachPath;
    }

    public void setAttachPath(String attachPath) {
        this.attachPath = attachPath;
    }

    public String getServerHost() {
        return serverHost;
    }

    public void setServerHost(String serverHost) {
        this.serverHost = serverHost;
    }

    public  String getRootUrlPath(){
        if(!StringUtils.endsWith(attachPath,"/")){
            return getServerHost() + getUrlBase()+attachPath+"/";
        }
        return getServerHost() + getUrlBase() + attachPath;
    }

    public String getApplyAutoOpen() {
        return applyAutoOpen;
    }

    public void setApplyAutoOpen(String applyAutoOpen) {
        this.applyAutoOpen = applyAutoOpen;
    }

    public String getApplyAutoSwjgdmSet() {
        return applyAutoSwjgdmSet;
    }

    public void setApplyAutoSwjgdmSet(String applyAutoSwjgdmSet) {
        this.applyAutoSwjgdmSet = applyAutoSwjgdmSet;
    }

    public String getInspectPdfMain() {
        return inspectPdfMain;
    }

    public void setInspectPdfMain(String inspectPdfMain) {
        this.inspectPdfMain = inspectPdfMain;
    }

    public String getInspectPdfSub() {
        return inspectPdfSub;
    }

    public void setInspectPdfSub(String inspectPdfSub) {
        this.inspectPdfSub = inspectPdfSub;
    }

    public String getGetDataFromBjts4() {
        return getDataFromBjts4;
    }

    public void setGetDataFromBjts4(String getDataFromBjts4) {
        this.getDataFromBjts4 = getDataFromBjts4;
    }

    public Integer getTqcsMax() {
        return tqcsMax;
    }

    public void setTqcsMax(Integer tqcsMax) {
        this.tqcsMax = tqcsMax;
    }

    public String getDocViewDownload() {
        return docViewDownload;
    }

    public void setDocViewDownload(String docViewDownload) {
        this.docViewDownload = docViewDownload;
    }

    public Integer getClearTaskDaysBefore() {
        return clearTaskDaysBefore;
    }

    public void setClearTaskDaysBefore(Integer clearTaskDaysBefore) {
        this.clearTaskDaysBefore = clearTaskDaysBefore;
    }

    public String getTsgzOpen() {
        return tsgzOpen;
    }

    public void setTsgzOpen(String tsgzOpen) {
        this.tsgzOpen = tsgzOpen;
    }

    public String getTsgzOpenDirectSwjg() {
        return tsgzOpenDirectSwjg;
    }

    public void setTsgzOpenDirectSwjg(String tsgzOpenDirectSwjg) {
        this.tsgzOpenDirectSwjg = tsgzOpenDirectSwjg;
    }

    public String getTsgzOpenSwjgdmSet() {
        return tsgzOpenSwjgdmSet;
    }

    public void setTsgzOpenSwjgdmSet(String tsgzOpenSwjgdmSet) {
        this.tsgzOpenSwjgdmSet = tsgzOpenSwjgdmSet;
    }

    public String getTsgzDjhs() {
        return tsgzDjhs;
    }

    public void setTsgzDjhs(String tsgzDjhs) {
        this.tsgzDjhs = tsgzDjhs;
    }

    public String getTsgzDjBdqs() {
        return tsgzDjBdqs;
    }

    public void setTsgzDjBdqs(String tsgzDjBdqs) {
        this.tsgzDjBdqs = tsgzDjBdqs;
    }

    public String getTsgzBaDqqk() {
        return tsgzBaDqqk;
    }

    public void setTsgzBaDqqk(String tsgzBaDqqk) {
        this.tsgzBaDqqk = tsgzBaDqqk;
    }

    public String getTsgzBaBdqs() {
        return tsgzBaBdqs;
    }

    public void setTsgzBaBdqs(String tsgzBaBdqs) {
        this.tsgzBaBdqs = tsgzBaBdqs;
    }

    public String getTsgzBaTsfstj() {
        return tsgzBaTsfstj;
    }

    public void setTsgzBaTsfstj(String tsgzBaTsfstj) {
        this.tsgzBaTsfstj = tsgzBaTsfstj;
    }

    public String getTsgzHcQktj() {
        return tsgzHcQktj;
    }

    public void setTsgzHcQktj(String tsgzHcQktj) {
        this.tsgzHcQktj = tsgzHcQktj;
    }

    public String getTsgzCktsYwflqk() {
        return tsgzCktsYwflqk;
    }

    public void setTsgzCktsYwflqk(String tsgzCktsYwflqk) {
        this.tsgzCktsYwflqk = tsgzCktsYwflqk;
    }

    public String getTsgzCktsBdqs() {
        return tsgzCktsBdqs;
    }

    public void setTsgzCktsBdqs(String tsgzCktsBdqs) {
        this.tsgzCktsBdqs = tsgzCktsBdqs;
    }

    public String getTsgzFlgltj() {
        return tsgzFlgltj;
    }

    public void setTsgzFlgltj(String tsgzFlgltj) {
        this.tsgzFlgltj = tsgzFlgltj;
    }

    public String getTsgzQtYwblqktj() {
        return tsgzQtYwblqktj;
    }

    public void setTsgzQtYwblqktj(String tsgzQtYwblqktj) {
        this.tsgzQtYwblqktj = tsgzQtYwblqktj;
    }

    public String getTsgzQtBaxzzx() {
        return tsgzQtBaxzzx;
    }

    public void setTsgzQtBaxzzx(String tsgzQtBaxzzx) {
        this.tsgzQtBaxzzx = tsgzQtBaxzzx;
    }

    public String getTsgzQtBaxx() {
        return tsgzQtBaxx;
    }

    public void setTsgzQtBaxx(String tsgzQtBaxx) {
        this.tsgzQtBaxx = tsgzQtBaxx;
    }

    public Integer getTaskDelay() {
        return taskDelay;
    }

    public void setTaskDelay(Integer taskDelay) {
        this.taskDelay = taskDelay;
    }

    public String getCornClearTask() {
        return cornClearTask;
    }

    public void setCornClearTask(String cornClearTask) {
        this.cornClearTask = cornClearTask;
    }

    public String getCornTsgzCollectSlow() {
        return cornTsgzCollectSlow;
    }

    public void setCornTsgzCollectSlow(String cornTsgzCollectSlow) {
        this.cornTsgzCollectSlow = cornTsgzCollectSlow;
    }

    public String getCornTsgzCollectFast() {
        return cornTsgzCollectFast;
    }

    public void setCornTsgzCollectFast(String cornTsgzCollectFast) {
        this.cornTsgzCollectFast = cornTsgzCollectFast;
    }

    public String getCornClearFile() {
        return cornClearFile;
    }

    public void setCornClearFile(String cornClearFile) {
        this.cornClearFile = cornClearFile;
    }

    public Integer getClearFileDaysBefore() {
        return clearFileDaysBefore;
    }

    public void setClearFileDaysBefore(Integer clearFileDaysBefore) {
        this.clearFileDaysBefore = clearFileDaysBefore;
    }

    public String getShzsDownloadPath() {
        return shzsDownloadPath;
    }

    public void setShzsDownloadPath(String shzsDownloadPath) {
        this.shzsDownloadPath = shzsDownloadPath;
    }

    public Integer getShowSbnypcLine() {
        return showSbnypcLine;
    }

    public void setShowSbnypcLine(Integer showSbnypcLine) {
        this.showSbnypcLine = showSbnypcLine;
    }

    public Integer getDailyOverdule() {
        return dailyOverdule;
    }

    public void setDailyOverdule(Integer dailyOverdule) {
        this.dailyOverdule = dailyOverdule;
    }

    public String getSignUrl() {
        return signUrl;
    }

    public void setSignUrl(String signUrl) {
        this.signUrl = signUrl;
    }

    public Integer getSignUlx() {
        return signUlx;
    }

    public void setSignUlx(Integer signUlx) {
        this.signUlx = signUlx;
    }

    public Integer getSignUly() {
        return signUly;
    }

    public void setSignUly(Integer signUly) {
        this.signUly = signUly;
    }

    public Integer getSignPageIndex() {
        return signPageIndex;
    }

    public void setSignPageIndex(Integer signPageIndex) {
        this.signPageIndex = signPageIndex;
    }

    public String getSignOpen() {
        return signOpen;
    }

    public void setSignOpen(String signOpen) {
        this.signOpen = signOpen;
    }

    public Integer getMaxYwbsCollect() {
        return maxYwbsCollect;
    }

    public void setMaxYwbsCollect(Integer maxYwbsCollect) {
        this.maxYwbsCollect = maxYwbsCollect;
    }

    public BigDecimal getFobqd() {
        return fobqd;
    }

    public void setFobqd(BigDecimal fobqd) {
        this.fobqd = fobqd;
    }

    public Integer getDeadLineDays4Year() {
        return deadLineDays4Year;
    }

    public void setDeadLineDays4Year(Integer deadLineDays4Year) {
        this.deadLineDays4Year = deadLineDays4Year;
    }

    public Integer getRecordTriggerTqcsMax() {
        return recordTriggerTqcsMax;
    }

    public void setRecordTriggerTqcsMax(Integer recordTriggerTqcsMax) {
        this.recordTriggerTqcsMax = recordTriggerTqcsMax;
    }

    public String getFileViewMode() {
        return fileViewMode;
    }

    public void setFileViewMode(String fileViewMode) {
        this.fileViewMode = fileViewMode;
    }

    public String getFileViewOssUrl() {
        return fileViewOssUrl;
    }

    public void setFileViewOssUrl(String fileViewOssUrl) {
        this.fileViewOssUrl = fileViewOssUrl;
    }

    public Integer getMaxYwbsApprove() {
        return maxYwbsApprove;
    }

    public void setMaxYwbsApprove(Integer maxYwbsApprove) {
        this.maxYwbsApprove = maxYwbsApprove;
    }

    public Integer getMinSpaceProportion() {
        return minSpaceProportion;
    }

    public void setMinSpaceProportion(Integer minSpaceProportion) {
        this.minSpaceProportion = minSpaceProportion;
    }

    public Integer getMinSpace() {
        return minSpace;
    }

    public void setMinSpace(Integer minSpace) {
        this.minSpace = minSpace;
    }

    public Integer getClearSpaceProportion() {
        return clearSpaceProportion;
    }

    public void setClearSpaceProportion(Integer clearSpaceProportion) {
        this.clearSpaceProportion = clearSpaceProportion;
    }

    public Integer getClearSpace() {
        return clearSpace;
    }

    public void setClearSpace(Integer clearSpace) {
        this.clearSpace = clearSpace;
    }

    public String getUseNewDzbaVersionDate() {
        return useNewDzbaVersionDate;
    }

    public void setUseNewDzbaVersionDate(String useNewDzbaVersionDate) {
        this.useNewDzbaVersionDate = useNewDzbaVersionDate;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }

    public String getDbUserBjts() {
        return dbUserBjts;
    }

    public void setDbUserBjts(String dbUserBjts) {
        this.dbUserBjts = dbUserBjts;
    }

    public String getDbUserAdmin() {
        return dbUserAdmin;
    }

    public void setDbUserAdmin(String dbUserAdmin) {
        this.dbUserAdmin = dbUserAdmin;
    }

    public String getDealTimeForBarwAndSbchrw() {
        return dealTimeForBarwAndSbchrw;
    }

    public void setDealTimeForBarwAndSbchrw(String dealTimeForBarwAndSbchrw) {
        this.dealTimeForBarwAndSbchrw = dealTimeForBarwAndSbchrw;
    }

    public String getSbchrwStartForSchedule() {
        return sbchrwStartForSchedule;
    }

    public void setSbchrwStartForSchedule(String sbchrwStartForSchedule) {
        this.sbchrwStartForSchedule = sbchrwStartForSchedule;
    }

    public Integer getBarwAndSbchrwCompensateDays() {
        return barwAndSbchrwCompensateDays;
    }

    public void setBarwAndSbchrwCompensateDays(Integer barwAndSbchrwCompensateDays) {
        this.barwAndSbchrwCompensateDays = barwAndSbchrwCompensateDays;
    }

    public static String getSpecialNsrsbhSet() {
        return specialNsrsbhSet;
    }

    public static void setSpecialNsrsbhSet(String specialNsrsbhSet) {
        AppProperties.specialNsrsbhSet = specialNsrsbhSet;
    }

    public String getManagerUrl() {
        return managerUrl;
    }

    public void setManagerUrl(String managerUrl) {
        this.managerUrl = managerUrl;
    }

}
