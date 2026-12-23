package com.tl.bjts.swgl.cxfw.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrDTO;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.annotation.OpLog;
import com.tl.bjts.swgl.cxfw.biz.OpLogContext;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkReleaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryFxmkService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;

/**
 * 说明：风险名库（税务端第四个菜单）控制器
 * 说明：查询/带出/历史放行查询岗与审核岗；录入/修改/撤销仅审核岗（YWRY_CZ）
 * 说明：列表按证件号码归并，展开明细随行返回，明细与主行字典均做转义
 * 作者：Mamf
 * 日期：2026-11-11
 */
@RestController
@RequestMapping("ywry/fxmk")
public class YwryFxmkController extends TLBaseController {

    /**
     * 操作留痕业务模块标识
     */
    private static final String MODULE = "ywryFxmk";

    /**
     * 默认每页条数
     */
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Resource
    private YwryFxmkService ywryFxmkService;

    @Resource
    private CommonService commonService;

    @Resource
    private AppProperties appProperties;

    /**
     * 计算分页参数：页码默认 1，每页条数默认 20 且受接口上限约束
     */
    private int[] resolvePage(Integer pageNo, Integer pageSize) {
        int no = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int size = pageSize == null || pageSize < 1 ? DEFAULT_PAGE_SIZE : pageSize;
        if (size > appProperties.getLimitApiPageSize()) {
            size = appProperties.getLimitApiPageSize();
        }
        return new int[] {no, size};
    }

    /**
     * 回填辖区代码与分页参数
     */
    private void fillScope(FxmkQueryDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(dto.getSwjgdm() != null){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        int[] page = resolvePage(dto.getPageNo(), dto.getPageSize());
        dto.setPageNo(page[0]);
        dto.setPageSize(page[1]);
    }

    /**
     * F1 名库列表（按证件号码归并，含展开明细）
     */
    @PostMapping("list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        FxmkQueryDTO dto = getAndCheckParam(request.getInputStream(), FxmkQueryDTO.class);
        dto.setQxdm(commonService.getQxdm());
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<YwryFxmkListVO> persons = ywryFxmkService.queryList(dto);
        translateDetails(persons);
        List list = super.transferDictCode(persons);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * F2 按证件号码带出并校验本辖区已备案
     */
    @PostMapping("lookup")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult lookup(HttpServletRequest request) throws IOException {
        FxmkQueryDTO dto = getParam(request.getInputStream(), FxmkQueryDTO.class);
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryFxmkService.lookup(dto.getZjhm(), commonService.getQxdm())));
        return rtn;
    }

    /**
     * F3 添加风险记录
     */
    @PostMapping("add")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult add(HttpServletRequest request) throws IOException {
        FxmkSaveDTO dto = getParam(request.getInputStream(), FxmkSaveDTO.class);
        fillOperator(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryFxmkService.add(dto));
        return rtn;
    }

    /**
     * F4 修改风险记录（仅本机关录入的有效记录）
     */
    @PostMapping("update")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult update(HttpServletRequest request) throws IOException {
        FxmkSaveDTO dto = getParam(request.getInputStream(), FxmkSaveDTO.class);
        fillOperator(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryFxmkService.update(dto));
        return rtn;
    }

    /**
     * F5 解除/撤销风险记录（原因必填）
     */
    @PostMapping("release")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult release(HttpServletRequest request) throws IOException {
        FxmkReleaseDTO dto = getParam(request.getInputStream(), FxmkReleaseDTO.class);
        fillOperator(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryFxmkService.release(dto));
        return rtn;
    }

    /**
     * F6 历史留痕（按证件号码，含各记录全部操作轨迹）
     */
    @PostMapping("history")
    public SimpleResult history(HttpServletRequest request) throws IOException {
        FxmkQueryDTO dto = getAndCheckParam(request.getInputStream(), FxmkQueryDTO.class);
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryFxmkService.history(dto.getZjhm())));
        return rtn;
    }

    // ==================== 公共方法 ====================

    /**
     * 展开明细随行返回，明细字典（风险类型/有效状态）单独转义
     * 说明：转义按对象实例就地生效，故扁平化明细转义后，主行内引用的明细同步更新
     */
    private void translateDetails(List<YwryFxmkListVO> persons) {
        if (persons == null) {
            return;
        }
        List<YwryFxmkRowVO> flat = new ArrayList<YwryFxmkRowVO>();
        for (YwryFxmkListVO p : persons) {
            if (p.getDetails() != null) {
                flat.addAll(p.getDetails());
            }
        }
        if (!flat.isEmpty()) {
            super.transferDictCode(flat);
        }
    }

    /**
     * 回填当前登录人信息（操作人代码/名称、主管退税机关、辖区）
     */
    private void fillOperator(FxmkSaveDTO dto) {
        SysUser user = commonService.getCurrentUser();
        dto.setQxdm(commonService.getQxdm());
        if (user != null) {
            dto.setCzryDm(user.getCzryDm());
            dto.setCzryMc(user.getCzryMc());
            dto.setSwjgDm(user.getSwjgDm());
        }
    }

    private void fillOperator(FxmkReleaseDTO dto) {
        SysUser user = commonService.getCurrentUser();
        dto.setQxdm(commonService.getQxdm());
        if (user != null) {
            dto.setCzryDm(user.getCzryDm());
            dto.setCzryMc(user.getCzryMc());
            dto.setSwjgDm(user.getSwjgDm());
        }
    }

    private int totalCount(List list) {
        if (list instanceof Page) {
            return (int) ((Page) list).getTotal();
        }
        return list == null ? 0 : list.size();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
