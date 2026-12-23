package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.ZbTsjhxdWhModelMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.ZbTsjhxdWhModel;
import com.tl.bjts.swgl.glfw.model.dto.plan.ZbPlanDTO;
import com.tl.bjts.swgl.glfw.model.vo.plan.FfjgSelVO;
import com.tl.bjts.swgl.glfw.model.vo.plan.PageInfoIn4Tsjhxd;
import com.tl.bjts.swgl.glfw.model.vo.plan.SjzbJgHzVo;
import com.tl.bjts.swgl.glfw.model.vo.plan.ZbTsjhxdVo;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author：Mamf
 * @Date: 2020/11/27.
 * @Description:
 */
@Service
public class ZbPlanService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonService commonService;

    @Autowired
    ZbTsjhxdWhModelMapper zbTsjhxdWhModelMapper;

    public List<ZbTsjhxdVo> getZbxdWhlist(ZbPlanDTO dto) {
        List<ZbTsjhxdVo> zbxdWhlist = zbTsjhxdWhModelMapper.getZbxdWhlist(dto);
        for (ZbTsjhxdVo zbTsjhxdVo : zbxdWhlist) {
            if("1".equals(zbTsjhxdVo.getLx())){
                zbTsjhxdVo.setQxflag("1");
            }else {
                zbTsjhxdVo.setQxflag("0");
            }
        }

        return zbxdWhlist;

    }

    /**
     * 校验并创建可用的批次
     * @param mm 计划年月（当前年月）
     * @return  可以创建的批次
     */
    public String createCheckNypc(String mm) {
        String pc;
        String qxdm = commonService.getQxdm(); //权限代码
        //当前年月，本用户创建的批次是否有未生效记录
        String curYnWsx = zbTsjhxdWhModelMapper.getMaxPc4CurYnWsx(mm,qxdm);
        if(!StringUtils.isEmpty(curYnWsx)){
            throw new BusinessException("已存在"+mm+"第"+curYnWsx+"批次尚未下达，请先维护该批次");
        }

        ZbTsjhxdWhModel zbTsjhxdWhModel = zbTsjhxdWhModelMapper.selectMaxpcByCurMonth(mm,qxdm);
        if(zbTsjhxdWhModel == null){
            pc = "01";
        }else {
            pc = Integer.parseInt(zbTsjhxdWhModel.getTszbPc())+1+"";
            if(pc.length() == 1){
                pc = "0"+pc;
            }
        }
        return pc;
    }

    /**
     * 创建批次
     * @param jhny 计划年月
     * @return
     */
    public String  createPlanPc(String jhny) {
        SysUser currentUser = commonService.getCurrentUser();
        String pc =createCheckNypc(jhny); //获取批次
        String whqx = commonService.getQxdm();
        try{
            //根据计划年度+批次+维护权限先删除数据
            ZbTsjhxdWhModel del = new ZbTsjhxdWhModel();
            del.setTszbYn(jhny);
            del.setTszbPc(pc);
            del.setWhqx(whqx);
            zbTsjhxdWhModelMapper.delete(del);
        }catch (Exception e){
            String errMsg = e.getMessage();
            logger.error("创建批次出现错误,计划年月-{}-维护权限-{}-错误信息-{}", jhny,whqx,e.getMessage());
            throw new BusinessException(SnippetUtils.extractMessageByRegular(errMsg));
        }
        //根据维护权限查找可以维护的指标机关代码集合
        List<String> zbjgdmList=zbTsjhxdWhModelMapper.selectZbdmList(whqx);
        List<ZbTsjhxdWhModel> saveList = new ArrayList<>();
        for (String zbjgdm : zbjgdmList) {
            ZbTsjhxdWhModel obj = new ZbTsjhxdWhModel();
            obj.setZbjgDm(zbjgdm);
            obj.setTszbPc(pc);
            obj.setTszbYn(jhny);
            obj.setTszbje(new BigDecimal(0));
            obj.setLrrDm(currentUser.getCzryMc());
            obj.setLrsj(new Date());
            obj.setSxbz(TlConstUtil.TSJH_SXBZ_WSX);
            obj.setWhqx(whqx);
            saveList.add(obj);
        }
        //以此写入数据库 zb_tsjhxd_wh
        for (ZbTsjhxdWhModel tsjhxdWhModel : saveList) {
            zbTsjhxdWhModelMapper.insert(tsjhxdWhModel);
        }
        return pc;
    }

    /**
     * 下达生效服务
     * @param dto
     */
    @Transactional
    public void xdPlanPc(ZbPlanDTO dto) {
        ZbTsjhxdWhModel obj=new ZbTsjhxdWhModel();
        String whqx = commonService.getQxdm();//维护权限

        obj.setSxbz(TlConstUtil.TSJH_SXBZ_YSX);

        if(dto.getPc().length()==1){
            dto.setPc("0"+dto.getPc());
        }

        Example ep = new Example(ZbTsjhxdWhModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("tszbYn",dto.getJhny());
        criteria.andEqualTo("tszbPc",dto.getPc());
        criteria.andEqualTo("whqx",whqx);

        List<ZbTsjhxdWhModel> whModels = zbTsjhxdWhModelMapper.selectByExample(ep);
        if(!whModels.isEmpty() && TlConstUtil.TSJH_SXBZ_YSX.equals(whModels.get(0).getSxbz())){
            throw new BusinessException(dto.getJhny()+"-"+dto.getPc()+"批次已下达生效，不能重复操作");
        }
        //校验勾稽关系
        check4Xd(dto,whqx);
        try {
            criteria.andEqualTo("sxbz","0");
            criteria.andLessThan("tszbje",BigDecimal.ZERO);
            //先对指标金额小于0的做更新，用于冲减
            zbTsjhxdWhModelMapper.updateByExampleSelective(obj, ep);

            //再对指标金额大于等于0的做更新
            Example ep2 = new Example(ZbTsjhxdWhModel.class);
            Example.Criteria criteria2 = ep2.createCriteria();
            criteria2.andEqualTo("tszbYn",dto.getJhny());
            criteria2.andEqualTo("tszbPc",dto.getPc());
            criteria2.andEqualTo("whqx",whqx);
            criteria2.andEqualTo("sxbz","0");
            criteria2.andGreaterThanOrEqualTo("tszbje",BigDecimal.ZERO);
            int i = zbTsjhxdWhModelMapper.updateByExampleSelective(obj, ep2);
            if(i == 0){
                throw new BusinessException("下达批次数据发生变化或已被下达生效，请重新选择批次进行操作");
            }
        }catch (BusinessException e){
            logger.error("BusinessException-下达出现错误,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(dto),e.getMsg());
            throw  e;
        }catch (Exception  e){
            String errMsg = e.getMessage();
            logger.error("Exception-下达出现错误,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(dto),e.getMessage());
            throw new BusinessException(SnippetUtils.extractMessageByRegular(errMsg));
        }
    }

    /**
     * 校验勾稽关系
     * 1、省局用户，要保证（lx=2）汇总类指标机关代码的金额，需等于下级机关代码的金额合计。
       2、市局用户，
     1）总分配金额不能超过出库指标的余额（即：各辖区分配金额合计，应小于等于出库机关指标余额）；
     2）冲红金额不能超过辖区指标的当前余额。即：当某辖区机关的分配金额为负数时，表示归还指标给出库机关，其绝对值应小于该辖区机关的指标余额
     * @param dto
     * @param whqx  维护权限
     */
    public void check4Xd(ZbPlanDTO dto,String whqx){
        String qxdm = commonService.getQxdm();
//        1、省局用户，要保证（lx=2）汇总类指标机关代码的金额，需等于下级机关代码的金额合计。
        Map checkMap4ShengJu = zbTsjhxdWhModelMapper.checkShengju4Xd(dto.getJhny(),dto.getPc(),qxdm);
        if(checkMap4ShengJu != null){
            checkMap4ShengJu = SnippetUtils.transformUpperCase(checkMap4ShengJu);
            throw new BusinessException("指标机关【"+ checkMap4ShengJu.get("zbjg_mc") +"】的退税指标金额【" + checkMap4ShengJu.get("tszbje") +"】不等于下级机关退税指标金额合计。");
        }
//        2、市局用户，
//        1）总分配金额不能超过出库指标的余额（即：各辖区分配金额合计，应小于等于出库机关指标余额）；
        Map checkMap4ShiJu = zbTsjhxdWhModelMapper.checkShiju4Xd(whqx,dto.getJhny(),dto.getPc(),qxdm);
        if(checkMap4ShiJu != null){
            checkMap4ShiJu = SnippetUtils.transformUpperCase(checkMap4ShiJu);
            throw new BusinessException("指标机关【"+ checkMap4ShiJu.get("zbjg_mc") +"】总分配金额不能超过出库指标的余额【" + checkMap4ShiJu.get("tszbje") +"】");
        }
//        2）冲红金额不能超过辖区指标的当前余额。即：当某辖区机关的分配金额为负数时，表示归还指标给出库机关，其绝对值应小于该辖区机关的指标余额（指标余额取值原理同上一个脚本）。
        Map checkMap4ShiJuCj = zbTsjhxdWhModelMapper.checkShiju4XdCj(whqx,dto.getJhny(),dto.getPc(),qxdm);
        if(checkMap4ShiJuCj != null){
            checkMap4ShiJuCj = SnippetUtils.transformUpperCase(checkMap4ShiJuCj);
            throw new BusinessException("指标机关【"+ checkMap4ShiJuCj.get("zbjg_mc") +"】冲红金额【" + checkMap4ShiJuCj.get("tszbje") + "】不能超过辖区指标的当前余额");
        }
    }

    @Transactional
    public void updateZbxdJe(List<ZbTsjhxdWhModel> saveList, String mm, String qxdm,String xgrMc) {
        Date xgsj=new Date();
        String pc=null;
        try {
            for (ZbTsjhxdWhModel tsjhxdWhModel : saveList) {
                String tszbYn = tsjhxdWhModel.getTszbYn();
                pc = tsjhxdWhModel.getTszbPc();
                if (!tszbYn.equals(mm)) {
                    throw new BusinessException("只允许对当前年月的批次操作");
                }
                int sxbzYsx = zbTsjhxdWhModelMapper.countSxbz(tsjhxdWhModel.getTszbYn(),tsjhxdWhModel.getTszbPc(),tsjhxdWhModel.getZbjgDm(),qxdm);
                if(sxbzYsx > 0){
                    continue;
                }
                tsjhxdWhModel.setXgrDm(xgrMc);
                tsjhxdWhModel.setXgsj(xgsj);
                Example ep = new Example(ZbTsjhxdWhModel.class);
                Example.Criteria criteria = ep.createCriteria();
                criteria.andEqualTo("tszbYn", tsjhxdWhModel.getTszbYn());
                criteria.andEqualTo("tszbPc", tsjhxdWhModel.getTszbPc());
                criteria.andEqualTo("zbjgDm", tsjhxdWhModel.getZbjgDm());
                criteria.andEqualTo("whqx", qxdm);

                criteria.andEqualTo("sxbz", TlConstUtil.TSJH_SXBZ_WSX);


                zbTsjhxdWhModelMapper.updateByExampleSelective(tsjhxdWhModel, ep);
    //                if(ret==0){
    //                    throw new BusinessException("指标计划已下达，不能修改");
    //                }

    //            catch (BusinessException e){
    //                logger.error("BusinessException-退税计划维护保存出现错误,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(tsjhxdWhModel),e.getMsg());
    //                throw  e;
    //            }
            }
        } catch (Exception  e){
                logger.error("Exception-退税计划维护保存出现错误,错误信息-{}", e);
                throw new BusinessException(SnippetUtils.extractMessageByRegular(e.getMessage()));
        }
        //如果是省局用户操作，则需要再保存时进行汇总节点的计算
        if(qxdm.length()==3){
            processMakeHzTreeValue(mm,pc,qxdm);
        }
    }

    public void processMakeHzTreeValue(String mm, String pc, String qxdm) {

        List<SjzbJgHzVo> resultUpDatas=zbTsjhxdWhModelMapper.getSubDatas(mm,pc,qxdm);

        List<SjzbJgHzVo> initHzDataTempList= zbTsjhxdWhModelMapper.getHzDataList(mm,pc,qxdm);

        Map<String, SjzbJgHzVo> sjzbJgHzVoMap = initHzDataTempList.stream().collect(Collectors.toMap(SjzbJgHzVo::getZbjgDm, sjzbJgHzVo -> sjzbJgHzVo));

        for (SjzbJgHzVo resultUpData : resultUpDatas) {

            resultUpData.setYm(mm);
            resultUpData.setPc(pc);
            //递归将下级修改值逐级更新上级汇总值
            recurUpdateSjzbHz(resultUpData,sjzbJgHzVoMap);
        }

        for (Map.Entry<String, SjzbJgHzVo> jgHzVoEntry : sjzbJgHzVoMap.entrySet()) {
            SjzbJgHzVo value = jgHzVoEntry.getValue();

            ZbTsjhxdWhModel obj=new ZbTsjhxdWhModel();
            obj.setTszbYn(value.getYm());
            obj.setTszbPc(value.getPc());
            obj.setTszbje(value.getTszbje());
            obj.setZbjgDm(value.getZbjgDm());
            zbTsjhxdWhModelMapper.updateByPrimaryKeySelective(obj);

        }
    }

    private void recurUpdateSjzbHz(SjzbJgHzVo resultUpData,Map<String, SjzbJgHzVo> stringSjzbJgHzVoMap) {

       while (stringSjzbJgHzVoMap.containsKey(resultUpData.getZbjgDm())){

           SjzbJgHzVo sjzbJgHzVo = stringSjzbJgHzVoMap.get(resultUpData.getZbjgDm());

           BigDecimal tszbje = sjzbJgHzVo.getTszbje()==null?BigDecimal.ZERO:sjzbJgHzVo.getTszbje();

           sjzbJgHzVo.setTszbje(tszbje.add(resultUpData.getTszbje()));
           sjzbJgHzVo.setYm(resultUpData.getYm());
           sjzbJgHzVo.setPc(resultUpData.getPc());
           //zbTsjhxdWhModelMapper.updateHzje(sjzbJgHzVo);

           resultUpData.setZbjgDm(sjzbJgHzVo.getSjZbjg());

           recurUpdateSjzbHz(resultUpData,stringSjzbJgHzVoMap);

       }

    }

    @Transactional
    public void importZbplanExcel(List<String[]> list,String yn,String qxdm,String xgrmc) {
        try {
            String whqx = commonService.getQxdm(); //维护权限
            //未生效的最大批次
            String maxPcWsx = zbTsjhxdWhModelMapper.getMaxPc4CurYnWsx(yn,whqx);
            if(StringUtils.isEmpty(maxPcWsx)){
                throw new BusinessException("请先创建尚未生效的批次，然后再导入。");
            }

            List<ZbTsjhxdWhModel> records = processExcel2Pojo(list,yn,maxPcWsx);
            //插入数据库
            for (ZbTsjhxdWhModel obj : records) {
                if(obj.getTszbje()==null){
                    obj.setTszbje(new BigDecimal(BigInteger.ZERO));
                }
                AnnoUtil.checkParam(obj);
            }
            updateZbxdJe(records,yn,qxdm,xgrmc);
        }catch(BusinessException e){
            logger.error("BusinessException-退税计划下达维护导入excel异常-{}",e);
            throw e;
        }catch (Exception e) {
            logger.error("退税计划下达维护导入excel异常-{}",e);
            throw new BusinessException(ResultCode.IMPORT_EXCEL_FAILED);
        }
    }

    private List<ZbTsjhxdWhModel> processExcel2Pojo(List<String[]> excels,String yn,String pc) throws ParseException {
        List<ZbTsjhxdWhModel> records=new ArrayList<>();
        ZbTsjhxdWhModel obj;
        for (int i = 0; i < excels.size(); i++) {
            if (i <= 2) {
                continue;
            }
            obj=new ZbTsjhxdWhModel();

            String[] excel = excels.get(i);
            obj.setTszbYn(yn);
            obj.setTszbPc(pc);
            obj.setZbjgDm(excel[1]);
            //处理退税指标金额
            String value = org.apache.commons.lang3.StringUtils.trimToEmpty(excel[3]);
            BigDecimal tszbje = null;
            if(StringUtils.isEmpty(value)){
                tszbje = BigDecimal.ZERO;
            }else {
                try{
                    if(value.indexOf(",") >= 0){
                        tszbje = transferThou4Number(value,2);
                    }else{
                        tszbje = new BigDecimal(value);
                    }
                }catch (NumberFormatException e){
                    throw new  BusinessException("第" + i + 1 +"行的退税计划【" + value + "】不符合规范，请检查。");
                }catch (Exception e){
                    throw new  BusinessException("第" + i + 1 +"行的退税计划【" + value + "】不符合规范，请检查。");
                }
            }
            obj.setTszbje(tszbje);
            records.add(obj);
        }
        return records;
    }

    /**
     * 转换千分位的文本数字为数值型
     * @param thou
     * @return
     */
    public BigDecimal transferThou4Number(String thou,int dotLength) throws ParseException {
        if(StringUtils.isEmpty(thou)){
            return null;
        }
        DecimalFormat df = new DecimalFormat("###,###.00");
        return new BigDecimal(df.parse(thou).doubleValue()).setScale(dotLength,BigDecimal.ROUND_HALF_UP);
    }


    public List<String> getZbxdWhJhnylist(String swjgdm) {
        String whqx = swjgdm; //指标下达机关
        String zbjgDm = commonService.getQxdm();//指标机关使用权限代码
        return zbTsjhxdWhModelMapper.getJhynListByQxdm(zbjgDm,whqx);
    }

    public List<String> getZbxdWhPclist(ZbPlanDTO dto) {
        //指标下达机关
        String whqx = dto.getSwjgdm();
        String jhny = dto.getJhny();
        //指标机关代码
        String zbjgDm = commonService.getQxdm();
        return zbTsjhxdWhModelMapper.getJhPcListByQxdm(zbjgDm,whqx,jhny);
    }

    /**
     * 获取发放机关下拉数据
     * @return
     */
    public List<FfjgSelVO> getFfjgSelect(){
        String whqx = commonService.getQxdm();
        //查询市局本身的发放机关
        List<FfjgSelVO> ffjgSelVOList =  zbTsjhxdWhModelMapper.getFfjgSelect(whqx);

        //市局退税机关增加"全省"
        if(whqx.length() == 5){
            List<FfjgSelVO> ffjgSelVOListPro = new ArrayList<>();
            FfjgSelVO province = new FfjgSelVO();
            province.setCode("133");
            province.setLabel("全省");
            ffjgSelVOListPro.add(province);
            if(!CollectionUtils.isEmpty(ffjgSelVOList)){
                ffjgSelVOList.addAll(ffjgSelVOListPro);
            }
        }
        return ffjgSelVOList;
    }

    /**
     * 退税计划维护查询-增加可分配指标余额
     * @param pageInfo
     * @param dto
     */
    public void addByjhye(PageInfoIn4Tsjhxd pageInfo,ZbPlanDTO dto) {
        String qxwh = commonService.getQxdm();
        if(qxwh.length() != 5){
            pageInfo.setShowYe(TlConstUtil.SF4NO);
            pageInfo.setByjhye(null);
            return;
        }
        String jhny = dto.getJhny();
        //指标机关代码
        String zbjgDm = qxwh.concat("00");//zbjgDm根据qxwh从dm_zbjg获得ck_zbjg(通过分析可知，目前zbjgDm可以通过qxwh后面加上00)

        BigDecimal byjhye = zbTsjhxdWhModelMapper.getByjhye(jhny,zbjgDm); //可分配指标余额
        if(byjhye == null){
            pageInfo.setShowYe(TlConstUtil.SF4NO);
            pageInfo.setByjhye(null);
        }else{
            pageInfo.setShowYe(TlConstUtil.SF4YES);
            pageInfo.setByjhye(byjhye);
        }
    }

    /**
     * 退税计划维护-初始化汇总表数据
     */
    public void initZbTsjhHzb(){
        //组装调用函数的参数：退税指标年月(系统当前年月)、指标机关代码（传值null,表示所有的指标机关都要初始化数据）
        Map paramMap = new HashMap();
        paramMap.put("tszbYn",TlDateUtils.format(new Date(), "yyyyMM"));
        paramMap.put("zbjgDm",null);
        zbTsjhxdWhModelMapper.callFunctionForZbTsjhzxHzb(paramMap);
    }
}
