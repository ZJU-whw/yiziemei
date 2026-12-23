package com.tl.bjts.swgl.dzba.controller;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.file.FileDownloadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileRemarKSaveDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.service.IFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @描述: 文件控制器
 * @作者: likun
 * @时间: 2021/3/25 17:51
 */
@RestController
@RequestMapping("file")
public class FileController extends TLBaseController{
    @Autowired
    IFileService fileService;
    @Autowired
    AppProperties appProperties;

    /**
     * 查看pdf文件
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("viewPdf")
    public SimpleResult viewPdf(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FileViewPdfDTO dto = getAndCheckParam(request.getInputStream(), FileViewPdfDTO.class);
        dto.setSetFileStreamFlag(Boolean.TRUE);
        FileViewPdfVO vo = fileService.viewPdf(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     *  获取文档助手下载路径
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("docViewDownload")
    public SimpleResult docViewDownload(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        rtn.setData(appProperties.getDocViewDownload());
        return rtn;
    }

    /**
     *  下载文件
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fileDownload")
    public SimpleResult fileDownload(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FileDownloadDTO dto = getAndCheckParam(request.getInputStream(), FileDownloadDTO.class);
        String url = fileService.fileDownload(dto);
        rtn.setData(url);
        return rtn;
    }

    /**
     *  保存从单证助手获取的核查意见备注
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("remark/save")
    public SimpleResult fileRemarkSave(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FileRemarKSaveDTO dto = getAndCheckParam(request.getInputStream(), FileRemarKSaveDTO.class);
        fileService.fileRemarkSave(dto);
        return rtn;
    }
}
