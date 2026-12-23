package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeQyAttach;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeSwAttach;
import com.tl.bjts.swgl.glfw.model.dto.notice.*;
import com.tl.bjts.swgl.glfw.model.dto.notice.receipt.NoticeReceiptListDTO;
import com.tl.bjts.swgl.glfw.service.ExportService;
import com.tl.bjts.swgl.glfw.service.NoticeService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.service.TlExcelService;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 作者:     李坤
 * 创建时间： 2020-02-15
 * 描述：     通知管理控制器
 */
@RestController
public class NoticeController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(NoticeController.class);
    @Autowired
    NoticeService noticeService;

    @Autowired
    ExportService exportService;

    /**
     * 税务历史通知查询（一级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swlstzcx/select/first")
    @RequiresPermissions(PerConst.F_SWLSTZCX_CX)
    public SimpleResult swlstzcxFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeListDTO dto =getParam(request.getInputStream(), NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_FB);
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(noticeService.querySwlstzFirst(dto))));
        } catch (BusinessException e){
            logger.error("税务历史通知查询(一级查询)服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务历史通知查询(一级查询)服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务历史通知查询（二级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swlstzcx/select/second")
    public SimpleResult swlstzcxSecond(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeViewDTO dto =getParam(request.getInputStream(), NoticeViewDTO.class);
        try {
            rtn.setData(proxy.transferDictCode2Name(noticeService.querySwlstzSecond(dto)));
        } catch (BusinessException e){
            logger.error("税务历史通知查询(二级查询)服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务历史通知查询(二级查询)服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务通知-下载附件
     * @param request
     * @param response
     * @throws Exception
     */
    @RequestMapping("swtz/downloadDoc")
    public void downloadDoc(HttpServletRequest request,HttpServletResponse response ) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String noticeid = request.getParameter("noticeid");
        if(StringUtils.isBlank(noticeid)){
            rtn.setResultCode(ResultCode.REQ_DATA_ERROR);
            response.getWriter().print(new Gson().toJson(rtn));
        }
        FgNoticeSwAttach docOne = noticeService.queryNoticeSwAttachById(Long.valueOf(noticeid));

        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(docOne.getFilename(), "UTF-8"));
        response.getOutputStream().write(docOne.getContent());
    }


    /**
     * 税务通知-上传附件
     * @param request
     * @param response
     * @throws IllegalStateException
     * @throws IOException
     */
    @RequestMapping("swtz/uploadDoc")
//    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public void uploadFile(HttpServletRequest request,HttpServletResponse response)
            throws IllegalStateException, IOException {

        String id = request.getParameter("id");
        if(StringUtils.isBlank(id)){
            throw  new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        CommonsMultipartResolver multipartResolver = new CommonsMultipartResolver(request.getSession().getServletContext());

        if(multipartResolver.isMultipart(request)){

            MultipartHttpServletRequest multiRequest = (MultipartHttpServletRequest)request;
            //适用于前端传入文件分不同Key,Iterator<String> iterator = multiRequest.getFileNames()

            MultiValueMap<String, MultipartFile> fileMap = multiRequest.getMultiFileMap();
            Iterator<MultipartFile> iterator;
            if(fileMap!=null&&fileMap.get("file")!=null){
                iterator=fileMap.get("file").iterator();
            }else{
//                return new SimpleResult();
                return;
            }

            List<FgNoticeSwAttach> list=new ArrayList<>();
            while(iterator.hasNext()){
                //MultipartFile file = multiRequest.getFile(iterator.next());
                MultipartFile file = iterator.next();
                if(file != null){
                    String myFileName = file.getOriginalFilename();
                    int index = myFileName.lastIndexOf('\\');
                    if( index!= -1){
                        myFileName = myFileName.substring(index+1);
                    }
                    String type = file.getContentType();
                    Long size=file.getSize();
                    byte[] bytes = file.getBytes();

                    FgNoticeSwAttach noticeDocModel=new FgNoticeSwAttach();
                    noticeDocModel.setNoticeid(Long.parseLong(id));
                    noticeDocModel.setContent(bytes);
                    noticeDocModel.setFilename(myFileName);
                    noticeDocModel.setFilesize(size);
                    noticeDocModel.setFiletype(type);

                    list.add(noticeDocModel);
                }
            }
            noticeService.inertSwAttach(list,Long.parseLong(id));
        }
        SimpleResult rtn = new SimpleResult();
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

    /**
     * 税务通知-删除附件
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("swtz/deleteDoc")
    public SimpleResult deleteDoc(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        NoticeAttachDTO dto = new Gson().fromJson(reqStr, NoticeAttachDTO.class);
        noticeService.deleteSwDocByDocId(dto.getFileid());
        return rtn;
    }


    /**
     * 税务通知发布管理查询（一级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swtzfbgl/select/first")
    @RequiresPermissions(PerConst.F_SWTZFBGL_CX)
    public SimpleResult swtzfbglFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeListDTO dto =getParam(request.getInputStream(), NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_BJ);
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(noticeService.querySwlstzFirst(dto))));
        } catch (BusinessException e){
            logger.error("税务通知发布管理查询（一级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务通知发布管理查询（一级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务通知发布管理查询（二级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swtzfbgl/select/second")
    public SimpleResult swtzfbglSecond(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeViewDTO dto =getParam(request.getInputStream(), NoticeViewDTO.class);
        try {
            rtn.setData(proxy.transferDictCode2Name(noticeService.querySwlstzSecond(dto)));
        } catch (BusinessException e){
            logger.error("税务通知发布管理查询（二级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务通知发布管理查询（二级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务通知发布管理-新增/更新
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swtzfbgl/update")
    @RequiresPermissions(PerConst.F_SWTZFBGL_XZBJ)
    public SimpleResult swtzfbglUpdate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeUpdateDTO dto =getParam(request.getInputStream(), NoticeUpdateDTO.class);
        try {
            rtn.setData(noticeService.swtzfbglUpdate(dto));
        } catch (BusinessException e){
            logger.error("税务通知发布管理新增/更新服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务通知发布管理新增/更新服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务通知发布管理-删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swtzfbgl/delete")
    @RequiresPermissions(PerConst.F_SWTZFBGL_SC)
    public SimpleResult swtzfbglDelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeMainIdsDTO dto =getParam(request.getInputStream(), NoticeMainIdsDTO.class);
        try {
            noticeService.swtzfbglDelete(dto);
        } catch (BusinessException e){
            logger.error("税务通知发布管理-删除服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务通知发布管理-删除服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 税务通知发布管理-发布
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("swtzfbgl/publish")
    @RequiresPermissions(PerConst.F_SWTZFBGL_FB)
    public SimpleResult swtzfbglPublish(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeMainIdsDTO dto =getParam(request.getInputStream(), NoticeMainIdsDTO.class);
        try {
            noticeService.swtzfbglPublish(dto);
        } catch (BusinessException e){
            logger.error("税务通知发布管理-发布服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("税务通知发布管理-发布服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }





    //以下为“企业通知”





    /**
     * 企业历史通知查询（一级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qylstzcx/select/first")
    @RequiresPermissions(PerConst.F_QYLSTZCX_CX)
    public SimpleResult qylstzcxFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeListDTO dto =getParam(request.getInputStream(), NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_FB);
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(noticeService.queryQylstzFirst(dto))));
        } catch (BusinessException e){
            logger.error("企业历史通知查询(一级查询)服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业历史通知查询(一级查询)服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业历史通知查询（二级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qylstzcx/select/second")
    public SimpleResult qylstzcxSecond(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeViewDTO dto =getParam(request.getInputStream(), NoticeViewDTO.class);
        try {
            rtn.setData(proxy.transferDictCode2Name(noticeService.queryQylstzSecond(dto)));
        } catch (BusinessException e){
            logger.error("企业历史通知查询(二级查询)服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业历史通知查询(二级查询)服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知发布管理查询（一级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qytzfbgl/select/first")
    @RequiresPermissions(PerConst.F_QYTZFBGL_CX)
    public SimpleResult qytzfbglFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeListDTO dto =getParam(request.getInputStream(), NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_BJ);
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(noticeService.queryQylstzFirst(dto))));
        } catch (BusinessException e){
            logger.error("企业通知发布管理查询（一级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业通知发布管理查询（一级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知发布管理查询（二级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qytzfbgl/select/second")
    public SimpleResult qytzfbglSecond(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeViewDTO dto =getParam(request.getInputStream(), NoticeViewDTO.class);
        try {
            rtn.setData(proxy.transferDictCode2Name(noticeService.queryQylstzSecond(dto)));
        } catch (BusinessException e){
            logger.error("企业通知发布管理查询（二级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业通知发布管理查询（二级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知发布管理-新增/更新
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qytzfbgl/update")
    @RequiresPermissions(PerConst.F_QYTZFBGL_XZBJ)
    public SimpleResult qytzfbglUpdate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeUpdateDTO dto =getParam(request.getInputStream(), NoticeUpdateDTO.class);
        try {
            rtn.setData(noticeService.qytzfbglUpdate(dto));
        } catch (BusinessException e){
            logger.error("企业通知发布管理新增/更新服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业通知发布管理新增/更新服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 通知发布管理-按税号/操作员代码定向发送：校验合法性
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tzfbgl/check")
    public SimpleResult qytzfbglCheck(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeCheckDTO dto =getParam(request.getInputStream(), NoticeCheckDTO.class);
        try {
            rtn.setData(noticeService.qytzfbglCheck(dto));
        } catch (BusinessException e){
            logger.error("通知发布管理-按税号/操作员代码定向发送：校验合法性服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("通知发布管理-按税号/操作员代码定向发送：校验合法性服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知发布管理-删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qytzfbgl/delete")
    @RequiresPermissions(PerConst.F_QYTZFBGL_SC)
    public SimpleResult qytzfbglDelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeMainIdsDTO dto =getParam(request.getInputStream(), NoticeMainIdsDTO.class);
        try {
            noticeService.qytzfbglDelete(dto);
        } catch (BusinessException e){
            logger.error("企业通知发布管理-删除服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业通知发布管理-删除服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知发布管理-发布
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("qytzfbgl/publish")
    @RequiresPermissions(PerConst.F_QYTZFBGL_FB)
    public SimpleResult qytzfbglPublish(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeMainIdsDTO dto =getParam(request.getInputStream(), NoticeMainIdsDTO.class);
        try {
            noticeService.qytzfbglPublish(dto);
        } catch (BusinessException e){
            logger.error("企业通知发布管理-发布服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("企业通知发布管理-发布服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 企业通知-下载附件
     * @param request
     * @param response
     * @throws Exception
     */
    @RequestMapping("qytz/downloadDoc")
    public void downloadDoc4Qy(HttpServletRequest request,HttpServletResponse response ) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String fileid = request.getParameter("fileid");
        if(StringUtils.isBlank(fileid)){
            rtn.setResultCode(ResultCode.REQ_DATA_ERROR);
            response.getWriter().print(new Gson().toJson(rtn));
        }
        FgNoticeQyAttach docOne = noticeService.queryNoticeQyAttachById(Long.valueOf(fileid));

        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(docOne.getFilename(), "UTF-8"));
        response.getOutputStream().write(docOne.getContent());
    }

    /**
     * 企业通知-上传附件
     * @param request
     * @param response
     * @throws IllegalStateException
     * @throws IOException
     */
    @RequestMapping("qytz/uploadDoc")
//    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public void uploadFile4Qy(HttpServletRequest request,HttpServletResponse response)
            throws IllegalStateException, IOException {
        try{
            String id = request.getParameter("id");
            if(StringUtils.isBlank(id)){
                throw  new BusinessException(ResultCode.REQ_DATA_ERROR);
            }
            CommonsMultipartResolver multipartResolver = new CommonsMultipartResolver(request.getSession().getServletContext());
            if(multipartResolver.isMultipart(request)){
                MultipartHttpServletRequest multiRequest = (MultipartHttpServletRequest)request;
                //适用于前端传入文件分不同Key,Iterator<String> iterator = multiRequest.getFileNames()

                MultiValueMap<String, MultipartFile> fileMap = multiRequest.getMultiFileMap();
                Iterator<MultipartFile> iterator;
                if(fileMap!=null&&fileMap.get("file")!=null){
                    iterator=fileMap.get("file").iterator();
                }else{
//                return new SimpleResult();
                    return;
                }

                List<FgNoticeQyAttach> list=new ArrayList<>();
                while(iterator.hasNext()){
                    //MultipartFile file = multiRequest.getFile(iterator.next());
                    MultipartFile file = iterator.next();
                    if(file != null){
                        String myFileName = file.getOriginalFilename();
                        int index = myFileName.lastIndexOf('\\');
                        if( index!= -1){
                            myFileName = myFileName.substring(index+1);
                        }
                        String type = file.getContentType();
                        Long size=file.getSize();
                        byte[] bytes = file.getBytes();

                        FgNoticeQyAttach noticeDocModel=new FgNoticeQyAttach();
                        noticeDocModel.setNoticeid(Long.parseLong(id));
                        noticeDocModel.setContent(bytes);
                        noticeDocModel.setFilename(myFileName);
                        noticeDocModel.setFilesize(size);
                        noticeDocModel.setFiletype(type);

                        list.add(noticeDocModel);
                    }
                }
                noticeService.inertQyAttach(list,Long.parseLong(id));
            }
            SimpleResult rtn = new SimpleResult();
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().print(new Gson().toJson(rtn));
        } catch (BusinessException e){
             logger.error("企业通知-上传附件服务出错:{}",e);

        }catch (Exception e){
             logger.error("企业通知-上传附件服务出错:{}",e);
        }
    }

    /**
     * 企业通知-删除附件
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("qytz/deleteDoc")
    public SimpleResult deleteDoc4Qy(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        NoticeAttachDTO dto = new Gson().fromJson(reqStr, NoticeAttachDTO.class);
        noticeService.deleteQyDocByDocId(dto.getFileid());
        return rtn;
    }


    /**
     * 通知提醒-前台未读通知
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("tztx/wdtz")
    public SimpleResult tztxWdtz(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        try {
            rtn.setData(noticeService.tztxWdtz());
        } catch (BusinessException e){
            logger.error("通知提醒-前台未读通知服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("通知提醒-前台未读通知服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 通知提醒（一级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tztx/select/first")
    @RequiresPermissions(PerConst.F_TZTX_CX)
    public SimpleResult tztxcxFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NoticeReceiptListDTO dto =getParam(request.getInputStream(), NoticeReceiptListDTO.class);
        try {
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(noticeService.tztxcxFirst(dto))));
        } catch (BusinessException e){
            logger.error("通知提醒（一级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("通知提醒（一级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 通知提醒（二级查询）
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tztx/select/second")
    public SimpleResult tztxcxSecond(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NoticeViewDTO dto =getParam(request.getInputStream(), NoticeViewDTO.class);
        try {
            rtn.setData(noticeService.tztxcxSecond(dto));
        } catch (BusinessException e){
            logger.error("通知提醒（二级查询）服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("通知提醒（二级查询）服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * (企业)通知-批量导入
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("/notice/qytz/import")
    @RequiresPermissions(PerConst.F_QYTZFBGL_PLDR)
    public SimpleResult importQyExcel(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return rtn;
        }
        try {
            List exclelist = exportService.getDataFromExcel(file.getInputStream());

            //调用excel通用导入方法，获取excel转化后的Java对象列表数据
            List<NoticeUpdateDTO> list = TlExcelService.getDataFromExcel(file.getInputStream(),NoticeUpdateDTO.class);

            noticeService.importExcel(exclelist,TlConstUtil.QY_IMPORT_TYPE);
        }catch (Exception e){
            if (e instanceof BusinessException){
                rtn.setCode(((BusinessException) e).getCode());
                rtn.setMsg(((BusinessException) e).getMsg());
            }else if(e instanceof TlBusinessException){
                rtn.setCode(((TlBusinessException) e).getCode());
                rtn.setMsg(((TlBusinessException) e).getMsg() +  ((TlBusinessException) e).getSubMsg());
            }else{
                logger.error("企业通知-批量导入文件异常{}",e);
                rtn.setResultCode(ResultCode.IMPORT_EXCEL_FAILED);
            }
            return rtn;
        }
        return rtn;
    }

    /**
     * (税务)通知-批量导入
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("/notice/swtz/import")
    @RequiresPermissions(PerConst.F_SWTZFBGL_PLDR)
    public SimpleResult importSwExcel(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return rtn;
        }
        try {
            List exclelist = exportService.getDataFromExcel(file.getInputStream());
            noticeService.importExcel(exclelist, TlConstUtil.SW_IMPORT_TYPE);
        }catch (Exception e){
            if (e instanceof BusinessException){
                rtn.setCode(((BusinessException) e).getCode());
                rtn.setMsg(((BusinessException) e).getMsg());
            }else {
                logger.error("税局通知-批量导入文件异常{}",e);
                rtn.setResultCode(ResultCode.IMPORT_EXCEL_FAILED);
            }
            return rtn;
        }
        return rtn;
    }

}
