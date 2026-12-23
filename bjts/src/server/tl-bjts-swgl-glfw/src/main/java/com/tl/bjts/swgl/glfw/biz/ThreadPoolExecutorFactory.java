package com.tl.bjts.swgl.glfw.biz;

import com.tl.bjts.swgl.glfw.utils.TlConst;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @Author whg
 * @create 2024/5/10 16:49
 * @description：处理内容:线程池工厂类
 */
public class ThreadPoolExecutorFactory {

    /**
     * 退税预测线程池对象
     */
    private static ThreadPoolExecutor threadPoolExecutor = null;


    /**
     * keepAliveTime -当线程数大于核心时，此为终止前多余的空闲线程等待新任务的最长时间，线程池维护线程所允许的空闲时间
     */
    private static final int KEEP_ALIVE_TIME = 60;

    private static final int CORE_POOL_SIZE = 10;

    private static final int MAX_POOL_SIZE = 25;

    private static final int QUEUE_CAPACITY = 10240;


    /**
     * 构造方法私有化
     */
    private ThreadPoolExecutorFactory() {
    }


    /**
     * 根据线程池类型创建线程池
     * @param threadPoolType
     * @return
     */
    public static ThreadPoolExecutor createThreadPoolExecutor(String threadPoolType) {
        ThreadPoolExecutor pool = null;
        if (TlConst.THREAD_POOL_BASE.equals(threadPoolType)) {
            //基础线程池
            pool = getThreadPoolExecutor();
        }
        return pool;
    }


    /**
     * 基础线程池
     * 使用：记录重要操作日志
     * 核心线程数40，最大线程数40，队列最大任务数10240
     * @return
     */
    private static ThreadPoolExecutor getThreadPoolExecutor() {
        if (null == threadPoolExecutor) {
            ThreadPoolExecutor t;
            synchronized (ThreadPoolExecutor.class) {
                t = threadPoolExecutor;
                if (null == t) {
                    synchronized (ThreadPoolExecutor.class) {
                        /**
                         * 允许回收核心线程，防止任务空闲时线程资源浪费
                         */
                        t = new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE, KEEP_ALIVE_TIME, TimeUnit.SECONDS, new ArrayBlockingQueue(QUEUE_CAPACITY), new ThreadPoolExecutor.AbortPolicy());
                        t.allowCoreThreadTimeOut(true);
                    }
                    threadPoolExecutor = t;
                }
            }
        }
        return threadPoolExecutor;
    }
}