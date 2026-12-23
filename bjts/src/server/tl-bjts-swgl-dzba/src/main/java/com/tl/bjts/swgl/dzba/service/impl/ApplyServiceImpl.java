package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.ApplyMapper;
import com.tl.bjts.swgl.dzba.dao.profile.ApplyProfileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.domain.ApplyProfile;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyNotQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplySaveDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.RpcApplyUpdateDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectQybsDTO;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyNotQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyQueryVO;
import com.tl.bjts.swgl.dzba.service.IApplyService;
import com.tl.bjts.swgl.dzba.utils.GsonUtilsSelf;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * @描述: 资格申请服务
 * @作者: likun
 * @时间: 2021/3/8 18:07
 */
@Service
public class ApplyServiceImpl  implements IApplyService{
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    ApplyMapper applyMapper;
    @Autowired
    ApplyProfileMapper applyProfileMapper;
    @Autowired
    CommonService commonService;
    @Autowired
    AppProperties appProperties;
    @Autowired
    TPCommonService tpCommonService;

    public ApplyServiceImpl (){
    }


    @Override
    public List<ApplyQueryVO> queryApplyList(ApplyQueryDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return applyMapper.queryApplyList(dto);
    }

    @Override
    public Long queryApplyCount(ApplyQueryDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        return applyMapper.queryApplyList_Stat(dto);
    }

    @Override
    @Transactional
    public void applyVerity(Long id) {
        int count = applyMapper.updateResultById(id, TlConstUtil.APPLY_RESULT_PASS);
        if(count == 0){
            throw new BusinessException(ResultCode.APP_UPDATE_ERROR);
        }

    }

    @Override
    @Transactional
    public void applyWithdraw(Long id) {
        int count = applyMapper.updateResultById(id, TlConstUtil.APPLY_RESULT_REJECT);
        if(count == 0){
            throw new BusinessException(ResultCode.APP_UPDATE_ERROR);
        }
    }

    @Override
    public List<ApplyNotQueryVO> listApplyNot(ApplyNotQueryDTO dto) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        dto.setDbUserBjts(dbUserBjts);
        // 设置局端tssh用户前缀
        dto.setDbUserTssh(appProperties.getDbUserTssh());
        List<ApplyNotQueryVO>  retList = applyMapper.listApplyNot(dto);
        return retList;
    }

    @Override
    public String whetherNsrxxApply(InspectQybsDTO dto) {
        String nsrsbh = dto.getQybs();
        ApplyProfile applyProfile = getEdocApplyByNsrsbh(nsrsbh);
        if (null == applyProfile) {
            return TlConstUtil.WHETHER_NO;
        }
        return TlConstUtil.WHETHER_YES;
    }

    /**
     *  根据税号获取单证备案登记表信息
     * @param nsrsbh 税号
     * @return
     */
    @Override
    public ApplyProfile getEdocApplyByNsrsbh (String nsrsbh) {
        ApplyProfile applyProfileReq = new ApplyProfile();
        applyProfileReq.setNsrsbh(nsrsbh);
        applyProfileReq.setResult(TlConstUtil.APPLY_RESULT_PASS);
        List<ApplyProfile> applyProfileList = applyProfileMapper.select(applyProfileReq);
        if(!CollectionUtils.isEmpty(applyProfileList)){
           return applyProfileList.get(0);
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String saveEdocApply(String content) {
        ApplySaveDTO saveDto = GsonUtils.getDefaultGson().fromJson(content, ApplySaveDTO.class);
        if (saveDto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        AnnoUtil.checkParam(saveDto);

        ApplyProfile  applyProfile = new ApplyProfile();
        applyProfile.setNsrsbh(saveDto.getNsrsbh());
        // 登记表可能存在数据，先删除
        applyProfileMapper.delete(applyProfile);

        /**
         *  易税云发起的单证申请主键是传递而来
         *  这里从电子税务局特色应用而来，没有传递主键，而是使用自维护序列，为了不与易税云主键冲突，取值为负
         */
        Long applyId = tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_APPLY);
        applyProfile.setId(BigDecimal.valueOf(-applyId));
        applyProfile.setApplyTime(saveDto.getApplyTime() != null ? saveDto.getApplyTime() : CommonService.getCurrentTime());
        applyProfile.setResult(TlConstUtil.APPLY_RESULT_APPLIED);
        applyProfile.setConcacts(saveDto.getContacts());
        applyProfile.setTel(saveDto.getTel());
        applyProfile.setAddress(saveDto.getAddress());

        //资格申请自动审核
        applyProfile.setResult(TlConstUtil.APPLY_RESULT_PASS);
        applyProfile.setAuditTime(CommonService.getCurrentTime());
        applyProfileMapper.insertSelective(applyProfile);
        return GsonUtilsSelf.toJson(new SimpleResult<>());
    }

    @Override
    public void updateEdocApplyLxr(String nsrsbh, String content) {
        RpcApplyUpdateDTO updateDto = GsonUtils.getDefaultGson().fromJson(content, RpcApplyUpdateDTO.class);
        if (updateDto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        AnnoUtil.checkParam(updateDto);
        if (StringUtils.isBlank(nsrsbh)) {
            nsrsbh = updateDto.getNsrsbh();
        }
        if (StringUtils.isBlank(nsrsbh)) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        ApplyProfile  applyProfile = new ApplyProfile();
        applyProfile.setNsrsbh(nsrsbh);
        ApplyProfile applyResulet = getEdocApplyByNsrsbh(nsrsbh);
        if (applyResulet == null) {
            logger.warn("更新单证申请联系人信息，未找到对应的单证申请信息，nsrsbh={}", nsrsbh);
            return;
        }

        // 更新联系人信息
        applyProfile.setId(applyResulet.getId());
        applyProfile.setConcacts(updateDto.getContacts());
        applyProfile.setTel(updateDto.getTel());
        applyProfile.setAddress(updateDto.getAddress());
        applyProfileMapper.updateByPrimaryKeySelective(applyProfile);
    }

}
