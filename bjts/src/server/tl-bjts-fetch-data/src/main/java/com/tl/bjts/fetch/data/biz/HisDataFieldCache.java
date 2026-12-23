package com.tl.bjts.fetch.data.biz;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.tl.bjts.fetch.data.model.domain.DmGt3FieldConfig;
import com.tl.bjts.fetch.data.service.hisdata.DiceSerivce;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/*
 * @Description: 使用guava cache 实现对历史数据字典表的缓存
 * @Author Neo Lin
 * @Date  2018/2/18 20:52
 */
@Component
public class HisDataFieldCache {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private LoadingCache<String, List<DmGt3FieldConfig>> loadingCache;


    @Autowired
    private DiceSerivce diceSerivce;

    @PostConstruct
    public void InitLoadingCache() {
        //指定一个如果数据不存在获取数据的方法
        CacheLoader<String, List<DmGt3FieldConfig>> cacheLoader = new CacheLoader<String, List<DmGt3FieldConfig>>() {
            @Override
            public List<DmGt3FieldConfig> load(String key) throws Exception {
                return getDicts(key);
            }
        };

        loadingCache = CacheBuilder.newBuilder().expireAfterWrite(1L, TimeUnit.HOURS).maximumSize(2000).build(cacheLoader);
    }

    //获取数据，如果不存在返回null
    public List<DmGt3FieldConfig> getIfPresentloadingCache(String key) {
        return loadingCache.getIfPresent(key);
    }

    //获取数据，如果数据不存在则通过cacheLoader获取数据，缓存并返回
    public List<DmGt3FieldConfig> getCacheKeyloadingCache(String key) {
        try {
            return loadingCache.get(key);
        } catch (ExecutionException e) {
            logger.info("获取历史数据字典表缓存失败");
        }
        return null;
    }

    //直接向缓存put数据
    public void putloadingCache(String key, List<DmGt3FieldConfig> value) {
        logger.info("put key :{} value : {}", key, value);
        loadingCache.put(key, value);
    }

    private List<DmGt3FieldConfig> getDicts(String key) {
            return diceSerivce.getFileList(key);
    }

}
