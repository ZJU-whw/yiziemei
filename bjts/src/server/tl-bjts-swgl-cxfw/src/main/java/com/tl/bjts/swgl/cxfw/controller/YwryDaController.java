package com.tl.bjts.swgl.cxfw.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.annotation.OpLog;
import com.tl.bjts.swgl.cxfw.biz.OpLogContext;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryArchiveDTO;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;

/**
 * 说明：档案信息库（税务端第三个菜单）控制器
 * 说明：全省归并口径，不做辖区过滤；本菜单不提供导出，不做列配置（固定列）
 * 说明：查询岗 YWRY_CX 与审核岗 YWRY_CZ 均放行，二者所见一致
 * 说明：详情三个 tab 中，tab3 业务员统计依赖事中预警数据，一期预留返回空
 * 作者：Mamf
 * 日期：2026-11-11
 */
@RestController
@RequestMapping("ywry/da")
public class YwryDaController extends TLBaseController {

    /**
     * 操作留痕业务模块标识
     */
    private static final String MODULE = "ywryDa";

    /**
     * 默认每页条数
     */
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Resource
    private YwryDaService ywryDaService;

    @Resource
    private AppProperties appProperties;

    /**
     * 档案列表查询
     */
    @PostMapping("list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        YwryArchiveDTO dto = getAndCheckParam(request.getInputStream(), YwryArchiveDTO.class);
        fillPage(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List list = super.transferDictCode(ywryDaService.queryArchiveList(dto));
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 档案详情头部 + 四计数卡
     */
    @PostMapping("detail")
    public SimpleResult detail(HttpServletRequest request) throws IOException {
        YwryArchiveDTO dto = getParam(request.getInputStream(), YwryArchiveDTO.class);
        requireZjhm(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryDaService.detail(dto.getZjhm())));
        return rtn;
    }

    /**
     * 详情 tab1：备案信息（全省归集，不做辖区过滤）
     */
    @PostMapping("ba/list")
    public SimpleResult baList(HttpServletRequest request) throws IOException {
        YwryArchiveDTO dto = getAndCheckParam(request.getInputStream(), YwryArchiveDTO.class);
        requireZjhm(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryDaService.baList(dto.getZjhm())));
        return rtn;
    }

    /**
     * 详情 tab2：风险名库记录（展示全部有效状态，只读）
     */
    @PostMapping("fxmk/list")
    public SimpleResult fxmkList(HttpServletRequest request) throws IOException {
        YwryArchiveDTO dto = getAndCheckParam(request.getInputStream(), YwryArchiveDTO.class);
        requireZjhm(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryDaService.fxmkList(dto.getZjhm())));
        return rtn;
    }

    /**
     * 详情 tab3：业务员统计
     * 说明：出口额/笔数/主要商品/预警次数依赖事中预警数据（M-004），一期预留返回空结构
     */
    @PostMapping("stat")
    public SimpleResult stat(HttpServletRequest request) throws IOException {
        YwryArchiveDTO dto = getParam(request.getInputStream(), YwryArchiveDTO.class);
        requireZjhm(dto);
        Map<String, Object> data = new LinkedHashMap<String, Object>();
        data.put("zjhm", dto.getZjhm());
        data.put("cked", "");
        data.put("ckbs", "");
        data.put("zycksp", "");
        data.put("yjcishu", "");
        data.put("rows", new ArrayList<Object>());
        data.put("reserved", Boolean.TRUE);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(data);
        return rtn;
    }

    // ==================== 公共方法 ====================

    /**
     * 计算分页参数：页码默认 1，每页条数默认 20 且受接口上限约束
     */
    private void fillPage(YwryArchiveDTO dto) {
        int no = dto.getPageNo() == null || dto.getPageNo() < 1 ? 1 : dto.getPageNo();
        int size = dto.getPageSize() == null || dto.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : dto.getPageSize();
        if (size > appProperties.getLimitApiPageSize()) {
            size = appProperties.getLimitApiPageSize();
        }
        dto.setPageNo(no);
        dto.setPageSize(size);
    }

    /**
     * 详情及 tab 接口须带证件号码
     */
    private void requireZjhm(YwryArchiveDTO dto) {
        if (dto == null || dto.getZjhm() == null || dto.getZjhm().trim().isEmpty()) {
            throw new BusinessException("【证件号码】不能为空");
        }
    }

    private int totalCount(List list) {
        if (list instanceof com.github.pagehelper.Page) {
            return (int) ((com.github.pagehelper.Page) list).getTotal();
        }
        return list == null ? 0 : list.size();
    }
}
