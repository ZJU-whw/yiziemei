package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.cockpit.CockpitDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cockpit.*;
import com.tl.bjts.swgl.cxfw.service.CockpitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

/**
 * @Author whg
 * @create 2022/12/16 10:54
 * @description：
 */
//@RequestMapping("cockpit")
//@RestController
public class CockpitController extends TLBaseController{

    @Autowired
    private CockpitService cockpitService;

    /**
     * 查询办理出口退（免）税情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/mapData")
    public SimpleResult mapData(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitMapVO vo = cockpitService.mapData(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询出口退税整体情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/sbInfo")
    public SimpleResult sbInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitSbInfoVO vo = cockpitService.sbInfo(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询出口退税单笔业务办理进度
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/handlePro")
    public SimpleResult handlePro(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        List<CockpitHandleProVO> list = cockpitService.handlePro(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询三三智检风险预警信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/yjInfo")
    public SimpleResult yjInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitYjInfoVO vo = cockpitService.yjInfo(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询出口企业退免税排名
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/rankInfo")
    public SimpleResult rankInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        List<CockpitRankInfoVO> list = cockpitService.rankInfo(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询数字化单证备案信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/funcInfo")
    public SimpleResult dzbaInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitDzbaInfoVO vo = cockpitService.dzbaInfo(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询出口退税分类统计信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/hgckInfo")
    public SimpleResult hgckInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        List<CockpitHgckInfoSpVO> list = cockpitService.hgckInfo(dto);
        result.setData(list);
        return result;
    }

    /**
     * 出口退税申报总体情况下钻信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/sbInfoXz")
    public SimpleResult sbInfoXz(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitSbInfoXzVO vo = cockpitService.sbInfoXz(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 单笔业务办理进度下钻查询
     * @param request
     * @return
     * @throws IOException
     */
    //@PostMapping("/handleProXz")
    public SimpleResult handleProXz(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        List<CockpitHandleProXzVO> vo = cockpitService.handleProXz(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 出口企业退免税排名下钻信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/rankInfoXz")
    public SimpleResult rankInfoXz(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        List<CockpitRankInfoVO> list = cockpitService.rankInfoXz(dto);
        result.setData(list);
        return result;
    }

    /**
     * 海关出口退税分类统计下钻信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/hgckInfoXz")
    public SimpleResult hgckInfoXz(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitHgckInfoXzVO vo = cockpitService.hgckInfoXz(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询函调情况
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/hdInfo")
    public SimpleResult hdInfo(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        CockpitHdInfoVO vo = cockpitService.hdInfo(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询函调情况下钻信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/hdInfoXz")
    public SimpleResult hdInfoXz(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        CockpitDTO dto = getAndCheckParam(request.getInputStream(), CockpitDTO.class);
        //即将逾期的未复（接收）函份数
        List<CockpitHdInfoXzVO> yqList = cockpitService.yqInfoXz(dto);
        List<CockpitHdInfoXzVO> list = cockpitService.hdInfoXz(dto,yqList);
        result.setData(list);
        return result;
    }
}
