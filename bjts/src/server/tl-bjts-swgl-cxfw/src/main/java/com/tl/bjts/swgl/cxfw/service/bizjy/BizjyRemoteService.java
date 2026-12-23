package com.tl.bjts.swgl.cxfw.service.bizjy;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.tl.bjts.swgl.cxfw.conf.BizjyProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import org.apache.http.HttpResponse;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * @description 便捷退税系统远程接口调用服务
 * @author: auto-generated
 * @date: 2026-04-20
 **/
@Service
public class BizjyRemoteService {

    private static final Logger LOGGER = LoggerFactory.getLogger(BizjyRemoteService.class);

    private static final Gson GSON = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .create();

    @Autowired
    private BizjyProperties bizjyProperties;

    /**
     * POST请求 - 触发AI比对
     *
     * @param path        请求路径
     * @param requestBody 请求体
     * @return 响应字符串
     */
    public String doPost(String path, Object requestBody) {
        String url = buildUrl(path);
        LOGGER.info("【便捷退税系统POST请求】URL: {}", url);
        LOGGER.info("【便捷退税系统POST请求】请求体: {}", GSON.toJson(requestBody));

        CloseableHttpClient httpClient = HttpClients.createDefault();
        try {
            HttpPost httpPost = new HttpPost(url);

            // 设置请求头
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setHeader("Accept", "application/json");
            httpPost.setHeader("X-API-Key", bizjyProperties.getApiKey());

            // 设置请求体
            String jsonBody = GSON.toJson(requestBody);
            httpPost.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));

            // 设置超时
            RequestConfig requestConfig = RequestConfig.custom()
                    .setSocketTimeout(bizjyProperties.getTimeout())
                    .setConnectTimeout(bizjyProperties.getTimeout())
                    .build();
            httpPost.setConfig(requestConfig);

            // 执行请求
            HttpResponse httpResponse = httpClient.execute(httpPost);
            String responseString = EntityUtils.toString(httpResponse.getEntity(), StandardCharsets.UTF_8);

            LOGGER.info("【便捷退税系统POST响应】: {}", responseString);

            return responseString;

        } catch (Exception e) {
            LOGGER.error("【便捷退税系统POST请求异常】", e);
            throw new BusinessException("便捷退税系统接口调用失败: " + e.getMessage());
        } finally {
            try {
                if (httpClient != null) {
                    httpClient.close();
                }
            } catch (IOException e) {
                LOGGER.error("关闭HTTP客户端异常", e);
            }
        }
    }

    /**
     * GET请求 - 查询数据
     *
     * @param path  请求路径
     * @param params 查询参数
     * @return 响应字符串
     */
    public String doGet(String path, Map<String, String> params) {
        String url = buildUrlWithParams(path, params);
        LOGGER.info("【便捷退税系统GET请求】URL: {}", url);

        CloseableHttpClient httpClient = HttpClients.createDefault();
        try {
            HttpGet httpGet = new HttpGet(url);

            // 设置请求头
            httpGet.setHeader("Accept", "application/json");
            httpGet.setHeader("X-API-Key", bizjyProperties.getApiKey());

            // 设置超时
            RequestConfig requestConfig = RequestConfig.custom()
                    .setSocketTimeout(bizjyProperties.getTimeout())
                    .setConnectTimeout(bizjyProperties.getTimeout())
                    .build();
            httpGet.setConfig(requestConfig);

            // 执行请求
            HttpResponse httpResponse = httpClient.execute(httpGet);
            String responseString = EntityUtils.toString(httpResponse.getEntity(), StandardCharsets.UTF_8);

            LOGGER.info("【便捷退税系统GET响应】: {}", responseString);

            return responseString;

        } catch (Exception e) {
            LOGGER.error("【便捷退税系统GET请求异常】", e);
            throw new BusinessException("便捷退税系统接口调用失败: " + e.getMessage());
        } finally {
            try {
                if (httpClient != null) {
                    httpClient.close();
                }
            } catch (IOException e) {
                LOGGER.error("关闭HTTP客户端异常", e);
            }
        }
    }

    /**
     * 解析JSON响应
     */
    public <T> T parseResponse(String json, Class<T> clazz) {
        try {
            return GSON.fromJson(json, clazz);
        } catch (JsonSyntaxException e) {
            LOGGER.error("【JSON解析失败】: {}", json, e);
            throw new BusinessException("接口响应解析失败");
        }
    }

    /**
     * 构建完整URL
     */
    private String buildUrl(String path) {
        String baseUrl = bizjyProperties.getInterfaceUrl();
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }
        // 移除path开头的斜杠，避免重复
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        return baseUrl + path;
    }

    /**
     * 构建带参数的URL
     */
    private String buildUrlWithParams(String path, Map<String, String> params) {
        StringBuilder url = new StringBuilder(buildUrl(path));

        if (params != null && !params.isEmpty()) {
            url.append("?");
            params.forEach((key, value) -> {
                if (value != null) {
                    try {
                        url.append(key)
                           .append("=")
                           .append(java.net.URLEncoder.encode(value, StandardCharsets.UTF_8.name()))
                           .append("&");
                    } catch (Exception e) {
                        LOGGER.error("URL编码异常", e);
                    }
                }
            });
            // 移除最后一个&
            if (url.charAt(url.length() - 1) == '&') {
                url.deleteCharAt(url.length() - 1);
            }
        }

        return url.toString();
    }
}
