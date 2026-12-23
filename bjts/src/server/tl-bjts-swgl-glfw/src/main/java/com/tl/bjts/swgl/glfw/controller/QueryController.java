package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.model.PageInfoIncludeSum;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.DzzmrzcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.QdchDTO;
import com.tl.bjts.swgl.glfw.model.dto.SrthsqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.YwybaDTO;
import com.tl.bjts.swgl.glfw.model.vo.SrthsqdVO;
import com.tl.bjts.swgl.glfw.model.vo.plan.PageInfoIn4Tsjhxd;
import com.tl.bjts.swgl.glfw.model.vo.srths.PageInfoIn4Srths;
import com.tl.bjts.swgl.glfw.service.QuerySerivce;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.StringUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.prefs.BackingStoreException;


/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-12
 * 描述：     查询控制器
 */
@RestController
public class QueryController extends TLBaseController {


    @Autowired
    QuerySerivce querySerivce;

    /**
     * 收入退还书查询（同时包含清单生成菜单中的查询）
     *      * @param request
     *      * @return
     *      * @throws Exception
     */
    @PostMapping("srthsqd/select")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_SRTHSQD_CX,PerConst.F_SRTHSQD_SC_CX})
    //权限，or权限，满足一个即可
    public SimpleResult srthsqd(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SrthsqdDTO dto =getParam(request.getInputStream(), SrthsqdDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<SrthsqdVO> retList= proxy.transferDictCode2Name(querySerivce.querySrthsqd(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(querySerivce.querySrthsqdSum(dto));

        PageInfoIn4Srths pageInfoIn4Srths = dealPageInfo4Srths(retList,retSum);
        /**
         * 根据魏总要求，获取指标计划余额去掉(2021-09-14)
         */
//        String byjhyeDesc = querySerivce.getSrthsByjhyeDesc();
//        pageInfoIn4Srths.setByjhyeDesc(byjhyeDesc);
        rtn.setData(pageInfoIn4Srths);
        return rtn;
    }

    /**
     * 设置清单操作
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("srthsqd/setYjflag")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_SRTHSQD_CX,PerConst.F_SRTHSQD_SC_CX})
    public SimpleResult srthsqdSetQdcz(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map dto =getParam(request.getInputStream(), Map.class);
        querySerivce.srthsqdSetQdcz(dto);
        return rtn;
    }

    /**
     * 清单生成校验
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("srthsqd/generate4Check")
    @RequiresPermissions(PerConst.F_SRTHSQD_SC_SC)
    public SimpleResult srthsqdGenerate4Check(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SrthsqdDTO dto =getParam(request.getInputStream(), SrthsqdDTO.class);
        querySerivce.srthsqdGenerate4Check(dto,rtn);
        return rtn;
    }

    /**
     * 清单生成
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("srthsqd/generate")
    @RequiresPermissions(PerConst.F_SRTHSQD_SC_SC)
    public SimpleResult srthsqdGenerate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SrthsqdDTO dto =getParam(request.getInputStream(), SrthsqdDTO.class);
        querySerivce.generateSrthsqd(dto);
        return rtn;
    }

    /**
     * 清单撤回
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("srthsqd/withdraw")
    @RequiresPermissions(PerConst.F_SRTHSQD_CH)
    public SimpleResult srthsqdWithdraw(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        QdchDTO dto = getParam(request.getInputStream(), QdchDTO.class);
        //收入退还书号码
        List<String> noArr = dto.getNoArr();
        //清单编号
        List<String> qdnoArr = dto.getQdnoArr();
        querySerivce.withdrawSrthsqd(noArr,qdnoArr);
        return rtn;
    }

    /**
     * 电子证明日志查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("dzzmrzcx/select")
    @RequiresPermissions(PerConst.F_DZZMRZCX_CX)
    public SimpleResult dzzmrzcx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        DzzmrzcxDTO dto =getParam(request.getInputStream(), DzzmrzcxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        rtn.setData(dealPageInfo(proxy.transferDictCode2Name(querySerivce.queryDzzmrz(dto))));
        return rtn;
    }


    /**
     * 业务员备案
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/select")
    @RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult ywyba(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        YwybaDTO dto =getParam(request.getInputStream(), YwybaDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(querySerivce.queryYwyba(dto)));
            rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 用于退税计划维护下达
     * @param list
     * @return
     */
    public PageInfoIn4Srths dealPageInfo4Srths(List list, Object sum) {
        Page page = (Page)list;
        PageInfoIn4Srths<Object> pageInfo = new PageInfoIn4Srths();
        if(list != null && !list.isEmpty()) {
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum()));
            pageInfo.setRecords((int)pi.getTotal()); //前端记录总数用的是records接收，覆盖BaseController中的数据
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages()));
            pageInfo.setRows(pi.getList());
            pageInfo.setSumData(sum);
        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
            pageInfo.setSumData(sum);
        }
        return pageInfo;
    }
}
