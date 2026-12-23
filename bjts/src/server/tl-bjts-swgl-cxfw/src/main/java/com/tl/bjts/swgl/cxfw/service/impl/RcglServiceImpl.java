package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.RcglSdqyModelMapper;
import com.tl.bjts.swgl.cxfw.dao.TlFxglMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.RcglSdqyModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.GlxtBbShxtDjxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.NsrmcDjxhVo;
import com.tl.bjts.swgl.cxfw.service.RcglService;
import com.tl.common.ext.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @description 日常管理服务类
 * @author: Mamf
 * @date: 2024/10/16 18:54
 */
@Service
public class RcglServiceImpl implements RcglService{

    /**
     * 启用标志-YN (Y-启用，N-注销)
     */
    public static final Map<String,String> QYBZ_YN = new HashMap<String,String>(){{
        put("Y","Y");
        put("N","N");
    }};

    @Autowired
    TlMapper tlMapper;

    @Autowired
    TlFxglMapper fxglMapper;

    @Autowired
    RcglSdqyModelMapper rcglSdqyModelMapper;

    @Autowired
    CommonService commonService;

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List querySdqyList(SdqyDTO dto) {

        return tlMapper.selectSdqyList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void updteSdqyList(SdqyUpdateDTO dto) {

        for (Long aid : dto.getIds()) {
            Example ep = new Example(RcglSdqyModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("id",aid);
            criteria.andEqualTo("swjgdm",dto.getSwjgdm());

            RcglSdqyModel sdqyModel = new RcglSdqyModel();
            sdqyModel.setUptime(new Date());
            sdqyModel.setQybj(dto.getQybj());

            rcglSdqyModelMapper.updateByExampleSelective(sdqyModel,ep);

        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void saveSdqyList(List<RcglSdqyModel> list, SysUser currentUser) {
        //校验文档中是否存在相同的企业税号
        Map<String,Long> map = list.stream()
                .collect(Collectors.groupingBy(RcglSdqyModel::getNsrsbh,Collectors.counting()));
        if(map.size() < list.size()){
            List<String> qysbhs = new ArrayList<>();
            for (Map.Entry<String,Long> entry : map.entrySet()){
                if(entry.getValue() != 1){
                    qysbhs.add(entry.getKey());
                }
            }
            String str = qysbhs.stream().collect(Collectors.joining(","));
            throw new BusinessException("导入的数据中存在相同的企业税号：" + str);
        }


        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();

        //企业名称
        String qymc;
        //启用标志代码
        String qybz;

        for (RcglSdqyModel sdqyModel : list) {

            qybz = QYBZ_YN.get(sdqyModel.getQybj());
            if(StringUtils.isEmpty(qybz)){
                qybz = "Y";
            }

            RcglSdqyModel p = new RcglSdqyModel();
            p.setNsrsbh(sdqyModel.getNsrsbh());

            RcglSdqyModel select = rcglSdqyModelMapper.selectOne(p);
            if(select!=null){
                p.setId(select.getId());
                p.setUptime(new Date());
                p.setQybj(qybz);
                p.setCjr(czryMc);
                p.setSwjgdm(currentUser.getSwjgDm());
                rcglSdqyModelMapper.updateByPrimaryKeySelective(p);
            }else {
                Long val = commonService.nextVal("RCGL_SDQY_9810");
                p.setId(new BigDecimal(val));
                p.setCrtime(new Date());
                p.setCjr(czryMc);
                p.setSwjgdm(currentUser.getSwjgDm());
                p.setQybj("Y");

                NsrmcDjxhVo nsrmcDjxhVo = tlMapper.getQymcByQysbh(sdqyModel.getNsrsbh());
                if(nsrmcDjxhVo==null){
                    throw new BusinessException("未查询到税号：【"+sdqyModel.getNsrsbh()+"】相关信息，请确认税号是否正确？");
                }
                p.setNsrmc(nsrmcDjxhVo.getNsrmc());
                p.setDjxh(nsrmcDjxhVo.getDjxh());

                rcglSdqyModelMapper.insertSelective(p);
            }
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void saveSdqy(RcglSdqyModel sdqyModel) {
        sdqyModel.setId(new BigDecimal(commonService.nextVal("RCGL_SDQY_9810")));
        sdqyModel.setCrtime(new Date());

        NsrmcDjxhVo nsrmcDjxhVo = tlMapper.getQymcByQysbh(sdqyModel.getNsrsbh());
        if(nsrmcDjxhVo==null){
            throw new BusinessException("未查询到税号：【"+sdqyModel.getNsrsbh()+"】相关信息，请确认税号是否正确？");
        }
        sdqyModel.setDjxh(nsrmcDjxhVo.getDjxh());

        rcglSdqyModelMapper.insertSelective(sdqyModel);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<GlxtBbShxtDjxxVO> query9810YtsList(SdqyDTO dto) {
        return rcglSdqyModelMapper.query9810YtsList(dto);
    }
}
