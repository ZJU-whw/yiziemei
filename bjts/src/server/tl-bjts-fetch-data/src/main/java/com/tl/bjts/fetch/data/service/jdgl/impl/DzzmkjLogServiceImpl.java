package com.tl.bjts.fetch.data.service.jdgl.impl;

import com.tl.bjts.fetch.data.dao.jdgl.FgLogDzdzzmMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.jdgl.domain.FgLogDzdzzm;
import com.tl.bjts.fetch.data.model.jdgl.dto.DzzmkjDto;
import com.tl.bjts.fetch.data.service.CommonServiceImpl;
import com.tl.bjts.fetch.data.service.SyncOnlineService;
import com.tl.bjts.fetch.data.service.hisdata.HisAllDataMxService;
import com.tl.bjts.fetch.data.service.jdgl.DzzmkjLogService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 说明：电子证明开具日志服务实现类
 * 作者：李坤
 * 时间：1/20/20
 */
@Service
public class DzzmkjLogServiceImpl implements DzzmkjLogService{
    @Autowired
    HisAllDataMxService hisAllDataMxService;

    @Autowired
    FgLogDzdzzmMapper fgLogDzdzzmMapper;

    @Autowired
    CommonServiceImpl commonService;


    /**
     * 处理日志信息
     * 1、根据cpcode+dzlx（单证类型）+ zmbh（证明编号）查询日志表fg_log_dzdzzm是否存在记录，如果不存在，新增数据；
     * 否则做更新：补打次数累加1，补打日期为系统日期
     * @param dto
     */
    public void dealLog(DzzmkjDto dto) {
        DzzmkjLogServiceImpl proxy=(DzzmkjLogServiceImpl) AopContext.currentProxy();
        //根据税号查询cpcode
        String cpcode = hisAllDataMxService.addCpcode(dto.getQyhgdm());
        if(StringUtils.isBlank(cpcode)){
            throw new BusinessException("海关代码：" + dto.getQyhgdm() + "没有对应的djxh!");
        }
        //根据cpcode+ dzlx +zmbh查询是否存在数据
        FgLogDzdzzm param = new FgLogDzdzzm();
        param.setCpcode(cpcode);
        param.setDzlx(dto.getDzlx());
        param.setZmbh(dto.getZmbh());
        FgLogDzdzzm result =  proxy.selectOne(param);
        if(result == null){
            FgLogDzdzzm domain = new FgLogDzdzzm();
            domain.setId(commonService.nextVal("fg_log_dzdzzm"));
            domain.setCpcode(cpcode);
            domain.setDzlx(dto.getDzlx());
            domain.setZmbh(dto.getZmbh());
            domain.setQyhgdm(dto.getQyhgdm());
            domain.setNsrsbh(dto.getNsrsbh());
            domain.setNsrmc(dto.getNsrmc());
            domain.setQylx(dto.getQylx());
            domain.setSbym(dto.getSbny());
            domain.setSbpc(dto.getSbpc());
            domain.setSwjgDm(dto.getSwjg_dm());
            domain.setZcdyrq(dto.getZcdyrq());
            domain.setCjr(dto.getCjr());
            domain.setCjrq(dto.getCjrq());
            domain.setBdcs(new Short("0"));
            domain.setBdrq(new Date());
            domain.setZfbz("N");
            int flag = proxy.insert(domain);
            if(flag == 0){
                throw new BusinessException("新增电子证明开具日志失败");
            }
        }else{
            FgLogDzdzzm domain = new FgLogDzdzzm();
            domain.setId(result.getId());
            domain.setBdcs((short)(result.getBdcs().shortValue() + 1));
            domain.setBdrq(new Date());
            int flag =  proxy.update(domain);
            if(flag == 0){
                throw new BusinessException("更新电子证明开具日志失败");
            }
        }
    }

    /**
     * 根据根据cpcode+dzlx（单证类型）+ zmbh（证明编号）查询日志表fg_log_dzdzzm是否存在记录
     * @param param
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public FgLogDzdzzm  selectOne(FgLogDzdzzm param){
        FgLogDzdzzm result =   fgLogDzdzzmMapper.selectOne(param);
        return result;
    }

    /**
     * 新增数据
     * @param domain
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public int  insert(FgLogDzdzzm domain){
       return fgLogDzdzzmMapper.insertSelective(domain);
    }

    /**
     * 更新数据
     * @param domain
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public int  update(FgLogDzdzzm domain){
        return fgLogDzdzzmMapper.updateByPrimaryKeySelective(domain);
    }
}
