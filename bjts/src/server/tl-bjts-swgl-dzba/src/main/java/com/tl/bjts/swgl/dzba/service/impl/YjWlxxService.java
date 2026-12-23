package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.cache.LocalCache;
import com.tl.bjts.swgl.dzba.dao.InspectDailyMapper;
import com.tl.bjts.swgl.dzba.dao.OtherMapper;
import com.tl.bjts.swgl.dzba.dao.ShxtMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.domain.inspect.DmGbcodeModel;
import com.tl.bjts.swgl.dzba.model.domain.inspect.DmXzqhModel;
import com.tl.bjts.swgl.dzba.model.domain.inspect.HgcodeXzqhModel;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.Bgxx121VO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.WlxxVO;
import com.tl.bjts.swgl.dzba.service.WlxxLocalCache;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;


/**
 * @description 物流信息预警部分相同处理的趋势逻辑
 * @author: Mamf
 * @date: 2026/9/22 15:17
 */
@Service
public class YjWlxxService {

    private static final Logger logger = LoggerFactory.getLogger(YjWlxxService.class);

    @Resource
    private ShxtMapper shxtMapper;
    @Resource
    private OtherMapper otherMapper;
    @Resource
    private InspectDailyMapper inspectDailyMapper;
    @Resource
    WlxxLocalCache wlxxLocalCache;

    public void initCkllfxDataBgdwl(String entryId, Nsrxx nsrxx) {
        try {
            // 1. 查询免抵退申报的报关单信息（SQL14）

            boolean isScQy = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());

            List<Bgxx121VO> bgdList;
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            if(isScQy){
                bgdList = shxtMapper.selectMdtBgxx121(nsrxx.getDjxh(), entryId);
            }else {
                bgdList = shxtMapper.selectMtsBgxx121(nsrxx.getDjxh(), entryId);
            }

            if(bgdList == null || bgdList.isEmpty()){
                throw new BusinessException("未查询到报关单信息:" + entryId+"企业类型:"+isScQy);
            }

            List<String> bgdhgbhList = bgdList.stream()
                    .map(bgd -> bgd.getBgdhgbh())
                    .filter(bgdh -> StringUtils.isNotEmpty(bgdh))
                    .collect(java.util.stream.Collectors.toList());

            Map<String, Map<String, Object>> gysInfoMap = new HashMap<>();
            if(!isScQy){
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                // 5. 批量预查询：所有供应商信息
                for (Bgxx121VO bgd : bgdList) {
                    String jhpzh = bgd.getJhpzh();
                    if(StringUtils.isNotEmpty(jhpzh)){
                        Map<String, Object> gysInfo = shxtMapper.selectGysxx121(jhpzh);
                        if(gysInfo != null){
                            gysInfoMap.put(jhpzh, gysInfo);
                        }
                    }
                }
            }

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            // 5. 批量预查询：所有集装箱信息
            Map<String, Map<String, Object>> jzxhMap = new java.util.HashMap<>();
            for (String bgdhgbh : bgdhgbhList) {
                Map<String, Object> jzxx = shxtMapper.selectJzxh121(bgdhgbh);
                if(jzxx != null){
                    jzxhMap.put(bgdhgbh, jzxx);
                }
            }

            // 6. 批量预查询：所有发货模式
            Map<String, Integer> fhmsMap = new java.util.HashMap<>();
            for (String bgdhgbh : bgdhgbhList) {
                int fhms = shxtMapper.selectFhms121(bgdhgbh);
                fhmsMap.put(bgdhgbh, fhms);
            }


            Map<String, String> xzqhModelMap = wlxxLocalCache.getCodeNameMap(WlxxLocalCache.DM_XZQH, DmXzqhModel::getDm, DmXzqhModel::getQycode);
            Map<String, String> hgcodeModelMap = wlxxLocalCache.getCodeNameMap(WlxxLocalCache.DM_HGCODE, HgcodeXzqhModel::getHgcode, HgcodeXzqhModel::getXzqhDm);
            Map<String, String> gbcodeModelMap = wlxxLocalCache.getCodeNameMap(WlxxLocalCache.DM_GBCODE, DmGbcodeModel::getGbCode, DmGbcodeModel::getQycode);

            List<Map<String, Object>> insertList = new ArrayList<>();
            for (Bgxx121VO bgxx121VO : bgdList) {
                Map<String, Object> params = buildBgdwlParams(isScQy, bgxx121VO, nsrxx.getDjxh(), nsrxx.getSwjgdm(), gysInfoMap.get(bgxx121VO.getJhpzh()),
                        jzxhMap.get(bgxx121VO.getBgdhgbh()), fhmsMap.get(bgxx121VO.getBgdhgbh()), xzqhModelMap, hgcodeModelMap, gbcodeModelMap);
                insertList.add(params);
            }

            // 8. 批量执行插入
            if(!insertList.isEmpty()){
                for (Map<String, Object> params : insertList) {
                    otherMapper.insertBgdwl(params);
                }
                logger.info("共插入了{}条数据", insertList.size());
            }
        }catch(Exception e){
            logger.error("初始化物流信息失败:"+entryId,e);
            throw new BusinessException("初始化物流信息失败:" + entryId);
        }finally {
            // 确保数据源恢复到默认，避免影响后续请求
            MultipleDataSourceHolder.clearDBType();
        }
    }



    private Map<String, Object> buildBgdwlParams(boolean isScQy , Bgxx121VO bgd, String djxh, String swjgdm,Map<String, Object> gysInfo,
                                                   Map<String, Object> jzxhMap, Integer fhms, Map<String, String> xzqhModelMap, Map<String, String> hgcodeModelMap, Map<String, String> gbcodeModelMap) {
        Map<String, Object> params = new java.util.HashMap<>();
        params.put("djxh", djxh);
        params.put("bgdhgbh", bgd.getBgdhgbh());

        String qycodeHyd=null;
        if(isScQy){
            params.put("dlzmh", bgd.getDlckhwzmhm());
            params.put("jhpzh", null);
            params.put("ghfnsrsbh", null);
            params.put("ghfnsrmc",null);
            params.put("ghfnsrswjg", null);

            String xzqhHyd = otherMapper.selectXzqhHydDm(bgd.getHzdwdqDm());
            qycodeHyd = xzqhModelMap.get(xzqhHyd);
            params.put("qycodeHyd", qycodeHyd);
        }else {
            params.put("dlzmh", bgd.getDlzmh());
            params.put("jhpzh", bgd.getJhpzh());
            // 使用预查询的供应商信息
            params.put("ghfnsrmc",   gysInfo.get("XSFMC"));
            params.put("ghfnsrswjg", gysInfo.get("XSFZGSWJ_DM"));
            params.put("ghfnsrsbh", bgd.getGhfnsrsbh1());

            if(gysInfo.get("XZQH_DM") != null){
                qycodeHyd = xzqhModelMap.get(gysInfo.get("XZQH_DM"));
            }
            params.put("qycodeHyd", qycodeHyd);
        }
        params.put("tmsjsffDm", bgd.getTmsjsffDm());
        params.put("mylaj", bgd.getMylaj());
        params.put("spdlDm", bgd.getSpdlDm());
        params.put("ckrq", TlDateUtils.parseString2Date(bgd.getCkrq1(), "yyyy-MM-dd"));
        params.put("ysfsDm", bgd.getYsfsDm());
        params.put("hzdwdqDm", bgd.getHzdwdqDm());
        params.put("hggqkaDm", bgd.getHggqkaDm());
        params.put("zzmdgdqszDm", bgd.getZzmdgdqszDm());
        params.put("ckfph", bgd.getCkfph());


        // 使用预查询的集装箱信息
        if(jzxhMap != null){
            params.put("jzxh", jzxhMap.get("JZXH"));
            params.put("jzxsl", jzxhMap.get("JZXSL"));
        }

        // 使用预查询的发货模式
        if(fhms != null){
            if(fhms == 0){
                params.put("fhmsDm", "0");
            }else if(fhms == 1){
                params.put("fhmsDm", "1");
            }else{
                params.put("fhmsDm", "2");
            }
        }

        // 查询风险等级（使用历史出口链路分析模型）
        String ysfsDm = bgd.getYsfsDm();
        String spdlDm = bgd.getSpdlDm();


        String qycodeHg = xzqhModelMap.get(hgcodeModelMap.get(bgd.getHggqkaDm()));
        params.put("qycodeHg", qycodeHg);

        String qycodeMdg = gbcodeModelMap.get(bgd.getZzmdgdqszDm());
        params.put("qycodeMdg", qycodeMdg);

        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        Map<String,String> fxdjMap = otherMapper.getRiskInfo(swjgdm, ysfsDm, spdlDm, qycodeHyd, qycodeHg, qycodeMdg);

        params.put("fxdjgxrq", new Date());
        if(fxdjMap != null){
            params.put("fxdjDm", fxdjMap.get("FXDJ"));
            params.put("zhfxzs", fxdjMap.get("ZHFXZS"));
        }else {
            //1	常规  2	低风险 3	中风险 4	中高风险 5高风险
            params.put("fxdjDm","5");
            params.put("zhfxzs", null);
        }


        params.put("tydh", null);
        params.put("wlxxlyDm", null);
        params.put("cph", null);
        params.put("yqrq", null);
        params.put("qyd", null);

        return params;
    }


    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveQySubmitWlxx(WlxxVO wlxx, String djxh, String entryId) {
        if (wlxx == null || StringUtils.isBlank(djxh) || StringUtils.isBlank(entryId)) {
            logger.warn("保存企业端物流信息失败：参数为空");
            return;
        }

        // 确保 wlxx 对象中的 djxh 和 bgdhgbh 与传入参数一致
        wlxx.setDjxh(djxh);
        wlxx.setBgdhgbh(entryId);

        // 1. 查询原物流信息
        WlxxVO oldWlxxVO = inspectDailyMapper.getCkllfxByEntryId(djxh, entryId, null);

        // 2. 检测是否有差异
        boolean hasChanged = checkWlxxChanged(wlxx, oldWlxxVO);

        // 3. 如果有差异且存在旧数据，保存到历史表
        if (hasChanged) {
            saveWlxxToHistory(oldWlxxVO);
        }

        /**
         * 设置物流信息来源标志和物流单号（因为在原有逻辑中CPH复用了物流单号，WlxxlyBz在严工存储过程中需要用到逻辑）
         * 所以这里根据物流类型设置不同的标志和单号,兼容原逻辑场景，因为此处跟企业端交互采用新的两个字段存放物流类型和物流单号wllx和wldh
         */
        if(TlConstUtil.WLLX_KD.equals(wlxx.getWllx())){
            wlxx.setCph(wlxx.getWldh());
            wlxx.setWlxxlyBz(TlConstUtil.WLLY_BZ_KD);
        }else {
            wlxx.setWlxxlyBz(TlConstUtil.WLLY_BZ_HW);
        }
        wlxx.setWlxxlyDm(TlConstUtil.WLXXLY_DM_HC);

        // 4. 覆盖式更新
        int updateCount = otherMapper.updateWlxx(wlxx);
        if (updateCount > 0) {
            logger.info("企业端报送物流信息已保存到CKLLFX表，报关单号：[{}]", entryId);
        } else {
            logger.warn("企业端报送物流信息保存失败，未更新到CKLLFX表，报关单号：[{}]", entryId);
        }
    }

    /**
     * 检测物流信息是否有变化（全字段对比）
     * @param newWlxx 新物流信息（企业端报送）
     * @param oldWlxx 原物流信息（数据库中已有）
     * @return 是否有差异
     */
    private boolean checkWlxxChanged(WlxxVO newWlxx, WlxxVO oldWlxx) {
        if (oldWlxx == null) {
            return false;
        }

        // 比较所有字段
        if (!equalsSafe(newWlxx.getCph(), oldWlxx.getCph())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getQyd(), oldWlxx.getQyd())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getWldh(), oldWlxx.getWldh())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getWllx(), oldWlxx.getWllx())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getCpysCode(), oldWlxx.getCpysCode())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getCpysName(), oldWlxx.getCpysName())) {
            return true;
        }
        if (!equalsSafe(newWlxx.getQydXzqh(), oldWlxx.getQydXzqh())) {
            return true;
        }
        // 日期字段比较
        if (!equalsDate(newWlxx.getQyrq(), oldWlxx.getQyrq())) {
            return true;
        }

        return false;
    }

    /**
     * 安全比较两个字符串是否相等（处理null）
     */
    private boolean equalsSafe(String str1, String str2) {
        if (str1 == null && str2 == null) {
            return true;
        }
        if (str1 == null || str2 == null) {
            return false;
        }
        return str1.equals(str2);
    }

    /**
     * 安全比较两个日期是否相等（处理null）
     */
    private boolean equalsDate(java.util.Date date1, java.util.Date date2) {
        if (date1 == null && date2 == null) {
            return true;
        }
        if (date1 == null || date2 == null) {
            return false;
        }
        return date1.equals(date2);
    }

    /**
     * 保存物流信息到历史表
     * @param oldWlxx 原物流信息
     */
    private void saveWlxxToHistory(WlxxVO oldWlxx) {
        if (oldWlxx == null) {
            return;
        }
        try {
            otherMapper.insertWlxxHistory(oldWlxx);
            logger.info("物流信息已保存至历史表，报关单号：[{}]", oldWlxx.getBgdhgbh());
        } catch (Exception e) {
            logger.error("保存物流信息至历史表失败，报关单号：[{}]，错误信息：[{}]", oldWlxx.getBgdhgbh(), e.getMessage(), e);
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public WlxxVO getWlxx(String djxh, String entryId){
        WlxxVO wlxx = inspectDailyMapper.getCkllfxByEntryId(djxh, entryId,TlConstUtil.WLXXLY_DM_HC);
        if (wlxx != null) {
            logger.info("报关单[{}]存在物流信息", entryId);
            return wlxx;
        }
        return new WlxxVO();
    }
}
