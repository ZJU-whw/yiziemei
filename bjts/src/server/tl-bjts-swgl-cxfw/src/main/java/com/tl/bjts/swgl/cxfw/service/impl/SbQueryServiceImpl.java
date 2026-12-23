package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.GcMtsTshzbModelMapper;
import com.tl.bjts.swgl.cxfw.dao.RbacMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.GcMtsTshzbModel;
import com.tl.bjts.swgl.cxfw.model.dto.*;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.FhcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.HdqktjfxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.JshshDTO;
import com.tl.bjts.swgl.cxfw.model.vo.*;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.FhxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdqktjfxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.JshshVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbsjvo.*;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.*;
import com.tl.bjts.swgl.cxfw.service.SbQueryService;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-14
 * 描述：
 */
@Service
public class SbQueryServiceImpl extends TPSysDictTransferDoor implements SbQueryService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    RbacMapper rbacMapper;
    @Autowired
    CommonService commonService;
    @Autowired
    TlMapper tlMapper;
    @Autowired
    GcMtsTshzbModelMapper gcMtsTshzbModelMapper;
    @Autowired
    AppProperties appProperties;

    @Override
    public SbxxcxSecondVO querySbxxcxSecond(String lcslid) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        SbxxcxSecondVO secondVO = new SbxxcxSecondVO();
        /**
         * 根据流程受理id获取申报信息
         */
        SbxxFirstVO sbxxVo = proxy.querySbxxByLcslid(lcslid);
        if(sbxxVo == null){
            return null;
        }
        /**
         * 获取基础信息
         */
        SbBaisVO baseinfoVO = proxy.transferDictCode2Name(proxy.getCommonBaisinfo(lcslid));
        secondVO.setBaseinfo(baseinfoVO);

        /**
         * 处理业务事项情况
         */
        SbxxcxSecondVO.YwsxqkVO ywsxqkVO = new SbxxcxSecondVO().new YwsxqkVO();
        BeanUtils.copyProperties(sbxxVo,ywsxqkVO);
        secondVO.setYwsxqk(ywsxqkVO);

        /**
         * 处理审核情况
         */
        SbxxcxSecondVO.ShqkVO shqkVO = new SbxxcxSecondVO().new ShqkVO();
        BeanUtils.copyProperties(sbxxVo,shqkVO );
        secondVO.setShqk(shqkVO);

        /**
         * 处理核准情况
         */
        SbxxcxSecondVO.HzqkVO hzqkVO = new SbxxcxSecondVO().new HzqkVO();
        BeanUtils.copyProperties(sbxxVo,hzqkVO );
        secondVO.setHzqk(hzqkVO);

        /**
         * 处理收核退调库情况
         */
        SbxxcxSecondVO.TtkqkVO ttkqkVO = new SbxxcxSecondVO().new TtkqkVO();
        BeanUtils.copyProperties(sbxxVo,ttkqkVO );
        secondVO.setTtkqk(ttkqkVO);

        /**
         * 处理绩效考核
         */
        SbxxcxSecondVO.JxkhVO jxkhVO = new SbxxcxSecondVO().new JxkhVO();
        BeanUtils.copyProperties(sbxxVo,jxkhVO );
        secondVO.setJxkh(jxkhVO);

        return secondVO;
    }


    @Override
    public List<ScqySbsjVO> queryScSecondSbsj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
           return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        return tlMapper.queryScSecondSbsj(dto);
    }


    @Override
    public List<WmqySbsjVO> queryWmSecondSbsj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        /**
         * 转申报批次为整型
         */
        if(StringUtils.isNotBlank(dto.getSbpc())){
            dto.setSbpcI(Integer.parseInt(dto.getSbpc()));
        }
        return tlMapper.queryWmSecondSbsj(dto);
    }

    @Override
    public List<WzfqySbsjVO> queryWzfSecondSbsj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        /**
         * 转申报批次为整型
         */
        if(StringUtils.isNotBlank(dto.getSbpc())){
            dto.setSbpcI(Integer.parseInt(dto.getSbpc()));
        }
        return tlMapper.queryWzfSecondSbsj(dto);
    }

    @Override
    public List<FwmySbsjScVO> queryFwmySecondScSbsj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        return tlMapper.queryFwmySecondSbsjSc(dto);
    }

    @Override
    public List<FwmySbsjWmVO> queryFwmySecondWmSbsj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        /**
         * 转申报批次为整型
         */
        if(StringUtils.isNotBlank(dto.getSbpc())){
            dto.setSbpcI(Integer.parseInt(dto.getSbpc()));
        }
        return tlMapper.queryFwmySecondSbsjWm(dto);
    }

    @Override
    public List<QtywSbsjGjVO> queryQtywSecondSbsjGj(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        return tlMapper.queryQtywSecondSbsjGj(dto);
    }

    @Override
    public List<QtywSbsjFzcVO> queryQtywSecondSbsjFzc(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        return tlMapper.queryQtywSecondSbsjFzc(dto);
    }

    @Override
    public List<QtywSbsjYsyVO> queryQtywSecondSbsjYsy(SbsjDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        String djxh = proxy.getDjxhByShxyno(dto.getShxyno());
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("税号=" + dto.getShxyno() + "获取不到金三登记序号");
        }
        //写入登记序号
        dto.setDjxh(djxh);

        if(!appProperties.getJsSwitch()){
            return null;
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        return tlMapper.queryQtywSecondSbsjYsy(dto);
    }


    /**
     * 根据流程受理id获取申报信息
     * @param lcslid 流程受理id
     * @return 申报信息
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public SbxxFirstVO querySbxxByLcslid(String lcslid) {
        return tlMapper.querySbxxByLcslid(lcslid);
    }


    // 根据社会信用代码获取登记序号
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public String getDjxhByShxyno(String shxyno) {
        try {
           return rbacMapper.getDjxhByShxyno(shxyno);
        }catch (Exception e){
            logger.error("税号={}获取金三登记序号出错-{}",shxyno,e);
        }
        return null;
    }

    // 获取审批数据
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public SbBaisVO getCommonBaisinfo(String lcslid) {
        SbBaisVO sbBaisVO = rbacMapper.queryBaisinfo(lcslid);
        return sbBaisVO;
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<JljgMxVO> jljgcx(LljgzmDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.jljgcx(dto);
    }

    @Override
    public Map jljgcxSum(LljgzmDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.jljgcxSum(dto);
    }

    @Override
    public Long jljgcxStat(LljgzmDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.jljgcx_Stat(dto);
    }

    //不予退税情况查询
    public List<BytsVo> bytscx(ZktsDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.byts(dto);
    }

    @Override
    public Long bytscxStat(ZktsDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.byts_Stat(dto);
    }

    public List<ZktsVo> zkskcx(ZktsDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlMapper.zkskcx(dto);
    }

    @Override
    public Long zkskcxStat(ZktsDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlMapper.zkskcx_Stat(dto);
    }

    public List<LljgzmVo> lljgzmcx(LljgzmDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlMapper.lljgzmcx(dto);
    }

    @Override
    public Long lljgzmcxStat(LljgzmDTO dto) {
        if(StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlMapper.lljgzmcx_Stat(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<SbxxFirstVO> querySbxxFirst(SbxxDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isBlank(dto.getTsjg())){
            dto.setTsjg(TlUtils.getPreSwjgdm(dto.getTsjg()));
        }else {
            dto.setTsjg(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.querySbxxFirst(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Map querySbxxSum(SbxxDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isBlank(dto.getTsjg())){
            dto.setTsjg(TlUtils.getPreSwjgdm(dto.getTsjg()));
        }else {
            dto.setTsjg(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.querySbxxSum(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Long querySbxxCount(SbxxDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isBlank(dto.getTsjg())){
            dto.setTsjg(TlUtils.getPreSwjgdm(dto.getTsjg()));
        }else {
            dto.setTsjg(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.querySbxx_Stat(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<WsbbgdVO> queryWsbbgd(WsbbgdCxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.queryHgbgd(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public Long queryWsbbgdStat(WsbbgdCxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        if(!appProperties.getJsSwitch()){
            return null;
        }
        return tlMapper.queryHgbgd_Stat(dto);
    }

    @Override
    public List<FhxxVO> queryFhcxList(FhcxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        //  todo  目前从老的审核系统取数，待调整
        return null;
      //  return tlMapper.queryFhcx(dto);
    }

    @Override
    public Long queryFhcxStat(FhcxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryFhcx_Stat(dto);
    }

    @Override
    public List<JshshVO> queryJshshList(JshshDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        //  todo  目前从老的审核系统取数，待调整
        return null;
//        return tlMapper.queryJshsh(dto);
    }

    @Override
    public Long queryJshshStat(JshshDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryJshsh_Stat(dto);
    }

    @Override
    public HdqktjfxVO queryHdqktjfx(HdqktjfxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }

        //  todo  目前从老的审核系统取数，待调整
        return null;

//        HdqktjfxVO vo = new HdqktjfxVO();
//        /*函调情况统计分析1
//         * 包含以下：
//         *    发出核实函
//              其中：向上游发函
//              收到复函
//         */
//        List<Map<String,Object>> list1 = tlMapper.queryHdqktjfx1(dto);
//        if(!CollectionUtils.isEmpty(list1)){
//            hdqktjfxTransferMap2VO(vo, SnippetUtils.transformUpperCase4List(list1));
//        }
//       /*函调情况统计分析1
//         * 包含以下：
//         *    收到核实函
//         *    已处理复函
//         *    其中：逾期复函
//         *    未处理复函
//         *    其中：逾期未复函
//         */
//        List<Map<String,Object>> list2 = tlMapper.queryHdqktjfx2(dto);
//        if(!CollectionUtils.isEmpty(list2)){
//            hdqktjfxTransferMap2VO(vo,SnippetUtils.transformUpperCase4List(list2));
//        }
//        return vo;
    }

    @Override
    public List<BlqkcxVO> queryBlqkcxList(BlqkcxListDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
//        //根据税务机关代和办理出口退税年月查询记录
//        long count =  proxy.queryBlqkcxStat(dto);
//        //结果集为空时则新增插入一条记录
//        if(count == 0){
//            BlqkcxSaveDTO blqkcxSaveDTO = new BlqkcxSaveDTO();
//            blqkcxSaveDTO.setSwjgdm(dto.getSwjgdm());
//            blqkcxSaveDTO.setNy(dto.getNy());
//            proxy.insertBlqkcx(blqkcxSaveDTO);
//        }

        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }

        return proxy.queryBlqkcx(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Long queryBlqkcxStat(BlqkcxListDTO dto) {
        return tlMapper.queryBlqkcx_Stat(dto);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<BlqkcxVO> queryBlqkcx(BlqkcxListDTO dto){
        return tlMapper.queryBlqkcx(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public int saveBlqkcxList(BlqkcxSaveListDTO dto) {
        SbQueryServiceImpl proxy=(SbQueryServiceImpl) AopContext.currentProxy();
        List<BlqkcxSaveDTO> list = dto.getList();
        try {
            list.stream().forEach(item ->{
                proxy.updateBlqkcx(item);
            });
            return 1;
        }catch (Exception e){
            return 0;
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<ExceedVO> queryExceedList(ExceedDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryExceedList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Map queryExceedSum(ExceedDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryExceedSum(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Long queryExceedStat(ExceedDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryExceedList_Stat(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<SwjgJdGroupVO> querySwjgGroupList(String swjgdm,String qxdm) {
        if (StringUtils.isBlank(swjgdm)){
             swjgdm = commonService.getCurrentUser().getSwjgDm();
             qxdm = TlUtils.getPreSwjgdm(swjgdm);
            return rbacMapper.querySwjgGroupList(qxdm);
        } else {
            if(StringUtils.isNotBlank(qxdm)){
                qxdm = TlUtils.getPreSwjgdm(qxdm);
                return rbacMapper.querySwjgGroupList(qxdm);
            }
            return rbacMapper.querySwjgGroupBySjList(swjgdm);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public List<HdzbrwVo> queryHdzbrwcx(FhcxDTO dto) {
        if(!StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }
        return tlMapper.queryHdzbrwcx(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public Long queryHdzbrwcxCount(FhcxDTO dto) {
        dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        return tlMapper.queryHdzbrwcxCount(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public Map queryHdzbrwcxSum(FhcxDTO dto) {
        dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        return tlMapper.queryHdzbrwcxSum(dto);
    }

    /**
     * 新增办理情况查询
     * @param dto
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void insertBlqkcx(BlqkcxSaveDTO dto){
        tlMapper.insertBlqkcx(dto);
    }

    /**
     * 新增办理情况查询
     * @param dto
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void updateBlqkcx(BlqkcxSaveDTO dto){
        tlMapper.updateBlqkcx(dto);
    }

    /**
     * 函调情况统计分析 结果中的map转vo
     * @param vo HdqktjfxVO
     * @param list
     */
    public void hdqktjfxTransferMap2VO(HdqktjfxVO vo,List<Map<String,Object>> list){
        for(Map map : list){
            //栏次的名称，例如fchsh\xsyfh\sdfh\sdhsh\yclfh\yqfh\wclfh\yqwfh
            String key = (String)map.get("line");
            //数量
            TlBeanUtils.setter(vo,key+"_" +"sl" ,map.get("sl"), BigDecimal.class);
            //发票数量
            TlBeanUtils.setter(vo,key+"_" +"fpsl" ,map.get("fpsl"), BigDecimal.class);
            //计税金额
            TlBeanUtils.setter(vo,key+"_" +"jsje" ,map.get("jsje"), BigDecimal.class);
            //退税额
            TlBeanUtils.setter(vo,key+"_" +"tse" ,map.get("tse"), BigDecimal.class);
        }
    }

    /**
     * 根据流程受理ID 获取外贸的申报数据
     * @param lcslid
     * @return
     */
    private GcMtsTshzbModel queryWmSbxxMx(String lcslid) {
        Example p=new Example(GcMtsTshzbModel.class);
        Example.Criteria criteria = p.createCriteria();
        criteria.andEqualTo("lcslid",lcslid);
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        String qxdm= TlUtils.getPreSwjgdm(swjgDm);
        criteria.andLike("swcode",qxdm+"%");
        return gcMtsTshzbModelMapper.selectOneByExample(p);
    }


}
