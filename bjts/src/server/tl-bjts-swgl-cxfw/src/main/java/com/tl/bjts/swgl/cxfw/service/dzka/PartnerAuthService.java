package com.tl.bjts.swgl.cxfw.service.dzka;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.dao.InterfaceServiceProfileMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceServiceProfile;
import com.tl.redis.redis.RedisCacheManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.cache.Cache;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @description 接口用户信息权限服务
 * @author: Mamf
 * @date: 2025/10/12 7:29
 */
@Service
public class PartnerAuthService {
    Cache OPEN_PARTNER_CACHE = RedisCacheManager.intance().getCache("ptjk-user", 60);


    @Resource
    InterfaceServiceProfileMapper interfaceServiceProfileMapper;


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public InterfaceServiceProfile getPartnerByAppid(String appid) {
        String partnerStr = (String) OPEN_PARTNER_CACHE.get("partner-" + appid);
        InterfaceServiceProfile partnerResult;

        if (StringUtils.isEmpty(partnerStr)) {
            partnerResult = doGetPartnerByAppid(appid);
            //放入缓存
            if (partnerResult != null) {
                String str = new Gson().toJson(partnerResult);
                OPEN_PARTNER_CACHE.put("partner-" + appid, str);
            }
        } else {
            partnerResult = new Gson().fromJson(partnerStr, InterfaceServiceProfile.class);
        }

        return partnerResult;
    }

    private InterfaceServiceProfile doGetPartnerByAppid(String appid) {
        InterfaceServiceProfile partnerProfile = new InterfaceServiceProfile();
        partnerProfile.setAppid(appid);
        return interfaceServiceProfileMapper.selectOne(partnerProfile);
    }
}
