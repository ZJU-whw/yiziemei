package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzTzztEnum;
import com.tl.bjts.swgl.cxfw.model.enu.YesOrNoStrEnum;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxAtfxtzAuthVO;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjAuthService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Objects;
import java.util.Set;

/**
 * @author : sxf
 * @description : 案头分析 数据权限校验接口实现类
 * @date : 2025/10/28 18:12
 */
@Service
public class AtfxGlsjAuthServiceImpl implements IAtfxGlsjAuthService {

    @Autowired
    private AuthService authService;

    @Override
    public AtfxAtfxtzAuthVO atfxtzAuth(AtfxGlsjDataTzModel model, SysUser user) {
        AtfxAtfxtzAuthVO rtn = new AtfxAtfxtzAuthVO();
        rtn.setSpFlag(this.atfxtzAuthSp(model, user));
        rtn.setCkFlag(this.atfxtzAuthCk(model, user));
        return rtn;
    }

    @Override
    public String atfxtzAuthSp(AtfxGlsjDataTzModel model, SysUser user) {
        String rtn = YesOrNoStrEnum.否.getCode();
        if (null == user) {
            return rtn;
        }
        if (null != model && !Objects.equals(model.getCzrySwjgDm(), user.getSwjgDm())) {
            return rtn;
        }
        //是否有审批权限
        String czryDm = user.getCzryDm();
        SimpleAuthorizationInfo authInfo = authService.getAuthInfo(czryDm);
        Set<String> permList = authInfo.getStringPermissions();
        if (!CollectionUtils.isEmpty(permList)) {
            if(permList.contains(PerConst.F_ATFXTZ_SP)){
                rtn = YesOrNoStrEnum.是.getCode();
            }
        }
        return rtn;
    }

    @Override
    public String atfxtzAuthCk(AtfxGlsjDataTzModel model, SysUser user) {
        String rtn = YesOrNoStrEnum.否.getCode();
        if (null == model || null == user) {
            return rtn;
        }
        String czryDm = user.getCzryDm();
        if (StringUtils.isBlank(czryDm)) {
            return rtn;
        }
        String tzzt = model.getTzzt();
        /*
            ----1.用户为申请人、共同分析人员、审批人身份三者之一
            ----2.数据状态为 “案头分析”、“出具报告”、“已发放” 之一
         */
        if (AtfxGlsjDataTzTzztEnum.CK_LIST.contains(tzzt)) {
            if (Objects.equals(model.getSqrDm(), czryDm) || Objects.equals(model.getFxr2Dm(), czryDm)
                    || Objects.equals(model.getSprDm(), czryDm)) {
                rtn = YesOrNoStrEnum.是.getCode();
            }
        }
        return rtn;
    }
}
