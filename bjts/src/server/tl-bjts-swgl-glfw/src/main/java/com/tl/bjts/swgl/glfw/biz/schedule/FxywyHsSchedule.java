package com.tl.bjts.swgl.glfw.biz.schedule;

import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.dao.YwyTjgxxxProfileMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.YwyTjgxxxProfile;
import com.tl.bjts.swgl.glfw.model.vo.YwyZjhmAndDjxhVo;
import com.tl.common.ext.utils.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 统计已备案的业务员涉及的企业户数
 */
//@Component
public class FxywyHsSchedule {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Resource
    private YwyTjgxxxProfileMapper ywyTjgxxxProfileMapper;

    @Resource
    private TlMapper tlMapper;

    /**
     * 业务员统计共享信息
     */
    @Scheduled(cron = "0 0 1 * * ?")
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void tjgxxx(){
        logger.info("统计已备案的业务员涉及的企业户数任务开始");
        //本次任务执行在业务员统计信息表中新增业务员信息条数
        int addYwyCount = 0;
        //本次任务执行在业务员统计信息表中更新业务员信息条数
        int updateYwyCount = 0;
        try{
            //查询备案信息结果表中的所有业务员证件号码与对应的纳税人电子档案号
            List<YwyZjhmAndDjxhVo> jgbList = tlMapper.getYwyInfo();
            if(!CollectionUtils.isEmpty(jgbList)){
                YwyTjgxxxProfile profile = new YwyTjgxxxProfile();
                //结果表集合list转map
                Map<String,Long> jgbMap = jgbList.stream().collect(
                        Collectors.groupingBy(
                                YwyZjhmAndDjxhVo::getZjhm,Collectors.counting()));
                //查询业务员统计共享信息表中的所有数据
                List<YwyTjgxxxProfile> tjgxList = ywyTjgxxxProfileMapper.selectAll();
                Boolean tjgxNull = false;
                if(CollectionUtils.isEmpty(tjgxList)){
                    tjgxNull = true;
                }
                //业务员统计共享信息集合list转map
                Map<String, BigDecimal> tjgxMap = tjgxList.stream().collect(Collectors
                        .toMap(YwyTjgxxxProfile::getZjhm,YwyTjgxxxProfile::getSjqyhs));
                for(Map.Entry<String,Long> entry : jgbMap.entrySet()){
                    //统计共享信息表中不存在该业务员的信息
                    if(tjgxNull || tjgxMap.get(entry.getKey()) == null){
                        //插入业务员信息
                        profile.setSjqyhs(new BigDecimal(entry.getValue()));
                        profile.setTjsj(new Date());
                        profile.setZjhm(entry.getKey());
                        ywyTjgxxxProfileMapper.insert(profile);
                        addYwyCount++;
                    }else if(tjgxMap.get(entry.getKey()).longValue() != entry.getValue()){
                        //统计共享信息表中该业务员的涉及企业户数 不等于 结果表中的涉及企业户数，更新业务员信息
                        profile.setSjqyhs(new BigDecimal(entry.getValue()));
                        profile.setTjsj(new Date());
                        profile.setZjhm(entry.getKey());
                        ywyTjgxxxProfileMapper.updateByPrimaryKey(profile);
                        updateYwyCount++;
                    }else {
                        //统计共享信息表中该业务员的涉及企业户数 等于 结果表中的涉及企业户数，不更新
                        continue;
                    }
                }
            }
        }catch (Exception e){
            logger.error("统计业务员共享信息失败：" + e.getMessage());
        }
        logger.info("本次任务执行在业务员统计信息表中新增业务员信息条数：" + addYwyCount);
        logger.info("本次任务执行在业务员统计信息表中更新业务员信息条数：" + updateYwyCount);
        logger.info("统计已备案的业务员涉及的企业户数任务结束");
    }
}
