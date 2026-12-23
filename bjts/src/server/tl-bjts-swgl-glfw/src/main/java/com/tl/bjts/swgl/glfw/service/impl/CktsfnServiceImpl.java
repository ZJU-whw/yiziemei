package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.model.domain.FgCktsfnHxzg;
import com.tl.bjts.swgl.glfw.model.domain.FgCktsfnTssh;
import com.tl.bjts.swgl.glfw.model.dto.FnxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cktsfn.FndzClDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktsfndzCxVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4ckVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4zgCxVO;
import com.tl.bjts.swgl.glfw.service.CktsfnService;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-14
 * 描述：    出口退税返纳
 */
@Service
public class CktsfnServiceImpl implements CktsfnService {

    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcCommonQuerySevice;


    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper tlMapper;

    @Override
    public List<CktsfndzCxVO> queryFnDz(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryfndz(fnxxcxDTO);
    }

    @Override
    public Long queryFnDzCount(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryfndz_Stat(fnxxcxDTO);
    }

    @Override
    public Map queryFnDzSum(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryfndzSum(fnxxcxDTO);
    }

    @Override
    public List<Fnxxcx4zgCxVO> queryFnxxcx4zg(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4zg(fnxxcxDTO);
    }

    @Override
    public Map queryFnxxcx4zgSum(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4zgSum(fnxxcxDTO);
    }

    @Override
    public Long queryFnxxcx4zgCount(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4zg_Stat(fnxxcxDTO);
    }

    @Override
    public List<Fnxxcx4ckVO> queryFnxxcx4ck(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4ck(fnxxcxDTO);
    }

    @Override
    public Map queryFnxxcx4ckSum(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4ckSum(fnxxcxDTO);
    }

    @Override
    public Long queryFnxxcx4ckCount(FnxxcxDTO fnxxcxDTO) {
        if (StringUtils.isBlank(fnxxcxDTO.getSwjg_dm())){
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            fnxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(fnxxcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryFnxxcx4ck_Stat(fnxxcxDTO);
    }

    @Override
    public void cktsfndzDz() {
        // 先删除原对账结果表 将新对账的结果插入此表中
        tlMapper.delDzjgb();
        Long count=tlMapper.cktsfndzDz_Stat();
        if (count>0){
            tlMapper.cktsfndzDz();
        }
    }

    @Override
    public void cktsfndzClbz(FndzClDTO dto) {
        //设置处理人
        dto.setCl_user(commonService.getCurrentUser().getCzryDm());
        tlMapper.cktsfndzClbz(dto);
    }

    @Override
    public void fnxxcx4zgsync() {
        tlMapper.deletFnHxzg();
        String sqid="queryFnxxFromJS";
        List<FgCktsfnHxzg>  hxzgs=(List<FgCktsfnHxzg>)jdbcCommonQuerySevice.commonQueryList(null,sqid, MultipleDataSourceHolder.JSXT);
        if (!hxzgs.isEmpty()){
            // 将其循环插入数据库 避免数据太多 没500条提交一次
            List<List<FgCktsfnHxzg>> insertLists= Lists.partition(hxzgs,500);
            for (List<FgCktsfnHxzg> a: insertLists) {
                // 做for循环插入
                tlMapper.insertFnhxzg(a);
            }
        }
    }

    @Override
    public void fnxxcx4cksync() {
        tlMapper.deletFnTssh();
        String sqid="queryFgCktsfn";
        List<FgCktsfnTssh> tsshList=(List<FgCktsfnTssh>)jdbcCommonQuerySevice.commonQueryList(null,sqid);
        if (!tsshList.isEmpty()){
            // 将其循环插入数据库 避免数据太多 没500条提交一次
            List<List<FgCktsfnTssh>> insertLists= Lists.partition(tsshList,500);
            for (List<FgCktsfnTssh> a: insertLists) {
                // 做for循环插入
                tlMapper.insertFntssh(a);
            }
        }
    }


}
