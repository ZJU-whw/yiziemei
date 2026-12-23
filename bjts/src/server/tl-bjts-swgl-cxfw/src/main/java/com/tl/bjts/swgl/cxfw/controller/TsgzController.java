package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.NkglSqQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.NkglSzQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.tsgz.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectDInfo;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.NkglSqQueryVO;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.NkglSzQueryVO;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.*;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.NkglService;
import com.tl.bjts.swgl.cxfw.service.TsgzService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static com.tl.bjts.swgl.cxfw.model.ResultCode.AUTH_ERROR;
import static com.tl.bjts.swgl.cxfw.utils.TlConst.MORE_FLAG;
import static com.tl.bjts.swgl.cxfw.utils.TlConst.YWLX_KJDS8;

/**
 * @Author whg
 * @create 2023/6/7 18:19
 * @description：
 */
@RequestMapping("/tsgz")
@RestController
public class TsgzController extends TLBaseController{

    private final String callback= "<script>top.tools.info(\"%s\");</script>";

    private static final Logger logger = LoggerFactory.getLogger(TsgzController.class);

    private String getJsCallback(String message){
        return String.format(callback,message);
    }

    @Autowired
    private TsgzService tsgzService;

    @Autowired
    private ExportService exportService;

    @Resource
    private CommonService commonService;

    @Autowired
    private AppProperties appProperties;

    @Autowired
    private NkglService nkglService;

    /**
     * 查询首页-出口退（免）税情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstA")
    public SimpleResult firstA(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        List<TsgzFirstAVO> list = tsgzService.firstA(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询首页-绩效管理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstB")
    public SimpleResult firstB(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        TsgzFirstBVO vo = tsgzService.firstB(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询首页-地图
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstC")
    public SimpleResult firstC(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        TsgzFirstCVO vo = tsgzService.firstC(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询首页-风险管理信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstD")
    public SimpleResult firstD(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        CollectDInfo vo = tsgzService.firstD(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询首页-内控管理信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstE")
    public SimpleResult firstE(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        if (StringUtils.isEmpty(dto.getDataDate())){
            dto.setDataDate(LocalDate.now().getYear() + "");
        }
        List<TsgzFirstEVO> list = tsgzService.firstE(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询首页-一号开放工程
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/firstF")
    public SimpleResult firstF(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        List<TsgzFirstFVO> list = tsgzService.firstF(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询子屏-出口退（免）税情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondA")
    public SimpleResult secondA(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        TsgzSecondAVo vo = tsgzService.secondA(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 子屏-内控管理明细信息-导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondAMx/pm/export")
    public void secATssbPmExport(String data, HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = "" + System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TsgzDTO dto =getParam(reqStr, TsgzDTO.class);
        if (StringUtils.isEmpty(dto.getDataDate())){
            dto.setDataDate(LocalDate.now().getYear() + "");
        }
        try{
            if (dto.getDclx().equals(TlConst.TSJSFSDM_SC)){
                List<TaxRefundRankVO> list = tsgzService.queryTaxRefundRankSc(commonService.getQxdm());
                exportService.exportExcel(filename,response, list,TaxRefundRankVO.class,null);
            }else if (dto.getDclx().equals(TlConst.TSJSFSDM_WM)){
                List<TaxRefundRankVO> list = tsgzService.queryTaxRefundRankWm(commonService.getQxdm());
                exportService.exportExcel(filename,response, list,TaxRefundRankVO.class,null);
            }else {
                List<TsgzSecAQyckSbVO> list = tsgzService.queryQyckSbList(commonService.getQxdm(), RowBounds.NO_ROW_LIMIT);
                exportService.exportExcel(filename,response, list, TsgzSecAQyckSbVO.class,null);
            }
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 按经济体查询分国别出口情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondAGb")
    public SimpleResult secondAGb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecAGbDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecAGbDTO.class);
        checkPerm(dto.getSwjgDm());
        List<TsgzSecAGb> list = tsgzService.secondAGb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询子屏-绩效管理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondB")
    public SimpleResult secondB(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        TsgzSecondBVO vo = tsgzService.secondB(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询子屏-风险管理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondD")
    public SimpleResult secondD(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        CollectChDInfo vo = tsgzService.secondD(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询子屏-内控管理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondE")
    public SimpleResult secondE(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzDTO dto = getAndCheckParam(request.getInputStream(),TsgzDTO.class);
        checkPerm(dto.getSwjgDm());
        if (StringUtils.isEmpty(dto.getDataDate())){
            dto.setDataDate(LocalDate.now().getYear() + "");
        }
        TsgzSecEListVO vo = tsgzService.secondE(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询内控风险点树结构信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondETree")
    public SimpleResult secondETree(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecondETreeDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecondETreeDTO.class);
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        dto.setSwjgDm(swjgDm);
        TsgzSecETreeVO vo = tsgzService.secondETree(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询内控风险处理明细信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondEClMx")
    public SimpleResult secondEClMx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecEClMxDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecEClMxDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        List<TsgzSecEClMxVO> list = tsgzService.secondEClMx(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询内控风险处理明细信息-导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondEClMx/export")
    public void secondEClMxExport(String data, HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = "内控风险处理" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        TsgzSecEClMxDTO dto =getAndCheckParam(reqStr, TsgzSecEClMxDTO.class);
        try{
            dto.setPageNo(1);
            dto.setPageSize(appProperties.getExportDataSize().intValue());
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            List<TsgzSecEClMxVO> list = tsgzService.secondEClMx(dto);
            exportService.exportExcel(filename,response, list, TsgzSecEClMxVO.class,null);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 查询内控风险处理单条明细信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondEClMx/single")
    public SimpleResult singleMx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecESingleMxDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecESingleMxDTO.class);
        TsgzSecESingleMxVO vo = tsgzService.singleMx(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 保存内控风险处理结果
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondE/saveResult")
    public SimpleResult saveResult(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecESaveResultDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecESaveResultDTO.class);
        tsgzService.saveResult(dto);
        return result;
    }

    /**
     * 查询子屏-内控管理明细信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondEMx")
    public SimpleResult secondEMx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecEMxDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecEMxDTO.class);
        if (StringUtils.isEmpty(dto.getDataDate())){
            dto.setDataDate(LocalDate.now().getYear() + "");
        }
        List<TsgzSecEMxVO> list = tsgzService.secondEMx(dto);
        result.setData(list);
        return result;
    }

    /**
     * 子屏-内控管理明细信息-导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondEMx/export")
    public void secEMxExport(String data, HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = "" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        TsgzSecEMxDTO dto =getAndCheckParam(reqStr, TsgzSecEMxDTO.class);
        if (StringUtils.isEmpty(dto.getDataDate())){
            dto.setDataDate(LocalDate.now().getYear() + "");
        }
        try{
            if (dto.getNklx().equals("1")){
                NkglSqQueryDTO sqDto = new NkglSqQueryDTO();
                sqDto.setSwjgDm(dto.getSwjgDm());
                sqDto.setZbbh(dto.getNkzbbh());
                sqDto.setQxzt(dto.getNkclzt());
                sqDto.setDataDate(dto.getDataDate());
                sqDto.setPageNo(1);
                sqDto.setPageSize(appProperties.getExportDataSize().intValue());
                List<NkglSqQueryVO> list = nkglService.sqQuery(sqDto);
                exportService.exportExcel(filename,response, list,NkglSqQueryVO.class,null);
            }else if (dto.getNklx().equals("2")){
                NkglSzQueryDTO szDto = new NkglSzQueryDTO();
                szDto.setSwjgDm(dto.getSwjgDm());
                szDto.setZbbh(dto.getNkzbbh());
                szDto.setDataDate(dto.getDataDate());
                szDto.setPageNo(1);
                szDto.setPageSize(appProperties.getExportDataSize().intValue());
                List<NkglSzQueryVO> list = nkglService.szQuery(szDto);
                exportService.exportExcel(filename,response, list,NkglSzQueryVO.class,null);
            }else {
                TsgzSecEClMxDTO shDto = new TsgzSecEClMxDTO();
                shDto.setSwjgDm(dto.getSwjgDm());
                shDto.setZbbh(dto.getNkzbbh());
                shDto.setNkclzt(dto.getNkclzt());
                shDto.setDataDate(dto.getDataDate());
                shDto.setPageNo(1);
                shDto.setPageSize(appProperties.getExportDataSize().intValue());
                List<TsgzSecEClMxVO> list = tsgzService.secondEClMx(shDto);
                exportService.exportExcel(filename,response, list, TsgzSecEClMxVO.class,null);
            }
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 查询子屏-一号开放工程
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondF")
    public SimpleResult secondF(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecFDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecFDTO.class);
        TsgzSecFVO vo = tsgzService.secondF(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 子屏-一号开放工程-导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/secondF/export")
    public void secFExport(String data, HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = "" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        TsgzSecFDTO dto =getAndCheckParam(reqStr, TsgzSecFDTO.class);
        try{
            TsgzSecFVO vo = tsgzService.secondF(dto);
            //区县标志
            Boolean countryFlag = tsgzService.getCountryFlag(dto.getSwjgDm());
            //导出下属税局
            if (!countryFlag && dto.getType().equals("1")){
                List dataList;
                if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_KJDS8){
                    dataList = vo.getKjds980List();
                    if (MORE_FLAG.equals(dto.getMoreFlag())){
                        List<TsgzSecFKjdsMoreExportVO> exportVos = build9081MoreData(vo.getKjds980List());
                        String[] cols = new String[]{"swjgdm"};
                        exportService.exportExcel(filename,response, exportVos, TsgzSecFKjdsMoreExportVO.class, Arrays.asList(cols));
                    }else {
                        String[] cols = new String[]{"swjgDm", "area", "sbhs", "kds", "tmse", "tmse", "sntmse", "cke", "sncke", "hxHs", "hxTmse"};
                        exportService.exportExcel(filename,response, dataList, TsgzSecFKjdsVO.class, Arrays.asList(cols));
                    }
                }else {
                    List<String> exual=null;
                    if(dto.getYwlx()!=null && dto.getYwlx()== TlConst.YWLX_SCCG){
                        String[] cols = new String[]{"kds"};
                        exual = Arrays.asList(cols);
                    }
                    dataList = vo.getSwList();
                    exportService.exportExcel(filename,response, dataList, TsgzSecFSw.class,exual);
                }

                if (CollectionUtils.isEmpty(dataList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }

            }else {
                List dataList;
                if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_KJDS8){
                    dataList = vo.getKjds980List();
                    if (MORE_FLAG.equals(dto.getMoreFlag())){
                        List<TsgzSecFKjdsMoreExportVO> exportVos = build9081MoreData(vo.getKjds980List());
                        String[] cols = new String[]{""};
                        exportService.exportExcel(filename,response, exportVos, TsgzSecFKjdsMoreExportVO.class, Arrays.asList(cols));
                    }else {
                        List<TsgzSecFKjdsExportVO> exportVos = build9081Data(vo.getKjds980List());
                        String[] cols = new String[]{""};
                        exportService.exportExcel(filename,response, exportVos, TsgzSecFKjdsExportVO.class,Arrays.asList(cols));
                    }

                }else {
                    List<String> exual=null;
                    if(dto.getYwlx()!=null && dto.getYwlx()== TlConst.YWLX_SCCG){
                        String[] cols = new String[]{"kds"};
                        exual = Arrays.asList(cols);
                    }
                    dataList = vo.getQyList();
                    exportService.exportExcel(filename,response, dataList, TsgzSecFQy.class,exual);
                }

                if (CollectionUtils.isEmpty(dataList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }

            }
        }catch (Exception e){
            logger.error("导出失败",e);
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 抽取数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/collectData")
    public SimpleResult collectData(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzCollectDataDTO dto = getAndCheckParam(request.getInputStream(),TsgzCollectDataDTO.class);
        tsgzService.collectData(dto.getList(),dto.getSwjgDm(),dto.getFrequency());
        return result;
    }

    /**
     * 查询一号开放工程下属企业信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/queryFQy")
    public SimpleResult queryFQy(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        TsgzSecFDTO dto = getAndCheckParam(request.getInputStream(),TsgzSecFDTO.class);
        List<TsgzSecFQy> list = tsgzService.queryFQy(dto);
        result.setData(list);
        return result;
    }

    /**
     * 校验当前操作员是否有权限操作该税务机关的态势感知信息
     * @param swjgDm
     */
    private void checkPerm(String swjgDm){
        String qxdm = commonService.getQxdm();
        if(!swjgDm.startsWith(qxdm)){
            throw new BusinessException(AUTH_ERROR);
        }
    }

    private List<TsgzSecFKjdsMoreExportVO> build9081MoreData(List<TsgzSecFKjdsVO> list){
        if (CollectionUtils.isEmpty(list)){
            return new ArrayList<>();
        }
        List<TsgzSecFKjdsMoreExportVO> tsgzSecFKjdsMoreExportVos = new ArrayList<>();
        for (TsgzSecFKjdsVO vo : list){
            TsgzSecFKjdsMoreExportVO exportVo = new TsgzSecFKjdsMoreExportVO();
            TlBeanUtils.copyPropertiesIgnoreNull(vo,exportVo);
            exportVo.setSwjgdm(vo.getSwjgDm());
            tsgzSecFKjdsMoreExportVos.add(exportVo);
        }
        return tsgzSecFKjdsMoreExportVos;
    }

    private List<TsgzSecFKjdsExportVO> build9081Data(List<TsgzSecFKjdsVO> list){
        if (CollectionUtils.isEmpty(list)){
            return new ArrayList<>();
        }
        List<TsgzSecFKjdsExportVO> tsgzSecFKjdsExportVos = new ArrayList<>();
        for (TsgzSecFKjdsVO vo : list){
            TsgzSecFKjdsExportVO exportVo = new TsgzSecFKjdsExportVO();
            TlBeanUtils.copyPropertiesIgnoreNull(vo,exportVo);
            tsgzSecFKjdsExportVos.add(exportVo);
        }
        return tsgzSecFKjdsExportVos;
    }
}
