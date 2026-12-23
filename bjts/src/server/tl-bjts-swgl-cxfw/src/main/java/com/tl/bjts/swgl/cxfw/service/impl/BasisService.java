package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.SysCfgTableColumnMapper;
import com.tl.bjts.swgl.cxfw.dao.SysCfgTableUserMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.domain.SysCfgTableColumn;
import com.tl.bjts.swgl.cxfw.model.domain.SysCfgTableUser;
import com.tl.bjts.swgl.cxfw.model.dto.FnqkcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.QyxxDTO;
import com.tl.bjts.swgl.cxfw.model.vo.FnqkcxVO;
import com.tl.bjts.swgl.cxfw.model.vo.QyBasisInfoVo;
import com.tl.bjts.swgl.cxfw.model.vo.qyxxvo.QyDbxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.qyxxvo.QyxxSecondVO;
import com.tl.bjts.swgl.cxfw.model.vo.qyxxvo.QyxxVO;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2019/7/31.
 * @Description:
 */
@Service
public class BasisService extends TPSysDictTransferDoor {


    @Autowired
    TlMapper tlMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    SysCfgTableColumnMapper sysCfgTableColumnMapper;



    @Autowired
    SysCfgTableUserMapper sysCfgTableUserMapper;

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public String getUserTableSelect(String czryDm,String tcode) {

        SysCfgTableUser sysCfgTableUser=new SysCfgTableUser();

        sysCfgTableUser.setUser_id(czryDm);
        sysCfgTableUser.setT_code(tcode);
        sysCfgTableUser.setIsvaild("1");

        SysCfgTableUser tableUser = sysCfgTableUserMapper.selectOne(sysCfgTableUser);

        if(tableUser==null){
            return "";
        }else{
            return tableUser.getCs();
        }
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<SysCfgTableColumn> getUserTableColumn(String tcode) {

        Example ep=new Example(SysCfgTableColumn.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("t_code",tcode);
        criteria.andEqualTo("isvaild","1");

        ep.setOrderByClause("no");

        return sysCfgTableColumnMapper.selectByExample(ep);
    }

    /**
     * 如果用户没有配置过表格，默认添加前15个非固定的数据列
     * @param czryDm  操作人员代码
     * @param tcode 表格的tcode
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public String saveDefaultTableUserCs(String czryDm,String tcode) {
        List<String> configList = tlMapper.getCfgTableColunmnDefault(tcode);
        if(CollectionUtils.isEmpty(configList)){
            return "";
        }
        String usersCsDefault =  String.join(",", configList);

        //默认配置字段保存至用户自定义表中
        saveTableUserCs(czryDm,tcode,usersCsDefault);
        return usersCsDefault;
    }


    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void saveTableUserCs(String czryDm, String tcode,String cs) {

        SysCfgTableUser sysCfgTableUser=new SysCfgTableUser();
        sysCfgTableUser.setUser_id(czryDm);
        sysCfgTableUser.setT_code(tcode);
        sysCfgTableUser.setCs(cs);
        sysCfgTableUser.setUpdate_time(new Date());
        sysCfgTableUser.setIsvaild("1");

        int i = sysCfgTableUserMapper.updateByPrimaryKeySelective(sysCfgTableUser);
        if(i==0){
            sysCfgTableUser.setIsvaild("1");
            sysCfgTableUser.setCreate_time(new Date());
            sysCfgTableUserMapper.insertSelective(sysCfgTableUser);
        }
    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public Long queryQyxxCount(QyxxDTO dto){
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isBlank(dto.getSwcode())){
            dto.setSwcode(TlUtils.getPreSwjgdm(dto.getSwcode()));
        }
        return tlMapper.queryQyjcxx_Stat(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<QyBasisInfoVo> queryQyxx(QyxxDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isBlank(dto.getSwcode())){
            dto.setSwcode(TlUtils.getPreSwjgdm(dto.getSwcode()));
        }else {
            dto.setSwcode(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryQyjcxx(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public QyxxVO queryQyxxSecond(String nsrdj_no){
        BasisService proxy=(BasisService) AopContext.currentProxy();
        QyxxVO qyxxVO=new QyxxVO();
        QyBasisInfoVo qyBasisInfoVo=(proxy.transferDictCode2Name(tlMapper.queryQyxxSecond(nsrdj_no)));
        QyxxSecondVO qyxx=new QyxxSecondVO();
        BeanUtils.copyProperties(qyBasisInfoVo,qyxx);
        QyDbxxVO dbxx=new QyDbxxVO();
        BeanUtils.copyProperties(qyBasisInfoVo,dbxx);
        qyxxVO.setQyxx(qyxx);
        qyxxVO.setDbxx(dbxx);
        return qyxxVO;
    }


    /**
     * 返纳情况查询
     * @param dto
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<FnqkcxVO> queryFnqkcx(FnqkcxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryFnqkcx(dto);
    }

    /**
     * 返纳情况查询（合计）
     * @param dto
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Map queryFnqkcxSum(FnqkcxDTO dto){
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return  tlMapper.queryFnqkcxSum(dto);
    }

    /**
     * 返纳情况查询(记录数)
     * @param dto
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Long queryFnqkcxStat(FnqkcxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryFnqkcx_Stat(dto);
    }

}
