package com.tl.bjts.fetch.data.conf;

import com.tl.common.conf.TLConfig;

/**
 * 说明：应用配置属性
 * 作者：王兆阳
 * 日期：2017-05-23
 **/

@TLConfig
public class MyAppConfig {

    public static boolean isTaskClosed = false;

    private MyAppConfig(){
        //hide the implicit
    }

    public static boolean isIsTaskClosed() {
        return isTaskClosed;
    }

    public static void setIsTaskClosed(boolean isTaskClosed) {
        MyAppConfig.isTaskClosed = isTaskClosed;
    }
}
