package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.BaseIdDTO;
import com.tl.bjts.swgl.glfw.model.dto.GsTrainDTO;
import com.tl.bjts.swgl.glfw.model.dto.TrainListDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.vo.TrainApplyVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.QyqdmxVO;
import com.tl.bjts.swgl.glfw.service.ExportService;
import com.tl.bjts.swgl.glfw.service.TrainService;
import com.tl.common.ext.adapter.*;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.utils.CommonUtils;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-01-15
 * 描述：     培训发布控制器
 */
@RequestMapping("train")
@RestController
public class TraningController extends BaseController {

    private org.slf4j.Logger log = LoggerFactory.getLogger(this.getClass());

    private final String callback= "<script>top.tools.info(\"%s\");</script>";

    private String getJsCallback(String message){
        return String.format(callback,message);
    }

    @Autowired
    TrainService trainService;

    @Autowired
    ExportService exportExcelService;

    /*
      新增一条培训消息（安全助手推送时间暂时默认为一个月之内）
     */
    @PostMapping("add")
    public SimpleResult updateYjxx(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult<>();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(Date.class, new DateEmptyStringAdapter("yyyy-MM-dd HH:mm:ss"))
//                .registerTypeAdapter(Date.class, new DateEmptyStringAdapter("yyyy-MM-dd"))
                .registerTypeAdapter(Long.class, new LongEmptyStringAdapter())
                .registerTypeAdapter(Integer.class, new IntegerEmptyStringAdapter())
                .registerTypeAdapter(BigDecimal.class, new BigDecimalEmptyStringAdapter())
                .registerTypeAdapter(Short.class, new ShortEmptyStringAdapter()).create();
        GsTrainDTO dto = gson.fromJson(reqStr, GsTrainDTO.class);
        trainService.trainUpdate(dto);
        return rtn;
    }


    /**
     * 查询国税发布的培训消息
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/list")
    public SimpleResult trainList(HttpServletRequest request) throws Exception {
        SimpleResult<PageInfo> rtn = new SimpleResult();
        TrainListDTO dto = getAndCheckParam(request.getInputStream(), TrainListDTO.class);
        PageInfo pageInfo=dealPageInfo(trainService.trainList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 查询消息明细
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/mx")
    public SimpleResult trainMx(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult<>();
        BaseIdDTO dto = getAndCheckParam(request.getInputStream(), BaseIdDTO.class);
        TrainingVo vo = trainService.trainMx(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 查询消息报名人数
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/joinpeople")
    public SimpleResult trainJoin(HttpServletRequest request) throws Exception {
        SimpleResult<PageInfo> rtn = new SimpleResult();
        TrainListDTO dto = getAndCheckParam(request.getInputStream(), TrainListDTO.class);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(trainService.trainJoin(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 删除单个明细
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/del")
    public SimpleResult trainDel(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult<>();
        TrainListDTO dto = getParam(request.getInputStream(), TrainListDTO.class);
        trainService.trainDel(dto);
        return rtn;
    }

    @PostMapping("/joinpeople/excel")
    public void fztsqyqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="企业培训报名信息导出";
        String reqStr = data.replace("&quot;", "\"");
        TrainListDTO dto =getParam(reqStr, TrainListDTO.class);
        try {

            List<TrainApplyVo> list = proxy.transferDictCode2Name(trainService.trainJoin(dto));
            exportExcelService.exportExcel(filename,response, list,TrainApplyVo.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

}
