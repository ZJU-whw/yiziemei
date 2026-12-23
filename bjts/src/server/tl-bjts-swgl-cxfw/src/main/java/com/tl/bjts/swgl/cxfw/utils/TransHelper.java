package com.tl.bjts.swgl.cxfw.utils;

import com.tl.common.utils.DateTimeUtils;

import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 说明：交易流水号管理类
 * 作者：王兆阳
 * 日期：2018-01-24
 **/

public class TransHelper {

    private static TransHelper transHelper = new TransHelper();
    private static final AtomicLong atomicLong = new AtomicLong(0);
    private static final long MAXVALUE = 9999L;

    private TransHelper(){
        //hide the implicit
    }

    public static TransHelper instance(){
        return transHelper;
    }


    //transno规则 时间（14位长度） + 机器编号（2位） + 自增长数字（4位）
    public String getTransNo() {
        String dateTime = DateTimeUtils.format(new Date(),"yyyyMMddHHmmss");
        return getTransNo(dateTime);
    }

    public String getTransNo2() {
        String dateTime = DateTimeUtils.format(new Date(),"yyyyMMdd");
        return getTransNo(dateTime);
    }

    public String getTransNo(String dateTime) {

        String transNo = dateTime+
                autoGenericCode(TlConst.serverId,2)+
                autoGenericCode(atomicLong.incrementAndGet(),4);
        if (atomicLong.intValue() > MAXVALUE){
            atomicLong.set(1);
        }
        return transNo;
    }
    private String autoGenericCode(long value, int num) {

        return String.format(new StringBuilder().append("%0").append(num).append("d").toString(),value);
    }

}
