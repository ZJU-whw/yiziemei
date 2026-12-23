package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.*;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.HdtjMxVo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.JclatjMxVo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.SdhctjMxVo;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.FxglService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.ExcelUtil;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * @description 风险管理功能控制器
 * @author: Mamf
 * @date: 2024/7/11 15:16
 */
@RequestMapping("fxgl")
@RestController
public class FxglController extends TLBaseController{

    private static final Logger LOGGER = LoggerFactory.getLogger(FxglController.class);

    @Autowired
    CommonService commonService;

    @Autowired
    FxglService fxglService;

    @Autowired
    ExportService exportService;

    /**
     * 风险应对结果查询列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxydlist")
    public SimpleResult queryList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getParam(request.getInputStream(), FxglQueryDTO.class);
        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        List list = super.transferDictCode(fxglService.queryFxydList(dto));

        FxglDataFxydjgModel retSum = fxglService.queryFxydSum(dto);
        rtn.setData(dealPageInfoIncludeSum(list,retSum));
        return rtn;
    }

    /**
     * 风险来源下拉字典列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxly/list")
    public SimpleResult queryFxlyList(HttpServletRequest request) {
        SimpleResult rtn = new SimpleResult();
        rtn.setData(fxglService.queryFxlyList());
        return rtn;
    }

    /**
     * 风险应对结果查询列表导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("/fxydlist/export")
    public void saveFxglFxydExcel(String data,HttpServletRequest request, HttpServletResponse response) throws IOException {

        String filename = "风险应对结果查询_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxglQueryDTO dto =getParam(reqStr, FxglQueryDTO.class);
        dto.setQxdm(commonService.getQxdm());
        List list = super.transferDictCode(fxglService.queryFxydList(dto));


        List<String> fnames = new ArrayList<>();

        fnames.add("xh");
        fnames.add("tsswjgMc");
        fnames.add("fxrwlyDm");
        fnames.add("fxrwpcmc");
        fnames.add("nsrmc");
        fnames.add("qylx");
        fnames.add("shxyno");
        fnames.add("rwfxqjMycke");
        fnames.add("rwfxqjSbmycke");

        fnames.add("rwfxqjBltse");
        fnames.add("fxydcsJh");
        fnames.add("sfwchc"); //该字段不存在，虚拟字段
        fnames.add("spdm2mc");
        fnames.add("bytscke");
        fnames.add("byts");
        fnames.add("yzhts");
        fnames.add("yzhtscdfs");
        fnames.add("stnxzs");
        fnames.add("zhts");
        fnames.add("jxsezc");
        fnames.add("ybjzzs");
        fnames.add("ybjsds");
        fnames.add("ybjsds2");
        fnames.add("ybjqtsz");
        fnames.add("pscke");
        fnames.add("pstse");
        fnames.add("pszhtse");
        fnames.add("sfysjc");
        fnames.add("jcpscke");
        fnames.add("jcpstse");
        fnames.add("jcqrpstse");
        fnames.add("jcrktse");
        fnames.add("jczhtse");
        fnames.add("sfysga");
        fnames.add("fxydyrkje");
        fnames.add("fxydrkje");
        fnames.add("bz");


        String templatePath = "template" + File.separator + "fxydmxTemplate.xls";
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();


        ServletOutputStream out = response.getOutputStream();


        try {
            ExcelUtil.exportTemplateExcelStream4Poi(response, out,stream, filename,fnames,
                    list,1,5);
        } catch (Exception e) {
            LOGGER.error(e.getMessage(),e);
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }

    }

    /**
     * 根据纳税人识别号获取风险应对企业信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxyd/nsr/list")
    public SimpleResult queryFxydNsrList(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        FxglDataFxydjgModel revData =getParam(request.getInputStream(), FxglDataFxydjgModel.class);
        rtn.setData(super.transferDictCode(fxglService.queryFxydNsrList(revData.getShxyno())));
        return rtn;
    }

    @PostMapping("fxyd/update")
    public SimpleResult fxydUpdate(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglDataFxydjgModel revData =getAndCheckParam(request.getInputStream(), FxglDataFxydjgModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        revData.setTbr(currentUser.getCzryMc());
        revData.setTsswjgDm(currentUser.getSwjgDm());
        revData.setTsswjgMc(commonService.getTsjgList(currentUser.getSwjgDm(),"1").get(0).getSwjgJc());
        revData.setTbrq(new Date());

        fxglService.saveFxydModel(revData);

        return rtn;
    }

    @PostMapping("fxyd/del")
    public SimpleResult fxydDelete(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglDataFxydjgModel revData =getAndCheckParam(request.getInputStream(), FxglDataFxydjgModel.class);

        SysUser currentUser = commonService.getCurrentUser();

        fxglService.delFxydModel(revData.getId(),currentUser.getCzryMc());

        return rtn;
    }

    /**
     * 查询本级配置风险商品
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxsplist")
    public SimpleResult queryFxspList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxspQueryDTO dto =getParam(request.getInputStream(), FxspQueryDTO.class);
        dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(super.transferDictCode(fxglService.queryFxspList(dto))));
        return rtn;
    }

    /**
     * 查询本级配置风险商品列表导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("/fxsplist/export")
        public void fxglFxsp(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "风险商品查询" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxspQueryDTO dto =getParam(reqStr, FxspQueryDTO.class);
        try{
            dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
            List list = super.transferDictCode(fxglService.queryFxspList(dto));
            List list4Other = super.transferDictCode(fxglService.queryFxspList4Other(dto, commonService.getCurrentUser().getSwjgDm()));
            list.addAll(list4Other);
            exportService.exportExcel(filename,response, list, FxglSpfxckModel.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 查询上级和所属下级配置风险商品
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxsplist4Other")
    public SimpleResult queryFxspOtherList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxspQueryDTO dto =getParam(request.getInputStream(), FxspQueryDTO.class);
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(super.transferDictCode(fxglService.queryFxspList4Other(dto,commonService.getCurrentUser().getSwjgDm()))));
        return rtn;
    }

    /**
     * 编辑新增或更新风险商品维护
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxsp/update")
    public SimpleResult fxspUpdate(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglSpfxckModel revData =getAndCheckParam(request.getInputStream(), FxglSpfxckModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        revData.setTbr(currentUser.getCzryMc());
        revData.setTsswjgDm(currentUser.getSwjgDm());
        revData.setTbrq(new Date());
        revData.setGzFwSwjg(commonService.getQxdm());
        revData.setTsswjgMc(commonService.getTsjgList(currentUser.getSwjgDm(),"1").get(0).getSwjgJc());

        fxglService.saveFxspModel(revData);

        return rtn;
    }

    /**
     * 删除风险商品信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxsp/del")
    public SimpleResult fxspDelete(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglSpfxckModel revData =getAndCheckParam(request.getInputStream(), FxglSpfxckModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        fxglService.delFxspModel(revData.getId(),currentUser.getCzryMc());

        return rtn;
    }

    /**
     * 查询本级配置风险供应商
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxgyslist")
    public SimpleResult queryFxgysList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxgysQueryDTO dto =getParam(request.getInputStream(), FxgysQueryDTO.class);
        dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(super.transferDictCode(fxglService.queryFxgysList(dto))));
        return rtn;
    }

    /**
     * 查询本级配置风险供应商列表导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("/fxgyslist/export")
    public void fxglFxgh(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "风险供货查询" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxgysQueryDTO dto =getParam(reqStr, FxgysQueryDTO.class);
        try{
            dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
            List list = super.transferDictCode(fxglService.queryFxgysList(dto));
            List list4Other = super.transferDictCode(fxglService.queryFxgysList4Other(dto, commonService.getCurrentUser().getSwjgDm()));
            list.addAll(list4Other);
            exportService.exportExcel(filename,response, list, FxglfxgysModel.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }


    /**
     * 查询上级和所属下级配置风险供应商
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxgyslist4Other")
    public SimpleResult queryFxgysOtherList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxgysQueryDTO dto =getParam(request.getInputStream(), FxgysQueryDTO.class);
        commonService.setPageParam(dto);
        List list = super.transferDictCode(fxglService.queryFxgysList4Other(dto, commonService.getCurrentUser().getSwjgDm()));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 编辑新增或更新风险供应商维护
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxgys/update")
    public SimpleResult fxgysUpdate(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglfxgysModel revData =getAndCheckParam(request.getInputStream(), FxglfxgysModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        revData.setTbr(currentUser.getCzryMc());
        revData.setTsswjgDm(currentUser.getSwjgDm());
        revData.setTbrq(new Date());
        revData.setGzFwSwjg(commonService.getQxdm());
        revData.setTsswjgMc(commonService.getTsjgList(currentUser.getSwjgDm(),"1").get(0).getSwjgJc());

        fxglService.saveFxgysModel(revData);

        return rtn;
    }

    /**
     * 删除风险供应商
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxgys/del")
    public SimpleResult fxgysDelete(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglfxgysModel revData =getAndCheckParam(request.getInputStream(), FxglfxgysModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        fxglService.delFxgysModel(revData.getId(),currentUser.getCzryMc());

        return rtn;
    }

    /**
     * 风险数据统计查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fxtj")
    public SimpleResult fxtj(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        SysUser currentUser = commonService.getCurrentUser();
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.fxtjGroupData(dto,currentUser.getSwjgDm())));

        return rtn;
    }


    /**
     * 风险数据统计查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("tsgz/fxtj")
    public SimpleResult tsgzFxtj(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        SysUser currentUser = commonService.getCurrentUser();
        dto.setPageSize(RowBounds.NO_ROW_LIMIT);
        commonService.setPageParam(dto);
        PageInfo pageInfo = dealPageInfo(fxglService.queryZxrcjgGroupSwjg(dto, currentUser.getSwjgDm()));

        fxglService.tsgzFxtjGroupData((List)pageInfo.getRows(),dto, currentUser.getSwjgDm());
        fxglService.jkmGroupData((List)pageInfo.getRows(),dto, currentUser.getSwjgDm());

        rtn.setData(pageInfo);

        return rtn;
    }

    /**
     * 函调数据统计查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("hdtj")
    public SimpleResult hdtj(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        HdQueryyDTO dto =getAndCheckParam(request.getInputStream(), HdQueryyDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.hdtjGroupData(dto)));

        return rtn;
    }

    /**
     * 函调数据统计明細查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("hdtj/mx")
    public SimpleResult hdtjMxQuery(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        HdQueryyDTO dto =getAndCheckParam(request.getInputStream(), HdQueryyDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.hdtjMxData(dto)));

        return rtn;
    }

    /**
     * 函调数据统计明細查询导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("hdtj/mx/export")
    public void hdtjMx(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "函调统计明细数据查询_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        HdQueryyDTO dto =getParam(reqStr, HdQueryyDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            List list = super.transferDictCode(fxglService.hdtjMxData(dto));
            exportService.exportExcel(filename,response, list, HdtjMxVo.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }


    /**
     * 实地核查数据统计查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("sdhctj")
    public SimpleResult sdhctj(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.sdhctjGroupData(dto)));

        return rtn;
    }

    /**
     * 实地核查数据查询核查原因说明字段
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("sdhctj/hcyysm/dic")
    public SimpleResult hcyysmDic(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();

        rtn.setData(fxglService.sdhctjHcyysmDics());

        return rtn;
    }

    /**
     * 实地核查数据统计明细查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("sdhctj/mx")
    public SimpleResult sdhctjMxQuery(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.sdhctjMxData(dto)));

        return rtn;
    }

    /**
     * 实地核查数据统计明细查询导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("sdhctj/mx/export")
    public void sdhctjMx(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "实地核查明细数据查询_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxglQueryDTO dto =getParam(reqStr, FxglQueryDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            List list = super.transferDictCode(fxglService.sdhctjMxData(dto));
            exportService.exportExcel(filename,response, list, SdhctjMxVo.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 稽查立案数据统计查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("jclatj")
    public SimpleResult jclatj(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.jclatjGroupData(dto)));

        return rtn;
    }

    /**
     * 稽查立案数据统计明细查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("jclatj/mx")
    public SimpleResult jclatjMxQuery(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        dto.setQxdm(commonService.getQxdm());
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.jclatjMxData(dto)));

        return rtn;
    }

    /**
     * 稽查立案数据统计明细查询导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("jclatj/mx/export")
    public void jclatjMx(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "稽查立案明细数据查询_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxglQueryDTO dto =getParam(reqStr, FxglQueryDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            List list = super.transferDictCode(fxglService.jclatjMxData(dto));
            exportService.exportExcel(filename,response, list, JclatjMxVo.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }


    /**
     * 即将逾期退税审核提醒设置
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("jjyq/list")
    public SimpleResult queryJjyqList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        SysUser currentUser = commonService.getCurrentUser();
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(fxglService.queryJjyqList(dto,currentUser.getSwjgDm())));

        return rtn;
    }

    /**
     * 即将逾期退税审核提醒设置
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("jjyq/update")
    public SimpleResult updateJjyqList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxnkCsJjyqModel saveData =getAndCheckParam(request.getInputStream(), FxnkCsJjyqModel.class);

        SysUser currentUser = commonService.getCurrentUser();
        if(!currentUser.getSwjgDm().equals(saveData.getTsswjgDm1())){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }
        saveData.setWhsj(new Date());
        saveData.setWhry(currentUser.getCzryMc());

        fxglService.saveJyyqModel(saveData);
        return rtn;
    }


    /**
     * 出口应征税货物管理查询列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("ckyzshw/list")
    public SimpleResult queryCkyzshwList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        FxglQueryDTO dto =getAndCheckParam(request.getInputStream(), FxglQueryDTO.class);

        commonService.setPageParam(dto);
        dto.setQxdm(commonService.getQxdm());
        rtn.setData(dealPageInfo(fxglService.queryCkyzshwList(dto)));

        return rtn;
    }


    /**
     * 出口应征税货物管理查询列表导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("ckyzshw/list/export")
    public void ckyzshwListExport(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "出口应征税货物查询清单_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        FxglQueryDTO dto =getParam(reqStr, FxglQueryDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            List list = fxglService.queryCkyzshwList(dto);
            exportService.exportExcel(filename,response, list, CktsWbsjCkyzsModel.class,exual);
        }catch (Exception e){
            LOGGER.error("异常：",e);
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 出口应征税货物管理保存标注处理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("ckyzshw/save")
    public SimpleResult saveCkyzshwList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        String qxdm = commonService.getQxdm();
        if(qxdm.length()<7){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }

        CkyzsUpdateDTO dto =getAndCheckParam(request.getInputStream(), CkyzsUpdateDTO.class);
        fxglService.saveCkyzshwList(dto,commonService.getCurrentUser());
        return rtn;
    }
}
