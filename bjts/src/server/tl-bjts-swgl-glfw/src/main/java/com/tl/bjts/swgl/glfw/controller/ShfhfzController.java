package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.QyqdEditDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.sjtsgwry.SjtsGwryDTO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.FztsNsrxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.TzryListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.FztsqyqdVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.SjtsgwryVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszCustomVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszVO;
import com.tl.bjts.swgl.glfw.service.ExportService;
import com.tl.bjts.swgl.glfw.service.ShfhfzService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2020-03-11
 * 描述：     审核分户分组处理器
 */
@RestController
public class ShfhfzController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(ShfhfzController.class);

    @Autowired
    ShfhfzService shfhfzService;

    @Autowired
    ExportService exportService;

    /**
     * 疑点分类推送规则设置-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ydfltssz/select")
    public SimpleResult ydfltsszSelect(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        YdfltsszVO vo = shfhfzService.ydfltsszSelect();
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 疑点分类推送规则设置-保存
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ydfltssz/save")
    @RequiresPermissions(PerConst.F_YDFLTSSZ_GWSZ)
    public SimpleResult ydfltsszSave(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        shfhfzService.ydfltsszSave(paramMap);
        return rtn;
    }

    /**
     * 本机关推送岗位设置下拉框
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ydfltssz/getCustom")
    public SimpleResult ydfltsszGetCustom(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap = getParam(request.getInputStream(), Map.class);
        List<YdfltsszCustomVO> list = shfhfzService.ydfltsszGetCustom(paramMap);
        rtn.setData(list);
        return rtn;
    }

    /**
     * 随机推送岗位人员设置-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("sjtsgwry/select")
    @RequiresPermissions(PerConst.F_SJTSGWRY_CX)
    public SimpleResult sjtsgwrySelect(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        SjtsgwryVO vo = shfhfzService.sjtsgwrySelect(paramMap);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 随机推送岗位人员设置-添加
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("sjtsgwry/add")
    @RequiresPermissions(PerConst.F_SJTSGWRY_XZ)
    public SimpleResult sjtsgwryAdd(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SjtsGwryDTO dto =getParam(request.getInputStream(), SjtsGwryDTO.class);
        shfhfzService.sjtsgwryAdd(dto);
        return rtn;
    }

    /**
     * 随机推送岗位人员设置-删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("sjtsgwry/delete")
    @RequiresPermissions(PerConst.F_SJTSGWRY_SC)
    public SimpleResult sjtsgwryDelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SjtsGwryDTO dto =getParam(request.getInputStream(), SjtsGwryDTO.class);
        shfhfzService.sjtsgwryDelete(dto);
        return rtn;
    }

    /**
     * 获取岗位下操作人员下拉框
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fzts/gwxxbox")
    public SimpleResult fztsGwxxbox(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        List<CzryxxVO> list = shfhfzService.fztsGwxxbox(paramMap);
        rtn.setData(list);
        return rtn;
    }

    /**
     * 获取纳税人信息
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fzts/getnsrxx")
    public SimpleResult fztsGetnsrxx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        FztsNsrxxVO vo = proxy.transferDictCode2Name(shfhfzService.fztsGetnsrxx(paramMap));
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 分组推送企业清单维护-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsqyqd/select")
    @RequiresPermissions(PerConst.F_FZTSQYQD_CX)
    public SimpleResult fztsqyqdSelect(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FztsqyqdDTO dto =getParam(request.getInputStream(), FztsqyqdDTO.class);
        FztsqyqdVO vo = shfhfzService.fztsqyqdSelect(dto);

        Map<String,Object> res=new HashMap<>(2);
        res.put("mx",proxy.transferDictCode2Name(vo.getMx()));
        res.put("swjgmc",vo.getSwjgmc());
        rtn.setData(res);
        return rtn;
    }

    /**
     * 分组推送企业清单维护-修改
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsqyqd/edit")
    @RequiresPermissions(PerConst.F_FZTSQYQD_XG)
    public SimpleResult fztsqyqdEdit(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        QyqdEditDTO dto =getAndCheckParam(request.getInputStream(), QyqdEditDTO.class);
        shfhfzService.fztsqyqdEdit(dto);
        return rtn;
    }

    /**
     * 分组推送企业清单维护-删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsqyqd/delete")
    @RequiresPermissions(PerConst.F_FZTSQYQD_SC)
    public SimpleResult fztsqyqdDelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        shfhfzService.fztsqyqdDelete(paramMap);
        return rtn;
    }

    /**
     * 分组推送企业清单维护-数据校验
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsqyqd/check")
    @RequiresPermissions(PerConst.F_FZTSQYQD_SJJY)
    public SimpleResult fztsqyqdCheck(HttpServletRequest request) throws Exception
    {
        SimpleResult rtn = new SimpleResult();
        shfhfzService.fztsqyqdCheck();
        return rtn;
    }

    /**
     * 分组推送企业清单维护-保存
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsqyqd/save")
    @RequiresPermissions(PerConst.F_FZTSQYQD_BC)
    public SimpleResult fztsqyqdSave(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        shfhfzService.fztsqyqdSave();
        return rtn;
    }

    /**
     * 分组推送岗位批量调整-获取调整人员
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsgwpl/gettzry")
    @RequiresPermissions(PerConst.F_FZTSGWPL_TZRY)
    public SimpleResult fztsgwplGettzry(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        TzryListVO vo = shfhfzService.fztsgwplGettzry(paramMap);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 分组推送岗位批量调整-获取分管的企业
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsgwpl/getfgqy")
    @RequiresPermissions(PerConst.F_FZTSGWPL_FGQY)
    public SimpleResult fztsgwplGetfgqy(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
//        rtn.setData(dealPageInfo(shfhfzService.fztsgwplGetfgqy(paramMap)));
        rtn.setData(shfhfzService.fztsgwplGetfgqy(paramMap));
        return rtn;
    }

    /**
     * 分组推送岗位批量调整-批量调整
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztsgwpl/pltz")
    @RequiresPermissions(PerConst.F_FZTSGWPL_PLTZ)
    public SimpleResult fztsgwplPltz(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        shfhfzService.fztsgwplPltz(paramMap);
        return rtn;
    }

    /**
     * 分组推送岗位查询和修改-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztscxxg/select")
    @RequiresPermissions(PerConst.F_FZTSGWDH_CX)
    public SimpleResult fztscxxgSelect(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FztsqyqdDTO dto =getParam(request.getInputStream(), FztsqyqdDTO.class);
        FztsqyqdVO vo = shfhfzService.fztscxxgSelect(dto);

        Map<String,Object> res=new HashMap<>(2);
        res.put("mx",proxy.transferDictCode2Name(vo.getMx()));
        res.put("swjgmc",vo.getSwjgmc());
        rtn.setData(res);
        return rtn;
    }

    /**
     * 分组推送岗位查询和修改-新增/保存
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztscxxg/save")
    @RequiresPermissions(PerConst.F_FZTSGWDH_XG)
    public SimpleResult fztscxxgSave(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        QyqdEditDTO dto =getAndCheckParam(request.getInputStream(), QyqdEditDTO.class);
        shfhfzService.fztscxxgSave(dto);
        return rtn;
    }

    /**
     * 分组推送岗位查询和修改-删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fztscxxg/delete")
    @RequiresPermissions(PerConst.F_FZTSGWDH_SC)
    public SimpleResult fztscxxgelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map paramMap =getParam(request.getInputStream(), Map.class);
        shfhfzService.fztscxxgDelete(paramMap);
        return rtn;
    }

    /**
     * 分组推送企业清单维护-导入excel
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("/fztsqyqd/import")
    @RequiresPermissions(PerConst.F_FZTSQYQD_PLDR)
    public SimpleResult importztsqyqdExcel(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return rtn;
        }
        try {
            List excellist = exportService.getDataFromExcel(file.getInputStream());
            shfhfzService.importFztsqyqdExcel(excellist);
        }catch (Exception e){
            if (e instanceof BusinessException){
                rtn.setCode(((BusinessException) e).getCode());
                rtn.setMsg(((BusinessException) e).getMsg());
            }else {
                logger.error("分组推送企业清单维护-批量导入文件异常{}",e);
                rtn.setResultCode(ResultCode.IMPORT_EXCEL_FAILED);
            }
            return rtn;
        }
        return rtn;
    }
}
