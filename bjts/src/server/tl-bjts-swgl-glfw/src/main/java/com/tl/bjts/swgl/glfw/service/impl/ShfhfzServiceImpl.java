package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.bjts.swgl.glfw.dao.*;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.exception.BusinessMsgCons;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.CsShFztsgwry;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.CsShFztsgwryTmp;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.CsShSjtsgwry;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.QyqdEditDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.sjtsgwry.SjtsGwryDTO;
import com.tl.bjts.swgl.glfw.model.vo.SysUserVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.FztsNsrxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.FgqyListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.TzryListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.FztsqyqdVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.QyqdmxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxGwxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.SjtsgwryVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsCustomSetVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsDefaultSetVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszCustomVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszVO;
import com.tl.bjts.swgl.glfw.service.QuerySerivce;
import com.tl.bjts.swgl.glfw.service.ShfhfzService;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

/**
 * 作者:     likun
 * 创建时间： 2020-03-11
 * 描述：审核分户分组接口实现类
 */
@Service
public class ShfhfzServiceImpl  extends TPSysDictTransferDoor implements ShfhfzService{
    private  final Logger logger = LoggerFactory.getLogger(ShfhfzServiceImpl.class);
    Map<String, Map<String, Object>> shgwxx = new HashMap<>(); //岗位信息


    @Autowired
    CommonService commonService;

    @Autowired
    ShfhfzMapper shfhfzMapper;

    @Autowired
    QuerySerivce querySerivce;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    CsShFztsgwryTmpMapper csShFztsgwryTmpMapper;

    @Autowired
    CsShFztsgwryMapper csShFztsgwryMapper;

    @Autowired
    CsShSjtsgwryMapper csShSjtsgwryMapper;

    @Override
    public YdfltsszVO ydfltsszSelect() {
        YdfltsszVO vo = new YdfltsszVO();
        String swjgdm = commonService.getCurrentUser().getSwjgDm();

        //疑点分类推送规则设置（省局默认设置）
        Map gwxxDefalutMap = shfhfzMapper.getGwxxBySwjgdm("13300000000");
        gwxxDefalutMap = SnippetUtils.transformUpperCase(gwxxDefalutMap);
        if(gwxxDefalutMap != null){
            YdfltsDefaultSetVO defaultSetVO = new YdfltsDefaultSetVO();
            String bktgyd = (String)gwxxDefalutMap.get("bktgyd");
            String ktgyd = (String)gwxxDefalutMap.get("ktgyd");
            String wyd = (String)gwxxDefalutMap.get("wyd");
            String lsb = (String)gwxxDefalutMap.get("lsb");
            defaultSetVO.setBktgydMc( getGwmcByGwdm(bktgyd));
            defaultSetVO.setKtgydMc(getGwmcByGwdm(ktgyd));
            defaultSetVO.setWydMc( getGwmcByGwdm(wyd));
            defaultSetVO.setLsbMc( getGwmcByGwdm(lsb));
            vo.setDefaultSet(defaultSetVO);
        }else{
            vo.setDefaultSet(null);
        }
        //疑点分类推送规则设置(本机关推送岗位设置)
        Map gwxxCustomMap = shfhfzMapper.getGwxxBySwjgdm(swjgdm);
        gwxxCustomMap = SnippetUtils.transformUpperCase(gwxxCustomMap);
        vo.setSwjgmc(swjgdm + "  " + commonService.getSwjgmcByDm(swjgdm));
        if(gwxxCustomMap != null){
            YdfltsCustomSetVO customSetVO = new YdfltsCustomSetVO();
            String bktgyd = (String)gwxxCustomMap.get("bktgyd");
            String ktgyd = (String)gwxxCustomMap.get("ktgyd");
            String wyd = (String)gwxxCustomMap.get("wyd");
            String lsb = (String)gwxxCustomMap.get("lsb");
            customSetVO.setBktgyd(bktgyd);
            customSetVO.setBktgydMc( getGwmcByGwdm(bktgyd));
            customSetVO.setKtgyd(ktgyd);
            customSetVO.setKtgydMc(getGwmcByGwdm(ktgyd));
            customSetVO.setWyd(wyd);
            customSetVO.setWydMc( getGwmcByGwdm(wyd));
            customSetVO.setLsb(lsb);
            customSetVO.setLsbMc( getGwmcByGwdm(lsb));
            vo.setCustomSet(customSetVO);
        }else{
            vo.setCustomSet(null);
        }
        return vo;
    }

    @Override
//    @Transactional
    public void ydfltsszSave(Map paramMap) {
        String ydjb = (String)paramMap.get("ydjb");//疑点级别
        String gwdm = (String)paramMap.get("gwdm");//岗位代码
        if(StringUtils.isBlank(ydjb) || StringUtils.isBlank(gwdm)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        //添加税务机关代码
        paramMap.put("swjg_dm",commonService.getCurrentUser().getSwjgDm());
        shfhfzMapper.ydfltsszSave(paramMap);
    }

    @Override
    public List<YdfltsszCustomVO> ydfltsszGetCustom(Map paramMap) {
        List<YdfltsszCustomVO> list = new ArrayList<>();
        String ydjb = ((Number)paramMap.get("ydjb")).toString();//疑点级别
        if(StringUtils.isBlank(ydjb)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        //疑点分类推送规则设置（省局默认设置）
        Map gwxxDefalutMap = shfhfzMapper.getGwxxBySwjgdm("13300000000");
        gwxxDefalutMap = SnippetUtils.transformUpperCase(gwxxDefalutMap);
        String defalutGwdm = "SH01"; //某个疑点界别省级默认岗位代码
        if(gwxxDefalutMap != null){
            if(ydjb.equals("1.0")){
                defalutGwdm = (String)gwxxDefalutMap.get("bktgyd");
            }else if(ydjb.equals("2.0")){
                defalutGwdm = (String)gwxxDefalutMap.get("ktgyd");
            }else if(ydjb.equals("3.0")){
                defalutGwdm = (String)gwxxDefalutMap.get("wyd");
            }else if(ydjb.equals("4.0")){
                defalutGwdm = (String)gwxxDefalutMap.get("lsb");
            }
            int sh = Integer.parseInt(defalutGwdm.substring(3,4));
            for(int i = 1;i <= sh; i++){
                YdfltsszCustomVO vo = new YdfltsszCustomVO();
                vo.setGwdm("SH0" + i);
                vo.setGwmc(getGwmcByGwdm("SH0" + i));
                list.add(vo);
            }
        }else{
            return null;
        }

        return list;
    }

    @Override
    public SjtsgwryVO sjtsgwrySelect(Map paramMap) {
        SjtsgwryVO vo = new SjtsgwryVO();
        String shgwdm = (String)paramMap.get("shgwdm");//岗位代码（通览）
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        if(StringUtils.isBlank(shgwdm) || StringUtils.isBlank(shgwdm)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        paramMap.put("swjg_dm",swjgdm);
        paramMap.put("tsshdm",getTsshdmByGwdm(shgwdm));
        List<CzryxxVO> optional = querySerivce.queryCzryFromShxt(paramMap);

        List<CzryxxVO> choose = shfhfzMapper.queryChooseCzryxx(paramMap);

        //查询所有的取全部审核岗位和人员列表一栏展示 ，获取全选税务机关
        paramMap.put("swjg_dm", TlUtils.getPreSwjgdm(swjgdm));
        List<CzryxxGwxxVO> all = shfhfzMapper.queryAllCzryxx(paramMap);

        vo.setSwjgmc(swjgdm + "  " + commonService.getSwjgmcByDm(swjgdm));
        vo.setOptional(optional);
        vo.setChoose(choose);
        vo.setAll(all);
        return vo;
    }

    @Override
//    @Transactional
    public void sjtsgwryAdd(SjtsGwryDTO dto) {
        String shgwdm = dto.getShgwdm();//岗位代码（通览）
        List<String> user_ids = dto.getUser_ids();
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        if(StringUtils.isBlank(shgwdm) || CollectionUtils.isEmpty(user_ids)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        for(String user_id : user_ids){
            //如果存下，不加入到新增列表中
            CsShSjtsgwry sjtsgwry = new CsShSjtsgwry();
            sjtsgwry.setSwjgDm(swjgdm);
            sjtsgwry.setShgwdm(shgwdm);
            sjtsgwry.setUserId(user_id);
            CsShSjtsgwry result = csShSjtsgwryMapper.selectByPrimaryKey(sjtsgwry);
            if(result != null){
                continue;
            }
            sjtsgwry.setLrrq(new Date());
            csShSjtsgwryMapper.insertSelective(sjtsgwry);
        }
    }

    @Override
//    @Transactional
    public void sjtsgwryDelete(SjtsGwryDTO dto) {
        String shgwdm = dto.getShgwdm();//岗位代码（通览）
        List<String> user_ids = dto.getUser_ids();
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        if(StringUtils.isBlank(shgwdm) || CollectionUtils.isEmpty(user_ids)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        for(String user_id : user_ids){
            CsShSjtsgwry sjtsgwry = new CsShSjtsgwry();
            sjtsgwry.setSwjgDm(swjgdm);
            sjtsgwry.setShgwdm(shgwdm);
            sjtsgwry.setUserId(user_id);
            csShSjtsgwryMapper.deleteByPrimaryKey(sjtsgwry);
        }
    }

    @Override
    public List<CzryxxVO> fztsGwxxbox(Map paramMap) {
        String type = (String)paramMap.get("type");//获取的类型  1、分组推送企业清单维护  2、分组推送岗位查询何修改
        String shgwdm = (String)paramMap.get("shgwdm");//岗位代码（通览）
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        if(StringUtils.isBlank(shgwdm) || StringUtils.isBlank(type) ){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        paramMap.put("swjg_dm",swjgdm);
        if(TlConstUtil.SHFHFZ_GWXXBOX_TMP.equals(type)){
            return shfhfzMapper.fztsGwxxboxTmp(paramMap);
        }else{
            return shfhfzMapper.fztsGwxxboxFormal(paramMap);
        }
    }

    @Override
    public FztsNsrxxVO fztsGetnsrxx(Map paramMap) {
        String qyhgdm = (String)paramMap.get("qyhgdm"); //企业海关代码
        if(StringUtils.isBlank(qyhgdm)  ){
            throw new BusinessException("海关代码不能为空");
        }
        FztsNsrxxVO vo = tlMapper.getNsrxxByQyhgdmFromTssh(qyhgdm);
        if(vo == null){
            throw new BusinessException("输入的海关代码【" + paramMap.get("qyhgdm") + "】不存在，请检查！");
        }
        return vo;
    }

    @Override
    public FztsqyqdVO fztsqyqdSelect(FztsqyqdDTO dto) {
        ShfhfzServiceImpl proxy=(ShfhfzServiceImpl) AopContext.currentProxy();
        FztsqyqdVO vo = new FztsqyqdVO();
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        dto.setSwjg_dm(swjgdm);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        List<QyqdmxVO> mx = proxy.transferDictCode2Name(shfhfzMapper.fztsqyqdSelect(dto));
        vo.setSwjgmc(commonService.getSwjgmcByDm(swjgdm));
        vo.setMx(mx);
        return vo;
    }

    @Override
//    @Transactional
    public void fztsqyqdEdit(QyqdEditDTO dto) {
        String slg = dto.getSlg();
        String shg = dto.getShg();
        String fhg = dto.getFhg();
        String hzg = dto.getHzg();
        String ffg = dto.getFfg();

        if(StringUtils.isNotBlank(slg)){
            SysUserVO slgResult = tlMapper.getUserByCzrydm(slg);
            if(slgResult == null){
                throw new BusinessException("受理岗的操作人员不存在，请检查。");
            }
        }
        if(StringUtils.isNotBlank(shg)){
            SysUserVO shgResult = tlMapper.getUserByCzrydm(shg);
            if(shgResult == null){
                throw new BusinessException("审核岗的操作人员不存在，请检查。");
            }
        }
        if(StringUtils.isNotBlank(fhg)){
            SysUserVO fhgResult = tlMapper.getUserByCzrydm(fhg);
            if(fhgResult == null){
                throw new BusinessException("复审岗的操作人员不存在，请检查。");
            }
        }
        if(StringUtils.isNotBlank(hzg)){
            SysUserVO hzgResult = tlMapper.getUserByCzrydm(hzg);
            if(hzgResult == null){
                throw new BusinessException("核准岗的操作人员不存在，请检查。");
            }
        }
        if(StringUtils.isNotBlank(ffg)){
            SysUserVO ffgResult = tlMapper.getUserByCzrydm(ffg);
            if(ffgResult == null){
                throw new BusinessException("发放岗的操作人员不存在，请检查。");
            }
        }
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        CsShFztsgwryTmp fztsgwryTmp = new CsShFztsgwryTmp();
        fztsgwryTmp.setSwjgDm(swjgdm);
        BeanUtils.copyProperties(dto,fztsgwryTmp);
        //清空校验标志和校验结果
        fztsgwryTmp.setFlag(null);
        fztsgwryTmp.setNote(null);
        csShFztsgwryTmpMapper.updateByPrimaryKey(fztsgwryTmp);
    }


    public void fztsqyqdAdd(QyqdEditDTO dto) {
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        CsShFztsgwryTmp fztsgwryTmp = new CsShFztsgwryTmp();
        fztsgwryTmp.setSwjgDm(swjgdm);
        BeanUtils.copyProperties(dto,fztsgwryTmp);
        //临时表和正式表使用统一的主键
        fztsgwryTmp.setId(commonService.nextVal("cs_sh_fztsgwry"));
        fztsgwryTmp.setFlag(null);
        fztsgwryTmp.setLrsj(new Date());
        csShFztsgwryTmpMapper.insertSelective(fztsgwryTmp);
    }


    @Override
//    @Transactional
    public void fztsqyqdDelete(Map paramMap) {
        String ids = (String)paramMap.get("ids");
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        String idArr[] = ids.split(",");
        for(String id: idArr){
            CsShFztsgwryTmp fztsgwryTmp = new CsShFztsgwryTmp();
            fztsgwryTmp.setId(Long.parseLong(id));
            csShFztsgwryTmpMapper.deleteByPrimaryKey(fztsgwryTmp);
        }
    }

    @Override
//    @Transactional
    public void fztsqyqdCheck() {
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        //判断qyhgdm是否重复
        checkDuplicateQyhgdm(swjgdm);

        //企业不存在情况设置
        checkNotExistQyxx(swjgdm);

        //企业虽存在但有其他不通过情况的设置
        checkQyxxNotPast(swjgdm);

        //校验申报受理岗
        checkGwxxRight(swjgdm,TlConstUtil.GwXX_SLG);

        //校验审核岗
        checkGwxxRight(swjgdm,TlConstUtil.GwXX_SHG);

        //校验复审岗
        checkGwxxRight(swjgdm,TlConstUtil.GwXX_FSG);

        //校验核准岗
        checkGwxxRight(swjgdm,TlConstUtil.GwXX_HZG);

        //校验兼岗
        checkDuplicateGwxx(swjgdm);

        //校验岗位顺序
        checkGwxxOrder(swjgdm);

        //校验通过的，更新校验标志
        checkFinalUpdate(swjgdm);

        //更新cpcode
        checkUpdateCpcode(swjgdm);
    }

    /**
     * 判断qyhgdm是否重复
     * @param swjgdm  税务机关代码
     */
    public int checkDuplicateQyhgdm(String swjgdm){
        return shfhfzMapper.checkDuplicateQyhgdm(swjgdm);
    }

    /**
     * 企业不存在情况设置
     * @param swjgdm  税务机关代码
     */
    public int checkNotExistQyxx(String swjgdm){
        return shfhfzMapper.checkNotExistQyxx(swjgdm);
    }

    /**
     * 企业虽存在但有其他不通过情况的设置
     * @param swjgdm  税务机关代码
     */
    public int checkQyxxNotPast(String swjgdm){
        return shfhfzMapper.checkQyxxNotPast(swjgdm);
    }

    /**
     * 校验岗位下的操作员代码是否存在
     * @param swjgdm 税务机关代码
     * @param shgwdm  岗位代码
     */
    public void checkGwxxRight(String swjgdm,String shgwdm){
        //获取待检验的某个岗位下的操作员
        Map gwxxMap = new HashMap();
        gwxxMap.put("shgwdm",shgwdm);
        gwxxMap.put("swjg_dm",swjgdm);
        List<CzryxxVO> czryList = shfhfzMapper.fztsGwxxboxTmp(gwxxMap);
        if(CollectionUtils.isEmpty(czryList)){
            return;
        }
        for(CzryxxVO czryxxVO :czryList){
            String note = "";//校验信息
            boolean updateFlag = false;
            Map userMap = new HashMap();
            userMap.put("shgwdm",shgwdm);
            userMap.put("shgwdm4tssh",getTsshdmByGwdm(shgwdm));
            userMap.put("user_id",czryxxVO.getUser_id());
            userMap.put("swjg_dm",swjgdm);
            //审核系统中获取操作员信息
            Map retMap = querySerivce.queryFromShxtByUserId(userMap);
            if(retMap == null){
                note = getGwmcByGwdm(shgwdm) + "人员代码不存在";
                updateFlag = true;
            }else{
                retMap = SnippetUtils.transformUpperCase(retMap);
                String userState = (String)retMap.get("usrstate"); //操作员状态
                String swcode = (String)retMap.get("swcode"); //操作员状态所属的税务机关代码
                if(StringUtils.isNotBlank(userState) && userState.equals("D")){
                    note = getGwmcByGwdm(shgwdm) + "人员帐号已停用";
                    updateFlag = true;
                }else if(StringUtils.isNotBlank(swcode) && !swcode.equals(swjgdm)){
                    note = getGwmcByGwdm(shgwdm) + "非本机关人员";
                    updateFlag = true;
                }
            }
            if(updateFlag){
                userMap.put("note",note);
                //校验不通过的岗位信息
                shfhfzMapper.updateNoteByGwxx(userMap);
            }
        }
    }

    /**
     * 校验兼岗
     * @param swjgdm 税务机关代码
     * @return
     */
    public int checkDuplicateGwxx(String swjgdm){
        return shfhfzMapper.checkDuplicateGwxx(swjgdm);
    }

    /**
     * 校验岗位顺序
     * @param swjgdm  税务机关代码
     */
    public int checkGwxxOrder(String swjgdm){
        return shfhfzMapper.checkGwxxOrder(swjgdm);
    }

    /**
     * 校验通过，更新校验标志
     * @param swjgdm 税务机关代码
     * @return
     */
    public int checkFinalUpdate(String swjgdm){
        return shfhfzMapper.checkFinalUpdate(swjgdm);
    }

    /**
     * 校验后，更新cpcode
     * @param swjgdm 税务机关代码
     * @return
     */
    public int checkUpdateCpcode(String swjgdm){
        return shfhfzMapper.checkUpdateCpcode(swjgdm);
    }

    /**
     * 组推送企业清单维护-保存
     * 1、临时表cs_sh_fztsgwry_tmp数据迁移到正式表cs_sh_fztsgwry中
     * 2、清理临时表cs_sh_fztsgwry_tmp中flag=Y的记录
     */
    @Override
//    @Transactional
    public void fztsqyqdSave() {
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        //1、临时表cs_sh_fztsgwry_tmp数据迁移到正式表cs_sh_fztsgwry中
        shfhfzMapper.fztsqyqdTransfer(swjgdm);

        //2、清理临时表cs_sh_fztsgwry_tmp中flag=Y的记录
        CsShFztsgwryTmp fztsgwryTmp = new CsShFztsgwryTmp();
        fztsgwryTmp.setFlag("Y");
        fztsgwryTmp.setSwjgDm(swjgdm);
        csShFztsgwryTmpMapper.delete(fztsgwryTmp);
    }

    @Override
    public TzryListVO fztsgwplGettzry(Map paramMap) {
        TzryListVO vo = new TzryListVO();
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        String shgwdm = (String)paramMap.get("shgwdm");
        paramMap.put("swjg_dm",swjgdm);
        //获取调整前的岗位下的操作员
        List<CzryxxVO> before = shfhfzMapper.fztsGwxxboxFormal(paramMap);
        //获取调整后的岗位下的操作员
        paramMap.put("tsshdm",getTsshdmByGwdm(shgwdm));
        List<CzryxxVO> after = querySerivce.queryCzryFromShxt(paramMap);
        //增加虚拟人员
        CzryxxVO fake = new CzryxxVO();
        fake.setUser_id("999999");
        fake.setCzry_mc("999999  虚拟人员");
        before.add(fake);
        after.add(fake);
        vo.setSwjgmc(commonService.getSwjgmcByDm(swjgdm));
        vo.setBefore(before);
        vo.setAfter(after);
        return vo;
    }

    @Override
    public List<FgqyListVO> fztsgwplGetfgqy(Map paramMap){
        String user_id = (String)paramMap.get("user_id");//操作员代码
        String shgwdm = (String)paramMap.get("shgwdm"); //岗位代码
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        if(StringUtils.isBlank(shgwdm) || StringUtils.isBlank(user_id) ){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        paramMap.put("swjg_dm",swjgdm);
//        PageHelper.startPage((Integer) paramMap.get("pageNo"),(Integer)paramMap.get("pageSize"));
        return shfhfzMapper.fztsgwplGetfgqy(paramMap);

    }

    @Override
//    @Transactional
    public void fztsgwplPltz(Map paramMap) {
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        String shgwdm = (String)paramMap.get("shgwdm"); //岗位代码
        String user_before = (String)paramMap.get("user_before");//调整前操作员代码
        String user_after = (String)paramMap.get("user_after");//调整后操作员代码
        if(StringUtils.isBlank(shgwdm) || StringUtils.isBlank(user_before) || StringUtils.isBlank(user_after) ){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        if(user_before.equals(user_after)){
            throw new BusinessException("调整前人员与调整后人员不能相同,请重新选择！");
        }
        //校验
        checkPltz(swjgdm,shgwdm,user_after);
        paramMap.put("swjg_dm",swjgdm);
        shfhfzMapper.fztsgwplPltz(paramMap);
    }

    /**
     * 岗位批量调整 校验
     * 1、校验调整后人员是待调整岗位当前有效的人员
     * 2、校验调整后人员若是审核、复审、核准岗的，是否有企业存在被调整岗位和其他二者之间产生兼岗情况
     * @param swjg_dm  税务机关代码
     * @param shgwdm  岗位代码
     * @param user_after  调整后的操作人员代码
     */
    public void checkPltz(String swjg_dm,String shgwdm,String user_after){
        //虚拟人员不做校验
        if(user_after.equals("999999")){
            return;
        }
        Map paramMap = new HashMap();
        paramMap.put("swjg_dm",swjg_dm);
        paramMap.put("shgwdm4tssh",getTsshdmByGwdm(shgwdm));
        paramMap.put("user_id",user_after);
        Map userMap =  querySerivce.queryFromShxtByUserId(paramMap);
        if(userMap == null){
            throw new BusinessException("调整后的人员不具有" + getGwmcByGwdm(shgwdm) +"位权限");
        }
        userMap = SnippetUtils.transformUpperCase(userMap);
        String userState = (String)userMap.get("usrstate");
        if(StringUtils.isNotBlank(userState) && userState.equals("D")){
            throw new BusinessException("调整后的人员不具有" + getGwmcByGwdm(shgwdm) +"位权限");
        }
        int num = shfhfzMapper.checkDuplicateGwxxPltz(paramMap);
        if(num > 0){
            throw new BusinessException("调整后会有" + num + "户企业产生兼岗情况");
        }
    }

    @Override
    public FztsqyqdVO fztscxxgSelect(FztsqyqdDTO dto) {
        ShfhfzServiceImpl proxy=(ShfhfzServiceImpl) AopContext.currentProxy();
        FztsqyqdVO vo = new FztsqyqdVO();
        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        dto.setSwjg_dm(swjgdm);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        List<QyqdmxVO> mx = proxy.transferDictCode2Name(shfhfzMapper.fztscxxgSelect(dto));
        vo.setSwjgmc(commonService.getSwjgmcByDm(swjgdm));
        vo.setMx(mx);
        return vo;
    }

    @Override
//    @Transactional
    public void fztscxxgSave(QyqdEditDTO dto) {
        //校验岗位查询和修改的逻辑罗泽
        checkFormal(dto);

        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        CsShFztsgwry fztsgwry = null;

        if(dto.getId() != null){
            fztsgwry = csShFztsgwryMapper.selectByPrimaryKey(dto.getId());
            fztsgwry.setSwjgDm(swjgdm);
            fztsgwry.setBgsj(new Date());
            BeanUtils.copyProperties(dto,fztsgwry);
            csShFztsgwryMapper.updateByPrimaryKeySelective(fztsgwry);
        }else{
            Example example = new Example(CsShFztsgwry.class);
            Example.Criteria criteria = example.createCriteria();
            criteria.andEqualTo("swjgDm",swjgdm);
            criteria.andEqualTo("qyhgdm",dto.getQyhgdm());
            if(csShFztsgwryMapper.selectOneByExample(example) != null){
                throw new BusinessException("海关代码【" + dto.getQyhgdm() + "】已经存在，不能新增。");
            }else{
                fztsgwry = new CsShFztsgwry();
                fztsgwry.setSwjgDm(swjgdm);
                fztsgwry.setLrsj(new Date());
                BeanUtils.copyProperties(dto,fztsgwry);
                fztsgwry.setId(commonService.nextVal("cs_sh_fztsgwry"));
                csShFztsgwryMapper.insertSelective(fztsgwry);
            }
        }
    }

    /**
     * 校验岗位查询和修改功能
     * 1、校验海关代码是否重复
     * 2、校验企业信息的合法性
     * 3、校验岗位的合法性
     * 4、校验兼岗
     * 5、校验岗位非空则顺位在前的岗位都不能为空
     * @param dto
     */
    public void checkFormal(QyqdEditDTO dto){
        String qyhgdm = dto.getQyhgdm(); //企业海关代码
        if(StringUtils.isBlank(qyhgdm)){
            String note = "企业海关代码不能为空!";
            throw new BusinessException(note);
        }

        String swjgdm = commonService.getCurrentUser().getSwjgDm(); //税务机关代码
        //校验海关代码是否重复
        checkDuplicateQyhgdmFormal(qyhgdm,swjgdm);

        //校验企业信息的合法性
        checkQyxxRightFormal(qyhgdm,swjgdm);

        //校验岗位的合法性
        checkGwxxRightFormal(dto,swjgdm);

        //校验兼岗
        checkDuplicateGwxxFormal(dto,qyhgdm,swjgdm);

        //校验岗位非空则顺位在前的岗位都不能为空
        checkGwxxOrderFormal(dto,qyhgdm,swjgdm);
    }

    /**
     * 岗位查询和修改-校验海关代码是否重复
     * @param qyhgdm 海关代码
     * @param swjgdm  税务机关代码
     */
    public void checkDuplicateQyhgdmFormal(String qyhgdm,String swjgdm){
        int count = shfhfzMapper.checkDuplicateQyhgdmFormal(qyhgdm,swjgdm);
        if(count > 0){
            String note = "企业海关代码【" + qyhgdm  +"】重复!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
    }

    /**
     * 岗位查询和修改-校验企业信息的合法性
     * @param qyhgdm 海关代码
     * @param swjgdm  税务机关代码
     */
    public void checkQyxxRightFormal(String qyhgdm,String swjgdm){
        FztsNsrxxVO nsrxxVO = tlMapper.getNsrxxByQyhgdmFromTssh(qyhgdm);
        if(nsrxxVO == null){
            String note = "企业海关代码【" + qyhgdm  +"】不存在!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
        String zxFlag = nsrxxVO.getBazt(); //备案状态
        if(StringUtils.isNotBlank(zxFlag) && zxFlag.equals("R") ){
            String note = "企业海关代码【" + qyhgdm  +"】出口企业备案已注销!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
        String qyzt = nsrxxVO.getQyzt(); //企业状态
        if(StringUtils.isNotBlank(qyzt) && !qyzt.equals("03") ){
            String note = "企业海关代码【" + qyhgdm  +"】纳税人状态非正常" + qyzt;
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
        String swjgdmTssh = nsrxxVO.getSwjgdm(); //企业的税务机关代码
        if(StringUtils.isNotBlank(swjgdmTssh) && !swjgdm.equals(swjgdmTssh)){
            String note = "企业海关代码【" + qyhgdm  +"】的税务机关"  +swjgdmTssh+"非本机关!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
        String cpcode = nsrxxVO.getCpcode();
        if(StringUtils.isBlank(cpcode)){
            String note = "企业海关代码【" + qyhgdm  +"】的备案表cpcode为空!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
    }

    /**
     * 校验岗位的合法性
     * @param dto
     * @param swjgdm 岗位代码
     */
    public void  checkGwxxRightFormal(QyqdEditDTO dto,String swjgdm){
        String qyhgdm = dto.getQyhgdm();
        //受理岗
        checkGwxxRightFormal(qyhgdm,dto.getSlg(),TlConstUtil.GwXX_SLG,swjgdm);
        //审核岗
        checkGwxxRightFormal(qyhgdm,dto.getShg(),TlConstUtil.GwXX_SHG,swjgdm);
        //复审岗
        checkGwxxRightFormal(qyhgdm,dto.getFhg(),TlConstUtil.GwXX_FSG,swjgdm);
        //核准岗
        checkGwxxRightFormal(qyhgdm,dto.getHzg(),TlConstUtil.GwXX_HZG,swjgdm);
        //发放岗
        checkGwxxRightFormal(qyhgdm,dto.getFfg(),TlConstUtil.GwXX_FFG,swjgdm);
    }

    /**
     * 校验岗位的合法性(具体执行)
     * @param qyhgdm  海关代码
     * @param user_id   操作员代码
     * @param shgwdm  岗位代码
     * @param swjgdm  税务机关代码
     */
    public void checkGwxxRightFormal(String qyhgdm,String user_id,String shgwdm,String swjgdm){
        String gwMc = getGwmcByGwdm(shgwdm);
        //以下为校验合法性
        if(StringUtils.isNotBlank(user_id)){
            //校验tl_admin中是否存在
            SysUserVO slgResult = tlMapper.getUserByCzrydm(user_id);
            if(slgResult == null){
                String note = gwMc + "的操作人员不存在，请检查。";
                checkFinalUpdateFormal(qyhgdm,swjgdm,note);
                throw new BusinessException(note);
            }
            //校验审核系统中的合法性
            Map userMap = new HashMap();
            userMap.put("shgwdm4tssh",getTsshdmByGwdm(shgwdm));
            userMap.put("user_id",user_id);
            userMap.put("swjg_dm",swjgdm);

            //审核系统中获取操作员信息
            Map retMap = querySerivce.queryFromShxtByUserId(userMap);
            if(retMap == null){
                String note = gwMc + "的操作人员不存在！";
                checkFinalUpdateFormal(qyhgdm,swjgdm,note);
                throw new BusinessException(note);
            }else{
                retMap = SnippetUtils.transformUpperCase(retMap);
                String userState = (String)retMap.get("usrstate"); //操作员状态
                String swcode = (String)retMap.get("swcode"); //操作员状态所属的税务机关代码
                if(StringUtils.isNotBlank(userState) && userState.equals("D")){
                    String note = gwMc + "人员帐号已停用!";
                    checkFinalUpdateFormal(qyhgdm,swjgdm,note);
                    throw new BusinessException(note);
                }else if(StringUtils.isNotBlank(swcode) && !swcode.equals(swjgdm)){
                    String note = gwMc + "非本机关人员!";
                    checkFinalUpdateFormal(qyhgdm,swjgdm,note);
                    throw new BusinessException(note);
                }
            }
        }
    }

    /**
     * 岗位查询和修改(数据校验) 校验兼岗
     * @param dto dto
     * @param qyhgdm 海关代码
     * @param swjgdm  税务机关代码
     */
    public void checkDuplicateGwxxFormal(QyqdEditDTO dto,String qyhgdm,String swjgdm){
        String shg = dto.getShg(); //审核岗
        String fhg = dto.getFhg(); //复审岗
        String hzg = dto.getHzg(); //核准岗
        if((StringUtils.isNotBlank(shg) && StringUtils.isNotBlank(fhg) && shg.equals(fhg)) ||
                ((StringUtils.isNotBlank(shg)) && (StringUtils.isNotBlank(hzg)) && shg.equals(hzg)) ||
                ((StringUtils.isNotBlank(fhg)) && (StringUtils.isNotBlank(hzg)) && fhg.equals(hzg))){
            String note = "企业海关代码【" + qyhgdm  +"】审核、复核、核准不允许兼岗!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
    }

    /**
     * 岗位查询和修改(数据校验) 校验岗位非空则顺位在前的岗位都不能为空
     * @param dto
     * @param qyhgdm 海关代码
     * @param swjgdm  税务机关代码
     */
    public void checkGwxxOrderFormal(QyqdEditDTO dto,String qyhgdm,String swjgdm){
        String slg = dto.getSlg(); //申报受理岗
        String shg = dto.getShg(); //审核岗
        String fhg = dto.getFhg(); //复审岗
        String hzg = dto.getHzg(); //核准岗
        if((StringUtils.isNotBlank(shg) && StringUtils.isBlank(slg)) ||
                (StringUtils.isNotBlank(fhg) && (StringUtils.isBlank(slg) || StringUtils.isBlank(shg))) ||
                (StringUtils.isNotBlank(hzg) && (StringUtils.isBlank(slg) || StringUtils.isBlank(shg) || StringUtils.isBlank(fhg)))){
            String note = "企业海关代码【" + qyhgdm  +"】岗位非空则顺位在前的岗位都不能为空!";
            checkFinalUpdateFormal(qyhgdm,swjgdm,note);
            throw new BusinessException(note);
        }
    }

    /**
     * 岗位查询和修改-校验不通过后，修改校验信息
     * @param qyhgdm
     * @param swjgdm
     */
    public void checkFinalUpdateFormal(String qyhgdm,String swjgdm,String note){
        shfhfzMapper.checkFinalUpdateFormal(qyhgdm,swjgdm,note);
    }

    @Override
//    @Transactional
    public void fztscxxgDelete(Map paramMap) {
        String ids = (String)paramMap.get("ids");
        if(StringUtils.isBlank(ids)){
            throw new BusinessException(BusinessMsgCons.REQUEST_EMPTY);
        }
        String idArr[] = ids.split(",");
        for(String id: idArr){
            CsShFztsgwry fztsgwry = new CsShFztsgwry();
            fztsgwry.setId(Long.parseLong(id));
            csShFztsgwryMapper.deleteByPrimaryKey(fztsgwry);
        }
    }

    /**
     * 分组推送企业清单维护-导入excel
     * @param excels
     */
//    @Transactional
    public void importFztsqyqdExcel(List<String[]> excels) {
        List<QyqdEditDTO> list = excelToQyqdEditDTO(excels);
        //
        CsShFztsgwryTmp tmp = new CsShFztsgwryTmp();
        tmp.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        csShFztsgwryTmpMapper.delete(tmp);
        if(!CollectionUtils.isEmpty(list)){
            for(QyqdEditDTO dto : list){
                if(StringUtils.isBlank(dto.getNsrmc())){
                    dto.setNsrmc(tlMapper.getNsrxxByQyhgdmFromTssh(dto.getQyhgdm()).getNsrmc());
                }
                fztsqyqdAdd(dto);
            }
        }
    }

    /**
     * 将Excel 转换成 QyqdEditDTO 类
     * @param excels  excels数据
     * @return List<QyqdEditDTO>
     */
    private List<QyqdEditDTO> excelToQyqdEditDTO(List<String[]> excels) {
        QyqdEditDTO model;
        List<QyqdEditDTO> models=new ArrayList<>();
        try {
            if (excels==null||excels.size()<2){
                throw new BusinessException("未获取到excel中数据，请检查导入文件");
            }
            for(int i=0;i<excels.size();i++){
                if(i==0){
                    continue;
                }
                String[] excel = excels.get(i);
                model = new QyqdEditDTO();

                if(StringUtils.isBlank(excel[0])){ //海关代码
                    String errmsg="第"+(i+1)+"行，第1列海关代码不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    String msg = "第"+(i+1)+"行，第1列海关代码";
                    //校验长度
                    SnippetUtils.checkLength(excel[0],msg,32);
                    //校验合法性
                    FztsNsrxxVO fztsNsrxxVO = tlMapper.getNsrxxByQyhgdmFromTssh(excel[0]);
                    if(fztsNsrxxVO == null){
                        String errmsg = msg +"【" +excel[0] + "】不存在，请检查。" ;
                        throw new BusinessException(errmsg);
                    }
                    model.setQyhgdm(excel[0].toUpperCase());
                }

                if(StringUtils.isNotBlank(excel[1])){//企业名称
                    //校验长度
                    SnippetUtils.checkLength(excel[1],"第"+(i+1)+"行，第2列企业名称",100);
                    model.setNsrmc(excel[1]);
                }

                if(StringUtils.isNotBlank(excel[2])){//申报受理岗
                    String msg = "第"+(i+1)+"行，第3列审核岗";
                    //校验长度
                    SnippetUtils.checkLength(excel[2],msg,20);
                    //校验合法性
                    checkCzrydm(excel[2],i,msg);
                    model.setSlg(excel[2]);
                }

                if(StringUtils.isNotBlank(excel[3])){//审核岗
                    String msg = "第"+(i+1)+"行，第4列审核岗";
                    //校验长度
                    SnippetUtils.checkLength(excel[3],msg,20);
                    //校验合法性
                    checkCzrydm(excel[3],i,msg);
                    model.setShg(excel[3]);
                }
                if(StringUtils.isNotBlank(excel[4])){//复审岗
                    String msg = "第"+(i+1)+"行，第5列复审岗";
                    //校验长度
                    SnippetUtils.checkLength(excel[4],msg,20);
                    //校验合法性
                    checkCzrydm(excel[4],i,msg);
                    model.setFhg(excel[4]);
                }

                if(StringUtils.isNotBlank(excel[5])){//核准岗
                    String msg = "第"+(i+1)+"行，第6列核准岗";
                    //校验长度
                    SnippetUtils.checkLength(excel[5],msg,20);
                    //校验合法性
                    checkCzrydm(excel[5],i,msg);
                    model.setHzg(excel[5]);
                }

                if(StringUtils.isNotBlank(excel[6])){//发放岗
                    String msg = "第"+(i+1)+"行，第7列发放岗";
                    //校验长度
                    SnippetUtils.checkLength(excel[6],msg,20);
                    //校验合法性
                    checkCzrydm(excel[6],i,msg);
                    model.setFfg(excel[6]);
                }

                models.add(model);
            }
        }catch (Exception e){
            logger.error("不良企业维护-Excel数据处理发生异常：{}",e.getMessage(),e);
            throw new BusinessException(e.getMessage());
        }
        return models;
    }

    /**
     * 校验操作人员代码是否存在
     * @param czry_dm 操作人员代码
     */
    public void checkCzrydm(String czry_dm,int num,String msg){
        SysUserVO sysUserVO = tlMapper.getUserByCzrydm(czry_dm.toUpperCase());

        if(sysUserVO == null){
            String errmsg="第"+(num+1)+"行，" + msg + "【" +czry_dm + "】不存在，请检查。" ;
            throw new BusinessException(errmsg);
        }
    }

    /**
     * 根据岗位代码获取岗位名称
     * @param gwdm 岗位代码
     * @return
     */
    public String getGwmcByGwdm(String gwdm){
        if(shgwxx.isEmpty()){
            shgwxx= shfhfzMapper.selectByShgwdm();
        }
        Map gwxxMap = shgwxx.get(gwdm);
        if(gwxxMap == null){
            return null;
        }
        return (String)gwxxMap.get("shgwmc");
    }

    /**
     * 根据岗位代码获取审核系统中对应的岗位代码
     * @param gwdm 岗位代码
     * @return
     */
    public String getTsshdmByGwdm(String gwdm){
        if(shgwxx.isEmpty()){
            shgwxx= shfhfzMapper.selectByShgwdm();
        }
        Map gwxxMap = shgwxx.get(gwdm);
        if(gwxxMap == null){
            return null;
        }
        return (String)gwxxMap.get("tsshdm");
    }


}
