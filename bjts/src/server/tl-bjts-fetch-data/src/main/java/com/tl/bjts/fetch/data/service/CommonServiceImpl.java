package com.tl.bjts.fetch.data.service;

import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.SysSequenceMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.ResultCode;
import com.tl.bjts.fetch.data.model.TbDtbsj;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @Author：Mamf
 * @Date: 2017/9/22.
 * @Description:
 */
@Service
public class CommonServiceImpl {

    @Autowired
    BjtsMapper bjtsMapper;

    @Autowired
    SysSequenceMapper sysSequenceMapper;

    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    /**
     * 同步数据
     * 获奖状态变动的数据同步到云端
     * @param mainid
     * @param tblx
     */
    public  void insertDtbsj(Long mainid, String tblx) {
        TbDtbsj ysfkdtbsj = new TbDtbsj();
        ysfkdtbsj.setMainid(mainid);
        ysfkdtbsj.setTblxDm(tblx);
        ysfkdtbsj.setCjsj(new Date());
        ysfkdtbsj.setTbcs(0);
        ysfkdtbsj.setYxj(0);//优先级设置为0：表示最优先
        bjtsMapper.insertTbDtbsj(ysfkdtbsj);
    }

    /**
     * 提取中文
     * @param str 要处理的带中文的字符串
     * @return 中文
     */
    public  String pickupChineseChar(String str){
        if(StringUtils.isBlank(str)){
            return "";
        }
        String regex = "[^\u4e00-\u9fa5]";
        return str.replaceAll(regex, "");
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public Long nextVal(String tblname) {
        Long nextval=null;
        boolean f = true;

        try {
            while (f) {
                /*
                * 首先获取该数据库表对应的序列号
                * */
                nextval = sysSequenceMapper.selectCurvalue(tblname);
                if (nextval == null || nextval <= 0) {//不存在，则插入
                    try {
                        nextval = 10000L;
                        int r = sysSequenceMapper.insert( tblname, nextval);
                        /*
                        * 插入成功，则表面获取序列号成功
                        * */
                        if (r > 0){
                            f = false;
                        }else{
                            LOGGER.error("插入失败(" + tblname + "),然后重新尝试获取学序列号");
                        }

                    } catch (Exception e) {
                        LOGGER.error("插入失败(" + tblname + "),然后重新尝试获取学序列号:", e);
                    }
                } else {//已经存在

                    try {
                        int rows = sysSequenceMapper.updateToNextVal(tblname, nextval);
                        nextval = nextval + 1;
                        if (rows == 1) {
                            /*
                            * 更新成功，及获取序列号成功
                            * */
                            f = false;
                        } else {
                            LOGGER.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号");
                        }
                    } catch (Exception e) {
                        LOGGER.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号：", e);
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.error("主键获取失败",e);
            throw new BusinessException(ResultCode.GET_PRIMARYKEY_ERROR);
        }

        return nextval;
    }

}
