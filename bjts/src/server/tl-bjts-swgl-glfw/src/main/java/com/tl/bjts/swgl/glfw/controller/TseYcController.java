package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.*;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.*;
import com.tl.bjts.swgl.glfw.service.TseYcService;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.service.TlExcelService;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 * @Author whg
 * @create 2024/5/10 16:11
 * @description：
 */
@RestController
@RequestMapping("/tseyc")
public class TseYcController extends TLBaseController{

    private static final Logger LOGGER = LoggerFactory.getLogger(TseYcController .class);

    private String getJsCallback(String message) {
        String callback = "<script>top.tools.info(\"%s\");</script>";
        return String.format(callback, message);
    }

    @Autowired
    private TseYcService tseYcService;

    @Autowired
    private CommonService commonService;


    /**
     * 查询退税额预测不符接单日志
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/query/log")
    public SimpleResult queryLog(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQueryLogDTO dto = getAndCheckParam(request.getInputStream(),TseYcQueryLogDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        List<TseYcQueryLogVO> list = tseYcService.queryLog(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 退税预测企业报送状态查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qy/bszt/query")
    public SimpleResult qyBsztQuery(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQyBsztQueryDTO dto = getAndCheckParam(request.getInputStream(),TseYcQyBsztQueryDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        List<TseYcQyBsztQueryVO> list = tseYcService.qyBsztQuery(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 退税预测企业报送结果查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qy/bsjg/query")
    public SimpleResult qyBsjgQuery(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQyBsjgQueryDTO dto = getAndCheckParam(request.getInputStream(),TseYcQyBsjgQueryDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        List<TseYcQyBsjgQueryVO> list = tseYcService.qyBsjgQuery(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 退税预测企业报送结果统计
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qy/bsjg/stat")
    public SimpleResult qyBsjgStat(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQyBsjgQueryDTO dto = getAndCheckParam(request.getInputStream(),TseYcQyBsjgQueryDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        TseYcQyBsjgQueryVO vo = tseYcService.qyBsjgStat(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 退税预测企业报送结果统计执行
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qy/bsjg/stat/execute")
    @RequiresRoles(PerConst.ROLE_TSZBCE)
    public SimpleResult statExecute(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQyBsjgExecuteDTO dto = getAndCheckParam(request.getInputStream(),TseYcQyBsjgExecuteDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        if(getCurrNy() < Integer.valueOf(dto.getTjny())){
            throw new BusinessException("统计年月必须小于系统年月");
        }
        tseYcService.statExecute(dto);
        return result;
    }

    /**
     * 重点企业查询
     */
    @RequestMapping("/zdqy/page")
    public SimpleResult pageZdqy(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcZdqyPageDTO dto = getAndCheckParam(request.getInputStream(), TseYcZdqyPageDTO.class);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        List<TseYcZdqyVO> zdqyVOS = tseYcService.pageZdqy(dto);
        result.setData(dealPageInfo(zdqyVOS));
        return result;
    }

    /**
     * 新增重点企业
     */
    @RequestMapping("/zdqy/add")
    public SimpleResult addZdqy(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcZdqyAddDTO dto = getAndCheckParam(request.getInputStream(), TseYcZdqyAddDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        tseYcService.addZdqy(dto);
        return result;
    }

    /**
     * 修改重点企业
     */
    @RequestMapping("/zdqy/update")
    public SimpleResult updateZdqy(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcZdqyUpdateDTO dto = getAndCheckParam(request.getInputStream(), TseYcZdqyUpdateDTO.class);
        tseYcService.updateZdqy(dto);
        return result;
    }

    /**
     * 删除重点企业
     */
    @RequestMapping("/zdqy/delete")
    public SimpleResult deleteZdqy(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcZdqyDeleteDTO dto = getAndCheckParam(request.getInputStream(), TseYcZdqyDeleteDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        tseYcService.deleteZdqy(dto);
        return result;
    }

    /**
     * 导入重点企业-excel模板
     */
    @RequestMapping("/zdqy/import/template")
    public void importZdqyTemplate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try{
           tseYcService.importZdqyTemplate(response);
        } catch (Exception e) {
            LOGGER.error("退税额预测-获取重点企业导入模板出错：{}", e.getMessage(), e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.toString())
                    .getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 导入重点企业
     */
    @RequestMapping("/zdqy/import")
    public SimpleResult importZdqy(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        SimpleResult result = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            result.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return result;
        }
        try{
            List<TseYcZdqyImportVO> importVOList =
                    TlExcelService.getDataFromExcel(file.getInputStream(), TseYcZdqyImportVO.class);

            result.setData(tseYcService.importZdqyAfterDelete(importVOList,commonService.getCurrentUser().getSwjgDm()));
        }catch (TlBusinessException e) {
            LOGGER.error("退税额预测-导入重点企业失败出错：{}", e.getMessage(), e);
            throw new BusinessException(String.format("退税额预测-导入重点企业失败:%s",e.getMsg()));
        } catch (Exception e) {
            LOGGER.error("退税额预测-导入重点企业失败出错：{}", e.getMessage(), e);
            throw new BusinessException("退税额预测-导入重点企业失败");
        }

        return result;
    }

    /**
     * 导入重点企业
     */
    @RequestMapping("/zdqy/import/update")
    public SimpleResult importZdqy4Update(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        SimpleResult result = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            result.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return result;
        }
        try{
            List<TseYcZdqyImportVO> importVOList =
                    TlExcelService.getDataFromExcel(file.getInputStream(), TseYcZdqyImportVO.class);

            result.setData(tseYcService.importZdqy4Update(importVOList,commonService.getCurrentUser().getSwjgDm()));
        }catch (BusinessException e) {
            LOGGER.error("退税额预测-导入重点企业失败出错：", e);
            throw new BusinessException(String.format("退税额预测-导入重点企业失败:%s",e.getMsg()));
        } catch (Exception e) {
            LOGGER.error("退税额预测-导入重点企业失败出错：", e);
            throw new BusinessException("退税额预测-导入重点企业失败");
        }

        return result;
    }

    /**
     * 档案表企业模糊查询
     */
    @RequestMapping("/qy/query")
    public SimpleResult queryQy(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        TseYcQyQueryDTO dto = getAndCheckParam(request.getInputStream(), TseYcQyQueryDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());

        List<TseYcZdqyVO> zdqyVOS = tseYcService.queryQy(dto);
        result.setData(zdqyVOS);
        return result;
    }

    /**
     * 校验修改企业健康码配置表权限
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("/qy/bsjg/stat/check")
    @RequiresRoles(PerConst.ROLE_TSZBCE)
    public SimpleResult edit(HttpServletRequest request){
        return new SimpleResult();
    }

    /**
     * 获取当前年月
     * @return
     */
    private int getCurrNy(){
        LocalDate localDate = LocalDate.now();
        String str = String.valueOf(localDate.getYear()) + String.format("%02d",localDate.getMonthValue());
        return Integer.valueOf(str);
    }

}
