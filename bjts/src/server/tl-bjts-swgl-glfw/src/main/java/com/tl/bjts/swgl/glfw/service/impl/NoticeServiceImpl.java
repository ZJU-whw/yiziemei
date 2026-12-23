package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.controller.FlglpdzbController;
import com.tl.bjts.swgl.glfw.dao.NoticeMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.notice.*;
import com.tl.bjts.swgl.glfw.model.dto.notice.*;
import com.tl.bjts.swgl.glfw.model.dto.notice.receipt.NoticeReceiptListDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktmsdabVO;
import com.tl.bjts.swgl.glfw.model.vo.SysUserVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.*;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.*;
import com.tl.bjts.swgl.glfw.service.NoticeService;
import com.tl.bjts.swgl.glfw.utils.*;
import com.tl.common.ext.service.TlExcelService;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.formula.functions.T;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 说明：通知服务实现类
 * 作者：李坤
 * 时间：2/15/20
 */
@Service
public class NoticeServiceImpl implements NoticeService{


    private  final Logger logger = LoggerFactory.getLogger(FlglpdzbController.class);
    @Autowired
    NoticeMapper noticeMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    AuthService authService;



    /**
     * （税务）税务历史通知查询（一级查询）
     * @param dto
     * @return
     */
    public List<NoticeListVO> querySwlstzFirst(NoticeListDTO dto) {
        if(StringUtils.isBlank(dto.getRelease_swjgdm())){
            dto.setRelease_swjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setRelease_swjgdm(TlUtils.getPreSwjgdm(dto.getRelease_swjgdm()));
        }
        //定向时，通知对象为操作人员代码，转为大写
        if(StringUtils.isNotBlank(dto.getNotitype()) && dto.getNotitype().equals(TlConstUtil.NOTICE_TYPE_DX)){
            if(StringUtils.isNotBlank(dto.getObjval())){
                dto.setObjval(dto.getObjval().toUpperCase());
            }
        }

        List<NoticeListVO> list = noticeMapper.querySwlstzFirst(dto);
        if(CollectionUtils.isEmpty(list)){
            return null;
        }
        //对通知对象objval做处理
        //群发情况下，根据税务机关做处理，定向发送根据纳税人识别号做处理
        for(NoticeListVO vo : list){
            String notitype = vo.getNotitype(); //通知类型
            String cs_flag = vo.getCs_flag(); //抄送标志
            String objvalBefore = vo.getObjval();//通知对象
            if(StringUtils.isBlank(objvalBefore)){
                continue;
            }
            String objvalAfter = null;
            if(notitype.equals(TlConstUtil.NOTICE_TYPE_QF)){
                 //objval即为税务机关代码，查找税务机关名称
                objvalAfter = noticeMapper.getSwjgmcBySwjgdm(objvalBefore);
            }else{
                //objval即为操作人员代码时，取操作人员名称
                /*
                 * 此处为了保证原则上 所有与用户相关的处理服务 均在user服务中
                 * 故采用RPC 方式获取用户信息
                 */
                SysUser tzUser=authService.getUserByUsername(objvalBefore);
                objvalAfter = tzUser==null?"":tzUser.getCzryMc();
            }
            if(StringUtils.isNotBlank(objvalAfter) && StringUtils.isNotBlank(cs_flag) && Integer.parseInt(cs_flag) > 0){
                objvalAfter =objvalAfter.concat("(主发),抄送的通知对象请查看详情！");
            }
            vo.setObjval(objvalAfter);
        }
        return list;
    }

    /**
     * （税务）税务历史通知查询（二级查询）
     * @param dto
     * @return
     */
    public NoticeViewVO querySwlstzSecond(NoticeViewDTO dto) {
        NoticeViewVO vo = new NoticeViewVO();
        vo.setMain(noticeMapper.queryNoticeSwMainByPrimary(dto));

        vo.setCsxx(noticeMapper.queryNoticeSwCsxxByNoticeid(dto));
        vo.setAttach(noticeMapper.queryNoticeSwAttachByNoticeid(dto));
        return vo;
    }

    /**
     * （税务）税务通知发布管理（新增/更新）
     * @param dto
     * @return
     */
    @Transactional
    public NoticeUpdateVO swtzfbglUpdate(NoticeUpdateDTO dto) {
        Long noticeid = dto.getId();
        FgNoticeSwMain main = new FgNoticeSwMain();
        main.setReleaseCzydm(null);
        main.setReleaseUser(null);;
        main.setReleaseSwjgdm(commonService.getCurrentUser().getSwjgDm());//为了查询权限税务机关使用到
        main.setReleaseTime(null);
        main.setQybj(TlConstUtil.NOTICE_QYBJ_BJ);
        main.setTitle(dto.getTitle());
        main.setContent(dto.getContent());
        main.setValidTime(StringUtils.isNotBlank(dto.getValid_time()) ? TlDateUtils.parseString2Date(dto.getValid_time(),"yyyy-MM-dd") : null);
        main.setBz(dto.getBz());
        main.setNotitype(dto.getNotitype());
        main.setObjval(dto.getObjval());
        if(noticeid == null){
            main.setCxTime(null);
            main.setExistUpfile(TlConstUtil.NOTICE_UPFILE_NO); //默认不存在
            noticeid = commonService.nextVal("fg_notice_sw_main");
            main.setId(new BigDecimal(noticeid));
            noticeMapper.insertSwNoticeMain(main);
        }else{
            main.setId(new BigDecimal(noticeid));
            noticeMapper.updateSwNoticeMain(main);
        }

        //处理抄送表（先删除，后增加）
        if(StringUtils.isNotBlank(dto.getCsdx())){
            String objvalStr[] = SnippetUtils.transferChinese2English(dto.getCsdx()).split(",");
            //根据通知id删除抄送表
            noticeMapper.deleteSwNoticeReceiverByNoticeid(noticeid);
            for(String objval : objvalStr){
                FgNoticeSwReceiver receiver = new FgNoticeSwReceiver();
                receiver.setNoticeid(noticeid);
                receiver.setObjval(objval);
                noticeMapper.insertSwNoticeReceiver(receiver);
            }
        }
        NoticeUpdateVO vo = new NoticeUpdateVO();
        vo.setNoticeid(noticeid);
        return vo;
    }

    /**
     * （税务）税务通知发布管理（删除-更新启用标记为撤销）
     * @param dto
     */
    @Transactional
    public void swtzfbglDelete(NoticeMainIdsDTO dto) {
        String ids = dto.getIds();
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String idsArr[] = ids.split(",");
        for(String id : idsArr){
            Long noticeid = Long.parseLong(id);
            //删除税务通知主表
            Map paramMap = new HashMap();
            paramMap.put("id",noticeid);
            paramMap.put("qybj",TlConstUtil.NOTICE_QYBJ_CX);
            noticeMapper.updateSwNoticeMainQybjById(paramMap);
            //删除税务通知抄送表
            noticeMapper.deleteSwNoticeReceiverByNoticeid(noticeid);
            //删除税务通知附件表
            noticeMapper.deleteSwNoticeAttachByNoticeid(noticeid);
        }
    }

    /**
     * （税务）税务通知发布管理-(发布-更新启用标记为发布）
     * @param dto
     */
    @Transactional
    public void swtzfbglPublish(NoticeMainIdsDTO dto) {
        String ids = dto.getIds();
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String idsArr[] = ids.split(",");
        SysUser user = commonService.getCurrentUser();
        for(String id : idsArr){
            Long noticeid = Long.parseLong(id);
            Map paramMap = new HashMap();
            paramMap.put("id",noticeid);
            paramMap.put("qybj",TlConstUtil.NOTICE_QYBJ_FB);
            paramMap.put("release_czydm",user.getCzryDm());
            paramMap.put("release_user",user.getCzryMc());
            paramMap.put("release_swjgdm",user.getSwjgDm());
            noticeMapper.updateSwNoticeMainQybjById(paramMap);
        }
    }

    /**
     * （税务）根据附件id查询税务通知附件信息
     * @param fileid
     * @return
     */
    public FgNoticeSwAttach queryNoticeSwAttachById(Long fileid) {
        return noticeMapper.queryNoticeSwAttachById(fileid);
    }

    /**
     * （税务） 插入税务通知附件
     * @param list
     * @return
     */
    public void inertSwAttach(List<FgNoticeSwAttach> list,Long noticeid) {
        for(FgNoticeSwAttach docModel:list){
            Long pk = commonService.nextVal("fg_notice_sw_attach");
            docModel.setId(pk);
            docModel.setCrtime(new Date());
            noticeMapper.insertSwAttach(docModel);
        }
        //更新企业通知主表附件字段
        noticeMapper.updateSwExistUpfileById(noticeid,TlConstUtil.NOTICE_UPFILE_YES);
    }

    /**
     * （税务）根据附件id删除税务通知附件
     * @return
     */
    public int deleteSwDocByDocId(Long fileid) {
        //根据附件id查询附件信息（主要获取通知id）
        FgNoticeSwAttach attach = noticeMapper.queryNoticeSwAttachById(fileid);
        //执行删除操作
        int rows = noticeMapper.deleteSwNoticeAttachById(fileid);
        //根据通知id查询附件是否存在
        NoticeViewDTO dto = new NoticeViewDTO();
        dto.setNoticeid(attach.getNoticeid());
        //查询通知是否还有附件
        List<NoticeAttachVO> list =  noticeMapper.queryNoticeSwAttachByNoticeid(dto) ;
        //如果不存在附件，更新通知主表附件标志为无
        if(CollectionUtils.isEmpty(list)){
            noticeMapper.updateSwExistUpfileById(attach.getNoticeid(),TlConstUtil.NOTICE_UPFILE_NO);
        }
        return rows;
    }

    /**
     * (企业)企业历史通知查询（一级查询）
     * @param dto
     * @return
     */
    public List<NoticeListVO> queryQylstzFirst(NoticeListDTO dto) {
        if(StringUtils.isBlank(dto.getRelease_swjgdm())){
            dto.setRelease_swjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setRelease_swjgdm(TlUtils.getPreSwjgdm(dto.getRelease_swjgdm()));
        }

        List<NoticeListVO> list = noticeMapper.queryQylstzFirst(dto);
        if(CollectionUtils.isEmpty(list)){
            return null;
        }
        //对通知对象objval做处理
        //群发情况下，根据税务机关做处理，定向发送根据纳税人识别号做处理
        for(NoticeListVO vo : list){
            String notitype = vo.getNotitype(); //通知类型
            String cs_flag = vo.getCs_flag(); //抄送标志
            String objvalBefore = vo.getObjval();//通知对象
            if(StringUtils.isBlank(objvalBefore)){
                continue;
            }
            String objvalAfter = null;
            if(notitype.equals(TlConstUtil.NOTICE_TYPE_QF)){
                //objval即为税务机关代码，查找税务机关名称
                objvalAfter = noticeMapper.getSwjgmcBySwjgdm(objvalBefore);
            }else{
                //objval即为纳税人识别号，查找纳税人名称
                objvalAfter = noticeMapper.getNsrmcByNsrsbh(objvalBefore);
            }
            if(StringUtils.isNotBlank(objvalAfter) && StringUtils.isNotBlank(cs_flag) && Integer.parseInt(cs_flag) > 0){
                objvalAfter =objvalAfter.concat("(主发),抄送的通知对象请查看详情！");
            }
            vo.setObjval(objvalAfter);
        }
        return list;
    }

    /**
     * (企业)企业历史通知查询（二级查询）
     * @param dto
     * @return
     */
    public NoticeViewVO queryQylstzSecond(NoticeViewDTO dto) {
        NoticeViewVO vo = new NoticeViewVO();
        vo.setMain(noticeMapper.queryNoticeQyMainByPrimary(dto));

        vo.setCsxx(noticeMapper.queryNoticeQyCsxxByNoticeid(dto));
        vo.setAttach(noticeMapper.queryNoticeQyAttachByNoticeid(dto));
        return vo;
    }

    /**
     * (企业)根据附件id查询企业通知附件信息
     * @param fileid
     * @return
     */
    public FgNoticeQyAttach queryNoticeQyAttachById(Long fileid) {
        return noticeMapper.queryNoticeQyAttachById(fileid);
    }

    /**
     *  (企业)更新通知主表附件标志
     * @param list
     * @return
     */
    public void inertQyAttach(List<FgNoticeQyAttach> list,Long noticeid) {
        for(FgNoticeQyAttach docModel:list){
            Long pk = commonService.nextVal("fg_notice_qy_attach");
            docModel.setId(pk);
            docModel.setCrtime(new Date());
            noticeMapper.insertQyAttach(docModel);
        }
        //更新企业通知主表附件字段
        noticeMapper.updateQyExistUpfileById(noticeid,TlConstUtil.NOTICE_UPFILE_YES);
    }

    /**
     * (企业)企业通知发布管理（新增/更新）
     * @param dto
     * @return
     */
    @Transactional
    public NoticeUpdateVO qytzfbglUpdate(NoticeUpdateDTO dto) {
        Long noticeid = dto.getId();
        FgNoticeQyMain main = new FgNoticeQyMain();
        main.setReleaseCzydm(null);
        main.setReleaseUser(null);
        main.setReleaseSwjgdm(commonService.getCurrentUser().getSwjgDm());
        main.setReleaseTime(null);
        main.setQybj(TlConstUtil.NOTICE_QYBJ_BJ);
        main.setTitle(dto.getTitle());
        main.setContent(dto.getContent());
        main.setValidTime(StringUtils.isNotBlank(dto.getValid_time()) ? TlDateUtils.parseString2Date(dto.getValid_time(),"yyyy-MM-dd") : null);
        main.setBz(dto.getBz());
        main.setNotitype(dto.getNotitype());
        main.setObjval(dto.getObjval());
        if(noticeid == null){
            main.setCxTime(null);
            main.setExistUpfile(TlConstUtil.NOTICE_UPFILE_NO); //默认不存在
            noticeid = commonService.nextVal("fg_notice_qy_main");
            main.setId(new BigDecimal(noticeid));
            noticeMapper.insertQyNoticeMain(main);
        }else{
            main.setId(new BigDecimal(noticeid));
            noticeMapper.updateQyNoticeMain(main);
        }

        //处理抄送表（先删除，后增加）
        if(StringUtils.isNotBlank(dto.getCsdx())){
            String objvalStr[] = SnippetUtils.transferChinese2English(dto.getCsdx()).split(",");
            //根据通知id删除抄送表
            noticeMapper.deleteQyNoticeReceiverByNoticeid(noticeid);
            for(String objval : objvalStr){
                FgNoticeQyReceiver receiver = new FgNoticeQyReceiver();
                receiver.setNoticeid(noticeid);
                receiver.setObjval(objval);
                noticeMapper.insertQyNoticeReceiver(receiver);
            }
        }

        //翻译主表和抄送表，生成符合云平台的通知表
        transferNoticeQy(dto,noticeid);

        NoticeUpdateVO vo = new NoticeUpdateVO();
        vo.setNoticeid(noticeid);
        return vo;
    }

    /**
     * 翻译主表和抄送表，生成符合云平台的通知表
     * @param dto
     */
    public void transferNoticeQy(NoticeUpdateDTO dto,Long noticeidMain){
        SysUser user=commonService.getCurrentUser();
        String notitype = dto.getNotitype(); //通知类型
        String swjgdm_set = "";  //税务机关代码集合
        String nsrsbh_set = ""; //纳税人识别号

        Long noticeid = dto.getId();
        FgNoticeQySync2Yun noticeQySync2Yun = new FgNoticeQySync2Yun();
        noticeQySync2Yun.setTitle(dto.getTitle());
        noticeQySync2Yun.setContent(dto.getContent());
        noticeQySync2Yun.setReleaseUser(null);
        noticeQySync2Yun.setReleaseSwjg(null);
        noticeQySync2Yun.setReleaseTime(null);
        noticeQySync2Yun.setValidTime(TlDateUtils.parseString2Date(dto.getValid_time(),"yyyy-MM-dd"));
        noticeQySync2Yun.setBz(dto.getBz());
        noticeQySync2Yun.setQybj("1");

        if(StringUtils.isNotBlank(dto.getCsdx())){
            if(notitype.equals(TlConstUtil.NOTICE_TYPE_QF)){
                swjgdm_set = dto.getObjval().concat(",").concat(dto.getCsdx());
            }else{
                nsrsbh_set = dto.getObjval().concat(",").concat(dto.getCsdx());
            }
        }else{
            if(notitype.equals(TlConstUtil.NOTICE_TYPE_QF)){
                swjgdm_set = dto.getObjval();
            }else{
                nsrsbh_set = dto.getObjval();
            }
        }
        noticeQySync2Yun.setSwjgdmSet(swjgdm_set);
        noticeQySync2Yun.setNsrdzdahSet(alterNsrsbhSet2NsrdzdahSet(nsrsbh_set));

        if(noticeid == null){
            noticeQySync2Yun.setId(noticeidMain); //使用通知主表的id
            //新增
            noticeMapper.insertNoticeQySync2Yun(noticeQySync2Yun);
        }else{
            noticeQySync2Yun.setId(noticeid);
            //更新
            noticeMapper.updateNoticeQySync2Yun(noticeQySync2Yun);
        }
    }

    /*
    * @Description:  将纳税人识别号列表转化为纳税人电子档案号列表
    * @param  [nsrsbhSet]
    * @return  java.lang.String
    */
    private String alterNsrsbhSet2NsrdzdahSet(String nsrsbhSet){
        String lubenweinb = "";
        if(StringUtils.isBlank(nsrsbhSet)){
            return "";
        }
        String[] nsrsbhArray = SnippetUtils.transferChinese2English(nsrsbhSet).split(",");
        List<String> nsrdzdahSet = new ArrayList<>();
        Arrays.asList(nsrsbhArray).forEach(nsrsbh->{ //根据纳税人识别号寻找用户
            CktmsdabVO nsrxx = tlMapper.getNsrxxByNsrsbh(nsrsbh);
            if(nsrxx == null){
                throw new BusinessException(String.format("税号%s不存在，请检查",nsrsbh));
            }
            BigDecimal nsrdzdah = nsrxx.getNsrdzdah();
            nsrdzdahSet.add(nsrdzdah.toString());
        });
        if(!org.apache.shiro.util.CollectionUtils.isEmpty(nsrdzdahSet)){ //不为空
            StringBuffer sb = new StringBuffer();
            nsrdzdahSet.forEach(nsrdzdah->{
                sb.append(nsrdzdah);
                sb.append(",");
            });
            String s = sb.toString();
            lubenweinb = s.substring(0,s.length()-1);
        }
        return lubenweinb;
    }

    /**
     * (企业)企业通知发布管理（删除-更新启用标记为撤销）
     * @param dto
     */
    @Transactional
    public void qytzfbglDelete(NoticeMainIdsDTO dto) {
        String ids = dto.getIds();
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String idsArr[] = ids.split(",");
        for(String id : idsArr){
            Long noticeid = Long.parseLong(id);
            //删除税务通知主表
            Map paramMap = new HashMap();
            paramMap.put("id",noticeid);
            paramMap.put("qybj",TlConstUtil.NOTICE_QYBJ_CX);
            noticeMapper.updateQyNoticeMainQybjById(paramMap);
            //删除税务通知抄送表
            noticeMapper.deleteQyNoticeReceiverByNoticeid(noticeid);
            //删除税务通知附件表
            noticeMapper.deleteQyNoticeAttachByNoticeid(noticeid);

            //同步删除通知主表到云平台（低优先级）
            commonService.insertDtbsj(noticeid,"DelNoticeMainToYun2.0", 10);
        }
    }

    /**
     * (企业)企业通知发布管理-(发布-更新启用标记为发布）
     * @param dto
     */
    @Transactional
    public void qytzfbglPublish(NoticeMainIdsDTO dto) {
        String ids = dto.getIds();
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String idsArr[] = ids.split(",");
        SysUser user = commonService.getCurrentUser();
        for(String id : idsArr){
            //更新通知主表的标志-改为发布状态，和发布时间
            Long noticeid = Long.parseLong(id);
            Map paramMap = new HashMap();
            paramMap.put("id",noticeid);
            paramMap.put("qybj",TlConstUtil.NOTICE_QYBJ_FB);
            paramMap.put("release_czydm",user.getCzryDm());
            paramMap.put("release_user",user.getCzryMc());
            paramMap.put("release_swjgdm",user.getSwjgDm());
            noticeMapper.updateQyNoticeMainQybjById(paramMap);

            //(企业)根据主键修改通知转换表的发布信息
            paramMap.put("release_swjg",noticeMapper.getSwjgmcBySwjgdm(user.getSwjgDm()));
            noticeMapper.updateQySync2YunRelease(paramMap);

            //同步通知主表到云平台
            commonService.insertDtbsj(noticeid,"NoticeMainToYun2.0");
            //判断是否存在附件
            NoticeViewDTO viewDTO = new NoticeViewDTO();
            viewDTO.setNoticeid(noticeid);
            List<NoticeAttachVO> list = noticeMapper.queryNoticeQyAttachByNoticeid(viewDTO);
            if(!CollectionUtils.isEmpty(list)){
                //同步通知附件到云平台
                for (NoticeAttachVO vo :list){
                    commonService.insertDtbsj(vo.getId(),"NoticeAttachToYun2.0");
                }
            }
        }
    }

    /**
     * (企业)根据附件id删除企业通知附件
     * @return
     */
    public int deleteQyDocByDocId(Long fileid) {
        //根据附件id查询附件信息（主要获取通知id）
        FgNoticeQyAttach attach = noticeMapper.queryNoticeQyAttachById(fileid);
        //执行删除操作
        int rows = noticeMapper.deleteQyNoticeAttachById(fileid);
        //根据通知id查询附件是否存在
        NoticeViewDTO dto = new NoticeViewDTO();
        dto.setNoticeid(attach.getNoticeid());
        //查询通知是否还有附件
        List<NoticeAttachVO> list =  noticeMapper.queryNoticeQyAttachByNoticeid(dto) ;
        //如果不存在附件，更新通知主表附件标志为无
        if(CollectionUtils.isEmpty(list)){
            noticeMapper.updateQyExistUpfileById(attach.getNoticeid(),TlConstUtil.NOTICE_UPFILE_NO);
        }
        return rows;
    }

    /**
     * 通知提醒-前台未读通知
     * @return
     */
    public NoticeReceiptWdVO tztxWdtz() {
        NoticeReceiptWdVO vo = new NoticeReceiptWdVO();
        String czryDm = commonService.getCurrentUser().getCzryDm();//操作人员代码
        String swjgdm = commonService.getCurrentUser().getSwjgDm();//税务机关代码
        List<NoticeReceiptWdListVO> list = noticeMapper.tztxWdtz(czryDm,swjgdm);
        if(!CollectionUtils.isEmpty(list)){
            vo.setNum(list.size());
        }else {
            vo.setNum(0);
        }
        vo.setList(list);
        return vo;
    }

    /**
     * 通知提醒（一级查询）
     * @param dto
     * @return
     */
    public List<NoticeReceiptListVO> tztxcxFirst(NoticeReceiptListDTO dto) {
        dto.setCzrydm(commonService.getCurrentUser().getCzryDm());//操作人员代码
        dto.setSwjgdm(commonService.getCurrentUser().getSwjgDm());//税务机关代码
        List<NoticeReceiptListVO> list = noticeMapper.tztxcxFirst(dto);
        return list;
    }

    /**
     * 通知提醒（二级查询）
     * @param dto
     * @return
     */
    public NoticeReceiptViewVO tztxcxSecond(NoticeViewDTO dto) {
        NoticeReceiptViewVO vo = new NoticeReceiptViewVO();
        NoticeReceiptMainVO main = noticeMapper.queryNoticeSwMainByPrimary4Receipt(dto);
        List<NoticeAttachVO> attach = noticeMapper.queryNoticeSwAttachByNoticeid(dto);
        vo.setMain(main);
        vo.setAttach(attach);

        //根据通知id和操作人员代码判断回执表中是否存在记录，如果不存在，写入回执表
        int count = noticeMapper.queryNoticeSwReceiptByPrimary(dto.getNoticeid(),commonService.getCurrentUser().getCzryDm());
        if(count == 0){
            FgNoticeSwReceipt receipt = new FgNoticeSwReceipt();
            receipt.setNoticeid(dto.getNoticeid());
            receipt.setNsrsbh(commonService.getCurrentUser().getCzryDm());
            receipt.setReceiptTime(new Date());
            int rows = noticeMapper.insertSwReceipt(receipt);
            if(rows == 0){
                throw new BusinessException("通知置为【已读状态】出现错误！");
            }
        }
        return vo;
    }


    //批量导入Excle
    @Override
    public void importExcel(List<String[]> excels,String importType) {

        List<NoticeUpdateDTO> list=excelToNoticeUpdateDTO(excels,importType);

        if (TlConstUtil.QY_IMPORT_TYPE.equals(importType)){
            for (NoticeUpdateDTO str:list) {
                qytzfbglUpdate(str);
            }
        }else {
            for (NoticeUpdateDTO str:list) {
                swtzfbglUpdate(str);
            }
        }
    }

    /**
     * 通知发布管理-按税号/操作员代码定向发送：校验合法性
     * @param dto
     * @return
     */
    public List<NoticeCxxxVO> qytzfbglCheck(NoticeCheckDTO dto) {
        String type = dto.getType();
        String cxdxs = dto.getCsdxs();
        if(StringUtils.isBlank(type) || StringUtils.isBlank(cxdxs)){
            throw new BusinessException(ResultCode.REQ_DATA_EMPTT);
        }
        List<NoticeCxxxVO> list = new ArrayList<>();
        String cxdxsArr[] = cxdxs.split(",");
        for (String cxdx : cxdxsArr){
            if(StringUtils.isBlank(cxdx)){
                throw new BusinessException("不能输入空行！");
            }
            cxdx = cxdx.toUpperCase();
            String objvalMc = "";
            if(type.equals("1")){ //根据税号查询是否存在企业信息
                CktmsdabVO cktmsdabVO = tlMapper.getNsrxxByNsrsbh(cxdx);
                if(cktmsdabVO == null){
                    cktmsdabVO = tlMapper.getNsrxxByQyhgdm(cxdx);
                    if(cktmsdabVO == null){
                        throw new BusinessException("企业标识【" + cxdx + "】不存在，请核对！");
                    }
                    cxdx = cktmsdabVO.getNsrsbh();//数据库存储的为税号或社会信用代码
                }
                objvalMc = cktmsdabVO.getNsrmc();
            }else{
                SysUserVO userVo = tlMapper.getUserByCzrydm(cxdx);
                if(userVo == null){
                    throw new BusinessException("操作员代码【" + cxdx + "】不存在，请核对！");
                }
                objvalMc = userVo.getCzry_mc();
            }

            NoticeCxxxVO  vo = new NoticeCxxxVO();
            vo.setObjval(cxdx);
            vo.setObjvalMc(cxdx + " " + objvalMc);
            list.add(vo);
        }
        return list;
    }

    // 将Excel 转换成 NoticeUpdateDTO 类
    private List<NoticeUpdateDTO> excelToNoticeUpdateDTO(List<String[]> excels,String type) {
        SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd");//日期格式
        NoticeUpdateDTO model;
        List<NoticeUpdateDTO> models=new ArrayList<>();
        try {
            if (excels==null||excels.size()<2){
                throw new BusinessException("未获取到excel中数据，请检查导入文件");
            }
            for(int i=0;i<excels.size();i++){
                if(i==0){
                    continue;
                }
                String[] excel = excels.get(i);
                model = new NoticeUpdateDTO();

                if(StringUtils.isBlank(excel[0])){ //标题
                    String errmsg="第"+(i+1)+"行，第1列标题不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    SnippetUtils.checkLength(excel[0],"第"+(i+1)+"行，第1列标题",200);
                    model.setTitle(excel[0]);
                }

                if(StringUtils.isBlank(excel[1])){//内容
                    String errmsg="第"+(i+1)+"行，第2列正文不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    SnippetUtils.checkLength(excel[1],"第"+(i+1)+"行，第2列正文",4000);
                    model.setContent(excel[1]);
                }

                if(StringUtils.isBlank(excel[2])){ //通知对象
                    String errmsg="第"+(i+1)+"行，第3列通知对象不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    //校验长度
                    SnippetUtils.checkLength(excel[2],"第"+(i+1)+"行，第3列通知对象",20);
                    //校验通知对象的合法性
                    check(type,excel[2],"tzdx",i);
                    model.setObjval(excel[2].toUpperCase());
                }

                if(!StringUtils.isBlank(excel[3])){//抄送对象
                    //校验长度
                    SnippetUtils.checkLength(excel[3],"第"+(i+1)+"行，第4列抄送对象",2000);
                    //校验通知对象的合法性
                    check(type,excel[3],"csdx",i);
                    model.setCsdx(excel[3].toUpperCase());
                }

                if(StringUtils.isNotBlank(excel[4])){
                    try{
                        Date date = DateUtilSelf.transferString2Date(excel[4],DateUtilSelf.getPattern());
                        //判断有效期和当前时间做对比，如果小于，提示用户
                        if(date.before(new Date())){
                            throw new BusinessException("不能小于当前系统时间！");
                        }
                        model.setValid_time(sformat.format(date));
                    }catch (BusinessException e){
                        throw new BusinessException("第"+(i+1)+"行，第5列截止日期-" + e.getMsg());
                    }
                }

                // 设置发送类型为定向
                model.setNotitype(TlConstUtil.NOTICE_TYPE_DX);
                models.add(model);
            }
        }catch (Exception e){
            logger.error("通知-Excel数据处理发生异常：{}",e.getMessage(),e);
            throw new BusinessException(e.getMessage());
        }
        return models;
    }

    /**
     * 校验对象的合法性
     * @param noticeType
     * @param checkObj
     * @param objType
     * @param num
     */
    public void check(String noticeType,String checkObj,String objType,int num){
        String checkArr[] = SnippetUtils.transferChinese2English(checkObj).split(",");
        if(objType.equals("tzdx")){ //当为通知对象时，只能有一个
            if(checkArr != null && checkArr.length > 1){
                throw new BusinessException("通知对象不符合规范(不能含有逗号)");
            }
        }
        for (String check : checkArr){
            if(StringUtils.isBlank(check)){
                continue;
            }
            check = check.toUpperCase();
            if(noticeType.equals("1")){ //根据税号查询是否存在企业信息
                CktmsdabVO cktmsdabVO = tlMapper.getNsrxxByNsrsbh(check);
                if(cktmsdabVO == null){
                    String errmsg = "批量导入仅支持按税号定向发送通知, 第" +(num+1);
                    if(objType.equals("tzdx")){ //通知对象
                         errmsg = errmsg +"行，第3列通知对象：" +checkObj +" 不存在！(请录入正确的税号)";
                    }else{//抄送对象
                         errmsg = errmsg +"行，第4列抄送对象：" +checkObj +" 不存在！(请录入正确的税号，如果有多个，中间以逗号隔开)";
                    }
                    throw new BusinessException(errmsg);
                }
            }else{//根据操作员代码查询操作员信息
                SysUserVO userVo = tlMapper.getUserByCzrydm(check);
                if(userVo == null){
                    String errmsg = "批量导入仅支持按操作员代码定向发送通知, 第" +(num+1);
                    if(objType.equals("tzdx")){ //通知对象
                        errmsg = errmsg +"行，第3列通知对象：" +checkObj +" 不存在！(请录入正确的操作员代码)";
                    }else{//抄送对象
                        errmsg = errmsg +"行，第4列抄送对象：" +checkObj +" 不存在！(请录入正确的操作员代码，如果有多个，中间以逗号隔开)";
                    }
                    throw new BusinessException(errmsg);
                }
            }
        }
    }

}
