package com.tl.bjts.swgl.dzba.service.impl.innerfile;

import com.tl.bjts.swgl.dzba.dao.innerfile.InnerFileCommonMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.bo.innerfile.UserInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @描述: 通用服务
 * @作者: likun
 * @时间: 2021/3/8 18:18
 */
@Service
public class InnerFileCommonService {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    InnerFileCommonMapper innerFileCommonMapper;

    /**
     * oracle中获取序列值
     * @param tblname 表名
     * @return 主键值
     */
    @Transactional(
            propagation = Propagation.NOT_SUPPORTED
    )
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public Long nextVal4Oracle(String tblname) {
        Long nextval=null;
        boolean f = true;

        try {
            while (f) {
                /*
                * 首先获取该数据库表对应的序列号
                * */
                nextval = innerFileCommonMapper.selectCurvalue(tblname);
                if (nextval == null || nextval <= 0) {//不存在，则插入
                    try {
                        nextval = 10000L;
                        int r = innerFileCommonMapper.insert( tblname, nextval);
                        /*
                        * 插入成功，则表面获取序列号成功
                        * */
                        if (r > 0){
                            f = false;
                        }else{
                            logger.error("插入失败(" + tblname + "),然后重新尝试获取学序列号");
                        }

                    } catch (Exception e) {
                        logger.error("插入失败(" + tblname + "),然后重新尝试获取学序列号:", e);
                    }
                } else {//已经存在

                    try {
                        int rows = innerFileCommonMapper.updateToNextVal(tblname, nextval);
                        nextval = nextval + 1;
                        if (rows == 1) {
                            /*
                            * 更新成功，及获取序列号成功
                            * */
                            f = false;
                        } else {
                            logger.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号");
                        }
                    } catch (Exception e) {
                        logger.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号：", e);
                    }
                }
            }
        } catch (Exception e) {
            logger.error("主键获取失败",e);
            throw new BusinessException("新增失败，请重新尝试");
        }
        return nextval;
    }


    /**
     *  根据税号获取纳税人电子信息
     * @param nsrsbh
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public Long getNsrdzdahByNsrsbh(String nsrsbh) {
        return innerFileCommonMapper.getNsdzdahByNsrsbh(nsrsbh);
    }

}
