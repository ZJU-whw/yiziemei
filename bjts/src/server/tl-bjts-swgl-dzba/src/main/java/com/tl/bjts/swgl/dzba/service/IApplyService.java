package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.ApplyProfile;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyNotQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectQybsDTO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyNotQueryVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @描述: 资格申请接口
 * @作者: likun
 * @时间: 2021/3/8 18:06
 */
@Service
public interface IApplyService{

    /**
     * 查询资格申请列表
     * @param dto ApplyQueryDTO
     * @return   List<ApplyQueryVO>
     */
    List<ApplyQueryVO> queryApplyList(ApplyQueryDTO dto);


    /**
     * 资格申请记录数
     * @param dto ApplyQueryDTO
     * @return 记录数
     */
    Long queryApplyCount(ApplyQueryDTO dto);

    /**
     * 资格申请审核
     * @param id
     */
    void applyVerity(Long id);

    /**
     * 资格申请撤销
     * @param id
     */
    void applyWithdraw(Long id);

    /**
     *  未开通数字化单证备案企业查询 -查询
     * @param dto
     * @return
     */
    List<ApplyNotQueryVO> listApplyNot(ApplyNotQueryDTO dto);

    /**
     *  企业是否开通单证备案
     * @param dto {企业标识-税号或社会信用代码}
     * @return
     */
    String whetherNsrxxApply(InspectQybsDTO dto);

    /**
     *  根据税号获取单证备案登记表信息
     * @param nsrsbh 税号
     * @return
     */
    ApplyProfile getEdocApplyByNsrsbh (String nsrsbh);

    /**
     * 保存单证申请信息
     * @param content
     */
    String saveEdocApply(String content);

    /**
     *  更新备案登记表联系人信息
     * @param content
     */
    void updateEdocApplyLxr(String nsrsbh, String content);

}
