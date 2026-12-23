package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataDTO;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.*;
import com.tl.bjts.swgl.glfw.service.ZbDataService;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.GsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * 出口企业指标统计结果查询
 */
@RestController
@RequestMapping("/zbdata")
public class ZbDataController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Resource
    private ZbDataService zbDataService;

    /**
     * 查询出口企业指标统计报告期主线表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/result/list")
    public SimpleResult resultList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);
        logger.info("调用查询出口企业指标统计报告期主线表接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        List<ZbDataResultListVO> list = zbDataService.getResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询报告期与基期的基础信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/qyxx")
    public SimpleResult qyxx(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataDTO dto = getAndCheckParam(request.getInputStream(),ZbDataDTO.class);
        logger.info("调用查询报告期与基期的基础信息接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        checkIfExistBgqId(dto.getBgqId());
        List<ZbDataVO> list = zbDataService.getQyxx(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询报告期与基期的指标数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zbxx")
    public SimpleResult zbxx(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);
        logger.info("调用查询报告期与基期的指标数据接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        checkIfExistBgqId(dto.getBgqId());
        List<ZbDataZbxxVO> list = zbDataService.getZbxx(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询报告期与基期的年度单项数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zbu4year")
    public SimpleResult zbu4year(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataDTO dto = getAndCheckParam(request.getInputStream(),ZbDataDTO.class);
        logger.info("调用查询报告期与基期的年度单项数据接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        checkIfExistBgqId(dto.getBgqId());
        List<ZbDataVO> list = zbDataService.getZbu4year(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询出口企业报告期的出口国别
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/ckgb")
    public SimpleResult ckgb(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);
        logger.info("调用查询出口企业报告期的出口国别接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        checkIfExistBgqId(dto.getBgqId());
        List<ZbDataCkgbVO> list = zbDataService.getCkgb(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询出口企业报告期的出口商品
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/cksp")
    public SimpleResult cksp(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);
        logger.info("调用查询出口企业报告期的出口商品接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        checkIfExistBgqId(dto.getBgqId());
        List<ZbDataCkspVO> list = zbDataService.getCksp(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }



    /**
     * 查询出口口岸统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/ckka")
    public SimpleResult ckkaList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataCkkaVo> list = zbDataService.getCkkaResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 查询退税商品统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/tssp")
    public SimpleResult tsspList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataTsspVo> list = zbDataService.getTsspResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }



    /**
     * 查询按退税供货统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/tsghf")
    public SimpleResult tsghfList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataTsghVO> list = zbDataService.getTsghResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 查询按底账商品统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zbudzsp")
    public SimpleResult zbudzspList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataDzspVO> list = zbDataService.getDzspResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 查询按底账商品统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zbudzxf")
    public SimpleResult zbudzxfList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataDzxfVO> list = zbDataService.getDzxfResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 查询按底账商品统计数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zbudzgf")
    public SimpleResult zbudzgfList(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        ZbDataResultListDTO dto = getAndCheckParam(request.getInputStream(),ZbDataResultListDTO.class);

        checkIfExistBgqId(dto.getBgqId());

        List<ZbDataDzgfVO> list = zbDataService.getDzgfResultList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 判断当前登录的税务机关是否有权限查询该报告期数据
     * @param bgqid
     */
    private void checkIfExistBgqId(String bgqid){

        BigDecimal djxh = zbDataService.queryDjxhByBgqid(new BigDecimal(bgqid));

        if(djxh==null){
            throw new  BusinessException(ResultCode.PERMISSION_DENIED);
        }

    }


}
