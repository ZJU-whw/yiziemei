package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeQyAttach;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeQyMain;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeSwAttach;
import com.tl.bjts.swgl.glfw.model.dto.notice.*;
import com.tl.bjts.swgl.glfw.model.dto.notice.receipt.NoticeReceiptListDTO;
import com.tl.bjts.swgl.glfw.model.vo.notice.*;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptListVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptViewVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.receipt.NoticeReceiptWdVO;

import java.util.List;

/**
 * 说明：通知服务接口
 * 作者：李坤
 * 时间：2/15/20
 */
public interface NoticeService {
    /**
     * （税务）税务历史通知查询（一级查询）
     * @param dto
     * @return
     */
    List<NoticeListVO> querySwlstzFirst(NoticeListDTO dto);

    /**
     * （税务）税务历史通知查询（二级查询）
     * @param dto
     * @return
     */
    NoticeViewVO querySwlstzSecond(NoticeViewDTO dto);

    /**
     * （税务）税务通知发布管理（新增/更新）
     * @param dto
     * @return
     */
    NoticeUpdateVO swtzfbglUpdate(NoticeUpdateDTO dto);

    /**
     * （税务）税务通知发布管理（删除）
     * @param dto
     * @return
     */
    void swtzfbglDelete(NoticeMainIdsDTO dto);

    /**
     * （税务）税务通知发布管理（发布）
     * @param dto
     * @return
     */
    void swtzfbglPublish(NoticeMainIdsDTO dto);

    /**
     * （税务）根据通知id查询税务通知附件信息
     * @param notice
     * @return
     */
    FgNoticeSwAttach queryNoticeSwAttachById(Long notice);

    /**
     * （企业）企业历史通知查询（一级查询）
     * @param dto
     * @return
     */
    List<NoticeListVO> queryQylstzFirst(NoticeListDTO dto);

    /**
     * （税务）插入税务通知附件
     * @param list
     */
    void inertSwAttach(List<FgNoticeSwAttach> list,Long id);

    /**
     * （企业）企业历史通知查询（二级查询）
     * @param dto
     * @return
     */
    NoticeViewVO queryQylstzSecond(NoticeViewDTO dto);

    /**
     * （企业）根据通知id查询企业通知附件信息
     * @param notice
     * @return
     */
    FgNoticeQyAttach queryNoticeQyAttachById(Long notice);

    /**
     * （企业）插入企业通知附件
     * @param list
     */
    void inertQyAttach(List<FgNoticeQyAttach> list,Long id);

    /**
     * （税务）根据附件id删除税务通知附件信息
     * @return
     */
    int deleteSwDocByDocId(Long fileid);


    /**
     * （企业）企业通知发布管理（新增/更新）
     * @param dto
     * @return
     */
    NoticeUpdateVO qytzfbglUpdate(NoticeUpdateDTO dto);

    /**
     * （企业）企业通知发布管理（删除）
     * @param dto
     * @return
     */
    void qytzfbglDelete(NoticeMainIdsDTO dto);

    /**
     * （企业）企业通知发布管理（发布）
     * @param dto
     * @return
     */
    void qytzfbglPublish(NoticeMainIdsDTO dto);

    /**
     * （企业）根据附件id删除企业通知附件信息
     * @return
     */
    int deleteQyDocByDocId(Long fileid);

    /**
     * 通知提醒-前台未读通知
     * @return
     */
    NoticeReceiptWdVO tztxWdtz();

    /**
     * 消息提醒（一级查询）
     * @param dto
     * @return
     */
    List<NoticeReceiptListVO> tztxcxFirst(NoticeReceiptListDTO dto);

    /**
     * 消息提醒（二级查询）
     * @param dto
     * @return
     */
   NoticeReceiptViewVO tztxcxSecond(NoticeViewDTO dto);

    /**
     * 批量导入通知
     * @param excels
     * @param importType
     */
    void importExcel(List<String[]> excels,String importType);

    /**
     * 通知发布管理-按税号/操作员代码定向发送：校验合法性
     * @param dto
     * @return
     */
    List<NoticeCxxxVO> qytzfbglCheck(NoticeCheckDTO dto);

}
