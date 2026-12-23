package com.tl.bjts.swgl.cxfw.service.impl;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.common.ext.model.SimpleResult;
import com.tl.common.rpc.RpcAuthHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * @description 抽数服务RPC服务
 * @author: Mamf
 * @date: 2025/11/9 17:28
 */
@Service
public class FetchJobRpcService {


    @Autowired
    private RestTemplate restTemplate;

    public void executeAtfxJobByUuid(String uuid) {
        Map<String,String> map = new HashMap();
        map.put("uuid",uuid);
        String url = "http://bjts.fetchjob/fetchjob/rpc/startjob";
        url = RpcAuthHelper.attachUrl(url);
        String resopnseStr = restTemplate.postForEntity(url,new Gson().toJson(map),String.class).getBody();
        Gson gson = new Gson();
        SimpleResult rtn = gson.fromJson(resopnseStr,SimpleResult.class);
        if(rtn != null && rtn.getCode() != 0){
            throw new BusinessException(rtn.getMsg());
        }
    }
}
