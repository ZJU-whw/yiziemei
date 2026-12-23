package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyNotQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectQybsDTO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyNotQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyQueryVO;
import com.tl.bjts.swgl.dzba.service.IApplyService;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.common.ext.utils.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 作者:      李坤
 * 创建时间： 2021-03-08
 * 描述：     资格申请控制器
 */
@RestController
@RequestMapping("apply")
public class ApplyController extends TLBaseController{
    @Autowired
    IApplyService applyService;
    private  final Logger logger = LoggerFactory.getLogger(ApplyController.class);

    /**
     *       资格申请清单查询
     *      * @param request
     *      * @return
     *      * @throws Exception
     */
    @PostMapping("list")
    public SimpleResult queryApplyList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ApplyQueryDTO dto = getParam(request.getInputStream(), ApplyQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<ApplyQueryVO> retList = proxy.transferDictCode2Name(applyService.queryApplyList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 资格申请审核
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("verity")
    @Deprecated
    public SimpleResult applyVerity(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        Long id = dto.getId();
        applyService.applyVerity(id);
        return rtn;
    }

    /**
     * 资格申请撤销
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("withdraw")
    @Deprecated
    public SimpleResult applyWithdraw(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        Long id = dto.getId();
        applyService.applyWithdraw(id);
        return rtn;
    }

    /**
     * 未开通数字化单证备案企业查询 -查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("not/list")
    public SimpleResult listApplyNot(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ApplyNotQueryDTO dto = getAndCheckParam(request.getInputStream(), ApplyNotQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<ApplyNotQueryVO> retList = proxy.transferDictCode2Name(applyService.listApplyNot(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     *  企业是否开通单证备案
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("nsrxx/whether")
    public SimpleResult whetherNsrxxApply(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectQybsDTO dto = getAndCheckParam(request.getInputStream(), InspectQybsDTO.class);
        rtn.setData(applyService.whetherNsrxxApply(dto));
        return rtn;
    }

}
