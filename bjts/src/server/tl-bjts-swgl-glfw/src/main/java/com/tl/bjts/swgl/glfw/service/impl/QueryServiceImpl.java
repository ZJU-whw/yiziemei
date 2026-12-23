package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.dao.FgSrthsQdBhProfileMapper;
import com.tl.bjts.swgl.glfw.dao.JdglMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgSrthsQdBhProfile;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgSrthsQdProfile;
import com.tl.bjts.swgl.glfw.model.dto.BlqyxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.DzzmrzcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.SrthsqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.YwybaDTO;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import com.tl.bjts.swgl.glfw.service.QuerySerivce;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：
 */
@Service
public class QueryServiceImpl implements QuerySerivce{
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcQuerySevice;

    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper  tlMapper;

    @Autowired
    QuerySerivce querySerivce;
    @Autowired
    FgSrthsQdBhProfileMapper fgSrthsQdBhProfileMapper;
    @Autowired
    JdglMapper jdglMapper;
    @Autowired
    AppProperties appProperties;

    @Override
    public List<DzzmrzcxVO> queryDzzmrz(DzzmrzcxDTO dzzmrzcxDTO) {
        if(StringUtils.isBlank(dzzmrzcxDTO.getSwjg_dm())){
            dzzmrzcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dzzmrzcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(dzzmrzcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryDzzmrz(dzzmrzcxDTO);
    }

    @Override
    public Long queryDzzmrzCount(DzzmrzcxDTO dzzmrzcxDTO) {
        if(StringUtils.isBlank(dzzmrzcxDTO.getSwjg_dm())){
            dzzmrzcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dzzmrzcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(dzzmrzcxDTO.getSwjg_dm()));
        }
        return tlMapper.queryDzzmrz_Stat(dzzmrzcxDTO);
    }

    @Override
    public List<SrthsqdVO> querySrthsqd(SrthsqdDTO srthsqdDTO) {
        //收入退还书清单查询菜单中对于税务机关代码
        if(srthsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(srthsqdDTO.getSwjg_dm())){
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(srthsqdDTO.getSwjg_dm()));
            }
        }else{//收入退还书清单生成菜单
            srthsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return  tlMapper.querySrthsqd(srthsqdDTO);
    }

    @Override
    public Map querySrthsqdSum(SrthsqdDTO srthsqdDTO) {
        if(srthsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(srthsqdDTO.getSwjg_dm())){
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(srthsqdDTO.getSwjg_dm()));
            }
        }else{
            srthsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return  tlMapper.querySrthsqdSum(srthsqdDTO);
    }

    @Override
    public Long querySrthsqdCount(SrthsqdDTO srthsqdDTO) {
        if(srthsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(srthsqdDTO.getSwjg_dm())){
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                srthsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(srthsqdDTO.getSwjg_dm()));
            }
        }else{
            srthsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return tlMapper.querySrthsqd_Stat(srthsqdDTO);
    }

    @Override
    public String getSrthsByjhyeDesc() {
        String swjgdm = commonService.getCurrentUser().getSwjgDm();
        //获取指标机关代码
        Map swjgMap = SnippetUtils.transformUpperCase(tlMapper.selectSwjgByDm(swjgdm));
        String zbjgDm = (String)swjgMap.get("zbjg_dm");
        String currentYn = TlDateUtils.format(new Date(), "yyyyMM"); //当前年月
        //查询税务机关当月的退税指标计划余额
        BigDecimal byjhye = tlMapper.getSrthsByjhye(currentYn,zbjgDm);
        //如果是省局用户取不到计划余额，显示余额为0元，其他取不到提示未设置指标余额
        if(commonService.getQxdm().length() == 3 && byjhye == null){
            return "退税指标余额:0元";
        }else if(byjhye == null){
            return "税务机关未设置指标计划";
        }
        return  "退税指标余额:".concat(SnippetUtils.getNumberWan(byjhye)) + "万元";
    }

    @Override
    public void srthsqdGenerate4Check(SrthsqdDTO dto,SimpleResult rtn) {
        //清单操作类型
        String yjflag = dto.getYjflag();
        if(com.tl.common.ext.utils.StringUtils.isEmpty(yjflag) || yjflag.equals("1")){
            throw new BusinessException("查询条件中清单操作类型必须选择【可生成】,请核对。");
        }
        //获取退税额总额（包含增值税退税额和消费税退税额）
        Map tseMap = SnippetUtils.transformUpperCase(querySrthsqdSum(dto));
        BigDecimal zzsamtSum = (BigDecimal) tseMap.get("zzsamt"); //增值税退税额
        BigDecimal xfsamtSum = (BigDecimal) tseMap.get("xfsamt"); //消费税退税额
        BigDecimal tseSum = zzsamtSum.add(xfsamtSum);//退税额总额
        //总的退税额笔数
        Long tseCount = querySrthsqdCount(dto);

        //查询税务机关当月的退税指标计划余额
        String qxdm = commonService.getQxdm(); //权限代码
        String currentYn = TlDateUtils.format(new Date(), "yyyyMM"); //当前年月
        BigDecimal byjhye = tlMapper.getSrthsByjhye(currentYn,qxdm);
        byjhye = (byjhye == null ? BigDecimal.ZERO : byjhye);//本月计划余额
        /**
         * 根据魏总要求，判断退税额总额和退税指标计划余额的功能关闭（2021-09-14）
         */
//        if(tseSum.compareTo(byjhye) > 0){
//            throw new BusinessException("无法生成，经校验：本次待生成的退还书共" + tseCount +"笔，总的退税额【" + tseSum + "】大于退税指标计划余额【" + byjhye + "】,请确认。");
//        }
        //返回前端待生成的退还书的笔数和总的退税额，便于前端组装提示信息
        Map resultMap = new HashMap();
        resultMap.put("tseCount",tseCount);
        resultMap.put("byjhye",byjhye);
        resultMap.put("tseSum",tseSum);
        rtn.setData(resultMap);
    }

    @Override
    public void generateSrthsqd(SrthsqdDTO dto) {
        //1、查询出属于登录用户所在税务机关下所有未生成清单的退税书号码
        SysUser user = commonService.getCurrentUser();
        String swjgdm = user.getSwjgDm();
        String czryMc = user.getCzryMc();
        //queryType=2时(菜单生成)，在sql脚本中已经有清单标志=0的条件
        List<SrthsqdVO> srthsList =   querySerivce.querySrthsqd(dto);

        //获取清单编号
        String qdno = getQdno(swjgdm);
        //获取指标机关代码
        Map swjgMap = SnippetUtils.transformUpperCase(tlMapper.selectSwjgByDm(swjgdm));
        String zbjgDm = (String)swjgMap.get("zbjg_dm");
        //2、生成退还书编号对应的清单编号，并更新收入退还书明细表中的清单信息（fg_srths_qd）和写入清单信息表(fg_srths_qdbh)
        try {
            if(!CollectionUtils.isEmpty(srthsList)){
                srthsList.stream().forEach(item ->{
                    //更新收入退还书明细表中的清单信息
                    Date qdDate = new Date();
                    FgSrthsQdProfile updateSrthsQd = new FgSrthsQdProfile();
                    updateSrthsQd.setNo(item.getNo());
                    updateSrthsQd.setQdbz(TlConstUtil.SRTHS_QDBZ_YSC);
                    updateSrthsQd.setQdno(qdno);
                    updateSrthsQd.setQdDate(qdDate);
                    updateSrthsQd.setQdUser(czryMc);
                    updateSrthsQd.setZbjgDm(zbjgDm);
                    tlMapper.updateSrthsQdByPrimaryKey(updateSrthsQd);
                });
            }
        }catch (BusinessException e){
            logger.error("BusinessException-生成清单出错,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(dto),e.getMsg());
            throw  e;
        }catch (Exception  e){
            String errMsg = e.getMessage();
            logger.error("Exception-生成清单出错,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(dto),e.getMessage());
            throw new BusinessException(SnippetUtils.extractMessageByRegular(errMsg));
        }

        //写入或更新清单信息表
        FgSrthsQdBhProfile srthsQdBhProfile = new FgSrthsQdBhProfile();
        srthsQdBhProfile.setQdno(qdno);
        srthsQdBhProfile.setQdDate(new Date());
        srthsQdBhProfile.setSwjgDm(swjgdm);
        srthsQdBhProfile.setQdUser(czryMc);
        srthsQdBhProfile.setYxbz(TlConstUtil.SF4YES);
        try {
            fgSrthsQdBhProfileMapper.insert(srthsQdBhProfile);
        }catch (Exception e){
            fgSrthsQdBhProfileMapper.updateByPrimaryKey(srthsQdBhProfile);
        }
    }

    @Override
    public void srthsqdSetQdcz(Map dto) {
        tlMapper.srthsqdSetQdcz(dto);
    }

    /**
     * 清单撤回操作
     * 1、根据收入退还书号码更新fg_srths_qd表中的清单编号qdbh为空，清单标志qdbz为未生成
     * 2、根据清单编号更新fg_srths_qdbh标志中有效标志为N(注意由于多个退还书可能使用相同的清单编号，对于一个清单编号，只有
     *  当所有的退还书 都撤回时，该编号的有效标志才置为N)
     * @param noArr  待处理的收入退还书号码列表
     * @param qdnoArr 待处理的清单编号列表
     */
    public void withdrawSrthsqd(List<String> noArr, List<String> qdnoArr) {
        try {
            //查询出属于登录用户所在税务机关下所有未生成清单的退税书号码
            SysUser user = commonService.getCurrentUser();
            String swjgdm = user.getSwjgDm();
            //1、根据收入退还书号码更新fg_srths_qd表中的清单编号qdbh为空，清单标志qdbz为未生成
            for(String no : noArr){
                jdglMapper.updateSrthsQd(swjgdm,no);
            }
            for(String qdno : qdnoArr){
                jdglMapper.updateSrthsQdbh(swjgdm,qdno);
            }
        }catch (BusinessException e){
            logger.error("BusinessException-清单撤回出错,参数-收入退还书号码:{}-清单编号:{}-错误信息-{}", noArr,qdnoArr,e.getMsg());
            throw  e;
        }catch (Exception  e){
            logger.error("BusinessException-清单撤回出错,参数-收入退还书号码:{}-清单编号:{}-错误信息-{}", noArr,qdnoArr,e);
            throw new BusinessException(SnippetUtils.extractMessageByRegular(e.toString()));
        }
    }

    /**
     * 获取清单编号
     * 规则为：共19位：前7位税务机关代码+8位系统时间yyyyMMDD+4位项号
     * 根据税务机关代码前7位+系统当前时间，从清单信息中获取最大的编号，如果存在在此基础上+1，否则创建新的编号
     * @param swjgdm  税务机关代码
     * @return  清单编号
     */
    public String getQdno(String swjgdm){
        String swjgdmPre7 = swjgdm.substring(0,7); //税务机关代码前7位
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");//设置日期格式
        String date = df.format(new Date());// new Date()为获取当前系统时间，也可使用当前时间戳
        String qdno15 = swjgdmPre7.concat(date); //前15位清单编号

        //根据前7位税务机关代码+8位系统时间yyyyMMDD查询清单 查询清单信息表最大的清单编号
        String qdnoMax = jdglMapper.selectMaxQdno(qdno15);
        String xh = "0001";//项号
        if(StringUtils.isNotBlank(qdnoMax)){
            xh = String.format("%04d",Integer.parseInt(qdnoMax.substring(15)) + 1);
        }
        return qdno15.concat(xh);
    }

    @Override
    public List<YwybaVO> queryYwyba(YwybaDTO ywybaDTO) {
        if(StringUtils.isBlank(ywybaDTO.getSwjg_dm())){
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(ywybaDTO.getSwjg_dm()));
        }
        return tlMapper.queryYwyba(ywybaDTO);
    }

    @Override
    public Long queryYwybaCount(YwybaDTO ywybaDTO) {
        if(StringUtils.isBlank(ywybaDTO.getSwjg_dm())){
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(ywybaDTO.getSwjg_dm()));
        }
        return tlMapper.queryYwyba_Stat(ywybaDTO);
    }

    @Override
    public List<BlqyxxwhMxVO> queryBlqyxxwhMx(BlqyxxcxDTO blqyxxcxDTO) {
        if (StringUtils.isBlank(blqyxxcxDTO.getSwjg_dm())){
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(blqyxxcxDTO.getSwjg_dm()));

        }
        //录入人的税务机关代码也要做处理
        if (StringUtils.isBlank(blqyxxcxDTO.getNsr_swjg_dm())){
            blqyxxcxDTO.setNsr_swjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            blqyxxcxDTO.setNsr_swjg_dm(TlUtils.getPreSwjgdm(blqyxxcxDTO.getNsr_swjg_dm()));
        }
        return tlMapper.queryBlqyxxwhMx(blqyxxcxDTO);
    }

    @Override
    public Long queryBlqyxxwhMxCount(BlqyxxcxDTO blqyxxcxDTO) {
        if (StringUtils.isBlank(blqyxxcxDTO.getSwjg_dm())){
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(blqyxxcxDTO.getSwjg_dm()));

        }
        //录入人的税务机关代码也要做处理
        if (StringUtils.isBlank(blqyxxcxDTO.getNsr_swjg_dm())){
            blqyxxcxDTO.setNsr_swjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            blqyxxcxDTO.setNsr_swjg_dm(TlUtils.getPreSwjgdm(blqyxxcxDTO.getNsr_swjg_dm()));
        }
        return tlMapper.queryBlqyxxwhMx_Stat(blqyxxcxDTO);
    }

    @Override
    public BlqyxxwhQyxxVO queryQyxx(BlqyxxcxDTO blqyxxcxDTO) {
        if (StringUtils.isBlank(blqyxxcxDTO.getSwjg_dm())){
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            blqyxxcxDTO.setSwjg_dm(TlUtils.getPreSwjgdm(blqyxxcxDTO.getSwjg_dm()));

        }
        BlqyxxwhQyxxVO vo = tlMapper.queryQyxx(blqyxxcxDTO);
        if(vo != null){
            //获取行业名称
            Map hyxxMap = querySerivce.queryHyxxByCode(vo.getHydm());
            hyxxMap = SnippetUtils.transformUpperCase(hyxxMap);
            String hyMc = vo.getHydm() + "  " + (hyxxMap != null ? (String)hyxxMap.get("name") : "");
            vo.setHydm(hyMc);
        }
        return vo;
    }

    @Override
    public List<CzryxxVO> queryCzryFromShxt(Map paramMap) {
        String sqid= "queryCzryFromShxt";
        List<CzryxxVO> czryList = (List<CzryxxVO>)jdbcQuerySevice.commonQueryList(paramMap,sqid);
        return czryList;
    }

    @Override
    public Map queryFromShxtByUserId(Map paramMap) {
        String sqid= "queryFromShxtByUserId";
        Map resultMap = (Map) jdbcQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.SHXT);
        return resultMap;
    }

    @Override
    public Map queryHyxxByCode(String code) {
        if(!appProperties.getJsSwitch()){
            return null;
        }
        String sqid= "queryHyxxByCode";
        Map resultMap = (Map) jdbcQuerySevice.commonQuery(code,sqid, MultipleDataSourceHolder.SHXT);
        return resultMap;
    }
}
