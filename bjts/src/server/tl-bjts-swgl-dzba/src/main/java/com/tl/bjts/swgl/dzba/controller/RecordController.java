package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.dto.record.RecordQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.SdhcQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.record.RecordQueryVO;
import com.tl.bjts.swgl.dzba.service.IRecordScheduleService;
import com.tl.bjts.swgl.dzba.service.IRecordService;
import com.tl.bjts.swgl.dzba.utils.DateUtilSelf;
import com.tl.common.ext.utils.BaseController;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

/**
 * @描述: 单证备案控制器
 * @作者: likun
 * @时间: 2021/3/8 16:06
 */
@RestController
@RequestMapping("record")
public class RecordController extends TLBaseController{
    @Autowired
    IRecordService recordService;
    private  final Logger logger = LoggerFactory.getLogger(ApplyController.class);

    @Autowired
    private IRecordScheduleService recordScheduleService;

    /**
     *       备案管理清单查询
     *      * @param request
     *      * @return
     *      * @throws Exception
     */
    @PostMapping("list")
    public SimpleResult queryRecordList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        RecordQueryDTO dto = getParam(request.getInputStream(), RecordQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<RecordQueryVO> retList = proxy.transferDictCode2Name(recordService.queryRecordList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 审单核查情况查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("sdhc/list")
    public SimpleResult querySdhcList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SdhcQueryDTO dto = getParam(request.getInputStream(), SdhcQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<ExamineBusinessProfile> retList = proxy.transferDictCode2Name(recordService.querySdhcList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     *  手工触发同步备案任务
     * @param start 开始时间  yyyyMMddHH
     * @param end 结束时间 yyyyMMddHH
     * @param request
     * @return
     * @throws Exception
     */
    @GetMapping("sync")
    public SimpleResult syncBarw(@RequestParam(value = "start") String start,
                                 @RequestParam(value = "end") String end,
                                 HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        if (StringUtils.isBlank(start) || StringUtils.isBlank(end)) {
            throw new BusinessException("请求参数错误");
        }
        try {
            Date startTime = DateUtils.parseDate(start, "yyyyMMddHH");
            Date entTime = DateUtils.parseDate(end, "yyyyMMddHH");
            if (startTime.after(entTime)) {
                throw new BusinessException("请求参数不合规");
            }
            boolean sameDayFlag = DateUtils.isSameDay(startTime, entTime);
            if (!sameDayFlag) {
                throw new BusinessException("请求起始和截止时间必须在同一天");
            }
            int count =recordScheduleService.generateBarwAndSbchrwCore(startTime, entTime, false);
            rtn.setData("本次共获取并处理" + count + "条数据");
        } catch (BusinessException e) {
            logger.error("手工同步备案任务失败：{}", e.getMsg());
            throw e;
        } catch (Exception e) {
            logger.error("手工同步备案任务失败：", e);
            throw new BusinessException("手工同步错误");
        }
        return rtn;
    }
}
