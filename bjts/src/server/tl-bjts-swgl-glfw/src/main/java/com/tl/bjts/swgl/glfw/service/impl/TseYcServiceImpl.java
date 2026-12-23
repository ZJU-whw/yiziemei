package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.TseYcMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.domain.DcbNsrYsbqcProfile;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.*;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.*;
import com.tl.bjts.swgl.glfw.service.TseYcService;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Author whg
 * @create 2024/5/10 16:55
 * @description：
 */
@Service
public class TseYcServiceImpl implements TseYcService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TseYcServiceImpl.class);

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    /**
     * 年_长度
     */
    private static final int YEAR_LEN = 4;

    /**
     * 保留小数_位数
     */
    private static final int DECIMAL_LEN = 6;

    /**
     * 读取文件字节长度
     */
    private static final int READ_FILE_BYTE_LEN = 1024;

    /**
     * 省市税务机关代码
     */
    protected static final List<String> PROVINCE_CITY = new ArrayList<>();

    static {
        PROVINCE_CITY.add("13300000000");
        PROVINCE_CITY.add("13301000000");
        PROVINCE_CITY.add("13302000000");
        PROVINCE_CITY.add("13303000000");
        PROVINCE_CITY.add("13304000000");
        PROVINCE_CITY.add("13305000000");
        PROVINCE_CITY.add("13306000000");
        PROVINCE_CITY.add("13307000000");
        PROVINCE_CITY.add("13308000000");
        PROVINCE_CITY.add("13309000000");
        PROVINCE_CITY.add("13310000000");
        PROVINCE_CITY.add("13311000000");
    }


    @Autowired
    private CommonUtils commonUtils;

    @Autowired
    private TseYcMapper tseYcMapper;

    @Autowired
    private CommonService commonService;

    /**
     * 查询退税额预测不符接单日志
     * @param dto
     * @return
     */
    @Override
    public List<TseYcQueryLogVO> queryLog(TseYcQueryLogDTO dto) {
        List<TseYcQueryLogVO> list = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            if (StringUtils.isEmpty(dto.getOrderSql())){
                dto.setOrderSql("CRTIME DESC");
            }
            commonUtils.setPageParam(dto);
            list = tseYcMapper.queryLog(dto);
        }catch (Exception e){
            LOGGER.error("查询退税额预测不符接单日志出错：{}",e.getMessage(),e);
            throw new BusinessException("查询退税额预测不符接单日志出错");
        }
        return list;
    }

    /**
     * 退税预测企业报送状态查询
     * @param dto
     * @return
     */
    @Override
    public List<TseYcQyBsztQueryVO> qyBsztQuery(TseYcQyBsztQueryDTO dto) {
        List<TseYcQyBsztQueryVO> list = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            if (StringUtils.isEmpty(dto.getOrderSql())){
                dto.setOrderSql("NSRSBH ASC");
            }
            commonUtils.setPageParam(dto);
            list = tseYcMapper.qyBsztQuery(dto);
        }catch (Exception e){
            LOGGER.error("退税预测企业报送状态查询出错：{}",e.getMessage(),e);
            throw new BusinessException("退税预测企业报送状态查询出错");
        }
        return list;
    }

    /**
     * 退税预测企业报送结果查询
     * @param dto
     * @return
     */
    @Override
    public List<TseYcQyBsjgQueryVO> qyBsjgQuery(TseYcQyBsjgQueryDTO dto) {
        List<TseYcQyBsjgQueryVO> list = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            if (StringUtils.isEmpty(dto.getOrderSql())){
                dto.setOrderSql("TSWCE DESC");
            }
            commonUtils.setPageParam(dto);
            list = tseYcMapper.qyBsjgQuery(dto);
        }catch (Exception e){
            LOGGER.error("退税预测企业报送结果查询出错：{}",e.getMessage(),e);
            throw new BusinessException("退税预测企业报送结果查询出错");
        }
        return list;
    }

    /**
     * 退税预测企业报送结果统计
     * @param dto
     * @return
     */
    @Override
    public TseYcQyBsjgQueryVO qyBsjgStat(TseYcQyBsjgQueryDTO dto) {
        TseYcQyBsjgQueryVO vo = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            vo = tseYcMapper.qyBsjgStat(dto);
            if (null != vo){
                if (null != vo.getYcTse() && !vo.getYcTse().equals(BigDecimal.ZERO)
                        && null != vo.getTsWce()){
                    vo.setTsWclv(vo.getTsWce().abs().divide(vo.getYcTse(),DECIMAL_LEN, RoundingMode.HALF_UP).multiply(HUNDRED));
                }
            }
        }catch (Exception e){
            LOGGER.error("退税预测企业报送结果统计出错：{}",e.getMessage(),e);
            throw new BusinessException("退税预测企业报送结果统计出错");
        }
        return vo;
    }

    /**
     * 计算误差额：申报退税额-预测退税额
     * @param ycTse
     * @param sjTse
     * @return
     */
    private BigDecimal calWce(BigDecimal ycTse,BigDecimal sjTse){
        if (null == ycTse){
            return null;
        }else {
            return sjTse.subtract(ycTse);
        }
    }

    /**
     * 计算误差率
     * @param ycTse
     * @param wce
     * @return
     */
    private BigDecimal calWclv(BigDecimal ycTse,BigDecimal wce){
        if (null == wce || null == ycTse){
            return null;
        }else {
            if(ycTse.compareTo(BigDecimal.ZERO)==0){
                if(wce.compareTo(BigDecimal.ZERO)==0){
                    return BigDecimal.ZERO;
                }else {
                    return new BigDecimal(100);
                }
            }
            return wce.abs().divide(ycTse,DECIMAL_LEN, RoundingMode.HALF_UP).multiply(HUNDRED);
        }
    }

    /**
     * 退税预测企业报送结果统计执行
     * @param dto
     */
    @Override
    public void statExecute(TseYcQyBsjgExecuteDTO dto) {
        if (PROVINCE_CITY.contains(dto.getSwjgDm())){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }
        try{
            //查询该税务机关下需要进行单户统计的企业信息:
            //1.预测表中无记录，但是是重点企业
            //2.预测表中有记录，但是统计标志为0或1
            List<TseYcQyQueryVO> statList = tseYcMapper.queryStatQy(dto);
            if(CollectionUtils.isEmpty(statList)){
                return;
            }
            //起始时间
            String firstDay = getFirstDayOfMonth(dto.getTjny());
            //结束时间
            String lastDay = getLastDayOfMonth(dto.getTjny());
            //统计年份
            String tjnd = dto.getTjny().substring(0,YEAR_LEN);
            //统计月份
            String tjyf = dto.getTjny().substring(YEAR_LEN);
            //待保存数据集合
            List<TseYcQyTjDTO> list = new ArrayList<>();
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            for (TseYcQyQueryVO item : statList){
                if(TlConst.TSEYC_JDTJ_FLAG_TJWC.equals(item.getJdtjFlag()) && !"1".equals(dto.getQrFlag())){
                    BusinessException bizExc =  new BusinessException(ResultCode.TSEYC_TJWC_CHECK);
                    bizExc.setMsg("当前统计年月:"+dto.getTjny()+",存在已完成统计的记录，是否重新执行统计?");
                    throw bizExc;
                }
                //统计单户企业的退税额和免抵额
                TseYcQyTjVO tjVo = null;
                //保存统计数据对象
                TseYcQyTjDTO tjDto = new TseYcQyTjDTO();
                try{
                    if (item.getTsjsfs().equals(TlConst.TSJSFS_SC)){
                        //生产
                        tjVo = tseYcMapper.queryQyTjSc(item.getCpcode(),firstDay,lastDay);
                    }else {
                        //外贸
                        tjVo = tseYcMapper.queryQyTjWm(item.getCpcode(),firstDay,lastDay);
                    }
                }catch (Exception e){
                    tjDto.setTjFlag(TlConst.TSEYC_JDTJ_FLAG_TJSB);
                    LOGGER.error("统计单户企业退税额和免抵额失败：" + item.getNsrdzdah() + "-" + firstDay);
                }
                tjDto.setId(item.getId());
                tjDto.setNsrdzdah(item.getNsrdzdah());
                tjDto.setTjnd(tjnd);
                tjDto.setTjyf(tjyf);
                if (StringUtils.isEmpty(tjDto.getTjFlag())){
                    BigDecimal tse = BigDecimal.ZERO;
                    BigDecimal mde = BigDecimal.ZERO;
                    if (null != tjVo){
                        tse = Optional.ofNullable(tjVo.getTse()).orElse(BigDecimal.ZERO);
                        mde = Optional.ofNullable(tjVo.getMde()).orElse(BigDecimal.ZERO);
                    }
                    tjDto.setTjTse(tse);
                    tjDto.setTjMde(mde);
                    tjDto.setWce(calWce(item.getTse(),tjDto.getTjTse()));
                    tjDto.setWclv(calWclv(item.getTse(),tjDto.getWce()));
                    tjDto.setTjFlag(TlConst.TSEYC_JDTJ_FLAG_TJWC);
                }
                tjDto.setTjTime(new Date());
                list.add(tjDto);
            }
            TseYcServiceImpl service = (TseYcServiceImpl)AopContext.currentProxy();
            service.saveTjAction(list);
        }catch ( BusinessException e){
           throw e;
        }catch (Exception e){
            LOGGER.error("退税预测企业报送结果统计执行出错：{}",e.getMessage(),e);
            throw new BusinessException("退税预测企业报送结果统计执行出错");
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    /**
     * 保存统计信息动作
     * @param list
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public void saveTjAction(List<TseYcQyTjDTO> list){
        for (TseYcQyTjDTO item : list){
            if (null == item.getId()){
                item.setId(commonService.nextVal(TlConst.SYQUENCY_TSEYC));
                tseYcMapper.insertTseYc(item);
            }else {
                tseYcMapper.updateTseYc(item);
            }
        }
    }

    /**
     * 获取统计年月的第一天
     * @param tjny
     * @return
     */
    private String getFirstDayOfMonth(String tjny){
        LocalDate localDate = LocalDate.of(Integer.valueOf(tjny.substring(0,YEAR_LEN)),Integer.valueOf(tjny.substring(YEAR_LEN)),1);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return df.format(localDate);
    }

    /**
     * 获取统计年月（下个月）的第一天
     * @param tjny
     * @return
     */
    private String getLastDayOfMonth(String tjny){
        LocalDate localDate = LocalDate.of(Integer.valueOf(tjny.substring(0,YEAR_LEN)),Integer.valueOf(tjny.substring(YEAR_LEN)),1);
        localDate = LocalDate.of(localDate.getYear(),localDate.getMonthValue(),localDate.lengthOfMonth());
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return df.format(localDate);
    }


    @Override
    public List<TseYcZdqyVO> pageZdqy(TseYcZdqyPageDTO dto) {
        List<TseYcZdqyVO> list = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            commonUtils.setPageParam(dto);
            list = tseYcMapper.queryZdqy(dto);
            //字段赋值
            list.forEach(TseYcZdqyVO::dealTsjsfs);
        }catch (Exception e){
            LOGGER.error("退税额预测-重点企业查询出错：{}",e.getMessage(),e);
            throw new BusinessException(String.format("退税额预测-重点企业查询出错:%s", e.getMessage()));
        }
        return list;
    }

    @Override
    public void addZdqy(TseYcZdqyAddDTO dto) {
        try{
            dto.setNsrdzdah(getNsrdzdahByNsrsbh(dto.getNsrsbh()));
            TseYcZdqyVO zdqyVO = checkForAddZdqy(dto);
            tseYcMapper.insertZdqy(dto.getNsrdzdah(),zdqyVO.getTsjsfsDm());
        }catch (Exception e){
            LOGGER.error("退税额预测-重点企业新增出错：{}",e.getMessage(),e);
            throw new BusinessException(String.format("退税额预测-重点企业新增出错:%s", e.getMessage()));
        }
    }

    private TseYcZdqyVO checkForAddZdqy(TseYcZdqyAddDTO dto) {
        //查询档案表
        TseYcZdqyVO zdqyVO = tseYcMapper.queryQyFromDab(dto.getNsrdzdah(),dto.getNsrmc());
        if (null == zdqyVO){
            throw new BusinessException("未查询到该企业，请刷新重试");
        }
        //退税计算方式，只允许1和2
        if (!TlConst.TSJSFS_SC.equals(zdqyVO.getTsjsfsDm()) && !TlConst.TSJSFS_WM.equals(zdqyVO.getTsjsfsDm())){
            throw new BusinessException("该企业的退税计算方式不属于生产或外贸，无法添加");
        }
        //校验税务机关是否越权
        String userSwjgPre = TlUtils.getPreSwjgdm(dto.getSwjgDm());
        if (!zdqyVO.getSwjgDm().startsWith(userSwjgPre)){
            throw new BusinessException("该企业不在您所属税务机关下，无法添加");
        }
        //校验是否已存在
        DcbNsrYsbqcProfile dcbNsrYsbqcProfile = tseYcMapper.queryZdqyByNsrdzdah(dto.getNsrdzdah());
        if (null != dcbNsrYsbqcProfile){
            throw new BusinessException("该企业已添加到重点企业名册");
        }

        return zdqyVO;
    }

    @Override
    public void updateZdqy(TseYcZdqyUpdateDTO dto) {
        try{
            dto.setNsrdzdah(getNsrdzdahByNsrsbh(dto.getNsrsbh()));
            DcbNsrYsbqcProfile dcbNsrYsbqcProfile = tseYcMapper.queryZdqyByNsrdzdah(dto.getNsrdzdah());
            if (null == dcbNsrYsbqcProfile){
                throw new BusinessException("未查询到该企业，请刷新重试");
            }
            tseYcMapper.updateZdqy(dto);
        }catch (Exception e){
            LOGGER.error("退税额预测-重点企业修改出错：{}",e.getMessage(),e);
            throw new BusinessException(String.format("退税额预测-重点企业修改出错:%s", e.getMessage()));
        }
    }

    @Override
    public void deleteZdqy(TseYcZdqyDeleteDTO dto) {
        try {
            dto.setNsrdzdah(getNsrdzdahByNsrsbh(dto.getNsrsbh()));
            checkForDeleteZdqy(dto);
            tseYcMapper.deleteZdqy(dto.getNsrdzdah());
        } catch (Exception e) {
            LOGGER.error("退税额预测-重点企业删除出错：{}", e.getMessage(), e);
            throw new BusinessException(String.format("退税额预测-重点企业删除出错:%s", e.getMessage()));
        }
    }

    private void checkForDeleteZdqy(TseYcZdqyDeleteDTO dto) {
        //查询档案表
        TseYcZdqyVO zdqyVO = tseYcMapper.queryQyFromDab(dto.getNsrdzdah(),null);
        if (null == zdqyVO){
            return;
        }
        //校验税务机关是否越权
        String userSwjgPre = TlUtils.getPreSwjgdm(dto.getSwjgDm());
        if (!zdqyVO.getSwjgDm().startsWith(userSwjgPre)){
            throw new BusinessException("该企业不在您所属税务机关下，无法删除");
        }
    }

    @Override
    public TseYcZdqyImportResultVO importZdqy(List<TseYcZdqyImportVO> importVOList, String swjgDm) {
        TseYcZdqyImportResultVO resultVO = new TseYcZdqyImportResultVO();
        resultVO.setTotalNum(importVOList.size());
        //校验
        List<TseYcZdqyVO> zdqyVOList = checkForImport(importVOList,swjgDm,resultVO);
        //保存
        if (!CollectionUtils.isEmpty(zdqyVOList)){
            tseYcMapper.batchInsertZdqy(zdqyVOList);
        }
        resultVO.dealSuccessNum();
        return resultVO;
    }

    private List<TseYcZdqyVO> checkForImport(List<TseYcZdqyImportVO> importVOList,
                                             String swjgDm,TseYcZdqyImportResultVO resultVO) {
        if (CollectionUtils.isEmpty(importVOList)){
            throw new BusinessException("导入内容不能为空");
        }
        //从记录表查询所有企业
        List<String> nsrsbhList = importVOList.stream().map(TseYcZdqyImportVO::getNsrsbh).collect(Collectors.toList());
        List<TseYcZdqyVO> zdqyVOList = tseYcMapper.queryDabQy(nsrsbhList);
        if (CollectionUtils.isEmpty(zdqyVOList)){
            throw new BusinessException("依据表格中的纳税人识别号未查询到任何企业");
        }
        Map<String, TseYcZdqyVO> zdqyVOMap = zdqyVOList.stream()
                .collect(Collectors.toMap(TseYcZdqyVO::getNsrsbh, Function.identity(), (k1, k2) -> k1));
        //是否已存在
        List<BigDecimal> nsrdzdahList = zdqyVOList.stream().map(TseYcZdqyVO::getNsrdzdah).collect(Collectors.toList());
        List<DcbNsrYsbqcProfile> ysbqcProfiles = tseYcMapper.queryZdqyByNsrdzdahList(nsrdzdahList);
        Map<BigDecimal, DcbNsrYsbqcProfile> ysbqcProfileMap = ysbqcProfiles.stream()
                .collect(Collectors.toMap(DcbNsrYsbqcProfile::getNsrdzdah, Function.identity(), (k1, k2) -> k1));
        //文件中nsrsbh是否重复
        Set<String> nsrsbhSet = new HashSet<>();
        //遍历校验
        List<TseYcZdqyVO> result = new ArrayList<>();
        String userSwjgPre = TlUtils.getPreSwjgdm(swjgDm);
        importVOList.forEach(importVO -> {
            String nsrsbh = importVO.getNsrsbh();
            String nsrmc = importVO.getNsrmc();
            //是否在档案表存在
            TseYcZdqyVO zdqyVO = zdqyVOMap.get(nsrsbh);
            if (null == zdqyVO){
                resultVO.addError(nsrmc,"通过纳税人识别号未查询到企业");
                return;
            }
            //退税计算方式，只允许1和2
            if (!TlConst.TSJSFS_SC.equals(zdqyVO.getTsjsfsDm()) && !TlConst.TSJSFS_WM.equals(zdqyVO.getTsjsfsDm())){
                resultVO.addError(nsrmc,"该企业的退税计算方式不属于生产或外贸，无法添加");
                return;
            }
            //名称是否一致
            if (!nsrmc.equals(zdqyVO.getNsrmc())){
                resultVO.addError(nsrmc,"纳税人名称和纳税人识别号无法对应");
                return;
            }
            //是否已存在
            DcbNsrYsbqcProfile oldYsbqcProfile = ysbqcProfileMap.get(zdqyVO.getNsrdzdah());
            if (null != oldYsbqcProfile){
                resultVO.addError(nsrmc,"该企业已添加到重点企业名册");
                return;
            }
            //校验税务机关是否越权
            if (!zdqyVO.getSwjgDm().startsWith(userSwjgPre)){
                resultVO.addError(nsrmc,"该企业不在您所属税务机关下");
                return;
            }
            //文件中nsrsbh是否重复
            if (nsrsbhSet.contains(nsrsbh)){
                resultVO.addError(nsrmc,"文件中该纳税人识别号重复");
                return;
            }else{
                nsrsbhSet.add(nsrsbh);
            }
            result.add(zdqyVO);
        });

        return  result;
    }

    @Override
    public List<TseYcZdqyVO> queryQy(TseYcQyQueryDTO dto) {
        List<TseYcZdqyVO> list = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            if (!StringUtils.isEmpty(dto.getNsrbs())){
                if (TlUtils.isContainChinese(dto.getNsrbs())){
                    dto.setNsrmc(dto.getNsrbs());
                }else {
                    dto.setNsrsbh(dto.getNsrbs());
                }
            }
            list = tseYcMapper.queryQy(dto);
            //字段赋值
            list.forEach(TseYcZdqyVO::dealTsjsfs);
        }catch (Exception e){
            LOGGER.error("模糊查询出口退税档案表企业出错：{}",e.getMessage(),e);
            throw new BusinessException(String.format("模糊查询出口退税档案表企业出错:%s", e.getMessage()));
        }
        return list;
    }

    @Override
    public void importZdqyTemplate(HttpServletResponse response) throws IOException {
        ServletOutputStream outputStream = null;
        InputStream inputStream = null;
        try {
            outputStream = response.getOutputStream();
            //定义文件输出格式
            response.setContentType("APPLICATION/OCTET-STREAM");
            response.setHeader("Content-Disposition", "attachment; filename="
                    + URLEncoder.encode("重点企业导入模板", "UTF-8") + ".xls");
            //读取文件
            inputStream = this.getClass().getClassLoader().getResourceAsStream("template/重点企业导入模板.xls");
            int len;
            byte[] buffer = new byte[READ_FILE_BYTE_LEN];
            while ((len = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, len);
            }
            // 关闭流
            outputStream.flush();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    @Override
    @Transactional
    public TseYcZdqyImportResultVO importZdqyAfterDelete(List<TseYcZdqyImportVO> importVOList, String swjgDm) {

        if(TlUtils.getPreSwjgdm(swjgDm).length()<=5){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }

        tseYcMapper.deleteZdqyBySwjgdm(swjgDm, null);

        return importZdqy(importVOList,commonService.getCurrentUser().getSwjgDm());
    }

    @Override
    @Transactional
    public TseYcZdqyImportResultVO importZdqy4Update(List<TseYcZdqyImportVO> importVOList, String swjgDm) {

        if(TlUtils.getPreSwjgdm(swjgDm).length()<=5){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }

        List<String> nsrsbhList = importVOList.stream().map(TseYcZdqyImportVO::getNsrsbh).collect(Collectors.toList());

        tseYcMapper.deleteZdqyBySwjgdm(swjgDm,nsrsbhList);

        return importZdqy(importVOList,commonService.getCurrentUser().getSwjgDm());
    }


    private BigDecimal getNsrdzdahByNsrsbh(String nsrsbh){
        BigDecimal nsrdzdah = tseYcMapper.queryNsrdzdahByNsrsbh(nsrsbh);
        if (null == nsrdzdah){
            throw new BusinessException(String.format("通过纳税人识别号【%s】未查询到纳税人电子档案号",nsrsbh));
        }
        return nsrdzdah;
    }

}
