package com.tl.bjts.swgl.dzba.service.impl;

import cn.hutool.core.codec.Base64;
import com.google.gson.Gson;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.Enum.DzswjZnhdMethodEnum;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileUploadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.MqBaseDTO;
import com.tl.bjts.swgl.dzba.model.vo.dzswj.DzswjZnhdV2VO;
import com.tl.bjts.swgl.dzba.model.vo.file.inner.FileInfoVO;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @描述: 与便捷退税数据交互的实现类
 * @作者: likun
 * @时间: 2021/3/8 17:33
 */
@Service
public class InterchangeServiceImpl  implements InterchangeService{
    private  final Logger logger = LoggerFactory.getLogger(InterchangeServiceImpl.class);
    @Autowired
    ITaskService taskService;
    @Autowired
    IRecordService recordService;
    @Autowired
    IApplyService applyService;
    @Autowired
    private IInspectDailyService dailyService;
    @Autowired
    private IInspectYearService yearService;
    @Autowired
    private IInnerFileService innerFileService;
    @Autowired
    private IMsbaService msbaService;
    @Autowired
    private ITseYcService tseYcService;
    @Autowired
    private IApiService apiService;
    @Autowired
    private IOtherService otherService;
    @Autowired
    private ICkqyxxcjService ckqyxxcjService;
    @Autowired
    private IRcglService rcglService;

    /**
     *  外网主动推送的产生的任务：
     //task_type = 001 (资格申请提交)   根据rwhash 判断落地rwgl_external，同时转化请求参数格式为{mainid,tblname}表和生成edoc_apply表 ，返回taskid
     //task_type = 004 (单证备案目录报送) 根据rwhash 判断落地rwgl_external表，返回taskid
     //task_type = 007 (备案任务撤销)   根据rwhash 判断落地rwgl_external表，返回taskid
     //task_type = 006 (核查资料报送)   根据rwhash 判断落地rwgl_external表

     // 内网自动触发产生的任务(外网获取)
     //task_type=003 (获取单证备案任务)  根据nsrsbh和task_type=003，task_status=9,fetch_flag = 'N'查询 rwgl_external表的响应参数字段,如果有，则取出响应参数，然后组装成列表
     //               否则data为空，设置first_time,last_tme,req_count+1
     //task_type=005 (获取单证核查任务) 根据nsrsbh和task_type=005，task_status=9,fetch_flag = 'N'查询 rwgl_external表的响应参数字段,如果有，则取出响应参数，然后组装成列表
     //              否则data为空，设置first_time,last_tme,req_count+1

     获取任务处理结果
     * 1、资格申请     实时从资格申请表获取数据，如果审核状态不是"审核"，则写入响应参数。
       2、获取单证备案任务     用于关闭该任务，下次根据nsrsbh获取任务，过滤掉已经关闭的任务。
       3、获取单证核查任务     用于关闭该任务，下次根据nsrsbh获取任务，过滤掉已经关闭的任务。
       4、单证备案目录报送     用于确认报送是否成功，当data为空，表示还在报送中，当data不为空，表示报送成功。
       5、备案任务撤档         用于确认撤档是否成功，当data为空，表示还在撤档中，当data不为空，表示撤档成功。
       6、获取退回的核查任务     用于关闭该任务，下次根据nsrsbh获取任务，过滤掉已经关闭的任务。
       7、获取申报撤回的任务     用于关闭该任务，下次根据nsrsbh获取任务，过滤掉已经关闭的任务。
     * @param dto BjtsBaseDTO
     * @return Object
     */
    public Object dataInterchange(BjtsBaseDTO dto) {
        //业务id
        String bizid = dto.getBizid();
        //纳税人识别号
        String nsrsbh = dto.getNsrsbh();
        //请求报文
        String content = dto.getContent();
        //流水号
        String transno = dto.getTransno();

//        logger.info("数据交互请求-transno={}-bizid={}-nsrsbh={}-request={}",transno,bizid,nsrsbh,content);

        Object returnObj = "";
        switch (bizid){
            //外网主动推送的产生的任务
            case TlConstUtil.APPLY_COMMIT: //资格申请提交
            case TlConstUtil.RECORD_SUBMIT: //单证备案目录报送
            case TlConstUtil.TASK_RECORD_SYNC: //同步历史单证备案任务
            case TlConstUtil.RECORD_WITHDRAW: //备案任务的撤销
            case TlConstUtil.INSPECT_SUBMIT: //核查资料报送
            case TlConstUtil.INSPECT_YEAR_RECEIPT: //年度单证核查上传回证
                returnObj = taskService.taskPush(bizid,nsrsbh,content);
                break;
            //内网自动触发产生的任务(外网获取)
            case TlConstUtil.TASK_RECORD: //获取单证备案任务
            case TlConstUtil.TASK_INSPECT: //获取单证核查任务
            case TlConstUtil.INSPECT_BACK: //获取核查退回的任务
            case TlConstUtil.INSPECT_WITHDRAW: //获取核查撤回的任务
            case TlConstUtil.DECLARATION_WITHDRAW: //获取申报撤回的任务
                // 以下为单证备案2.0
            case TlConstUtil.TASK_INSPECT_DAILY: //获取日常审单核查任务
            case TlConstUtil.INSPECT_DAILY_BACK: //获取日常审单核查退回的任务
            case TlConstUtil.INSPECT_DAILY_WITHDRAW: //获取日常审单核查作废的任务
            case TlConstUtil.TASK_INSPECT_YEAR: //获取年度单证核查任务
            case TlConstUtil.INSPECT_YEAR_BACK: //获取年度单证核查退回的任务
            case TlConstUtil.INSPECT_YEAR_WITHDRAW: //获取年度单证核查作废的任务
            case TlConstUtil.INSPECT_YEAR_ISSUE: //获取年度单证核查任务发放结果
                returnObj = taskService.taskTake(bizid,nsrsbh,content);
                break;
            // 获取任务处理结果
            case TlConstUtil.TASK_RESULT:
                returnObj = taskService.taskResult(bizid,content);
                break;
            // 获取企业信息(计算方式、管理类别)
            case TlConstUtil.NSRXX_GET:
                returnObj = taskService.getNsrxx(content);
                break;
            // 单证备案目录剔除
            case TlConstUtil.RECORD_ELIMINATE:
                returnObj = recordService.recordEliminate(content);
                break;
            // 探测获取同步任务
            case TlConstUtil.DZBA_SYNC_PROB:
                returnObj = taskService.taskSyncProb(content);
                break;
            // 更新单证备案登记表信息（联系人信息）
            case TlConstUtil.DZBA_APPLY_UPDATE:
                applyService.updateEdocApplyLxr(nsrsbh, content);
                break;
            // 电子税务局特色应用-获取用户信息
            case TlConsUtilV3.USER_GET:
                returnObj = taskService.getUser(nsrsbh, content);
                break;
            // 电子税务局特色应用-提交单证申请
            case TlConsUtilV3.DZBA_APPLY_COMMIT:
                returnObj = applyService.saveEdocApply(content);
                break;
            // 电子税务局特色应用-查询单证备案任务列表
            case TlConsUtilV3.DZBA_RECORD_LIST:
                returnObj = recordService.queryRecordTaskListForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-下载备案任务
            case TlConsUtilV3.DZBA_RECORD_DOWNLOAD:
                returnObj = recordService.downloadRecordTaskForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-更新备案任务状态
            case TlConsUtilV3.DZBA_RECORD_BAZT_UPDATE:
                returnObj = recordService.updateRecordTaskBaztForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-查询日常审单核查任务列表
            case TlConsUtilV3.DZBA_DAILR_LIST:
                returnObj = dailyService.queryDailyTaskListForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-查询年度专项核查项目列表
            case TlConsUtilV3.DZBA_YEAR_PROJECT_LIST:
                returnObj = yearService.queryYearProjectListForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-查询年度专项核查业务列表
            case TlConsUtilV3.DZBA_YEAR_BUSINESS_LIST:
                returnObj = yearService.queryYearBusinessListForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-查看税务事项通知书
            case TlConsUtilV3.DZBA_PROJECT_FILE:
                returnObj = yearService.getProjectFile(nsrsbh, content);
                break;
            // 电子税务局特色应用-查看备案目录信息
            case TlConsUtilV3.DZBA_CATALOG_VIEW:
                returnObj = recordService.viewCatalogForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-上传文件（生成备案目录信息）
            case TlConsUtilV3.FILE_UPLOAD_CATALOG:
                returnObj = recordService.uploadFileOfCatalogForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-删除文件（删除备案目录信息）
            case TlConsUtilV3.FILE_DELETE_CATALOG:
                 recordService.deleteFileOfCatalogForTsgl(nsrsbh, content);
                break;
            // 电子税务局特色应用-核查任务报送
            case TlConsUtilV3.DZBA_INSPECT_COMMIT:
                 recordService.commitInspectForTsgl(nsrsbh, content);
                break;
            case BizConst.FILE_UPLOAD:
            case BizConst.DZBA_MESSAGE_UPLOAD:
                // 文件上传
                returnObj = innerFileService.uploadFile(nsrsbh,content,transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.FILE_DELETE:
                // 文件删除
                innerFileService.deleteFile(nsrsbh,content,transno);
                break;
            case BizConst.FILE_DOWNLOAD:
            case BizConst.DZBA_MESSAGE_DOWNLOAD:
                // 文件下载
                returnObj = innerFileService.downloadFile(nsrsbh,content,transno);
                return returnObj;
            case BizConst.FILE_UPDATE:
            case BizConst.DZBA_MESSAGE_UPDATE:
                // 文件变更
                innerFileService.updateFile(nsrsbh,content,transno);
                break;
            case BizConst.FILE_DELETE_BYID:
            case BizConst.DZBA_MESSAGE_DELETE:
                //文件删除
                innerFileService.deleteFileById(nsrsbh,content,transno);
                break;
            case BizConst.MSBA_SYNC_RESULT:
                // 免税备案-同步备案结果
                returnObj = msbaService.getMsbaResult(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.MSBA_DATA_PUSH:
                // 免税备案-推送免税备案数据
                msbaService.pushMsbaData(nsrsbh, content, transno);
                break;
            case BizConst.TSEYC_SAVE:
                // 保存退税额预测上报信息
                tseYcService.saveTseYc(nsrsbh, content, transno);
                break;
            case BizConst.TSEYC_SBTSE_GET:
                // 获取申报退税额
                returnObj = tseYcService.querySbTse(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.API_SYNC_STSXX:
                // 获取实际退税信息
                dto.setBase64Data(apiService.getSjtsxx(nsrsbh, content, transno));
                // api服务中是通过MqBaseDTO对象接收
                returnObj = dto;
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.API_SYNC_XHXX:
                // 获取下户信息
                dto.setBase64Data(apiService.getXhxx(nsrsbh, content, transno));
                // api服务中是通过MqBaseDTO对象接收
                returnObj = dto;
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.GS_HLV_GET:
                // 获取税务端汇率
                returnObj = otherService.getGsHbzlHlv(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.CKQYXXCJ_SUBMIT:
                // 出口企业信息采集-报送
                ckqyxxcjService.submitCkqyxxcj(nsrsbh, content, transno);
                break;
            case BizConst.RCGL_CQWSB_QUERY:
                //长期未申报数据查询
                returnObj = rcglService.queryCqwsbDataList(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.RCGL_CQWSB_SUBMIT:
                //长期未申报企业提交数据
                returnObj = rcglService.submitCqwsbData(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.RCGL_CQWSB_YSBCHECK:
                //校验长期未申报是否已申报状态
                rcglService.checkCqwsbYsbStatus(nsrsbh, content, transno);
                break;
            case BizConst.RCGL_CQWSB_FJFILE:
                // 附件查询
                returnObj = rcglService.queryFjFleList(nsrsbh, content, transno);
                returnObj = GsonUtils.getDateFormatGson("yyyy-MM-dd HH:mm:ss").toJson(returnObj);
                break;
            case BizConst.FJSB_QUERY_TASK:
                //查询需附件上传的任务
                returnObj = rcglService.queryFjsbQueryTask(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.RCGL_CQWSB_CX_CKFPRQ:
                //征税场景获取出口发票日期
                returnObj = rcglService.queryCkfprq(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.RCGL_CQWSB_CX_JXFPXX:
                //免税场景获取进项发票信息
                returnObj = rcglService.queryJxfpxx(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.ADJUST_SBXX_FILE:
                // 调整申报信息汇总和文件信息表
                otherService.adjustSbxxHzAndDocFileinfo(nsrsbh, content, transno);
                break;
            case BizConst.BJTS_MQ_SYNCFILE_BIZID:
                // 同步文件
                returnObj = otherService.syncFile(dto);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.BIZ_CQWSB_SUMARY:
                //查询摘要信息
                returnObj = rcglService.queryCqwsbSumary(nsrsbh, content, transno);
                returnObj = GsonUtils.getDefaultGson().toJson(returnObj);
                break;
            case BizConst.HEARHEAT_CHECK:
                //心跳检测
                returnObj = GsonUtils.getDefaultGson().toJson(TlDateUtils.format(new Date(), DateUtilSelf.FULL));
                break;
            case BizConst.BJTS_CXFW:
                returnObj = rcglService.rpcRequestCxfw(dto);
                break;
            default:
                throw new BusinessException(TlConstUtil.INVALID_BIZID);
        }
//        if(printLog4Interchange(bizid)){
//            logger.info("数据交互请求响应-transno={}-bizid={}-nsrsbh={}-response={}",transno,bizid,nsrsbh, GsonUtils.getDefaultGson().toJson(returnObj));
//        }
        return returnObj;
    }


    /**
     * 电子税务局征纳互动V2-数据交互
     * <p>
     * 该方法是征纳互动V2版本的数据交互核心入口，负责将外部电子税务局请求转换为内部统一业务处理流程。
     * 主要处理流程如下：
     * </p>
     * <ol>
     *     <li>method→bizid映射：通过 {@link TlConsUtilV3#getBizIdByMethod(String)} 将外部method映射为内部bizid，
     *     支持的映射关系包括：
     *         <ul>
     *             <li>dzba.nsrxx.get → user.get（获取备案单证用户信息）</li>
     *             <li>dzba.apply.commit → tsgl.dzba.apply.commit（提交单证申请）</li>
     *             <li>dzba.record.list → dzba.record.list（查询备案任务列表）</li>
     *             <li>dzba.record.bazt.update → dzba.record.bazt.update（更新备案任务状态）</li>
     *             <li>dzba.record.download → dzba.record.download（下载备案任务）</li>
     *             <li>dzba.daily.list → dzba.daily.list（查询日常审单核查任务列表）</li>
     *             <li>dzba.catalog.view → dzba.catalog.view（查看备案目录信息）</li>
     *             <li>dzba.file.upload → file.upload（上传文件）</li>
     *             <li>dzba.file.delete → file.delete.catalog（删除文件）</li>
     *             <li>dzba.inspect.commit → dzba.inspect.commit（核查任务报送）</li>
     *             <li>dzba.year.project.list → dzba.year.project.list（查询年度核查项目列表）</li>
     *             <li>dzba.year.business.list → dzba.year.business.list（查询年度核查业务列表）</li>
     *             <li>dzba.project.file → dzba.project.file（查看税务事项通知书）</li>
     *         </ul>
     *     </li>
     *     <li>易税云请求识别：当bizid为文件上传类型时，解析dataJson中的edocName（文件名），
     *         若文件名符合"nsrsbh#bizid#flag#transno"格式且flag为"1"，则判定为易税云发起的请求，
     *         此时从文件名中提取真实的bizid和transno，并从message字段中解码获取真正的业务报文</li>
     *     <li>构建 {@link BjtsBaseDTO} 并调用通用数据交互方法 {@link #dataInterchange(BjtsBaseDTO)} 处理具体业务</li>
     *     <li>后置处理：通过 {@link #postProcessResult(String, Object, boolean)} 根据bizid和请求来源
     *     对结果进行差异化封装（如文件上传场景提取edocId）</li>
     *     <li>结果编码：对处理结果进行Base64编码后返回，但"查看税务事项通知书"场景的结果已是Base64编码，无需再次编码</li>
     * </ol>
     *
     * @param nsrsbh   纳税人识别号，标识请求所属的纳税人
     * @param method   外部接口方法名（如"dzba.nsrxx.get"、"dzba.file.upload"等），
     *                 通过 {@link -TlConsUtilV3#METHOD_BIZID_MAP} 映射为内部bizid
     * @param dataJson 业务报文（JSON格式），文件上传场景下为 {@link com.tl.bjts.swgl.dzba.model.dto.file.inner.FileUploadDTO}
     *                 的JSON序列化内容，其他场景为具体业务对应的JSON报文
     * @param transnoZnhd  征纳互动流水号，用于请求链路追踪
     * @return DzswjZnhdV2VO 响应对象，包含：
     *         - code: 响应码（默认值为成功码）
     *         - msg: 响应消息（默认值为成功消息）
     *         - data: Base64编码的业务响应报文；若resultStr为空则data不设置；
     *           特殊场景：查看税务事项通知书（bizid=dzba.project.file）时data为原始字符串（已是Base64编码）
     * @throws BusinessException 当method不在支持的映射关系中时，抛出"不支持的method"异常
     */
    @Override
    public DzswjZnhdV2VO dataInterchangeDzswj(String nsrsbh, String method, String dataJson, String transnoZnhd) {
        /**
         * 【method→bizid映射】
         * 将外部电子税务局传入的method（如"dzba.nsrxx.get"）通过静态映射表转换为内部统一的bizid，
         * 若method不在映射表中则直接拒绝请求
         */
        String bizid = TlConsUtilV3.getBizIdByMethod(method);
        if (StringUtils.isEmpty(bizid)) {
            throw new BusinessException("不支持的method：" + method);
        }

        /**
         * 【请求日志记录】
         * 文件上传场景（dzba.file.upload）的报文中包含Base64文件流，数据量较大，
         * 因此跳过详细参数打印以避免日志膨胀，仅打印基础请求标识信息
         */
        logger.info("transnoZnhd：{}，[nsrsbh：{}，method：{}]征纳互动【==========START==========】", transnoZnhd, nsrsbh, method);


        /**
         * 【易税云请求识别与报文解析】
         * 当初始bizid为文件上传类型（file.upload）时，尝试从dataJson中解析FileUploadDTO，
         * 通过edocName（文件名）的格式判断请求来源：
         * - 文件名格式为"nsrsbh#bizid#flag#transno"且flag="1"时，判定为易税云发起的请求
         * - 此时需从文件名中提取真实的bizid和transno覆盖原值，
         *   并从FileUploadDTO.message字段（Base64编码）中解码获取真正的业务报文
         * - ysyFlag标记为true，后续postProcessResult将跳过二次封装直接返回原始结果
         */
        boolean ysyFlag = false;
        // 易税云流水号
        String transno = "";
        if (Objects.equals(BizConst.FILE_UPLOAD, bizid)) {
            /**
             * 解析FileUploadDTO，JSON格式异常时记录错误日志并抛出业务异常
             */
            FileUploadDTO fileUploadDto;
            try {
                fileUploadDto = GsonUtils.getDefaultGson().fromJson(dataJson, FileUploadDTO.class);
            } catch (Exception e) {
                logger.error("transnoZnhd：{}，transno：{}，征纳互动-业务报文JSON解析失败，dataJson：{}，错误信息：", transnoZnhd, transno,  dataJson, e);
                throw new BusinessException("业务报文JSON格式错误");
            }
            if (fileUploadDto != null && org.apache.commons.lang3.StringUtils.isNotBlank(fileUploadDto.getEdocName())) {
                /**
                 * 按"#"分割文件名，校验是否符合易税云固定格式：nsrsbh#bizid#flag#transno
                 */
                String[] fileNameArr = fileUploadDto.getEdocName().split("#");

                if (fileNameArr.length == 4) {
                    bizid = fileNameArr[1];
                    String flag = fileNameArr[2];
                    transno = fileNameArr[3];

                    /**
                     * 校验文件标识flag必须为"1"（FLAG_YES），标识非"1"则为非法请求
                     */
                    if (!Objects.equals(TlConstUtil.FLAG_YES, flag)) {
                        logger.error("transnoZnhd：{}，transno：{}，征纳互动错误，响应结果：{}", transnoZnhd, transno, "flag错误");
                        throw new BusinessException(ResultCode.DZSWJ_ZNHD_UPLOAD_FLAG_ERROR);
                    }

                    /**
                     * 校验请求Header中的纳税人识别号与文件名中携带的nsrsbh是否一致，防止越权操作
                     */
                    if (!Objects.equals(nsrsbh, fileNameArr[0])) {
                        logger.error("transnoZnhd：{}，transno：{}，征纳互动错误，响应结果：{}", transnoZnhd, transno, "nsrsbh不一致");
                        throw new BusinessException(ResultCode.DZSWJ_ZNHD_UPLOAD_NSRSBH_ERROR);
                    }

                    ysyFlag = true;
                    /**
                     * 从FileUploadDTO.message中解码获取真正的业务报文（Base64→原始JSON字符串）
                     */
                    if (org.apache.commons.lang3.StringUtils.isNotBlank(fileUploadDto.getMessage())) {
                        dataJson = Base64.decodeStr(fileUploadDto.getMessage());
                    }
                    // 根据业务ID区分处理逻辑：文件上传类直接传递JSON，其他业务需提取MqBaseDTO中的content
                    if (!Objects.equals(BizConst.FILE_UPLOAD, bizid) && !Objects.equals(BizConst.DZBA_MESSAGE_UPLOAD, bizid)) {
                        MqBaseDTO mqBaseDto = GsonUtils.getDefaultGson().fromJson(dataJson, MqBaseDTO.class);
                        if (mqBaseDto == null) {
                            throw new BusinessException(ResultCode.DZSWJ_ZNHD_UPLOAD_DATA_ERROR);
                        }
                        dataJson = mqBaseDto.getContent();
                    }
                    /**
                     * 易税云场景下，文件上传类（file.upload/dzba.message.upload）的报文为文件流数据，不打印；
                     * 其他业务类型打印解码后的业务报文
                     */
                    if (!Objects.equals(BizConst.FILE_UPLOAD, bizid) && !Objects.equals(BizConst.DZBA_MESSAGE_UPLOAD, bizid)) {
                        logger.info("transnoZnhd：{}，transno：{}，征纳互动（易税云），bizid：{}，请求报文：{}", transnoZnhd, transno, bizid, dataJson);
                    }
                }
            }
        }

        if (!Objects.equals(DzswjZnhdMethodEnum.DZBA_FILE_UPLOAD.getMethod(), method) && !ysyFlag) {
            logger.info("transnoZnhd：{}，征纳互动（电子税务局），bizid：{}，请求报文:{}", transnoZnhd, bizid, dataJson);
        }

        /**
         * 【构建通用业务DTO】
         * 将nsrsbh、bizid、transno、dataJson统一封装为BjtsBaseDTO，
         * 复用dataInterchange方法的通用业务处理逻辑
         */
        BjtsBaseDTO bjtsDto = new BjtsBaseDTO();
        bjtsDto.setNsrsbh(nsrsbh);
        bjtsDto.setBizid(bizid);
        bjtsDto.setTransno(transno);
        bjtsDto.setContent(dataJson);

        /**
         * 【调用通用数据交互服务 & 后置处理】
         * dataInterchange根据bizid路由到具体的业务处理逻辑，返回Object类型的结果；
         * postProcessResult根据bizid和ysyFlag对结果进行差异化封装：
         * - 易税云请求（ysyFlag=true）直接返回原始结果字符串
         * - 非易税云的文件上传请求，从FileInfoVO中提取bizKey构造{edocId: xxx}的嵌套JSON
         * - 其他bizid直接返回原始结果字符串
         */
        Object result = dataInterchange(bjtsDto);
        String resultStr = postProcessResult(bizid, result, ysyFlag);

        /**
         * 【响应日志记录】
         * 与请求日志策略一致，文件下载类场景的响应数据可能包含大量文件内容，仅打印摘要信息
         */
        if (!Objects.equals(BizConst.FILE_DOWNLOAD, bizid) && !Objects.equals(BizConst.DZBA_MESSAGE_DOWNLOAD, bizid)) {
            logger.info("transnoZnhd：{}，transno：{}，征纳互动（{}），响应报文：{}", transnoZnhd, transno, ysyFlag ? "易税云" : "电子税务局", org.apache.commons.lang3.StringUtils.isNotBlank(resultStr) ? resultStr : "无数据");
        } else {
            logger.info("transnoZnhd：{}，transno：{}，征纳互动（{}），响应报文：[文件数据已省略]", transnoZnhd, transno, ysyFlag ? "易税云" : "电子税务局");
        }

        /**
         * 【结果编码与返回】
         * 默认对resultStr进行Base64编码后设置到响应对象的data字段；
         * 特殊场景：查看税务事项通知书（bizid=dzba.project.file）的结果本身已是Base64编码，直接设置无需再次编码
         */
        DzswjZnhdV2VO returnObj = new DzswjZnhdV2VO();
        if (org.apache.commons.lang3.StringUtils.isNotBlank(resultStr)) {
            if (Objects.equals(TlConsUtilV3.DZBA_PROJECT_FILE, bizid)) {
                returnObj.setData(resultStr);
            } else {
                returnObj.setData(Base64.encode(resultStr));
            }
        }
        logger.info("transnoZnhd：{}，[nsrsbh：{}，method：{}]征纳互动【==========END==========】", transnoZnhd, nsrsbh, method);
        return returnObj;
    }

    /**
     * 对业务处理结果进行后置处理，根据不同bizid构造不同的响应数据结构
     * <p>
     * 默认返回原始结果字符串，由调用方统一进行Base64编码；
     * 特定bizid需要包装为嵌套JSON对象后返回。
     * </p>
     * <p>支持的特定bizid：</p>
     * <ul>
     *     <li>{@link BizConst#FILE_UPLOAD} - 上传文件，解析FileInfoVO提取bizKey作为edocId</li>
     * </ul>
     *
     * @param bizid  业务id，用于决定响应数据的封装方式
     * @param result 业务处理结果，非null时转换为字符串后进行封装
     * @return 处理后的结果字符串（原始字符串或嵌套JSON字符串）；result为null时返回null
     */
    private String postProcessResult(String bizid, Object result, boolean ysyFlag) {
        if (result == null) {
            return null;
        }
        String resultStr = String.valueOf(result);
        if (ysyFlag) {
            return resultStr;
        }
        // 上传文件：从FileInfoVO中解析bizKey作为edocId，解析失败则返回原始字符串
        if (bizid.equals(BizConst.FILE_UPLOAD)) {
            Map<String, Object> dataMap = new HashMap<>();
            Object edocIdValue = null;
            try {
                Gson gson = GsonUtils.getDefaultGson();
                FileInfoVO fileInfoVo = gson.fromJson(resultStr, FileInfoVO.class);
                if (fileInfoVo != null && fileInfoVo.getBizKey() != null) {
                    edocIdValue = fileInfoVo.getBizKey();
                }
            } catch (Exception e) {
                logger.warn("FILE_UPLOAD后置处理-解析FileInfoVO失败，使用原始值，resultStr：{}", resultStr, e);
            }
            // 解析成功则返回嵌套JSON，解析失败则兜底返回原始字符串
            if (edocIdValue != null) {
                dataMap.put("edocId", edocIdValue);
                return GsonUtils.getDefaultGson().toJson(dataMap);
            } else {
                return resultStr;
            }
            // 后续其他分支在此追加
        }
        return resultStr;
    }

    /**
     * 是否打印数据交互的日志
     * 获取单证核查任务包含通知书不需要打印日志
     * @param bizid 业务id
     * @return  true：打印  false:不打印
     */
    public Boolean printLog4Interchange(String bizid){
        if(StringUtils.isEmpty(bizid)){
            return false;
        }
        return !TlConstUtil.TASK_INSPECT.equals(bizid);
    }
}
