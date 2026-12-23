package com.tl.bjts.swgl.cxfw.service.dzka;

import cn.gov.zjport.gtw.gateway.in.client.Client;
import cn.gov.zjport.gtw.gateway.in.client.SSLClient;
import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.conf.DzkaProperties;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.utils.TransHelper;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @author: Mamf
 * @date: 2025/10/10
 * @description 电子口岸远程接口基础类
 */
@Service
public class RemoteBaseService {


    private Logger logger = LoggerFactory.getLogger(this.getClass());


    @Autowired
    DzkaProperties dzkaProperties;



    // 获取时间戳
    private static String getTime() {
        return obTstr(System.currentTimeMillis());
    }

    // 转字符串
    private static String obTstr(Object ob) {
        return ob == null ? "" : ob.toString().trim();
    }

    /**
     * 生成开放平台请求头里所需的参数
     * @param bizCode
     * @return
     */
    protected ApiBizMsg getRequestBody(String bizCode,String content) {

        String timestamp = getTime();
        String transno = TransHelper.instance().getTransNo();

        Client client=new SSLClient(dzkaProperties.getInterfaceUrl());

        content = Base64.getEncoder().encodeToString(content.getBytes(StandardCharsets.UTF_8));
        String sign=client.getSign(bizCode, transno, content, timestamp, dzkaProperties.getAppKey());

        ApiBizMsg apiBizMsg = new ApiBizMsg();
        apiBizMsg.setAppId(dzkaProperties.getAppid());
        apiBizMsg.setBizCode(bizCode);
        apiBizMsg.setBizId(transno);
        apiBizMsg.setTimestamp(timestamp);
        apiBizMsg.setSign(sign);
        apiBizMsg.setContent(content);

        return apiBizMsg;
    }

    protected String doRequestFormDataPost(ApiBizMsg requestBody){

        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("appId", requestBody.getAppId());
        paramMap.put("bizCode", requestBody.getBizCode());
        paramMap.put("bizId", requestBody.getBizId());
        paramMap.put("timestamp", requestBody.getTimestamp());
        paramMap.put("sign", requestBody.getSign());
        paramMap.put("content", requestBody.getContent());

        return doFormDataPost(paramMap);
    }


    private  String doFormDataPost(Map<String, String> dataMap){
        CloseableHttpClient httpClient = HttpClients.createDefault();
        String resultString;
        try {
            HttpPost httpPost = new HttpPost(dzkaProperties.getInterfaceUrl());
            httpPost.setHeader("Connection", "Keep-Alive");
            httpPost.setHeader("Charset", "UTF-8");
            httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded");


            logger.info("【业务接口】："+dataMap.get("bizCode"));
            Iterator<Map.Entry<String, String>> it = dataMap.entrySet().iterator();
            List<NameValuePair> params = new ArrayList<>();

            while (it.hasNext()) {
                Map.Entry<String, String> entry = it.next();
                NameValuePair pair = new BasicNameValuePair(entry.getKey(), entry.getValue());
                params.add(pair);
            }

            //logger.info("【请求参数】:"+new Gson().toJson(dataMap));
            httpPost.setEntity(new UrlEncodedFormEntity(params, "UTF-8"));
            RequestConfig requestConfig = RequestConfig.custom().setSocketTimeout(60000).setConnectTimeout(60000).build();
            httpPost.setConfig(requestConfig);
            HttpResponse httpResponse = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(httpResponse.getEntity(), "utf-8");
            logger.info("【响应报文】："+resultString);
        } catch (Exception e) {
            logger.error("异常",e);
            return "";
        }finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                logger.error("io error",e);
            }
        }
        return resultString;
    }

}
