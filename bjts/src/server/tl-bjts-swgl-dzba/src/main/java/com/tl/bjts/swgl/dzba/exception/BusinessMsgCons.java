package com.tl.bjts.swgl.dzba.exception;

import com.tl.bjts.swgl.dzba.service.impl.CommonService;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by Mamf on 2017/6/21.
 */
public class BusinessMsgCons {

    private BusinessMsgCons(){}

    public static final String POST_FAILD = "操作失败";

    public static final String CONTROLLER_REPORTEXCEL_TOOBIG = "导出数据量太大，最大支持2万条数据";


    public static final String REQUEST_EMPTY = "请求的参数不能为空";

    public static String getLoggerInfo(Class clz,String method,String loggerInfo){
        return "【"+clz.getName()+"->"+method+":"
                +new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(CommonService.getCurrentTime())+"】："+loggerInfo;
    }

}
