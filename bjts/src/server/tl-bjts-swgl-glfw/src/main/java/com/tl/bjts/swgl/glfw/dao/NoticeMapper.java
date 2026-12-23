package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.notice.*;
import com.tl.bjts.swgl.glfw.model.dto.notice.NoticeListDTO;
import com.tl.bjts.swgl.glfw.model.dto.notice.NoticeViewDTO;
import com.tl.bjts.swgl.glfw.model.dto.notice.receipt.NoticeReceiptListDTO;
import com.tl.bjts.swgl.glfw.model.vo.notice.*;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptListVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptMainVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptWdListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;


/**
 * 说明：通知mapper
 * 作者：李坤
 * 时间：2/15/20
 */
@Repository
public interface NoticeMapper {
    /**
     * （税务）税务历史通知查询（一级查询）
     * @param dto
     * @return
     */
    List<NoticeListVO> querySwlstzFirst(NoticeListDTO dto);

    /**
     * （税务）税务历史通知查询（二级查询）-查询主表信息
     * @param dto
     * @return
     */
    NoticeMainVO queryNoticeSwMainByPrimary(NoticeViewDTO dto);

    /**
     * （税务）税务历史通知查询（二级查询）-查询抄送表信息
     * @param dto
     * @return
     */
    List<NoticeCxxxVO> queryNoticeSwCsxxByNoticeid(NoticeViewDTO dto);

    /**
     * （税务）税务历史通知查询（二级查询）-查询附件
     * @param dto
     * @return
     */
    List<NoticeAttachVO> queryNoticeSwAttachByNoticeid(NoticeViewDTO dto);

    /**
     * （税务）根据附件id查询税务通知附件信息
     * @param id
     * @return
     */
    FgNoticeSwAttach queryNoticeSwAttachById(Long id);

    /**
     * （税务）插入税务通知附件
     * @param noticeSwAttach
     * @return
     */
    int insertSwAttach(FgNoticeSwAttach noticeSwAttach);

    /**
     * （税务）根据通知主键更新附件标志
     * @param id
     * @param exist_upfile
     * @return
     */
    int updateSwExistUpfileById(@Param("id") Long id, @Param("exist_upfile") String exist_upfile);

    /**
     * 根据税务机关代码查找税务机关名称
     * @param swjgdm
     * @return
     */
    String getSwjgmcBySwjgdm(String swjgdm);

    /**
     * 根据纳税人识别号查询纳税人名称
     * @param nsrsbh
     * @return
     */
    String getNsrmcByNsrsbh(String nsrsbh);

    /**
     * （税务）税务历史通知查询（一级查询）
     * @param dto
     * @return
     */
    List<NoticeListVO> queryQylstzFirst(NoticeListDTO dto);

    /**
     * (税务)插入税务通知主表数据
     * @param noticeSwMain
     * @return
     */
    int insertSwNoticeMain(FgNoticeSwMain noticeSwMain);

    /**
     * (税务)更新税务通知主表数据
     * @param noticeSwMain
     * @return
     */
    int updateSwNoticeMain(FgNoticeSwMain noticeSwMain);

    /**
     * (税务)插入税务通知抄送数据
     * @param noticeSwReceiver
     * @return
     */
    int insertSwNoticeReceiver(FgNoticeSwReceiver noticeSwReceiver);


    /**
     * (税务)根据通知id删除税务通知抄送表
     * @param noticeid
     * @return
     */
    int deleteSwNoticeReceiverByNoticeid(Long noticeid);


    /**
     * (税务)根据通知id删除税务通知附件表
     * @param noticeid
     * @return
     */
    int deleteSwNoticeAttachByNoticeid(Long noticeid);

    /**
     * (税务)根据附件id删除税务通知附件
     * @param fileid
     * @return
     */
    int deleteSwNoticeAttachById(Long fileid);

    /**
     * (税务)税务通知-更具id 更新qybj为撤销
     * @param paramMap
     * @return
     */
    int updateSwNoticeMainQybjById(Map paramMap);

    /**
     * (企业)插入企业通知主表数据
     * @param noticeQyMain
     * @return
     */
    int insertQyNoticeMain(FgNoticeQyMain noticeQyMain);

    /**
     * (企业)更新企业通知主表数据
     * @param noticeQyMain
     * @return
     */
    int updateQyNoticeMain(FgNoticeQyMain noticeQyMain);

    /**
     * (企业)根据通知id删除企业通知抄送表
     * @param noticeid
     * @return
     */
    int deleteQyNoticeReceiverByNoticeid(Long noticeid);


    /**
     * (企业)插入税务通知抄送数据
     * @param noticeQyReceiver
     * @return
     */
    int insertQyNoticeReceiver(FgNoticeQyReceiver noticeQyReceiver);

    /**
     * (企业)企业通知-更具id 更新qybj
     * @param paramMap
     * @return
     */
    int updateQyNoticeMainQybjById(Map paramMap);

    /**
     * (企业)根据主键修改通知转换表的发布信息
     * @param paramMap
     * @return
     */
    int updateQySync2YunRelease(Map paramMap);

    /**
     * (企业)根据通知id删除企业通知附件表
     * @param noticeid
     * @return
     */
    int deleteQyNoticeAttachByNoticeid(Long noticeid);


    /**
     * (企业)根据附件id删除企业通知附件
     * @param fileid
     * @return
     */
    int deleteQyNoticeAttachById(Long fileid);

    /**
     * （企业）历史通知查询（二级查询）-查询主表信息
     * @param dto
     * @return
     */
    NoticeMainVO queryNoticeQyMainByPrimary(NoticeViewDTO dto);

    /**
     * （企业）历史通知查询（二级查询）-查询抄送表信息
     * @param dto
     * @return
     */
    List<NoticeCxxxVO> queryNoticeQyCsxxByNoticeid(NoticeViewDTO dto);

    /**
     * （企业）历史通知查询（二级查询）-查询附件
     * @param dto
     * @return
     */
    List<NoticeAttachVO> queryNoticeQyAttachByNoticeid(NoticeViewDTO dto);

    /**
     * （企业）根据附件id查询企业通知附件信息
     * @param id
     * @return
     */
    FgNoticeQyAttach queryNoticeQyAttachById(Long id);

    /**
     * （企业）插入企业通知附件
     * @param noticeQyAttach
     * @return
     */
    int insertQyAttach(FgNoticeQyAttach noticeQyAttach);

    /**
     * （企业）根据通知主键更新附件标志
     * @param id
     * @param exist_upfile
     * @return
     */
    int updateQyExistUpfileById(@Param("id") Long id, @Param("exist_upfile") String exist_upfile);

    /**
     * 通知提醒-前台未读通知
     * @param czrydm  操作人员代码
     * @param swjgdm  税务机关代码
     * @return
     */
    List<NoticeReceiptWdListVO> tztxWdtz(@Param("czrydm") String czrydm, @Param("swjgdm") String swjgdm);

    /**
     *消息提醒（一级查询）
     * @param dto
     * @return
     */
    List<NoticeReceiptListVO> tztxcxFirst(NoticeReceiptListDTO dto);


    /**
     * 消息提醒（二级查询）-根据通知id查询通知主表信息
     * @param dto
     * @return
     */
    NoticeReceiptMainVO queryNoticeSwMainByPrimary4Receipt(NoticeViewDTO dto);

    /**
     * 根据主键查找税务通知回执表是否存在记录
     * @param noticeid  通知id
     * @param czrydm  操作人员代码
     * @return
     */
    Integer queryNoticeSwReceiptByPrimary(@Param("noticeid") Long noticeid, @Param("czrydm") String czrydm);

    /**
     * （税务）写入回执表
     * @param noticeSwReceipt
     * @return
     */
    int insertSwReceipt(FgNoticeSwReceipt noticeSwReceipt);

    /**
     * （企业）写入通知转换表
     * @param noticeQySync2Yun
     * @return
     */
    int insertNoticeQySync2Yun(FgNoticeQySync2Yun noticeQySync2Yun);

    /**
     * (企业)更新通知转换表
     * @param noticeQySync2Yun
     * @return
     */
    int updateNoticeQySync2Yun (FgNoticeQySync2Yun noticeQySync2Yun);


}
