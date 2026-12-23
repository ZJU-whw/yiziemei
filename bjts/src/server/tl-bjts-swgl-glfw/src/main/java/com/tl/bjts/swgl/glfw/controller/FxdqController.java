package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.DmXzqhQgResponseVo;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;
import com.tl.bjts.swgl.glfw.service.FxdqService;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.resolver.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;


/**
 * @author: whg
 * @date: 2022/7/20
 * @description 税务机关自定义：风险地区维护
 */
@RestController
@RequestMapping("/fxdq")
public class FxdqController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private FxdqService fxdqService;

    /**
     * 新增或修改风险地区
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/save")
    public SimpleResult save(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxdqSaveDTO dto = getAndCheckParam(request.getInputStream(),FxdqSaveDTO.class);
        logger.info("调用新增或修改风险地区接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        fxdqService.save(dto);
        return result;
    }

    /**
     * 获取行政区划信息
     * @param request
     * @return
     */
    @PostMapping("/getXzqh")
    public SimpleResult getXzqh(HttpServletRequest request){
        SimpleResult<List<DmXzqhQgResponseVo>> result = new SimpleResult<>();
        List<DmXzqhQgResponseVo> list = fxdqService.getXzqh();
        result.setData(list);
        return result;
    }

    /**
     * 风险地区列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxdqListDTO dto = getAndCheckParam(request.getInputStream(),FxdqListDTO.class);
        logger.info("调用风险地区列表查询接口的入参：[{}]",
                GsonUtils.getDateFormatGson("yyyy-MM-dd").toJson(dto));
        List<FxdqListVO> list = fxdqService.list(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * (批量)注销风险地区
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/cancel")
    public SimpleResult cancel(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        FxdqCancelDTO dto = getAndCheckParam(request.getInputStream(),FxdqCancelDTO.class);
        logger.info("调用(批量)注销风险地区接口的入参：[{}]",
                GsonUtils.getDefaultGson().toJson(dto));
        fxdqService.cancel(dto);
        return result;
    }

}
