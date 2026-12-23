package com.tl.bjts.swgl.cxfw.service.ajxx;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxFlowDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxGxkListVO;

/**
 * 说明：案件信息共享库业务服务
 * 说明：数据源 TL_TSSH；状态由后端按接口功能赋值；流转做层级+状态双重校验
 * 作者：Mamf
 * 日期：2026-11-27
 */
public interface AjxxService {

    /** 传递单列表（含骗税手法名称翻译） */
    List<AjxxCdListVO> queryCdList(AjxxQueryDTO dto);

    /** 共享库列表（含骗税手法名称翻译） */
    List<AjxxGxkListVO> queryGxkList(AjxxQueryDTO dto);

    /** 详情（传递单/共享库共用）；qxdm 为登录人权限机关前缀，用于归属托底校验 */
    AjxxCdDetailVO detail(String jcajxxuuid, String qxdm);

    /** 区县局补充保存：置状态1 */
    int save(AjxxSaveDTO dto);

    /** 区县局上报：校验完整后置状态2 */
    int submit(AjxxSaveDTO dto);

    /** 地市局审核-回退：审核意见必填，置状态3 */
    int dsjReturn(AjxxFlowDTO dto);

    /** 地市局审核-上报：置状态4 */
    int dsjSubmit(AjxxFlowDTO dto);

    /** 省局复核-回退：复核意见必填，置状态5 */
    int sjReturn(AjxxFlowDTO dto);

    /** 省局复核-归档确认：置状态6 */
    int sjConfirm(AjxxFlowDTO dto);

    /** 上传案件剖析报告，转存 OSS 并回填路径，返回存储路径 */
    String uploadAttach(String jcajxxuuid, byte[] data, String originalName, String qxdm, String czrDm);

    /** 查看案件剖析报告：从 OSS 读取 PDF 字节流返回（由调用方写入响应流） */
    byte[] viewAttach(String jcajxxuuid);

    /** 删除案件剖析报告，删除 OSS 对象并清空路径 */
    void deleteAttach(String jcajxxuuid, String qxdm);
}
