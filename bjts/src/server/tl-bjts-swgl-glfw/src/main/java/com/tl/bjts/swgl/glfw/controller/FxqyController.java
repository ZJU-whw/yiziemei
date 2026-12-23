package com.tl.bjts.swgl.glfw.controller;

import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxqySwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqySaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxqy.FxqyListVO;
import com.tl.bjts.swgl.glfw.service.FxqyService;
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
 * @date: 2022/7/25
 * @description 税务机关自定义：风险企业维护
 */
@RestController
@RequestMapping("/fxqy")
public class FxqyController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private FxqyService fxqyService;

    /**
     * 新增或修改风险企业
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/save")
    public SimpleResult save(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxqySaveDTO dto = getAndCheckParam(request.getInputStream(),FxqySaveDTO.class);
        logger.info("调用新增或修改风险企业接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        fxqyService.save(dto);
        return result;
    }

    /**
     * 风险企业列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxqyListDTO dto = getAndCheckParam(request.getInputStream(),FxqyListDTO.class);
        logger.info("调用风险企业列表查询接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        List<FxqyListVO> list = fxqyService.list(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * (批量)注销风险企业
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/cancel")
    public SimpleResult cancel(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxqyCancelDTO dto = getAndCheckParam(request.getInputStream(),FxqyCancelDTO.class);
        logger.info("调用(批量)注销风险企业接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        fxqyService.cancel(dto);
        return result;
    }

    /**
     * 风险企业列表导入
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
        List<FxqyImportDTO> list = checkAndGetExcel(file,FxqyImportDTO.class);
        //校验导入数据格式是否正确
        List<JkglGyFxqySwjgModel> insertList =  fxqyService.check(list);
        //执行批量插入
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        fxqyService.batchInsert(insertList);
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

}
