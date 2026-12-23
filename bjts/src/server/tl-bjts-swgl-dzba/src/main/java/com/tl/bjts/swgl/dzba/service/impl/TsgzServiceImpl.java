package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.TsgzMapper;
import com.tl.bjts.swgl.dzba.dao.profile.tsgz.*;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.domain.tsgz.*;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.tsgz.TsgzSwjgDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.model.vo.tsgz.*;
import com.tl.bjts.swgl.dzba.service.ITsgzService;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.DateTimeUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @描述: 态势感知服务实现类
 * @作者: likun
 * @时间: 2021/6/30 11:27
 */
@Service
public class TsgzServiceImpl implements ITsgzService{
    private  final Logger logger = LoggerFactory.getLogger(TsgzServiceImpl.class);
    public BigDecimal Hundred = new BigDecimal(100);
    /**
     * 循环处理的次数
     */
    private static LinkedList<Long> circleTimes12 = new LinkedList<>();
    /**
     * 申报业务表
     */
    private static LinkedList<String> swywbDmSet = new LinkedList<>();

    /**
     * 序号对应的年月，1代表当前年月-1，2代表当前年月-2
     */
    private static ConcurrentHashMap<String ,Object> xhNyMap = new ConcurrentHashMap();

    /**
     * 序号对应的年月，12代表本月，11代表当前年月-1,10代表当前年月-2
     */
    private static ConcurrentHashMap<String ,Object> xhNyDescMap = new ConcurrentHashMap();

    /**
     * 管理类别集合
     */
    private static LinkedList<String> gllbSet = new  LinkedList<>();

    /**
     * 申报种类代码集合
     */
    private static LinkedList<String> sbzlDmSet = new  LinkedList<>();

    static {
        circleTimes12.add(1L);
        circleTimes12.add(2L);
        circleTimes12.add(3L);
        circleTimes12.add(4L);
        circleTimes12.add(5L);
        circleTimes12.add(6L);
        circleTimes12.add(7L);
        circleTimes12.add(8L);
        circleTimes12.add(9L);
        circleTimes12.add(10L);
        circleTimes12.add(11L);
        circleTimes12.add(12L);

        swywbDmSet.add(TlConstUtil.SBYWBDM_WM_MTS);
        swywbDmSet.add(TlConstUtil.SBYWBDM_SC_MDT);
        swywbDmSet.add(TlConstUtil.SBYWBDM_WZF_DBTS);

        gllbSet.add(TlConstUtil.GLLB_A);
        gllbSet.add(TlConstUtil.GLLB_B);
        gllbSet.add(TlConstUtil.GLLB_C);
        gllbSet.add(TlConstUtil.GLLB_D);

        sbzlDmSet.add(TlConstUtil.SBZL_TSSB);
        sbzlDmSet.add(TlConstUtil.SBZL_DZBA);
        sbzlDmSet.add(TlConstUtil.SBZL_ZGBA);
        sbzlDmSet.add(TlConstUtil.SBZL_QTYW);
    }

    @Autowired
    CommonService commonService;
    @Autowired
    TsgzMapper tsgzMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    TsgzDzbaDjHsProfileMapper tsgzDzbaDjHsProfileMapper;
    @Autowired
    TsgzDzbaDjBdqsbProfileMapper tsgzDzbaDjBdqsbProfileMapper;
    @Autowired
    TsgzDzbaBaDqqkbProfileMapper tsgzDzbaBaDqqkbProfileMapper;
    @Autowired
    TsgzDzbaBaBdqsbProfileMapper tsgzDzbaBaBdqsbProfileMapper;
    @Autowired
    TsgzDzbaBaTsfstjbProfileMapper tsgzDzbaBaTsfstjbProfileMapper;
    @Autowired
    TsgzDzbaHcQktjbProfileMapper tsgzDzbaHcQktjbProfileMapper;
    @Autowired
    TsgzCktsYwflqktjbProfileMapper tsgzCktsYwflqktjbProfileMapper;
    @Autowired
    TsgzCktsBdqsbProfileMapper tsgzCktsBdqsbProfileMapper;
    @Autowired
    TsgzCktsFlgltjbProfileMapper tsgzCktsFlgltjbProfileMapper;
    @Autowired
    TsgzQtYwblqktjbProfileMapper tsgzQtYwblqktjbProfileMapper;
    @Autowired
    TsgzQtBaxzzxProfileMapper tsgzQtBaxzzxProfileMapper;
    @Autowired
    TsgzQtBaxxProfileMapper tsgzQtBaxxProfileMapper;

    @Override
    public TsgzVO getTsgzResult(TsgzSwjgDTO dto) {
        /**
         * 税务机关代码优先以前端传递过来的为主，如果前端没有传递，则使用会话中的税务机关代码
         */
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        if(dto != null && StringUtils.isNotBlank(dto.getSwjgDm())){
            swjgDm = dto.getSwjgDm();
        }
        TsgzVO tsgzVO = new TsgzVO();
        //获取用户信息
        TsgzUserInfo userInfo = getTsgzUserInfo(swjgDm);
        tsgzVO.setUserInfo(userInfo);

        //获取当前登录人的权限税务机关代码
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);
        getTsgzResultCore(tsgzVO,qxdm);
        return tsgzVO;
    }

    /**
     * 产生态势感知核心数据
     * @param tsgzVO TsgzVO
     * @param qxdm 权限税务机关代码
     */
    public void getTsgzResultCore(TsgzVO tsgzVO,String qxdm) {

        // 1、数字化单证备案-基础信息
        SzhJcxx szhJcxx = getSzhJcxx(qxdm);
        tsgzVO.setSzhJcxx(szhJcxx);

        // 2、数字化单证备案-登记户数
        SzhDjhs szhDjhs = tsgzMapper.szhDjhs(qxdm);
        tsgzVO.setSzhDjhs(szhDjhs);

        //3、数字化单证备案-登记户数变动趋势
        List<SzhDjBdqs> szhDjBdqs = tsgzMapper.szhDjBdqs(qxdm);
        tsgzVO.setSzhDjBdqs(pickData4SzhDjBdqs(szhDjBdqs));

        // 4、数字化单证备案-备案按退税方式统计
        SzhBaTsfstj szhBaTsfstj = getSzhBaTsfstj(qxdm);
        tsgzVO.setSzhBaTsfstj(szhBaTsfstj);

        // 5、数字化单证备案-备案变动趋势
        List<SzhBaBdqs> szhBaBdqs = tsgzMapper.szhBaBdqs(qxdm);
        tsgzVO.setSzhBaBdqs(pickData4SzhBaBdqs(szhBaBdqs));

        // 6、税务端单证核查
        HcQktj hcQktj = tsgzMapper.hcQktj(qxdm);
        tsgzVO.setHcQktj(hcQktj);

        // 7、出口退税-按业务分类退税情况统计(本年累计）
        CktsYwflqktj cktsYwflqktj = getCktsYwflqktj(qxdm);
        tsgzVO.setCktsYwflqktj(cktsYwflqktj);

        // 8、出口退税-变动趋势
        List<CktsBdqs> cktsBdqs = tsgzMapper.cktsBdqs(qxdm);
        tsgzVO.setCktsBdqs(pickData4CktsBdqs(cktsBdqs));

        // 9、出口退税-按分类管理统计
        List<CktsFlgltj> cktsFlgltj = tsgzMapper.cktsFlgltj(qxdm);
        tsgzVO.setCktsFlgltj(cktsFlgltj);

        // 10、出口退税-业务办理情况列表
        List<QtYwblqktj> qtYwblqktj = tsgzMapper.qtYwblqktj(qxdm);
        tsgzVO.setQtYwblqktj(qtYwblqktj);

        // 11、出口退税-近6个月退税变动趋势表
        List<QtBaxzzx>  qtBaxzzx = tsgzMapper.qtBaxzzx(qxdm);
        tsgzVO.setQtBaxzzx(pickData4QtBaxzzx(qtBaxzzx));

        // 12、本年累计新增、变更、注销企业信息
        QtBaxx qtBaxx = tsgzMapper.qtBaxx(qxdm);
        tsgzVO.setQtBaxx(qtBaxx);
    }

    /**
     * 挑选出符合近12个月的出口退税-变动趋势数据
     * @param datas  数据库中查询出来的数据(可能包含不符合规范的数据，比如有些之前统计税务机关近期不在统计)
     * @return
     */
    public  List<CktsBdqs> pickData4CktsBdqs(List<CktsBdqs> datas){
        if(datas == null || CollectionUtils.isEmpty(datas)){
            return null;
        }
        List<CktsBdqs> retList = new ArrayList<>();
        initXhNyMap();
        circleTimes12.stream().forEach(xh ->{
            String ny = (String)xhNyMap.get(String.valueOf(xh));
            if(StringUtils.isBlank(ny)){
                return;
            }
            CktsBdqs result = datas.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
            if(result != null){
                retList.add(result);
            }
        });
        return retList;
    }

    /**
     * 挑选出符合出口退税-近6个月退税变动趋势数据
     * @param datas  数据库中查询出来的数据(可能包含不符合规范的数据，比如有些之前统计税务机关近期不在统计)
     * @return
     */
    public  List<QtBaxzzx> pickData4QtBaxzzx(List<QtBaxzzx> datas){
        if(datas == null || CollectionUtils.isEmpty(datas)){
            return null;
        }
        List<QtBaxzzx> retList = new ArrayList<>();
        initXhNyMap();
        circleTimes12.stream().forEach(xh ->{
            String ny = (String)xhNyMap.get(String.valueOf(xh));
            if(StringUtils.isBlank(ny)){
                return;
            }
            //只统计近6个月
            if(xh > 6){
                return;
            }
            QtBaxzzx result = datas.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
            if(result != null){
                retList.add(result);
            }
        });
        return retList;
    }

    /**
     * 挑选出符合近12个月登记户数变动趋势数据
     * @param datas  数据库中查询出来的数据(可能包含不符合规范的数据，比如有些之前统计税务机关近期不在统计)
     * @return
     */
    public  List<SzhDjBdqs> pickData4SzhDjBdqs(List<SzhDjBdqs> datas){
        if(datas == null || CollectionUtils.isEmpty(datas)){
            return null;
        }
        List<SzhDjBdqs> retList = new ArrayList<>();
        initXhNyDescMap();
        circleTimes12.stream().forEach(xh ->{
            String ny = (String)xhNyDescMap.get(String.valueOf(xh));
            if(StringUtils.isBlank(ny)){
                return;
            }
            SzhDjBdqs result = datas.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
            if(result != null){
                retList.add(result);
            }
        });
        return retList;
    }

    /**
     * 挑选出符合近12个月备案变动趋势数据
     * @param datas  数据库中查询出来的数据(可能包含不符合规范的数据，比如有些之前统计税务机关近期不在统计)
     * @return
     */
    public  List<SzhBaBdqs> pickData4SzhBaBdqs(List<SzhBaBdqs> datas){
        if(datas == null || CollectionUtils.isEmpty(datas)){
            return null;
        }
        List<SzhBaBdqs> retList = new ArrayList<>();
        initXhNyDescMap();
        circleTimes12.stream().forEach(xh ->{
            String ny = (String)xhNyDescMap.get(String.valueOf(xh));
            if(StringUtils.isBlank(ny)){
                return;
            }
            SzhBaBdqs result = datas.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
            if(result != null){
                retList.add(result);
            }
        });
        return retList;
    }

    @Override
    public TsgzTjbbVO getTsgzTjbbResult(TsgzSwjgDTO dto) {
        TsgzTjbbVO tsgzTjbbVO = new TsgzTjbbVO();
        /**
         * 税务机关代码优先以前端传递过来的为主，如果前端没有传递，则使用会话中的税务机关代码
         */
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        if(dto != null && StringUtils.isNotBlank(dto.getSwjgDm())){
            swjgDm = dto.getSwjgDm();
        }
        //获取用户信息
        TsgzUserInfo userInfo = getTsgzUserInfo(swjgDm);
        tsgzTjbbVO.setUserInfo(userInfo);

        //获取当前登录人的权限税务机关代码
        getTsgzTjbbResultCore(tsgzTjbbVO,swjgDm);
        return tsgzTjbbVO;
    }

    /**
     * 产生态势感知(统计报表)核心数据
     * @param tsgzTjbbVO TsgzTjbbVO
     * @param swjgDm 税务机关代码
     */
    public void getTsgzTjbbResultCore(TsgzTjbbVO tsgzTjbbVO,String swjgDm) {
        TjbbOtherInfo tjbbOtherInfo = new TjbbOtherInfo();
        tjbbOtherInfo.setStatRange(getStatRange());
        tsgzTjbbVO.setOtherInfo(tjbbOtherInfo);

        // 商品分布情况
        List<TjbbSpfbqk> tjbbSpfbqks = tsgzMapper.tjbbSpfbqkList(swjgDm);
        tsgzTjbbVO.setSpfbqk(tjbbSpfbqks);

        //海关分布情况
        List<TjbbHgfbqk> tjbbHgfbqks = tsgzMapper.tjbbHgfbqkList(swjgDm);
        tsgzTjbbVO.setHgfbqk(tjbbHgfbqks);

        //监管方式情况
        List<TjbbJgfsqk> tjbbJgfsqks = tsgzMapper.tjbbJgfsqkList(swjgDm);
        tsgzTjbbVO.setJgfsqk(tjbbJgfsqks);

        //贸易国家分布情况
        List<TjbbMygjfbqk> tjbbMygjfbqks = tsgzMapper.tjbbMygjfbqkList(swjgDm);
        tsgzTjbbVO.setMygjfbqk(tjbbMygjfbqks);
    }

    /**
     * 获取统计时间范围
     * @return
     */
    public String getStatRange(){
        String start = DateTimeUtils.format(CommonService.getCurrentTime(),"yyyy年" ).concat("01月");
        String end = DateTimeUtils.format(DateUtils.addMonths(CommonService.getCurrentTime(),-1),"MM月");
        return start.concat(TlConstUtil.IDENTIFIER_ROD).concat(end);
    }

    /**
     * 获取用户信息（包含税务机关等）
     * @return
     */
    public TsgzUserInfo getTsgzUserInfo(){
        TsgzUserInfo userInfo = new TsgzUserInfo();
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        SwjgInfo swjgInfo = commonService.getSwjgInfo(swjgDm);
        //税务机关名称
        String swjgMc = "";
        //税务机关缩写
        String swjgSx = "";
        if(swjgInfo != null){
            swjgMc = swjgInfo.getSwjgMc();
            swjgSx = swjgInfo.getSwjgSx();
        }
        userInfo.setSwjgMc(swjgMc);
        userInfo.setSwjgSx(swjgSx);
        return userInfo;
    }

    /**
     * 获取用户信息（包含税务机关等）
     * @return
     */
    public TsgzUserInfo getTsgzUserInfo(String swjgDm){
        TsgzUserInfo userInfo = new TsgzUserInfo();
        SwjgInfo swjgInfo = commonService.getSwjgInfo(swjgDm);
        //税务机关名称
        String swjgMc = "";
        //税务机关缩写
        String swjgSx = "";
        if(swjgInfo != null){
            swjgMc = swjgInfo.getSwjgMc();
            swjgSx = swjgInfo.getSwjgSx();
        }
        userInfo.setSwjgMc(swjgMc);
        userInfo.setSwjgSx(swjgSx);
        return userInfo;
    }

    /**
     * 获取当前登录人的权限税务机关代码
     * @param swjgDm 权限税务机关代码
     * @return
     */
    public SzhJcxx getSzhJcxx(String swjgDm){
        SzhJcxx szhJcxx = new SzhJcxx();
        //获取登记户数、出口企业户数
        SzhJcxx szhJcxxDjhs = tsgzMapper.szhJcxxDjhs(swjgDm);
        if(szhJcxxDjhs != null){
            szhJcxx.setDjhs(szhJcxxDjhs.getDjhs());
            szhJcxx.setCkqyhs(szhJcxxDjhs.getCkqyhs());
        }

        //获取已备、在备
        SzhJcxx szhJcxxYbZb = tsgzMapper.szhJcxxYbZb(swjgDm);
        if(szhJcxxYbZb != null){
            szhJcxx.setCntYb(szhJcxxYbZb.getCntYb());
            szhJcxx.setTseYb(szhJcxxYbZb.getTseYb());
            szhJcxx.setCntZb(szhJcxxYbZb.getCntZb());
            szhJcxx.setTseZb(szhJcxxYbZb.getTseZb());
            szhJcxx.setTseBnlj(szhJcxxYbZb.getTseBnlj());
        }
        return szhJcxx;
    }

    /**
     * 数字化单证备案-备案按退税方式统计
     * @param swjgDm 权限税务机关代码
     * @return
     */
    public SzhBaTsfstj getSzhBaTsfstj(String swjgDm){
        SzhBaTsfstj szhBaTsfstj = new SzhBaTsfstj();
        //获取外贸
        Map wmTsfstjMap = SnippetUtils.transformUpperCase(tsgzMapper.szhBaTsfstj(swjgDm, TlConstUtil.JSMODE_WM_CODE));
        if(wmTsfstjMap != null){
            szhBaTsfstj.setCntYbWm(Integer.parseInt(((Number) wmTsfstjMap.get("cnt")).toString()));
            szhBaTsfstj.setTseYbWm((BigDecimal)wmTsfstjMap.get("tse"));
        }

        //获取生产
        Map scTsfstjMap = SnippetUtils.transformUpperCase(tsgzMapper.szhBaTsfstj(swjgDm, TlConstUtil.JSMODE_SC_CODE));
        if(scTsfstjMap != null){
            szhBaTsfstj.setCntYbSc(Integer.parseInt(((Number) scTsfstjMap.get("cnt")).toString()));
            szhBaTsfstj.setTseYbSc((BigDecimal)scTsfstjMap.get("tse"));
        }
        return szhBaTsfstj;
    }

    /**
     * 出口退税-按业务分类退税情况统计(本年累计）
     * @param swjgDm 权限税务机关代码
     * @return
     */
    public CktsYwflqktj getCktsYwflqktj(String swjgDm){
        CktsYwflqktj cktsYwflqktj = new CktsYwflqktj();
        //获取外贸
        CktsYwflqktj wmCktsYwflqktj = tsgzMapper.cktsYwflqktj(swjgDm, TlConstUtil.SBYWBDM_WM_MTS);
        if(wmCktsYwflqktj != null){
            cktsYwflqktj.setPcSbWm(wmCktsYwflqktj.getPcSb());
            cktsYwflqktj.setPcSqWm(wmCktsYwflqktj.getPcSq());
            cktsYwflqktj.setTblvPcWm(wmCktsYwflqktj.getTblvPc());
            cktsYwflqktj.setTseSbWm(wmCktsYwflqktj.getTseSb());
            cktsYwflqktj.setTseSqWm(wmCktsYwflqktj.getTseSq());
            cktsYwflqktj.setTblvTseWm(wmCktsYwflqktj.getTblvTse());
        }

        //获取生产
        CktsYwflqktj scCktsYwflqktj = tsgzMapper.cktsYwflqktj(swjgDm, TlConstUtil.SBYWBDM_SC_MDT);
        if(scCktsYwflqktj != null){
            cktsYwflqktj.setPcSbSc(scCktsYwflqktj.getPcSb());
            cktsYwflqktj.setPcSqSc(scCktsYwflqktj.getPcSq());
            cktsYwflqktj.setTblvPcSc(scCktsYwflqktj.getTblvPc());
            cktsYwflqktj.setTseSbSc(scCktsYwflqktj.getTseSb());
            cktsYwflqktj.setTseSqSc(scCktsYwflqktj.getTseSq());
            cktsYwflqktj.setTblvTseSc(scCktsYwflqktj.getTblvTse());
        }
        cktsYwflqktj.setPcSbZj(SnippetUtils.nullToZero4Integer(cktsYwflqktj.getPcSbSc()) + SnippetUtils.nullToZero4Integer(cktsYwflqktj.getPcSbWm()));
        cktsYwflqktj.setPcSqZj(SnippetUtils.nullToZero4Integer(cktsYwflqktj.getPcSqSc()) + SnippetUtils.nullToZero4Integer(cktsYwflqktj.getPcSqWm()));

        cktsYwflqktj.setTseSbZj(SnippetUtils.nullToZero(cktsYwflqktj.getTseSbSc()).add(SnippetUtils.nullToZero(cktsYwflqktj.getTseSbWm())));
        cktsYwflqktj.setTseSqZj(SnippetUtils.nullToZero(cktsYwflqktj.getTseSqSc()).add(SnippetUtils.nullToZero(cktsYwflqktj.getTseSqWm())));
        BigDecimal tblvPcZj = null;
        BigDecimal tblvTseZj = null;
        if(cktsYwflqktj.getPcSqZj() != 0){
             tblvPcZj = (new BigDecimal(cktsYwflqktj.getPcSbZj()).subtract(new BigDecimal(cktsYwflqktj.getPcSqZj()))).divide(new BigDecimal(cktsYwflqktj.getPcSqZj()),2, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if(cktsYwflqktj.getTseSqZj().compareTo(BigDecimal.ZERO) != 0){
            tblvTseZj = (cktsYwflqktj.getTseSbZj().subtract(cktsYwflqktj.getTseSqZj())).divide(cktsYwflqktj.getTseSqZj(),2, RoundingMode.HALF_UP ).multiply(Hundred);
        }
        cktsYwflqktj.setTblvPcZj(tblvPcZj);
        cktsYwflqktj.setTblvTseZj(tblvTseZj);
        return cktsYwflqktj;
    }

    /**
     *  抽取数据
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间短）
     */
    public void collectData(String frequency) {
        //获取待抽取数据的税务机关代码集合
        List<String> swjgDmList = swjgDmCollect();

        if(CollectionUtils.isEmpty(swjgDmList)){
            logger.error("态势感知-未获取到抽取数据的税务机关。");
            return;
        }
        /**
         * 以下用于控制是否执行相关的抽取服务配置参数
         */
        // 企业登记户数
         String tsgzDjhs = appProperties.getTsgzDjhs();
        //近12个月登记户数变动趋势
         String tsgzDjBdqs = appProperties.getTsgzDjBdqs();
        //备案当前情况
         String tsgzBaDqqk = appProperties.getTsgzBaDqqk();
        //备案变动趋势
         String tsgzBaBdqs = appProperties.getTsgzBaBdqs();
        //按退税方式统计
         String tsgzBaTsfstj = appProperties.getTsgzBaTsfstj();
        //单证核查情况
         String tsgzHcQktj = appProperties.getTsgzHcQktj();
        //按业务分类退税情况统计
         String tsgzCktsYwflqk = appProperties.getTsgzCktsYwflqk();
        //近12个月退税变动趋势
         String tsgzCktsBdqs = appProperties.getTsgzCktsBdqs();
        //按分类管理统计
         String tsgzFlgltj = appProperties.getTsgzFlgltj();
        //业务办理情况统计
         String tsgzQtYwblqktj = appProperties.getTsgzQtYwblqktj();
        //近6个月新增注销备案企业
         String tsgzQtBaxzzx = appProperties.getTsgzQtBaxzzx();
        //本年累计新增、变更、注销企业信息
        String tsgzQtBaxx = appProperties.getTsgzQtBaxzzx();

        //循环处理抽取的税务机关
        swjgDmList.forEach(swjgDm -> {
            try{
//                logger.info("态势感知抽取税务机关={}的数据开始【{}】！",swjgDm,CommonService.tsgzFrequency2Name(frequency));
                // 如果存在空的税务机关，则略过本轮统计
                if (StringUtils.isBlank(swjgDm)){
                    return;
                }
                // 1、抽取企业登记户数
                if(tsgzDjhs.contains(frequency)){
                    collectDjhs(swjgDm,frequency);
                }

                // 2、抽取近12个月登记户数变动趋势
                if(tsgzDjBdqs.contains(frequency)){
                    collectDjBdqs(swjgDm,frequency);
                }

                // 3、抽取备案当前情况数据
                if(tsgzBaDqqk.contains(frequency)){
                    collectBaDqqk(swjgDm,frequency);
                }

                // 4、抽取备案变动趋势数据
                if(tsgzBaBdqs.contains(frequency)){
                    collectBaBdqs(swjgDm,frequency);
                }

                // 5、抽取按退税方式统计数据
                if(tsgzBaTsfstj.contains(frequency)){
                    collectBaTsfstj(swjgDm,frequency);
                }

                // 6、抽取单证核查情况数据
                if(tsgzHcQktj.contains(frequency)){
                    collectHcQktj(swjgDm,frequency);
                }

                // 7、抽取按业务分类退税情况统计数据
                if(tsgzCktsYwflqk.contains(frequency)){
                    collectCktsYwflqk(swjgDm,frequency);
                }

                // 8、抽取近12个月退税变动趋势数据
                if(tsgzCktsBdqs.contains(frequency)){
                    collectCktsBdqs(swjgDm,frequency);
                }

                // 9、抽取按分类管理统计数据
                if(tsgzFlgltj.contains(frequency)){
                    collectFlgltj(swjgDm,frequency);
                }

                // 10、抽取业务办理情况统计数据
                if(tsgzQtYwblqktj.contains(frequency)){
                    collectQtYwblqktj(swjgDm,frequency);
                }

                // 11、抽取近6个月新增注销备案企业数据
                if(tsgzQtBaxzzx.contains(frequency)){
                    collectQtBaxzzx(swjgDm,frequency);
                }

                // 12、本年累计新增、变更、注销企业信息
                if(tsgzQtBaxx.contains(frequency)){
                    collectQtBaxx(swjgDm,frequency);
                }
            }catch (BusinessException e){
                logger.error("态势感知抽取税务机关={}的数据错误【{}】-code={}-msg={}",swjgDm,CommonService.tsgzFrequency2Name(frequency),e.getCode(),e.getMsg());
            }catch (Exception e){
                logger.error("态势感知抽取税务机关={}的数据错误【{}】-err={}",swjgDm,CommonService.tsgzFrequency2Name(frequency),e);
            }finally {
//                logger.info("态势感知抽取税务机关={}的数据结束【{}】！",swjgDm,CommonService.tsgzFrequency2Name(frequency));
            }
        });
    }

    @Override
    public String getTsgzResultOuter(BjtsBaseDTO bjtsBaseDTO) {
        TsgzSwjgDTO dto = GsonUtils.getDefaultGson().fromJson(bjtsBaseDTO.getContent(), TsgzSwjgDTO.class);
        //税务机关代码
        String swjgDm = dto.getSwjgDm();
        //权限税务机关代码
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);
        //获取用户信息
        TsgzUserInfo userInfo = getTsgzUserInfo(swjgDm);

        //产生态势感知核心数据
        if(TlConstUtil.TSGZ_GET.equals(bjtsBaseDTO.getBizid())){
            TsgzVO tsgzVO = new TsgzVO();
            tsgzVO.setUserInfo(userInfo);
            //调用产生态势感知核心数据
            getTsgzResultCore(tsgzVO,qxdm);
            return GsonUtilsSelf.toJson(tsgzVO,new TypeToken<TsgzVO>(){}.getType());
        }else if(TlConstUtil.TSGZ_GET_TJBB.equals(bjtsBaseDTO.getBizid())){ //产生态势感知核心数据-统计报表（商品分布情况、海关分布情况、监管方式情况、贸易国家分布情况）
            TsgzTjbbVO tsgzTjbbVO = new TsgzTjbbVO();
            tsgzTjbbVO.setUserInfo(userInfo);
            //产生态势感知(统计报表)核心数据
            getTsgzTjbbResultCore(tsgzTjbbVO,swjgDm);
            return GsonUtilsSelf.toJson(tsgzTjbbVO,new TypeToken<TsgzTjbbVO>(){}.getType());
        }
        return null;
    }

    /**
     * 获取待抽取数据的税务机关代码集合
     * @return
     */
    public List<String> swjgDmCollect(){
        //待抽取数据的税务机关代码集合
        List<String> swjgDmList = new ArrayList<>();
        //是否开启抽取指定的税务机关代码开关
        String openFlag = appProperties.getTsgzOpenDirectSwjg();
        //如果开启，则从配置中读取税务机关代码
        if(TlConstUtil.WHETHER_YES.equals(openFlag)){
            //抽取指定的税务机关代码集合
            String tsgzOpenSwjgdmSet = appProperties.getTsgzOpenSwjgdmSet();
            if(StringUtils.isBlank(tsgzOpenSwjgdmSet)){
                logger.error("未配置抽取指定的税务机关代码集合。");
            }else{
                swjgDmList = Arrays.asList(tsgzOpenSwjgdmSet.split(","));
            }
        }else{ //如果未开启，则从数据库中读取
            swjgDmList = tsgzMapper.tsgzSwjgList();
        }
        return swjgDmList;
    }

    /**
     * 抽取登记户数
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectDjhs(String swjgDm,String frequency){
//        logger.info("1、抽取税务机关={}的登记户数【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            //抽取外贸登记户数
            Long djhsWm = tsgzMapper.collectDjhs(swjgDm,TlConstUtil.JSMODE_WM_CODE, dbUserBjts);
            //抽取生产登记户数
            Long djhsSc = tsgzMapper.collectDjhs(swjgDm,TlConstUtil.JSMODE_SC_CODE, dbUserBjts);
            //抽取出口企业户数(从金三获取)
            Long ckqyhs = countCkqyhsFromBjts(swjgDm);

            TsgzDzbaDjHsProfile profile = new TsgzDzbaDjHsProfile();
            profile.setSwjgDm(swjgDm);
            profile.setDjhsWm(djhsWm);
            profile.setDjhsSc(djhsSc);
            profile.setCkqyhs(ckqyhs);
            if(tsgzDzbaDjHsProfileMapper.existsWithPrimaryKey(profile)){
                tsgzDzbaDjHsProfileMapper.updateByPrimaryKeySelective(profile);
            }else{
                tsgzDzbaDjHsProfileMapper.insertSelective(profile);
            }
        }catch (Exception e){
            logger.error("抽取登记户数出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     *  抽取近12个月登记户数变动趋势
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectDjBdqs(String swjgDm,String frequency){
//        logger.info("2、抽取税务机关={}的近12个月登记户数变动趋势【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            //获取记户数变动趋势数据
            List<SzhDjBdqs> djBdqs = tsgzMapper.collectDjBdqs(swjgDm, dbUserBjts);
            if(djBdqs == null){
                djBdqs = new ArrayList<SzhDjBdqs>();
            }
            //处理近12个月的数据
            List<SzhDjBdqs> finalDjBdqs = djBdqs;
            initXhNyDescMap();
            circleTimes12.stream().forEach(xh ->{
                String ny = (String)xhNyDescMap.get(String.valueOf(xh));
                if(StringUtils.isBlank(ny)){
                    return;
                }
                TsgzDzbaDjBdqsbProfile profile = new TsgzDzbaDjBdqsbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setXh(xh);
                profile.setNy(ny);
                //获取抽取数据中对应周的记录
                SzhDjBdqs result = finalDjBdqs.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
                if(result != null){
                    profile.setDjhs(result.getDjhs().longValue());
                }else {
                    profile.setDjhs(0L);
                }
                //获取累计数，先过滤出 大于等于指定周的数据，然后求和
                Integer djhsLj = finalDjBdqs.stream().filter((item) -> Integer.parseInt(ny) >= Integer.parseInt(item.getNy())).mapToInt(SzhDjBdqs :: getDjhs).sum();
                if(djhsLj != null){
                    profile.setDjhsLj(djhsLj.longValue());
                }else{
                    profile.setDjhsLj(0L);
                }

                if(tsgzDzbaDjBdqsbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzDzbaDjBdqsbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzDzbaDjBdqsbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取近12个月登记户数变动趋势出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取备案当前情况数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectBaDqqk(String swjgDm,String frequency){
//        logger.info("3、抽取税务机关={}的备案当前情况数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        TsgzServiceImpl proxy = (TsgzServiceImpl) AopContext.currentProxy();
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            // 获取局端tssh同户名前缀
            String dbUserTssh = appProperties.getDbUserTssh();
            SzhJcxx szhJcxx = tsgzMapper.collectBaDqqk(swjgDm, dbUserBjts);
            if(szhJcxx == null){
                return;
            }
            //转万元
            szhJcxx.setTseYb(SnippetUtils.transfer2WanYuan(szhJcxx.getTseYb()));
            szhJcxx.setTseZb(SnippetUtils.transfer2WanYuan(szhJcxx.getTseZb()));

            TsgzDzbaBaDqqkbProfile profile = new TsgzDzbaBaDqqkbProfile();
            BeanUtils.copyProperties(szhJcxx,profile);
            profile.setCntZb(szhJcxx.getCntZb().longValue());
            profile.setCntYb(szhJcxx.getCntYb().longValue());
            profile.setSwjgDm(swjgDm);

            //从金三获取当天退免税额
            BigDecimal tseBnljJs = proxy.getTseBnljFromJs(swjgDm);
            //从tl_tssh获取免抵退税额截止昨天的本年累计数
            BigDecimal mdtseLj = tsgzMapper.getMdtselj(swjgDm, dbUserTssh);
            //本年累计退税额 = 从金三获取当天退免税额 + 从tl_tssh获取免抵退税额截止昨天的本年累计数
            BigDecimal tseBnlj =  SnippetUtils.transfer2WanYuan(tseBnljJs.add(mdtseLj));

            profile.setTseBnlj(tseBnlj);
            if(tsgzDzbaBaDqqkbProfileMapper.existsWithPrimaryKey(profile)){
                tsgzDzbaBaDqqkbProfileMapper.updateByPrimaryKeySelective(profile);
            }else{
                tsgzDzbaBaDqqkbProfileMapper.insertSelective(profile);
            }
        }catch (Exception e){
            logger.error("抽取备案当前情况数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取备案变动趋势数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectBaBdqs(String swjgDm,String frequency){
//        logger.info("4、抽取税务机关={}的近12个月备案变动趋势数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            //获取记户数变动趋势数据
            List<SzhBaBdqs> baBdqs = tsgzMapper.collectBaBdqs(swjgDm, dbUserBjts);
            if(baBdqs == null){
                baBdqs = new ArrayList<SzhBaBdqs>();
            }
            //处理近12个月的数据
            List<SzhBaBdqs> finalBaBdqs = baBdqs;
            initXhNyDescMap();
            circleTimes12.stream().forEach(xh ->{
                String ny = (String)xhNyDescMap.get(String.valueOf(xh));
                if(StringUtils.isBlank(ny)){
                    return;
                }
                TsgzDzbaBaBdqsbProfile profile = new TsgzDzbaBaBdqsbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setXh(xh);
                profile.setNy(ny);
                //获取抽取数据中对应月的记录
                SzhBaBdqs result = finalBaBdqs.stream().filter((item) ->  item.getNy().equals(ny)).findFirst().orElse(null);
                if(result != null){
                    profile.setCntDy(result.getCnt().longValue());
                    profile.setTseDy(SnippetUtils.transfer2WanYuan(result.getTse()));
                }else {
                    profile.setCntDy(0L);
                    profile.setTseDy(BigDecimal.ZERO);
                }
                //获取累计数，先过滤出 大于等于指定周的数据，然后求和
                Integer cntLj = finalBaBdqs.stream().filter((item) -> Integer.parseInt(ny) >= Integer.parseInt(item.getNy())).mapToInt(SzhBaBdqs :: getCnt).sum();
                if(cntLj != null){
                    profile.setCntLj(cntLj.longValue());
                }else{
                    profile.setCntLj(0L);
                }
                BigDecimal tseLj = finalBaBdqs.stream().filter((item) -> Integer.parseInt(ny) >= Integer.parseInt(item.getNy())).map(SzhBaBdqs:: getTse).reduce(BigDecimal.ZERO,BigDecimal :: add);
                if(tseLj != null){
                    profile.setTseLj(SnippetUtils.transfer2WanYuan(tseLj));
                }else {
                    profile.setTseLj(BigDecimal.ZERO);
                }
                if(tsgzDzbaBaBdqsbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzDzbaBaBdqsbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzDzbaBaBdqsbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取近12个月备案变动趋势数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取按退税方式统计数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectBaTsfstj(String swjgDm,String frequency){
//        logger.info("5、抽取税务机关={}的按退税方式统计数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            List<SzhBaTsfstj> baTsfstjs = tsgzMapper.collectBaTsfstj(swjgDm, dbUserBjts);
            if(CollectionUtils.isEmpty(baTsfstjs)){
                return;
            }
            baTsfstjs.stream().forEach(item ->{
                TsgzDzbaBaTsfstjbProfile profile = new TsgzDzbaBaTsfstjbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setTsjsfsDm(item.getTsjsfsDm());
                profile.setCnt(item.getCnt().longValue());
                profile.setTse(SnippetUtils.transfer2WanYuan(item.getTse()));
                if(tsgzDzbaBaTsfstjbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzDzbaBaTsfstjbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzDzbaBaTsfstjbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取按退税方式统计数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取单证核查情况数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectHcQktj(String swjgDm,String frequency){
//        logger.info("6、抽取税务机关={}的单证核查情况数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 全部清空的时候可以考虑设置为0
            HcQktj hcQktj = tsgzMapper.collectHcQktj(swjgDm,TlConstUtil.WHETHER_NO);
            if(hcQktj == null){
                return;
            }
            //转万元
            hcQktj.setTseWarn(SnippetUtils.transfer2WanYuan(hcQktj.getTseWarn()));
            TsgzDzbaHcQktjbProfile profile = new TsgzDzbaHcQktjbProfile();
            profile.setCntAll(hcQktj.getCntAll().longValue());
            profile.setCntEnd(hcQktj.getCntEnd().longValue());
            profile.setCntWarn(hcQktj.getCntWarn().longValue());
            profile.setSwjgDm(swjgDm);
            //计算核查比率
            BigDecimal hcblv = BigDecimal.ZERO;
            HcQktj hcQktjTotal = tsgzMapper.collectHcQktj(swjgDm,TlConstUtil.WHETHER_YES);
            if(hcQktjTotal != null){
                //已核查的记录数
                Integer hcCnt = hcQktj.getCntAll();
                //所有的记录数
                Integer allCnt = hcQktjTotal.getCntAll();
                if(allCnt != 0){
                    hcblv = new BigDecimal(hcCnt).divide(new BigDecimal(allCnt),2, RoundingMode.HALF_UP).multiply(Hundred);
                }
            }
            profile.setHcblv(hcblv);
            if(tsgzDzbaHcQktjbProfileMapper.existsWithPrimaryKey(profile)){
                tsgzDzbaHcQktjbProfileMapper.updateByPrimaryKeySelective(profile);
            }else{
                tsgzDzbaHcQktjbProfileMapper.insertSelective(profile);
            }
        }catch (Exception e){
            logger.error("抽取单证核查情况数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取按业务分类退税情况统计数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectCktsYwflqk(String swjgDm,String frequency){
//        logger.info("7、抽取税务机关={}的按业务分类退税情况统计数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端tssh同户名前缀
            String dbUserTssh = appProperties.getDbUserTssh();
            swywbDmSet.forEach(sbywbDm ->{
                TsgzCktsYwflqktjbProfile profile = new TsgzCktsYwflqktjbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setSbywbDm(sbywbDm);
                // 获取当年累计申报数据
                CktsYwflqktj cktsYwflqktj4Sb = tsgzMapper.collectCktsYwflqk4Sb(swjgDm,sbywbDm, dbUserTssh);
                if(cktsYwflqktj4Sb != null){
                    profile.setPcSb(cktsYwflqktj4Sb.getPcSb().longValue());
                    profile.setTseSb(SnippetUtils.transfer2WanYuan(cktsYwflqktj4Sb.getTseSb()));
                }
                //获取上年累计申报数据
                CktsYwflqktj cktsYwflqktj4Sq = tsgzMapper.collectCktsYwflqk4Sq(swjgDm,sbywbDm, dbUserTssh);
                if(cktsYwflqktj4Sq != null){
                    profile.setPcSq(cktsYwflqktj4Sq.getPcSq().longValue());
                    profile.setTseSq(SnippetUtils.transfer2WanYuan(cktsYwflqktj4Sq.getTseSq()));
                }

                //计算批次和退税额同比
                BigDecimal tblvPc = null;
                BigDecimal tblvTse = null;
                if(cktsYwflqktj4Sb.getPcSb() != 0){
                    tblvPc = new BigDecimal(cktsYwflqktj4Sq.getPcSq()).divide(new BigDecimal(cktsYwflqktj4Sb.getPcSb()),2, RoundingMode.HALF_UP).multiply(Hundred);
                }
                if(cktsYwflqktj4Sb.getTseSb().compareTo(BigDecimal.ZERO) != 0){
                    tblvTse = cktsYwflqktj4Sq.getTseSq().divide(cktsYwflqktj4Sb.getTseSb(),2, RoundingMode.HALF_UP ).multiply(Hundred);
                }
                profile.setTblvPc(tblvPc);
                profile.setTblvTse(tblvTse);

                if(tsgzCktsYwflqktjbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzCktsYwflqktjbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzCktsYwflqktjbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取按业务分类退税情况统计数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取近12个月退税变动趋势数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectCktsBdqs(String swjgDm,String frequency){
//        logger.info("8、抽取税务机关={}的近12个月退税变动趋势数据-发起【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端tssh同户名前缀
            String dbUserTssh = appProperties.getDbUserTssh();
            //获取退税数据
            List<CktsBdqs> cktsBdqs = tsgzMapper.collectCktsBdqs(swjgDm, dbUserTssh);
            //获取上期退税数据
            List<CktsBdqs> cktsBdqsSq = tsgzMapper.collectCktsBdqsSq(swjgDm, dbUserTssh);

            if(CollectionUtils.isEmpty(cktsBdqs)){
                cktsBdqs = new ArrayList<CktsBdqs>();
            }
            if(CollectionUtils.isEmpty(cktsBdqsSq)){
                cktsBdqsSq = new ArrayList<CktsBdqs>();
            }
            List<CktsBdqs> finalCktsBdqsSq = cktsBdqsSq;
            List<CktsBdqs> finalCktsBdqs = cktsBdqs;
            initXhNyMap();
            circleTimes12.stream().forEach(xh -> {
                String ny = (String)xhNyMap.get(String.valueOf(xh));
                if(StringUtils.isBlank(ny)){
                    return;
                }
                TsgzCktsBdqsbProfile profile = new TsgzCktsBdqsbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setXh(xh);
                profile.setNy(ny);

                //获取对应月的记录
                CktsBdqs result = finalCktsBdqs.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
                BigDecimal tseSb = null;
                BigDecimal tseSq =  null;
                BigDecimal mdeSb = null;
                BigDecimal mdeSq = null;
                BigDecimal tseTblv = null;
                BigDecimal mdeTblv = null;

                if(result != null){
                    tseSb = SnippetUtils.transfer2WanYuan(result.getTseSb());
                    mdeSb = SnippetUtils.transfer2WanYuan(result.getMdeSb());
                }

                //获取对应月的记录(上期)
                CktsBdqs resultSq = finalCktsBdqsSq.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
                if(resultSq != null){
                    tseSq = SnippetUtils.transfer2WanYuan(resultSq.getTseSq());
                    mdeSq = SnippetUtils.transfer2WanYuan(resultSq.getMdeSq());
                }

                if(tseSb == null){
                    tseSb =  BigDecimal.ZERO;
                }
                if(tseSq == null){
                    tseSq =  BigDecimal.ZERO;
                }
                if(mdeSb == null){
                    mdeSb =  BigDecimal.ZERO;
                }
                if(mdeSq == null){
                    mdeSq =  BigDecimal.ZERO;
                }

                //计算退税额同比
                if(tseSq.compareTo(BigDecimal.ZERO) != 0){
                    tseTblv = tseSb.divide(tseSq,2,RoundingMode.HALF_UP).multiply(Hundred);
                }
                //计算免抵额同比
                if(mdeSq.compareTo(BigDecimal.ZERO) != 0){
                    mdeTblv = mdeSb.divide(mdeSq,2,RoundingMode.HALF_UP).multiply(Hundred);
                }
                profile.setTseSb(tseSb);
                profile.setTseSq(tseSq);
                profile.setMdeSb(mdeSb);
                profile.setMdeSq(mdeSq);
                profile.setTseTblv(tseTblv);
                profile.setMdeTblv(mdeTblv);

                if(tsgzCktsBdqsbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzCktsBdqsbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzCktsBdqsbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取近12个月退税变动趋势数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取按分类管理统计数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectFlgltj(String swjgDm,String frequency){
//        logger.info("9、抽取税务机关={}的按分类管理统计数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端tssh同户名前缀
            String dbUserTssh = appProperties.getDbUserTssh();
            List<CktsFlgltj> cktsFlgltjs = tsgzMapper.collectFlgltj(swjgDm, dbUserTssh);
            if(CollectionUtils.isEmpty(cktsFlgltjs)){
                cktsFlgltjs = new ArrayList<>();
            }
            List<CktsFlgltj> finalCktsFlgltjs = cktsFlgltjs;
            gllbSet.stream().forEach(gllb -> {
                TsgzCktsFlgltjbProfile profile = new TsgzCktsFlgltjbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setCkqygllbDm(gllb);
                //获取对应的分类管理等级的记录
                CktsFlgltj result = finalCktsFlgltjs.stream().filter((item) -> item.getGllb().equals(gllb)).findFirst().orElse(null);
                if(result != null){
                    profile.setTse(SnippetUtils.transfer2WanYuan(result.getTse()));
                }else {
                    profile.setTse(BigDecimal.ZERO);
                }
                if(tsgzCktsFlgltjbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzCktsFlgltjbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzCktsFlgltjbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取按分类管理统计数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取业务办理情况统计数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectQtYwblqktj(String swjgDm,String frequency){
//        logger.info("10、抽取税务机关={}的业务办理情况统计数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();

            //获取当月数据
            List<QtYwblqktj> qtYwblqktj = tsgzMapper.collectQtYwblqktj(swjgDm,TlConstUtil.WHETHER_NO, dbUserBjts);
            //获取累计数据
            List<QtYwblqktj> qtYwblqktjLj = tsgzMapper.collectQtYwblqktj(swjgDm,TlConstUtil.WHETHER_YES, dbUserBjts);

            if(CollectionUtils.isEmpty(qtYwblqktj) && CollectionUtils.isEmpty(qtYwblqktjLj)){
                return;
            }

            if(CollectionUtils.isEmpty(qtYwblqktj)){
                qtYwblqktj = new ArrayList<>();
            }
            if(CollectionUtils.isEmpty(qtYwblqktjLj)){
                qtYwblqktjLj = new ArrayList<>();
            }

            List<QtYwblqktj> finalQtYwblqktj = qtYwblqktj;
            List<QtYwblqktj> finalQtYwblqktjLj = qtYwblqktjLj;
            sbzlDmSet.stream().forEach(sbzlDm -> {
                TsgzQtYwblqktjbProfile profile = new TsgzQtYwblqktjbProfile();
                profile.setSwjgDm(swjgDm);
                profile.setSbzlDm(sbzlDm);
                // 获取对应的申报种类的记录
                QtYwblqktj result = finalQtYwblqktj.stream().filter((item) -> item.getSbzlDm().equals(sbzlDm)).findFirst().orElse(null);
                if(result != null){
                    profile.setCntSbDy(result.getCntSb().longValue());
                    profile.setCntBlDy(result.getCntBl().longValue());
                }else{
                    profile.setCntSbDy(0L);
                    profile.setCntBlDy(0L);
                }

                // 获取对应的申报种类的记录(累计)
                QtYwblqktj resultLj = finalQtYwblqktjLj.stream().filter((item) -> item.getSbzlDm().equals(sbzlDm)).findFirst().orElse(null);
                if(resultLj != null){
                    profile.setCntSbLj(resultLj.getCntSb().longValue());
                    profile.setCntBlLj(resultLj.getCntBl().longValue());
                }else{
                    profile.setCntSbLj(0L);
                    profile.setCntBlLj(0L);
                }

                if(tsgzQtYwblqktjbProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzQtYwblqktjbProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzQtYwblqktjbProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取业务办理情况统计数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取近6个月新增注销备案企业数据
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectQtBaxzzx(String swjgDm,String frequency){
        TsgzServiceImpl proxy = (TsgzServiceImpl) AopContext.currentProxy();
//        logger.info("11、抽取税务机关={}的近6个月新增注销备案企业数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            //备案新增用户
            List<QtBaxzzx> qtBaAdd = new ArrayList<QtBaxzzx>();
            //备案注销用户
            List<QtBaxzzx> qtBaDel = new ArrayList<QtBaxzzx>();

            /**
             * 当切换到编辑退税4.0版本后，是否从4.0版本的审核系统读取相关的数据，
             * 因为公司环境没有4.0的审核系统数据库，公司测试环境nacos中可以设置为N
             */
            if(TlConstUtil.WHETHER_YES.equals(appProperties.getGetDataFromBjts4())){
                //获取备案新增
                qtBaAdd = proxy.queryBaxzzxFromJs(swjgDm,TlConstUtil.BAXZZX_ADD);
                //获取备案注销
                qtBaDel = proxy.queryBaxzzxFromJs(swjgDm,TlConstUtil.BAXZZX_DEL);
            }

            List<QtBaxzzx> finalQtBaAdd = qtBaAdd;
            List<QtBaxzzx> finalQtBaDel = qtBaDel;
            initXhNyMap();
            circleTimes12.stream().forEach(xh -> {
                //只统计近6个月
                if(xh > 6){
                    return;
                }
                String ny = (String)xhNyMap.get(String.valueOf(xh));
                if(StringUtils.isBlank(ny)){
                    return;
                }
                TsgzQtBaxzzxProfile profile = new TsgzQtBaxzzxProfile();
                profile.setSwjgDm(swjgDm);
                profile.setXh(xh);
                profile.setNy(ny);

                //获取对应月份的新增用户
                QtBaxzzx resultAdd = finalQtBaAdd.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
                if(resultAdd != null){
                    profile.setCntAdd(resultAdd.getCnt().longValue());
                }

                //获取对应月份的注销用户
                QtBaxzzx resultDel = finalQtBaDel.stream().filter((item) -> item.getNy().equals(ny)).findFirst().orElse(null);
                if(resultDel != null){
                    profile.setCntDel(resultDel.getCnt().longValue());
                }

                if(tsgzQtBaxzzxProfileMapper.existsWithPrimaryKey(profile)){
                    tsgzQtBaxzzxProfileMapper.updateByPrimaryKeySelective(profile);
                }else{
                    tsgzQtBaxzzxProfileMapper.insertSelective(profile);
                }
            });
        }catch (Exception e){
            logger.error("抽取近6个月新增注销备案企业数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 抽取本年累计新增、变更、注销企业信息
     * @param swjgDm 税务机关代码
     * @param frequency 频次 （1:低频次-间隔时间长  2:高频次-间隔时间段）
     */
    public void collectQtBaxx(String swjgDm,String frequency){
        TsgzServiceImpl proxy = (TsgzServiceImpl) AopContext.currentProxy();
//        logger.info("12、抽取税务机关={}的本年累计新增、变更、注销企业信息数据【{}】",swjgDm,CommonService.tsgzFrequency2Name(frequency));
        try {
            //新增
            Long cntAdd = proxy.countBaxxFromJs(swjgDm,TlConstUtil.BAXZZX_ADD);
            //变更
            Long cntModify = proxy.countBaxxFromJs(swjgDm,TlConstUtil.BAXZZX_MODIFY);
            //注销
            Long cntDel = proxy.countBaxxFromJs(swjgDm,TlConstUtil.BAXZZX_DEL);

            TsgzQtBaxxProfile profile = new TsgzQtBaxxProfile();
            profile.setSwjgDm(swjgDm);
            profile.setCntAdd(cntAdd);
            profile.setCntModify(cntModify);
            profile.setCntDel(cntDel);
            if(tsgzQtBaxxProfileMapper.existsWithPrimaryKey(profile)){
                tsgzQtBaxxProfileMapper.updateByPrimaryKeySelective(profile);
            }else{
                tsgzQtBaxxProfileMapper.insertSelective(profile);
            }
        }catch (Exception e){
            logger.error("抽取税务机关={}的本年累计新增、变更、注销企业信息数据出错【{}】-swjgdm={}-err={}",CommonService.tsgzFrequency2Name(frequency),swjgDm,e);
        }
    }

    /**
     * 从金三获取备案信息数据
     * @param swjgDm 税务机关代码
     * @param op  操作  add:新增  del:注销
     * @return List<QtBaxzzx>
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<QtBaxzzx> queryBaxzzxFromJs(String swjgDm, String op ){
        return tsgzMapper.collectQtBaxzzx(swjgDm,op);
    }

    /**
     * 初始化序号和年月的关系
     * 序号=1 代表当前年月-1
     * 序号=2 代表当前年月-2
     * 以此类推
     */
    public void initXhNyMap(){
        Date currentDate = CommonService.getCurrentTime();
        xhNyMap.put("1",DateTimeUtils.format(DateUtils.addMonths(currentDate,-1), DateUtilSelf.simple));
        xhNyMap.put("2",DateTimeUtils.format(DateUtils.addMonths(currentDate,-2), DateUtilSelf.simple));
        xhNyMap.put("3",DateTimeUtils.format(DateUtils.addMonths(currentDate,-3), DateUtilSelf.simple));
        xhNyMap.put("4",DateTimeUtils.format(DateUtils.addMonths(currentDate,-4), DateUtilSelf.simple));
        xhNyMap.put("5",DateTimeUtils.format(DateUtils.addMonths(currentDate,-5), DateUtilSelf.simple));
        xhNyMap.put("6",DateTimeUtils.format(DateUtils.addMonths(currentDate,-6), DateUtilSelf.simple));
        xhNyMap.put("7",DateTimeUtils.format(DateUtils.addMonths(currentDate,-7), DateUtilSelf.simple));
        xhNyMap.put("8",DateTimeUtils.format(DateUtils.addMonths(currentDate,-8), DateUtilSelf.simple));
        xhNyMap.put("9",DateTimeUtils.format(DateUtils.addMonths(currentDate,-9), DateUtilSelf.simple));
        xhNyMap.put("10",DateTimeUtils.format(DateUtils.addMonths(currentDate,-10), DateUtilSelf.simple));
        xhNyMap.put("11",DateTimeUtils.format(DateUtils.addMonths(currentDate,-11), DateUtilSelf.simple));
        xhNyMap.put("12",DateTimeUtils.format(DateUtils.addMonths(currentDate,-12), DateUtilSelf.simple));
    }

    /**
     * 初始化序号和年月的关系
     * 序号=12 代表当前年月
     * 序号=11 代表当前年月-1
     * 序号=10 代表当前年月-2
     * 以此类推
     *
     */
    public void initXhNyDescMap(){
        Date currentDate = CommonService.getCurrentTime();
        xhNyDescMap.put("1",DateTimeUtils.format(DateUtils.addMonths(currentDate,-11), DateUtilSelf.simple));
        xhNyDescMap.put("2",DateTimeUtils.format(DateUtils.addMonths(currentDate,-10), DateUtilSelf.simple));
        xhNyDescMap.put("3",DateTimeUtils.format(DateUtils.addMonths(currentDate,-9), DateUtilSelf.simple));
        xhNyDescMap.put("4",DateTimeUtils.format(DateUtils.addMonths(currentDate,-8), DateUtilSelf.simple));
        xhNyDescMap.put("5",DateTimeUtils.format(DateUtils.addMonths(currentDate,-7), DateUtilSelf.simple));
        xhNyDescMap.put("6",DateTimeUtils.format(DateUtils.addMonths(currentDate,-6), DateUtilSelf.simple));
        xhNyDescMap.put("7",DateTimeUtils.format(DateUtils.addMonths(currentDate,-5), DateUtilSelf.simple));
        xhNyDescMap.put("8",DateTimeUtils.format(DateUtils.addMonths(currentDate,-4), DateUtilSelf.simple));
        xhNyDescMap.put("9",DateTimeUtils.format(DateUtils.addMonths(currentDate,-3), DateUtilSelf.simple));
        xhNyDescMap.put("10",DateTimeUtils.format(DateUtils.addMonths(currentDate,-2), DateUtilSelf.simple));
        xhNyDescMap.put("11",DateTimeUtils.format(DateUtils.addMonths(currentDate,-1), DateUtilSelf.simple));
        xhNyDescMap.put("12",DateTimeUtils.format(currentDate, DateUtilSelf.simple));
    }

    /**
     * 从金三获取出口企业户数
     * @param swjgDm 税务机关代码
     * @return 出口企业户数
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public Long countCkqyhsFromJs(String swjgDm ){
        return tsgzMapper.countCkqyhsFromJs(swjgDm);
    }

    /**
     * 从便捷退税获取出口企业户数
     * @param swjgDm 税务机关代码
     * @return 出口企业户数
     */
    public Long countCkqyhsFromBjts(String swjgDm ){
        // 获取局端tssh同户名前缀
        String dbUserTssh = appProperties.getDbUserTssh();
        return tsgzMapper.countCkqyhsFromBjts(swjgDm, dbUserTssh);
    }

    /**
     * 从金三获取当天的退(免)税额
     * @param swjgDm 税务机关代码
     * @return 当天累计的退(免)税额
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public BigDecimal getTseBnljFromJs(String swjgDm ){
        SzhJcxx szhJcxx =  tsgzMapper.getTseBnljFromJs(swjgDm);
        if(szhJcxx == null){
            return BigDecimal.ZERO;
        }
        //当天实际办理的退税退库数
        BigDecimal tstkBnlj = szhJcxx.getTstkBnlj();
        //当天实际办理的免抵调库数
        BigDecimal mdtkBnlj = szhJcxx.getMdtkBnlj();

        return tstkBnlj.add(mdtkBnlj);
    }

    /**
     * 从金三获取备案信息数据
     * @param swjgDm 税务机关代码
     * @param op  操作  add:新增  del:注销  modify:变更
     * @return List<QtBaxzzx>
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public Long  countBaxxFromJs(String swjgDm, String op ){
        return tsgzMapper.countBaxxFromJs(swjgDm,op);
    }

}
