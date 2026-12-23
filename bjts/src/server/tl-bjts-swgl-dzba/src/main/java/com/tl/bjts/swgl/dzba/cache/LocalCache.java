package com.tl.bjts.swgl.dzba.cache;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.model.domain.DmCatalog;
import com.tl.bjts.swgl.dzba.model.vo.dzzs.DzzsDzxxVO;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import javautil.ResultException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @描述: 本地缓存服务
 * @作者: likun
 * @时间: 2021/4/20 14:38
 */
@Service
public class LocalCache {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonMapper commonMapper;

    public static final String CATALOG = "catalog"; //备案目录字典

    public static final String DZLX = "dzlx"; //单证类型

    /**
     *  单证类型字典表中（4位或者6位代码）
     */
    public static final String DZXX46 = "dzxx46";

    /**
     * 备案目录字典缓存
     */
    private LoadingCache<String,Object> catalogCache = CacheBuilder.newBuilder().
            expireAfterAccess(10, TimeUnit.MINUTES).
            maximumSize(1000).
            build(new CacheLoader<String, Object>() {
                @Override
                public  Object load(String key) throws Exception{
                    List<DmCatalog> dmCatlogs = null;
                    try {
                        dmCatlogs = commonMapper.dmCatalogList(key);

                    } catch (Exception e) {
                        LOGGER.error("税务机关代码-{}-从缓存获取备案目录字典出错-{}",key,e);
                        throw new ResultException("100", "税务机关代码"+"【"+key+"】"+"获取备案目录字典出错。");
                    }
                    if(CollectionUtils.isEmpty(dmCatlogs)){
                        throw new ResultException("101", "税务机关代码"+"【"+key+"】"+"获取备案目录字典不存在。");
                    }
                    return dmCatlogs;
                }
            });

    /**
     *  单证类型字典表中（4位或者6位代码）
     */
    private LoadingCache<String,Object> dzlxCache = CacheBuilder.newBuilder().
            expireAfterAccess(10, TimeUnit.MINUTES).
            maximumSize(1000).
            build(new CacheLoader<String, Object>() {
                @Override
                public  Object load(String key) throws Exception{
                    String  dzlx = null;
                    try {
                        dzlx = commonMapper.getDzlxNameByCode(key);
                    } catch (Exception e) {
                        LOGGER.error("单证类型代码-{}-从缓存获取单证类型字典出错-{}",key,e);
                        throw new ResultException("100", "单证类型代码"+"【"+key+"】"+"从缓存获取单证类型字典出错。");
                    }
                    if(StringUtils.isEmpty(dzlx)){
                        throw new ResultException("101", "单证类型代码"+"【"+key+"】"+"从缓存获取单证类型字典不存在。");
                    }
                    return dzlx;
                }
            });

    /**
     * 备案目录字典缓存
     */
    private LoadingCache<String,Object> dzxx46Cache = CacheBuilder.newBuilder().
            expireAfterAccess(10, TimeUnit.HOURS).
            maximumSize(10).
            build(new CacheLoader<String, Object>() {
                @Override
                public  Object load(String key) throws Exception{
                    List<DzzsDzxxVO> dzzsDzxxVOS = null;
                    try {
                        dzzsDzxxVOS = commonMapper.listDzxxDict(TlConsUtilV2.CACHE_DICT_DZXX);
                    } catch (Exception e) {
                        throw new ResultException(TlConsUtilV2.LABEL_RETCODE_ERR, "获取单证信息类型字典出错。");
                    }
                    return dzzsDzxxVOS;
                }
            });

    private  LoadingCache getCache(String mode){
        if (CATALOG.equals(mode)){
            return catalogCache;
        }else if(DZLX.equals(mode)){
            return dzlxCache;
        }else if (DZXX46.equals(mode)){
            return dzxx46Cache;
        } else {
            return null;
        }
    }

    /**
     * 获取缓存的数据
     * @param element  缓存的元素
     * @param type  缓存的种类
     * @return
     */
    public  Object getValue(String element,String type){
        LoadingCache<String,Object> cache = getCache(type);
        try{
            if (cache != null){
                return cache.get(element);
            }
        }catch(CacheLoader.InvalidCacheLoadException e){
            LOGGER.error("InvalidCacheLoadException-从缓存获取value出错-{}",e);

        }catch(ResultException e){
            LOGGER.error("ResultException-从缓存获取value出错-{}",e);
            throw e;
        } catch (Exception e){
            LOGGER.error("Exception-从缓存获取value出错-{}",e);
        }
        return null;
    }

}
