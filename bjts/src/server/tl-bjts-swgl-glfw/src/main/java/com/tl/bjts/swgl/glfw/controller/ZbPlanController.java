package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.plan.ZbPlanDTO;
import com.tl.bjts.swgl.glfw.model.vo.plan.FfjgSelVO;
import com.tl.bjts.swgl.glfw.model.vo.plan.PageInfoIn4Tsjhxd;
import com.tl.bjts.swgl.glfw.model.vo.plan.ZbTsjhxdVo;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.service.impl.ZbPlanService;
import com.tl.bjts.swgl.glfw.utils.JxlExcelUtil;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * 描述:指标计划的控制器
 */
@RestController
@RequestMapping("zbplan")
public class ZbPlanController extends TLBaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());


    private final String callback= "<script>parent.callback(\"%s\", \"%s\");</script>";

    @Autowired
    ZbPlanService zbPlanService;

    @Autowired
    CommonService commonService;

    private String getJsCallback(String status,String message){
        return String.format(callback,status,message);
    }

    /**
     * 退税指标指标计划维护-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/cx")
    @RequiresPermissions(PerConst.F_TSJHXDWH_CX)
    public SimpleResult zbPlanCxList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        ZbPlanDTO dto =getParam(request.getInputStream(), ZbPlanDTO.class);
        if (StringUtils.isBlank(dto.getJhny())){
            throw new BusinessException("查询条件【计划年月】不能为空");
        }
        if(StringUtils.isBlank(dto.getPc())){
            throw new BusinessException("查询条件【批次】为空");
        }
        //查询退税计划列表
        PageInfoIn4Tsjhxd pageInfo = dealPageInfo4Tsjhxd(getZbTsjhWhList(dto));
        //退税计划维护查询-增加可分配指标余额
        zbPlanService.addByjhye(pageInfo,dto);
        //处理可分配指标余额
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 退税指标指标计划维护-查询年月列表
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/cx/init/jhny")
    public SimpleResult zbPlanCxNyList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        ZbPlanDTO dto = getParam(request.getInputStream(), ZbPlanDTO.class);
        //指标下达机关
        String swjgdm = dto.getSwjgdm();
        List<String> jhny = zbPlanService.getZbxdWhJhnylist(swjgdm);
        rtn.setData(jhny);
        return rtn;
    }

    /**
     * 退税指标指标计划维护-查询批次列表
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/cx/init/pc")
    public SimpleResult zbPlanCxPcList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        ZbPlanDTO dto = getParam(request.getInputStream(), ZbPlanDTO.class);
        List<String> pc = zbPlanService.getZbxdWhPclist(dto);
        rtn.setData(pc);
        return rtn;
    }

    /**
     * 获取退税计划维护列表数据
     * @param dto
     * @return
     */
    private List<ZbTsjhxdVo> getZbTsjhWhList(ZbPlanDTO dto){
        if(dto.getPc().length()==1){
            dto.setPc("0"+dto.getPc());
        }

        //添加用户的维护权限(swjgdm作为指标下达机关，为whqx)
        dto.setWhqx(dto.getSwjgdm());
        dto.setSwjgdm(commonService.getQxdm());
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<ZbTsjhxdVo> retList = zbPlanService.getZbxdWhlist(dto);

        return retList;
    }

    /**
     * 退税指标计划维护-创建批次校验
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/cj/check")
    @RequiresPermissions(PerConst.F_TSJHXDWH_CJPC)
    public SimpleResult createPlanPcCheck(HttpServletRequest request) throws Exception{
        SimpleResult rtn=new SimpleResult();
        String jhny = TlDateUtils.format(new Date(), "yyyyMM");
        //校验并创建可用的批次
        String pc=zbPlanService.createCheckNypc(jhny);
        Map map =new HashMap();
        map.put("jhny",jhny);
        map.put("pc",pc);

        rtn.setData(map);

        return rtn;
    }


    /**
     * 退税指标指标计划维护-创建批次
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/cj")
    @RequiresPermissions(PerConst.F_TSJHXDWH_CJPC)
    public SimpleResult createPlanPc(HttpServletRequest request) throws Exception{
        SimpleResult rtn=new SimpleResult();
        ZbPlanDTO req =getParam(request.getInputStream(), ZbPlanDTO.class);
        String jhny = TlDateUtils.format(new Date(), "yyyyMM");
        String planPc = zbPlanService.createPlanPc(jhny);
        ZbPlanDTO dto=new ZbPlanDTO();
        dto.setJhny(jhny);
        dto.setPc(planPc);
        dto.setPageNo(req.getPageNo());
        dto.setPageSize(req.getPageSize());
        Map map = dealPageInfo(getZbTsjhWhList(dto)).getMap();
        map.put("jhny",jhny);
        map.put("pc",planPc);
        rtn.setData(map);
        return rtn;
    }


    /**
     * 退税指标指标计划维护-下达生效
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/xd")
    @RequiresPermissions(PerConst.F_TSJHXDWH_XDSX)
    public SimpleResult xdPlanPc(HttpServletRequest request) throws Exception{
        SimpleResult rtn=new SimpleResult();
        ZbPlanDTO dto =getParam(request.getInputStream(), ZbPlanDTO.class);
        String mm = TlDateUtils.format(new Date(), "yyyyMM");
        if(!dto.getJhny().equals(mm)){
            throw new BusinessException("只允许对当前年月的批次操作");
        }

        zbPlanService.xdPlanPc(dto);
        return rtn;
    }

    /**
     * 退税指标指标计划维护-保存
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("edit/update")
    @RequiresPermissions(PerConst.F_TSJHXDWH_BC)
    public SimpleResult updateXdPlanPc(HttpServletRequest request) throws Exception{
        SimpleResult rtn=new SimpleResult();
        ZbPlanDTO dto =getParam(request.getInputStream(), ZbPlanDTO.class);
        String mm = TlDateUtils.format(new Date(), "yyyyMM");
        String qxdm = commonService.getQxdm();
        zbPlanService.updateZbxdJe(dto.getSaveList(),mm,qxdm,commonService.getCurrentUser().getCzryMc());
        return rtn;
    }

    @RequestMapping("exportTmpt")
    @RequiresPermissions(PerConst.F_TSJHXDWH_ZBDR)
    public void exportTmpt(String data,HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename =("全省出口退税计划分配表模板");
        LinkedHashMap<String, String> keyMap = new LinkedHashMap<>();
        Integer[] columns_widths;

        String sheetName="sheet1";
        String templateName="ZbPlanTmpt.xls";

        String templatePath = "template" + File.separator + templateName ;
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();


        // 设置调用的方法名
        Map<String, String> methodMap = new HashMap<String, String>();
        // 方法可以在JxlExcelUtils定义，会根据名字进行调用，可以用来处理一些数据，如decode之类的功能
        //methodMap.put("lx", "lxConverter");
        JxlExcelUtil jxlExcelUtil = new JxlExcelUtil();
        ServletOutputStream out = response.getOutputStream();

        try {
            jxlExcelUtil.getTemplateExcelStream(response, out,stream, filename, sheetName,keyMap,
                    new ArrayList<>(), methodMap);
        } catch (Exception e) {
            logger.error("导出模板发生异常",e);
            response.setContentType("text/html");
            out.print(new String(getJsCallback("", "导出模板发生异常")
                    .getBytes("UTF-8"),"iso8859-1"));
            out.flush();
            out.close();
        }
    }

    /**
     * 导入计划
     * @param file
     * @param request
     * @param response
     * @throws IOException
     */
    @RequestMapping("importTmpt")
    @RequiresPermissions(PerConst.F_TSJHXDWH_ZBDR)
    public void importTmpt(@RequestParam("file") MultipartFile file, HttpServletRequest request, HttpServletResponse response) throws IOException {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().print(new Gson().toJson(rtn));
            return;
        }
        try {

            List list = JxlExcelUtil.getDataFromExcel(file.getInputStream());

            String mm = TlDateUtils.format(new Date(), "yyyyMM");
            String qxdm = commonService.getQxdm();
            String czryMc = commonService.getCurrentUser().getCzryMc();
            zbPlanService.importZbplanExcel(list,mm,qxdm,czryMc);
        }catch (BusinessException e){
            rtn.setMsg(e.getMsg());
            rtn.setCode(e.getCode());
        }catch (Exception e) {
            logger.error("文件导入失败-{}", e);
            rtn.setResultCode(ResultCode.IMPORT_EXCEL_FAILED);
        }
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

    /**
     * 获取发放机关下拉数据
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ffjgSelect")
    public SimpleResult getFfjgSelect(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        List<FfjgSelVO> ffjgSelVOS = zbPlanService.getFfjgSelect();
        rtn.setData(ffjgSelVOS);
        return rtn;
    }

    /**
     * 用于退税计划维护下达
     * @param list
     * @return
     */
    public PageInfoIn4Tsjhxd dealPageInfo4Tsjhxd(List list) {
        Page page = (Page)list;
        PageInfoIn4Tsjhxd<List> pageInfo = new PageInfoIn4Tsjhxd();
        if(list != null && !list.isEmpty()) {
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum()));
            pageInfo.setRecords((int)pi.getTotal());
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages()));
            pageInfo.setRows(pi.getList());

        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
        }
        return pageInfo;
    }

}
