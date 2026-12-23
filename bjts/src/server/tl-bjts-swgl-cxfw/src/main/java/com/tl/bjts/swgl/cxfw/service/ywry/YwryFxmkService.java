package com.tl.bjts.swgl.cxfw.service.ywry;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkReleaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLookupVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLsVO;

/**
 * 说明：风险名库（税务端第四个菜单）业务服务
 * 说明：录入即生效、无审核层级；修改/撤销仅限本机关录入的有效记录；写操作均留痕并刷新 DA.FXMKSL
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryFxmkService {

    /** 名库列表：按证件号码归并，含展开明细 */
    List<YwryFxmkListVO> queryList(FxmkQueryDTO dto);

    /** 录入弹窗带出：返回本辖区已备案企业清单（一行一企业），供选定单一企业 */
    List<YwryFxmkLookupVO> lookup(String zjhm, String qxdm);

    /** 添加风险记录 */
    int add(FxmkSaveDTO dto);

    /** 修改风险记录（仅本机关录入的有效记录） */
    int update(FxmkSaveDTO dto);

    /** 解除/撤销风险记录（一期统一记 FXZT='3'） */
    int release(FxmkReleaseDTO dto);

    /** 历史留痕 */
    List<YwryFxmkLsVO> history(String zjhm);

    /** 期满自动退出：过期有效记录置 4 并刷新受影响业务员的 DA.FXMKSL，供定时任务调用 */
    int expireAndRefresh();
}
