package com.tl.bjts.swgl.cxfw.service;


import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;


/**
 * @description 长期未申报数据提取服务
 * @author: Mamf
 * @date: 2025/07/07 14:12
 */
@Service
public class GainService {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());


    //任务队列
    private LinkedBlockingQueue<RcglCqwsbDataModel> taskQueue = new LinkedBlockingQueue<>(1000);

    @Resource
    CqwsbService cqwsbService;


    public Integer getList(Date startDate, int pageSize, String qxdm) {
        try {
            List<RcglCqwsbDataModel> dataModels = cqwsbService.lockCqwsbDataByTqsj(startDate,pageSize,qxdm);
            for (RcglCqwsbDataModel dataModel : dataModels) {
                taskQueue.offer(dataModel);
            }
            return taskQueue.size();
        } catch (Exception e) {
            logger.error("GainExecutor has some problem,step into next loop", e);
            return 0;
        }
    }



    //拉取一条任务
    public RcglCqwsbDataModel take() {
        RcglCqwsbDataModel vo = null;
        try {
            if (!taskQueue.isEmpty()) {
                vo = taskQueue.take();
            }
        } catch (InterruptedException e) {
            logger.error(e.getMessage(),e);
        }
        return vo;
    }


    public boolean isEmpty() {
        return taskQueue.isEmpty();
    }

}
