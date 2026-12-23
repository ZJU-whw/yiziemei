package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.QdchDTO;
import com.tl.bjts.swgl.glfw.model.dto.TktzsqdDTO;
import com.tl.bjts.swgl.glfw.model.vo.TktzsqdVO;
import com.tl.bjts.swgl.glfw.service.TktzsService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.StringUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;
import java.util.prefs.BackingStoreException;

/**
 * 作者:  zhuzhiyan
 * 创建时间： 2021-01-11
 * 描述： 调库通知书管理
 */

@RestController
public class TktzsController extends TLBaseController {
    @Autowired
    TktzsService tktzsService;

    /**
     * 调库通知书查询（同时包含清单生成菜单中的查询）
     *      * @param request
     *      * @return
     *      * @throws Exception
     */

    @PostMapping("tktzsqd/select")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_TKTZSQD_CX,PerConst.F_TKTZSQD_SC_CX})
    //权限，or权限，满足一个即可
    public SimpleResult tktzsqd(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        TktzsqdDTO dto = getParam(request.getInputStream(), TktzsqdDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TktzsqdVO> retList = proxy.transferDictCode2Name(tktzsService.queryTktzsqd(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(tktzsService.queryTktzsqdSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 设置清单操作
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tktzsqd/setYjflag")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_TKTZSQD_CX,PerConst.F_TKTZSQD_SC_CX})
    public SimpleResult tktzsqdSetQdcz(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map dto = getParam(request.getInputStream(), Map.class);
        tktzsService.tktzsqdSetQdcz(dto);
        return rtn;
    }

    /**
     * 清单生成
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tktzsqd/generate")
    @RequiresPermissions(PerConst.F_TKTZSQD_SC_SC)
    public SimpleResult tktzsqdGenerate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TktzsqdDTO dto =getParam(request.getInputStream(), TktzsqdDTO.class);
        tktzsService.generateTktzsqd(dto);
        return rtn;
    }

    /**
     * 清单撤回
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tktzsqd/withdraw")
    @RequiresPermissions(PerConst.F_TKTZSQD_CH)
    public SimpleResult tktzsqdWithdraw(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        QdchDTO dto = getParam(request.getInputStream(), QdchDTO.class);
        //收入退还书号码
        List<String> noArr = dto.getNoArr();
        //清单编号
        List<String> qdnoArr = dto.getQdnoArr();
        tktzsService.withdrawTktzsqd(noArr,qdnoArr);
        return rtn;
    }
}
