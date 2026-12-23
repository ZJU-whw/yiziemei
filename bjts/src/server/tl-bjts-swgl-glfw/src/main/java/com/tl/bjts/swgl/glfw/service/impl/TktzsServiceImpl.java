package com.tl.bjts.swgl.glfw.service.impl;
import com.tl.bjts.swgl.glfw.dao.FgTktzsQdBhProfileMapper;
import com.tl.bjts.swgl.glfw.dao.JdglMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgTktzsQdBhProfile;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgTktzsQdProfile;
import com.tl.bjts.swgl.glfw.model.dto.TktzsqdDTO;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.service.TktzsService;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 作者:  zhuzhiyan
 * 创建时间： 2021-01-11
 * 描述：
 */
@Service
public class TktzsServiceImpl implements TktzsService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcQuerySevice;

    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    TktzsService tktzsService;
    @Autowired
    FgTktzsQdBhProfileMapper fgTktzsQdBhProfileMapper;
    @Autowired
    JdglMapper jdglMapper;

    @Override
    public List<TktzsqdVO> queryTktzsqd(TktzsqdDTO tktzsqdDTO) {
        if(tktzsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(tktzsqdDTO.getSwjg_dm())){
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(tktzsqdDTO.getSwjg_dm()));
            }
        }else{//调库通知单清单生成
            tktzsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return  tlMapper.queryTktzsqd(tktzsqdDTO);
    }

    @Override
    public Long queryTktzsqdCount(TktzsqdDTO tktzsqdDTO) {
        if(tktzsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(tktzsqdDTO.getSwjg_dm())){
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(tktzsqdDTO.getSwjg_dm()));
            }
        }else{
            tktzsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return tlMapper.queryTktzsqd_Stat(tktzsqdDTO);
    }

    @Override
    public Map queryTktzsqdSum(TktzsqdDTO tktzsqdDTO) {
        if(tktzsqdDTO.getQueryType().equals("1")){
            if(StringUtils.isBlank(tktzsqdDTO.getSwjg_dm())){
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                tktzsqdDTO.setSwjg_dm(TlUtils.getPreSwjgdm(tktzsqdDTO.getSwjg_dm()));
            }
        }else{
            tktzsqdDTO.setSwjg_dm(commonService.getCurrentUser().getSwjgDm());
        }
        return tlMapper.queryTktzsqdSum(tktzsqdDTO);
    }

    @Override
    public void generateTktzsqd(TktzsqdDTO dto) {
        //1、查询出属于登录用户所在税务机关下所有未生成清单的退税书号码
        SysUser user = commonService.getCurrentUser();
        String swjgdm = user.getSwjgDm();
        String czryMc = user.getCzryMc();
        //queryType=2时(菜单生产)，在sql脚本中已经有清单标志=0的条件
        List<TktzsqdVO> tktzsList =  tktzsService.queryTktzsqd(dto);
        //获取清单编号
        String qdno = getQdno(swjgdm);
        //获取指标机关代码
        Map swjgMap = SnippetUtils.transformUpperCase(tlMapper.selectSwjgByDm(swjgdm));
        String zbjgDm = (String)swjgMap.get("zbjg_dm");
        //2、生成通知书编号对应的清单编号，并更新收入通知书明细表中的清单信息（fg_tktzs_qd）和写入清单信息表(fg_tktzs
        //_qdbh)
        try {
            if(!CollectionUtils.isEmpty(tktzsList)){
                tktzsList.stream().forEach(item ->{
                    //更新收入通知书明细表中的清单信息
                    Date qdDate = new Date();
                    FgTktzsQdProfile updateTktzsQd = new FgTktzsQdProfile();
                    updateTktzsQd.setNo(item.getNo());
                    updateTktzsQd.setQdbz(TlConstUtil.TKTZS_QDBZ_YSC);
                    updateTktzsQd.setQdno(qdno);
                    updateTktzsQd.setQdDate(qdDate);
                    updateTktzsQd.setQdUser(czryMc);
                    updateTktzsQd.setZbjgDm(zbjgDm);
                    tlMapper.updateTktzsQdByPrimaryKey(updateTktzsQd);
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
        FgTktzsQdBhProfile tktzsQdBhProfile = new FgTktzsQdBhProfile();
        tktzsQdBhProfile.setQdno(qdno);
        tktzsQdBhProfile.setQdDate(new Date());
        tktzsQdBhProfile.setSwjgDm(swjgdm);
        tktzsQdBhProfile.setQdUser(czryMc);
        tktzsQdBhProfile.setYxbz(TlConstUtil.SF4YES);
        try {
            fgTktzsQdBhProfileMapper.insert(tktzsQdBhProfile);
        }catch (Exception e){
            fgTktzsQdBhProfileMapper.updateByPrimaryKey(tktzsQdBhProfile);
        }
    }

    @Override
    public void tktzsqdSetQdcz(Map dto) {
        tlMapper.tktzsqdSetQdcz(dto);
    }

    /**
     * 清单撤回操作
     * 1、根据调库通知书号码更新fg_tktzs_qd表中的清单编号qdbh为空，清单标志qdbz为未生成
     * 2、根据清单编号更新fg_tktzs_qdbh标志中有效标志为N(注意由于多个调库通知书可能使用相同的清单编号，对于一个清单编号，只有
     *  当所有的调库通知书 都撤回时，该编号的有效标志才置为N)
     * @param noArr  待处理的调库通知书号码列表
     * @param qdnoArr 待处理的清单编号列表
     */
    public void withdrawTktzsqd(List<String> noArr, List<String> qdnoArr) {
        try {
            //查询出属于登录用户所在税务机关下所有未生成清单的退税书号码
            SysUser user = commonService.getCurrentUser();
            String swjgdm = user.getSwjgDm();
            //1、根据收入退还书号码更新fg_srths_qd表中的清单编号qdbh为空，清单标志qdbz为未生成
            for(String no : noArr){
                jdglMapper.updateTktzsQd(swjgdm,no);
            }
            for(String qdno : qdnoArr){
                jdglMapper.updateTktzsQdbh(swjgdm,qdno);
            }
        }catch (BusinessException e){
            logger.error("BusinessException-清单撤回出错,参数-调库通知书号码:{}-清单编号:{}-错误信息-{}", noArr,qdnoArr,e.getMsg());
            throw  e;
        }catch (Exception  e){
            logger.error("Exception-清单撤回出错,参数-调库通知书号码:{}-清单编号:{}-错误信息-{}", noArr,qdnoArr,e.toString());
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
}