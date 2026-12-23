package com.tl.bjts.swgl.cxfw.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxFlowDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxGxkListVO;

/**
 * 说明：案件信息共享库 Mapper
 * 说明：数据源 TL_TSSH.RCGL_AJXXCDD；主体字段由中台回填，本处仅列表/详情/流转/附件的读写
 * 作者：Mamf
 * 日期：2026-11-27
 */
public interface RcglAjxxcdMapper {

    /** 传递单列表：状态≠6，按权限前缀过滤 */
    List<AjxxCdListVO> queryCdList(AjxxQueryDTO dto);

    /** 共享库列表：状态=6，全省可检索 */
    List<AjxxGxkListVO> queryGxkList(AjxxQueryDTO dto);

    /** 传递单/共享库详情；qxdm 非空时按退税税务机关前缀做归属托底过滤 */
    AjxxCdDetailVO selectDetail(@Param("jcajxxuuid") String jcajxxuuid, @Param("qxdm") String qxdm);

    /** 按主键取整行（流转前置状态与归属校验） */
    RcglAjxxcdModel selectById(@Param("jcajxxuuid") String jcajxxuuid);

    /** 区县局补充保存/上报：更新补充资料并置目标状态；expectZt 为期望前态（CAS，防并发覆盖） */
    int updateSupplement(@Param("d") AjxxSaveDTO dto, @Param("zt") String zt, @Param("expectZt") String expectZt);

    /** 地市局审核：更新审核意见/审核人/审核日期并置目标状态；expectZt 为期望前态（CAS） */
    int updateAudit(@Param("d") AjxxFlowDTO dto, @Param("zt") String zt, @Param("expectZt") String expectZt);

    /** 省局复核：更新复核意见/复核人/复核日期并置目标状态；expectZt 为期望前态（CAS） */
    int updateReview(@Param("d") AjxxFlowDTO dto, @Param("zt") String zt, @Param("expectZt") String expectZt);

    /** 上传/更新案件剖析报告附件路径 */
    int updateAttach(@Param("jcajxxuuid") String jcajxxuuid, @Param("ajpxbg") String ajpxbg);

    /** 删除案件剖析报告附件（清空路径） */
    int clearAttach(@Param("jcajxxuuid") String jcajxxuuid);

    /** 中台提取：新增初始传递单（状态0，CJRQ=SYSDATE） */
    int insertInitial(RcglAjxxcdModel m);

    /** 中台提取：已存在时仅更新结案日期 JARQ */
    int updateJarqOnly(@Param("jcajxxuuid") String jcajxxuuid, @Param("jarq") Date jarq);
}
