package com.tl.bjts.swgl.cxfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.*;
import com.tl.bjts.swgl.cxfw.model.vo.*;
import com.tl.bjts.swgl.cxfw.model.vo.sbsjvo.*;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.SbxxFirstVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.SwjgJdGroupVO;
import com.tl.bjts.swgl.cxfw.service.SbQueryService;
import com.tl.bjts.swgl.cxfw.service.impl.BasisService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import com.tl.bjts.swgl.cxfw.utils.SnippetUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.StringUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2019-12-14
 * 描述：     申报信息查询控制器
 */
@RestController
public class SbxxQueryController extends TLBaseController{

    @Autowired
    SbQueryService sbQueryService;

    @Autowired
    BasisService basisService;

    /**
     * 查询生产企业列表信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("scqysbxxcx/first")
    @RequiresPermissions(PerConst.F_SCQYSBCX_CX)
    public SimpleResult scqysbxxcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbxxDTO dto =getParam(request.getInputStream(), SbxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setSbxxcxType(TlConst.SBXXCX_SCQY);
        //获取列表数据
        List<SbxxFirstVO> retList= proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.querySbxxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 通用申报信息查询(二级)
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("sbxxcx/second")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_SCQYSBCX_CX,PerConst.F_WMQYSBCX_CX,
            PerConst.F_GJZYHWSBCX_CX,PerConst.F_WZFQYSBCX_CX, PerConst.F_FWMYSBCX_CX})
    public SimpleResult sbxxcxMx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        LcslidDTO dto =getAndCheckParam(request.getInputStream(), LcslidDTO.class);
        rtn.setData(sbQueryService.querySbxxcxSecond(dto.getLcslid()));
        return rtn;
    }

    /**
     * 查询生产企业明细信息(二级)-申报数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("scqysbxxcx/second/sbsj")
    @RequiresPermissions(PerConst.F_SCQYSBCX_CX)
    public SimpleResult scqysbxxcxMxSbsj(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbsjDTO dto =getParam(request.getInputStream(), SbsjDTO.class);

        //获取列表数据
        List<ScqySbsjVO> retList= proxy.transferDictCode2Name(sbQueryService.queryScSecondSbsj(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 查询外贸企业列表信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wmqysbxxcx/first")
    @RequiresPermissions(PerConst.F_WMQYSBCX_CX)
    public SimpleResult wmqysbxxcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbxxDTO dto =getParam(request.getInputStream(), SbxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setSbxxcxType(TlConst.SBXXCX_WMQY);
        //获取列表数据
        List<SbxxFirstVO> retList= proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.querySbxxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 查询外贸企业明细信息(二级)-申报数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wmqysbxxcx/second/sbsj")
    @RequiresPermissions(PerConst.F_WMQYSBCX_CX)
    public SimpleResult wmqysbxxcxMxSbsj(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbsjDTO dto =getParam(request.getInputStream(), SbsjDTO.class);
        //获取列表数据
        List<WmqySbsjVO> retList= proxy.transferDictCode2Name(sbQueryService.queryWmSecondSbsj(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 其他业务申报信息查询一级输出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("qtywsbcx/first")
    @RequiresPermissions(PerConst.F_GJZYHWSBCX_CX)
    public SimpleResult gjzyhwcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbxxDTO dto =getParam(request.getInputStream(), SbxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setSbxxcxType(TlConst.SBXXCX_QTQY);
        //获取列表数据
        List<SbxxFirstVO> retList= proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.querySbxxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;

    }

    /**
     * 其他业务申报信息查询(申报数据)
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("qtywsbcx/second/sbsj")
    @RequiresPermissions(PerConst.F_GJZYHWSBCX_CX)
    public SimpleResult gjzyhwcxMxSbsj(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbsjDTO dto =getParam(request.getInputStream(), SbsjDTO.class);
        /**
         * 申报业务种类
         */
        String sbywbDm = dto.getSbywbDm();
        if(StringUtils.isEmpty(sbywbDm)){
            sbywbDm = TlConst.SBYWB_A0304001;
        }
        if(TlConst.SBYWB_A0304001.equals(sbywbDm)){ //购进自用获取
            //获取列表数据
            List<QtywSbsjGjVO> retList= proxy.transferDictCode2Name(sbQueryService.queryQtywSecondSbsjGj(dto));
            rtn.setData(dealPageInfo(retList));
        }else if(TlConst.SBYWB_A0302001.equals(sbywbDm)){ //出口非自产货物消费税退税申报
            //获取列表数据
            List<QtywSbsjFzcVO> retList= proxy.transferDictCode2Name(sbQueryService.queryQtywSecondSbsjFzc(dto));
            rtn.setData(dealPageInfo(retList));
        }else if(TlConst.SBYWB_A0303001.equals(sbywbDm)){ //出口已使用过的设备退税申报
            //获取列表数据
            List<QtywSbsjYsyVO> retList= proxy.transferDictCode2Name(sbQueryService.queryQtywSecondSbsjYsy(dto));
            rtn.setData(dealPageInfo(retList));
        }

        return rtn;
    }

    /**
     * 外综服代办退税一级输出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wzfqysbcx/first")
    @RequiresPermissions(PerConst.F_WZFQYSBCX_CX)
    public SimpleResult wzfqysbcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbxxDTO dto =getParam(request.getInputStream(), SbxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setSbxxcxType(TlConst.SBXXCX_WZFQY);
        //获取列表数据
        List<SbxxFirstVO> retList= proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.querySbxxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;

    }

    /**
     * 服务贸易二级查询-申报数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wzfqysbcx/second/sbsj")
    @RequiresPermissions(PerConst.F_WZFQYSBCX_CX)
    public SimpleResult wzfqysbcxMxSbsj(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbsjDTO dto =getParam(request.getInputStream(), SbsjDTO.class);

        //获取列表数据
        List<WzfqySbsjVO> retList= proxy.transferDictCode2Name(sbQueryService.queryWzfSecondSbsj(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 服务贸易一级查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fwmysbcx/first")
    @RequiresPermissions(PerConst.F_FWMYSBCX_CX)
    public SimpleResult fwmysbcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbxxDTO dto =getParam(request.getInputStream(), SbxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setSbxxcxType(TlConst.SBXXCX_FWMYQY);
        //获取列表数据
        List<SbxxFirstVO> retList= proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.querySbxxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 服务贸易二级查询-申报数据
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fwmysbcx/second/sbsj")
    @RequiresPermissions(PerConst.F_FWMYSBCX_CX)
    public SimpleResult fwmysbcxMxSbsj(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        SbsjDTO dto =getParam(request.getInputStream(), SbsjDTO.class);

        /**
         * 申报业务种类
         */
        String sbywbDm = dto.getSbywbDm();
        if(StringUtils.isEmpty(sbywbDm)){
            sbywbDm = TlConst.SBYWB_A0305001;
        }
        if(TlConst.SBYWB_A0305001.equals(sbywbDm)){ //生产免抵退申报
            //获取列表数据
            List<FwmySbsjScVO> retList= proxy.transferDictCode2Name(sbQueryService.queryFwmySecondScSbsj(dto));
            rtn.setData(dealPageInfo(retList));
        }else if(TlConst.SBYWB_A0301001.equals(sbywbDm)){ //外贸免退税申报
            //获取列表数据
            List<FwmySbsjWmVO> retList= proxy.transferDictCode2Name(sbQueryService.queryFwmySecondWmSbsj(dto));
            rtn.setData(dealPageInfo(retList));
        }
        return rtn;
    }

    //来料加工证明
    @PostMapping("lljgzmcx")
    @RequiresPermissions(PerConst.F_LLJGZMHXCX_CX)
    public SimpleResult lljgzmcx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        LljgzmDTO dto =getParam(request.getInputStream(), LljgzmDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<LljgzmVo> retList=sbQueryService.lljgzmcx(dto);
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    //进料加工查询
    @PostMapping("jljgcx")
    @RequiresPermissions(PerConst.F_JLJGSCHXCX_CX)
    public SimpleResult jljgcx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();

        LljgzmDTO dto =getParam(request.getInputStream(), LljgzmDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表
        List<JljgMxVO> list=sbQueryService.jljgcx(dto);

        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.jljgcxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(list,retSum));
        return rtn;
    }

    //暂扣税款情况查询
    @PostMapping("zkskcx")
    @RequiresPermissions(PerConst.F_ZKSKQKCX_CX)
    public SimpleResult zkskcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ZktsDTO dto =getParam(request.getInputStream(), ZktsDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<ZktsVo> list = proxy.transferDictCode2Name(sbQueryService.zkskcx(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    //不予退税
    @PostMapping("bytscx")
    @RequiresPermissions(PerConst.F_BYTSQKCX_CX)
    public SimpleResult bytscx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ZktsDTO dto =getParam(request.getInputStream(), ZktsDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<BytsVo> list = proxy.transferDictCode2Name(sbQueryService.bytscx(dto));

        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 未申报报关单查询（一级）
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wsbbgdcx/first")
    @RequiresPermissions(PerConst.F_WSBBGDCX_CX)
    public SimpleResult wsbbgdcx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        WsbbgdCxDTO dto =getParam(request.getInputStream(), WsbbgdCxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<WsbbgdVO> retList=sbQueryService.queryWsbbgd(dto);
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 未申报报关单查询（二级）
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wsbbgdcx/second")
    @RequiresPermissions(PerConst.F_WSBBGDCX_CX)
    public SimpleResult wsbbgdcxMx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        WsbbgdCxDTO dto =getParam(request.getInputStream(), WsbbgdCxDTO.class);
        List<WsbbgdVO> list= sbQueryService.queryWsbbgd(dto);
        if (!list.isEmpty()){
            rtn.setData(list.get(0));
        }
        return rtn;
    }

    /**
     * 返纳情况查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fnqkcx")
    @RequiresPermissions(PerConst.F_CKTSFNQKCX_CX)
    public SimpleResult fnqkcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FnqkcxDTO dto =getParam(request.getInputStream(), FnqkcxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        //获取列表数据
        List<FnqkcxVO> retList = proxy.transferDictCode2Name(basisService.queryFnqkcx(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(basisService.queryFnqkcxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 办理情况查询列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("blqkcx/list")
    @RequiresPermissions(PerConst.F_CKTSBLQKCX_CX)
    public SimpleResult blqkcxList(HttpServletRequest request) throws IOException, IllegalAccessException {
        SimpleResult rtn = new SimpleResult();
        BlqkcxListDTO dto =getAndCheckParam(request.getInputStream(), BlqkcxListDTO.class);
        List<BlqkcxVO> retList = AnnoUtil.transferResult(sbQueryService.queryBlqkcxList(dto));
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 办理情况查询列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("blqkcx/save")
    @RequiresPermissions(PerConst.F_CKTSBLQKCX_BC)
    public SimpleResult blqkcxSave(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        BlqkcxSaveListDTO list =getAndCheckParam(request.getInputStream(), BlqkcxSaveListDTO.class);
        sbQueryService.saveBlqkcxList(list);
        rtn.setMsg("操作成功");
        return rtn;
    }

    /**
     * 超期即将超期办理业务查询列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("exceed/list")
    @RequiresPermissions(PerConst.F_CQJQCQCX_CX)
    public SimpleResult exceedList(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ExceedDTO dto =getAndCheckParam(request.getInputStream(), ExceedDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<ExceedVO> retList = proxy.transferDictCode2Name(sbQueryService.queryExceedList(dto));
        //获取合计数据
        Map retSum = sbQueryService.queryExceedSum(dto);
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 税务机关接单分组
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("swjgjd/group")
    public SimpleResult swjgjdGroup(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        String swjgdm = null;
        String qxdm = null;
        try{
            Map map =getAndCheckParam(request.getInputStream(), Map.class);
            if (map != null){
                swjgdm = (String)map.get("swjgdm");
                qxdm = (String)map.get("qxdm");
            }
        }catch (Exception e){

        }
        List<SwjgJdGroupVO> list = sbQueryService.querySwjgGroupList(swjgdm,qxdm);
        rtn.setData(list);
        return rtn;
    }
}
