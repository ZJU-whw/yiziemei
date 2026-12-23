package com.tl.bjts.swgl.cxfw.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryArchiveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;

/**
 * 说明：档案信息库（税务端第三个菜单）查询 Mapper
 * 说明：列表与详情读 YWRY_DA（全省归并），tab1 读 YWRY_BA、tab2 读 YWRY_FXMK，均不限辖区
 * 说明：与 MyBatis Generator 生成的 Mapper 分开存放，避免重新生成时被覆盖
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryDaMapper {

    /** 档案列表查询（YWRY_DA，全省归并） */
    List<YwryArchiveListVO> queryArchiveList(YwryArchiveDTO dto);

    /** 档案详情头部 + 四计数（YWRY_DA，按证件号码） */
    YwryArchiveDetailVO queryArchiveDetail(@Param("zjhm") String zjhm);

    /** tab1 备案信息：该证件号码名下全部备案记录（全省，不做辖区过滤） */
    List<YwryQueryBaVO> queryBaListByZjhm(@Param("zjhm") String zjhm);

    /** tab2 风险名库记录：该证件号码名下全部名库记录（含全部有效状态） */
    List<YwryFxmkRowVO> queryFxmkListByZjhm(@Param("zjhm") String zjhm);
}
