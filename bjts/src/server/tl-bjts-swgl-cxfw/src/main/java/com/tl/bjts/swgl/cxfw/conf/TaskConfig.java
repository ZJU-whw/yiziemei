package com.tl.bjts.swgl.cxfw.conf;

import com.tl.common.conf.TLConfig;

/**
 * @author: Mamf
 * @date: 2025-02-22
 * @description:任务相关配置
 */
@TLConfig
public class TaskConfig {

    public static String server4Swjgs ="13301,13303,13304,13305,13306,13307,13308,13309,13310,13311";

    //处理任务线程池大小
    public static int corePoolSize = 30;
    //线程池最大数目
   // public static int maxPoolSize = 20;
    public static boolean isOpenDzkaPush = false;

}
