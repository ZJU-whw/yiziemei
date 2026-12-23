package com.tl.bjts.swgl.glfw.controller;

import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyMgspSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqSaveDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspListDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.mgsp.MgspListVO;
import com.tl.bjts.swgl.glfw.service.MgspService;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.GsonUtils;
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
import java.util.List;


/**
 * @author: whg
 * @date: 2022/7/21
 * @description 税务机关自定义：敏感商品维护
 */
@RestController
@RequestMapping("/mgsp")
public class MgspController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MgspService mgspService;

    /**
     * 新增或修改敏感商品
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/save")
    public SimpleResult save(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        MgspSaveDTO dto = getAndCheckParam(request.getInputStream(),MgspSaveDTO.class);
        logger.info("调用新增或修改敏感商品接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        mgspService.save(dto);
        return result;
    }

    /**
     * 敏感商品列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        MgspListDTO dto = getAndCheckParam(request.getInputStream(),MgspListDTO.class);
        logger.info("调用敏感商品列表查询接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        List<MgspListVO> list = mgspService.list(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * (批量)注销敏感商品
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/cancel")
    public SimpleResult cancel(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        MgspCancelDTO dto = getAndCheckParam(request.getInputStream(),MgspCancelDTO.class);
        logger.info("调用(批量)注销敏感商品接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        mgspService.cancel(dto);
        return result;
    }

    /**
     * 敏感商品列表导入
     * @param file
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("/import")
    public void listImport(@RequestParam("file") MultipartFile file,
                           HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        SimpleResult rtn=new SimpleResult();
        List<MgspImportDTO> list = checkAndGetExcel(file,MgspImportDTO.class);
        //校验导入数据格式是否正确
        List<JkglGyMgspSwjgModel> insertList =  mgspService.check(list);
        //执行批量插入
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        mgspService.batchInsert(insertList);
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

}
