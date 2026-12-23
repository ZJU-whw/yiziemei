package com.tl.bjts.swgl.cxfw.service.ywry;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryArchiveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryArchiveListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;

/**
 * 说明：档案信息库（税务端第三个菜单）查询服务
 * 说明：全省归并口径，不做辖区过滤；纯查询，无写操作
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryDaService {

    /** 档案列表 */
    List<YwryArchiveListVO> queryArchiveList(YwryArchiveDTO dto);

    /** 档案详情头部 + 四计数 */
    YwryArchiveDetailVO detail(String zjhm);

    /** 详情 tab1 备案信息 */
    List<YwryQueryBaVO> baList(String zjhm);

    /** 详情 tab2 风险名库记录 */
    List<YwryFxmkRowVO> fxmkList(String zjhm);
}
