package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglMbqyylDTO;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.xmgl.XmglMbqyylVO;
import com.tl.bjts.swgl.glfw.service.XmglService;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.GsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;


/**
 * @author: whg
 * @date: 2022/8/1
 * @description 筛选项目管理
 */
@RequestMapping("/xmgl")
@RestController
public class XmglController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private XmglService xmglService;

    /**
     * 保存项目信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/save")
    public SimpleResult save(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        XmglSaveDTO dto = getAndCheckParam(request.getInputStream(),XmglSaveDTO.class);
        logger.info("调用保存项目信息接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        xmglService.save(dto);
        return result;
    }

    /**
     * 目标企业预览
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/mbqyyl")
    public SimpleResult mbqyyl(HttpServletRequest request) throws IOException{
        SimpleResult result = new SimpleResult();
        XmglMbqyylDTO dto = getAndCheckParam(request.getInputStream(),XmglMbqyylDTO.class);
        List<XmglMbqyylVO> list =  xmglService.mbqyyl(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


}
