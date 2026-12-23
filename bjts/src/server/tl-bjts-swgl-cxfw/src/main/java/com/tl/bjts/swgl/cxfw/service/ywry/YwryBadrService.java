package com.tl.bjts.swgl.cxfw.service.ywry;

import java.math.BigDecimal;
import java.util.List;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrHandleDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntPickVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrPhotoVO;

/**
 * 说明：备案确认管理（税务端待办工作台）业务服务
 * 说明：数据源均为 TL_TSSH，由实现类上的 @TargetDataSource 切换
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryBadrService {

    /**
     * 分组待办计数（待确认 / 待回退申请 / 待备任务 / 全部）
     */
    YwryBadrCountVO countGroup(YwryBadrDTO dto);

    /**
     * 待办列表查询
     */
    List<YwryBadrListVO> queryList(YwryBadrDTO dto);

    /**
     * 待办列表计数（导出条数校验、留痕条数记录）
     */
    int countList(YwryBadrDTO dto);

    /**
     * 确认弹窗详情
     */
    YwryBadrListVO detail(BigDecimal baId, String qxdm);

    /**
     * 证件照片查看：读取 OSS 中的照片并以 Base64 返回
     */
    YwryBadrPhotoVO photo(BigDecimal baId, String qxdm);

    /**
     * 关联企业清单（按业务员证件号码归集）
     */
    List<YwryBadrEntVO> entList(String zjhm, String qxdm);

    /**
     * 按企业筛选弹框：按企业聚合待确认 / 待回退 / 待备任务三个待办数
     * 说明：与菜单二的企业视角聚合同源，SQL 统一收敛在 YwryQueryMapper
     */
    List<YwryBadrEntPickVO> entPick(YwryQueryDTO dto);

    /**
     * 确认备案：状态由待确认置为已备案
     */
    int confirm(YwryBadrHandleDTO dto);

    /**
     * 税务主动回退：状态回到未备案，由企业重新提交
     */
    int returnBa(YwryBadrHandleDTO dto);

    /**
     * 受理企业回退申请：回退申请置已受理，备案状态回到未备案
     * 说明：受理时须填写回退原因（htyy），该值作为最近一次回退原因写入备案主表与受理留痕
     */
    int accept(YwryBadrHandleDTO dto);

    /**
     * 驳回企业回退申请
     */
    int reject(YwryBadrHandleDTO dto);
}
