package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxAtfxtzAuthVO;

/**
 * @author : sxf
 * @description : 案头分析 数据权限校验接口
 * @date : 2025/10/28 18:06
 */
public interface IAtfxGlsjAuthService {

    /**
     * 案头分析台账数据权限校验
     * @param model
     * @param user
     * @return
     */
    AtfxAtfxtzAuthVO atfxtzAuth(AtfxGlsjDataTzModel model, SysUser user);

    /**
     * 案头分析台账审批权限校验
     * @param model
     * @param user
     * @return 1：有；0：没有
     */
    String atfxtzAuthSp(AtfxGlsjDataTzModel model, SysUser user);

    /**
     * 案头分析台账下钻数据查看权限校验
     * @param model
     * @param user
     * @return 1：有；0：没有
     */
    String atfxtzAuthCk(AtfxGlsjDataTzModel model, SysUser user);
}
