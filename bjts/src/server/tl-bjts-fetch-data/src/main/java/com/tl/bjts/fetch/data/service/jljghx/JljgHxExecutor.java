package com.tl.bjts.fetch.data.service.jljghx;

import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.scjljg.JljgHxMapper;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.domain.jljghx.Rwtxb;
import com.tl.bjts.fetch.data.service.CommonServiceImpl;
import com.tl.bjts.fetch.data.service.hisdata.HisDataDownloadService;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @描述: 生产进料加工核销处理服务类
 * @作者: likun
 * @时间: 2020/12/3 10:14
 */
@Service
public class JljgHxExecutor {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonServiceImpl commonService;
    @Autowired
    IJljgHxService jljgHxService;
    @Autowired
    JljgHxMapper jljgHxMapper;
    @Autowired
    BjtsMapper bjtsMapper;
    @Autowired
    private HisDataDownloadService hisDataDownloadService;

    /**
     * 进料加工核销执行
     */
    public void execute(){
        //查询待申报反馈、生成核销表任务
        List<Rwtxb> rwtxbList = jljgHxMapper.rwtxbList(ParamUtils.RWZTDM_APPLY);
        if(rwtxbList == null || CollectionUtils.isEmpty(rwtxbList)){
            return;
        }

        logger.info("---核销反馈下载、生成核销表、下载历史申报数据任务开始处理，待处理户数:" + rwtxbList.size());
        for(Rwtxb rwtxb : rwtxbList){
            boolean syncRwToYun = true; //向企业端同步
            Long rwId = rwtxb.getId(); //任务id
            Integer clcs = rwtxb.getClcs()== null ? 1 : rwtxb.getClcs(); //处理次数
            try{
                BigDecimal nsrdzdah = rwtxb.getNsrdzdah();
                //根据纳税人电子档案号查询纳税人信息
                List<Map<String, Object>> nsrList = bjtsMapper.getNsrxxByNsrdzdah(nsrdzdah);
                if (nsrList.size() == 0) {
                    rwtxb.setThyy("纳税人电子档案号找不到对应的纳税人档案记录");
                    rwtxb.setRwlx_dm(ParamUtils.RWZTDM_BACK); //任务状态：退回
                    throw new BusinessException("纳税人电子档案号找不到对应的纳税人档案记录");
                }
                else if (nsrList.size() > 1) {
                    rwtxb.setThyy("纳税人电子档案号对应有多个纳税人档案记录");
                    rwtxb.setRwlx_dm(ParamUtils.RWZTDM_BACK); //任务状态：退回
                    throw new BusinessException("纳税人电子档案号对应有多个纳税人档案记录");
                } else {
                    logger.info("---核销反馈下载、生成核销表、下载历史申报数据任务id【" + rwId + "】开始处理，这是第【" + clcs + "】次" );
                    Map nsrMap = SnippetUtils.transformUpperCase(nsrList.get(0));
                    String rwlxDm = rwtxb.getRwlx_dm();//任务类型
                    logger.info("核销反馈下载、生成核销表、下载历史申报数据任务id【" +  rwId + " 】,任务类型为【" + getRwlxName(rwlxDm) + "】");
                    if (ParamUtils.RWLX_HXFKSQ.equals(rwlxDm)) { //生产进料加工反馈申请
                        jljgHxService.executeFksq(rwtxb,nsrMap);
                    } else if (ParamUtils.RWLX_HXSBB.equals(rwlxDm)) { //生产进料加工生成核销表
                        jljgHxService.executeSchxb(rwtxb,nsrMap);
                        rwtxb.setRwzt_dm(ParamUtils.RWZTDM_FINAL);//任务状态：企业端入库完成
                    } else if (ParamUtils.RWLX_XZLSSBSJ.equals(rwlxDm)) { //下载历史申报数据
                        hisDataDownloadService.executeDownloadHisData(rwtxb,nsrMap);
                        rwtxb.setRwzt_dm(ParamUtils.RWZTDM_COMPLETE);//任务状态：完成
                    }
                    rwtxb.setThyy("");
                }
            }catch (BusinessException e) {
                String errMsg = e.getMsg();
                if(clcs >= 5) {//处理次数多余5次，向企业端同步
                    rwtxb.setThyy(SnippetUtils.cutStringByU8(errMsg,990));
                    rwtxb.setRwzt_dm(ParamUtils.RWZTDM_BACK); ////任务状态：退回
                }else{
                    rwtxb.setThyy("");
                    rwtxb.setRwzt_dm(ParamUtils.RWZTDM_APPLY);
                    syncRwToYun = false;
                }
                logger.error("---核销反馈下载、生成核销表、下载历史申报数据,任务id【" + rwId + "】出错-BusinessException:{}",e);
                clcs = clcs + 1;  //处理次数+1
            } catch (Exception e) {
                String errMsg = e.getMessage();
                if(clcs >= 5){//处理次数多余5次，向企业端同步
                    rwtxb.setThyy(SnippetUtils.cutStringByU8(errMsg,990));
                    rwtxb.setRwzt_dm(ParamUtils.RWZTDM_BACK); //任务状态：退回
                }else{
                    rwtxb.setThyy("");
                    rwtxb.setRwzt_dm(ParamUtils.RWZTDM_APPLY);
                    syncRwToYun = false;
                }
                logger.error("---核销反馈下载、生成核销表、下载历史申报数据,任务id【" + rwId + "】出错-Exception:{}",e);
                clcs = clcs + 1;  //处理次数+1
            } finally {
                rwtxb.setClcs(clcs);
                //回写结果
                jljgHxMapper.updateRwtxb(rwtxb);
                if(syncRwToYun){
                    commonService.insertDtbsj(rwId,ParamUtils.TBLX_RWTXBToYun);
                }
                logger.info("---核销反馈下载、生成核销表、下载历史申报数据,任务id【" + rwtxb.getId() + "】本次处理完成,任务状态为【"  + getRwztName(rwtxb.getRwzt_dm() + "】,是否向云平台同步任务：【" + syncRwToYun + "】"));
            }
        }
    }

    /**
     * 根据任务类型代码获取任务类型中文名
     * @param rwlxDm  任务类型代码
     * @return
     */
    public static String getRwlxName(String rwlxDm){
        if (rwlxDm.equals(ParamUtils.RWLX_HXFKSQ)){
            return "核销（反馈申请）";
        } else if (rwlxDm.equals(ParamUtils.RWLX_HXSBB)){
            return "生成核销表";
        } else if (rwlxDm.equals(ParamUtils.RWLX_XZLSSBSJ)){
            return "下载历史申报数据";
        }
        return "";
    }

    /**
     * 根据任务状态代码获取任务状态中文名
     * @param rwztDm  任务状态代码
     * @return
     */
    public static String getRwztName(String rwztDm){
        if(rwztDm.equals(ParamUtils.RWZTDM_APPLY)){
            return "申请中";
        }else if(rwztDm.equals(ParamUtils.RWZTDM_COMPLETE) || rwztDm.equals(ParamUtils.RWZTDM_FINAL)){
            return "成功";
        }else if(rwztDm.equals(ParamUtils.RWZTDM_BACK)){
            return "失败";
        }
        return "";
    }
}
