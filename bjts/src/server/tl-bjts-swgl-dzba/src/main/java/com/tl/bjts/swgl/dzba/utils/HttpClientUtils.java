package com.tl.bjts.swgl.dzba.utils;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.springframework.util.CollectionUtils;
/**
 * Http请求服务公用类
 * @author likun  2017-05-11
 */
public class HttpClientUtils {

	public HttpClientUtils() {
	}

	public static String post(String url, String jsonstr) throws Exception {
		return post(url, jsonstr, (List)null);
	}

	public static String get(String url, List<Header> headers) throws Exception {
		String result = null;
		CloseableHttpClient httpClient = null;
		try {
			httpClient = HttpClients.createDefault();
			HttpGet httpGet = new HttpGet(url);
			RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(60000)
					.setSocketTimeout(60000).setConnectTimeout(60000).build();
			httpGet.setConfig(requestConfig);
			httpGet.addHeader("Content-Type", "application/json");
			if(!CollectionUtils.isEmpty(headers)) {
				Iterator var5 = headers.iterator();

				while(var5.hasNext()) {
					Header h = (Header)var5.next();
					httpGet.addHeader(h);
				}
			}

			HttpResponse httpResponse = httpClient.execute(httpGet);
			int statusCode = httpResponse.getStatusLine().getStatusCode();
			if(statusCode != 200) {
				throw new Exception("Https Post Error:" + statusCode);
			}

			HttpEntity resEntity = httpResponse.getEntity();
			result = EntityUtils.toString(resEntity);
		} catch (ConnectTimeoutException ex) {
			throw new Exception("Https Post Error:Connect Timeout");
		} catch (Exception ex) {
			throw new Exception("Https Post Error:" + ex.getMessage());
		} catch (Throwable var14) {
			throw new Exception("Https Post Error:" + var14.toString());
		} finally {
			if(httpClient != null) {
				httpClient.close();
			}
		}

		return result;
	}

	public static String get(String url) throws Exception {
		return get(url, (List)null);
	}

	public static String post(String url, String jsonstr, List<Header> headers) throws Exception {
		String result = null;
		CloseableHttpClient httpClient = null;

		try {
			httpClient = HttpClients.createDefault();
			HttpPost httpPost = new HttpPost(url);
			RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(60000)
					.setSocketTimeout(60000).setConnectTimeout(60000).build();
			httpPost.setConfig(requestConfig);
			httpPost.addHeader("Content-Type", "application/json");
			StringEntity se = new StringEntity(jsonstr, Charset.forName("UTF-8"));
			se.setContentEncoding("UTF-8");
			se.setContentType("application/json");
			httpPost.setEntity(se);
			if(!CollectionUtils.isEmpty(headers)) {
				Iterator var7 = headers.iterator();

				while(var7.hasNext()) {
					Header h = (Header)var7.next();
					httpPost.addHeader(h);
				}
			}

			HttpResponse httpResponse = httpClient.execute(httpPost);
			int statusCode = httpResponse.getStatusLine().getStatusCode();
			if(statusCode != 200) {
				throw new Exception("Https Post Error:" + statusCode);
			}

			HttpEntity resEntity = httpResponse.getEntity();
			result = EntityUtils.toString(resEntity);
		}catch (ConnectTimeoutException ex) {
			throw new Exception("Https Post Error:Connect Timeout");
		} catch (Exception ex) {
			throw new Exception("Https Post Error:" + ex.getMessage());
		} catch (Throwable var14) {
			throw new Exception("Https Post Error:" + var14.toString());
		} finally {
			if(httpClient != null) {
				httpClient.close();
			}
		}
		return result;
	}

	public static String form(String url, Map<String, String> forms, List<Header> headers) throws Exception {
		String result = null;
		CloseableHttpClient httpClient = null;
		try {
			httpClient = HttpClients.createDefault();
			HttpPost httpPost = new HttpPost(url);
			RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(60000)
					.setSocketTimeout(60000).setConnectTimeout(60000).build();
			httpPost.setConfig(requestConfig);
			if(!CollectionUtils.isEmpty(headers)) {
				Iterator var6 = headers.iterator();

				while(var6.hasNext()) {
					Header h = (Header)var6.next();
					httpPost.addHeader(h);
				}
			}

			List<NameValuePair> formparams = new ArrayList();
			Iterator var17 = forms.keySet().iterator();

			while(var17.hasNext()) {
				String key = (String)var17.next();
				formparams.add(new BasicNameValuePair(key, (String)forms.get(key)));
			}

			HttpEntity reqEntity = new UrlEncodedFormEntity(formparams, "utf-8");
			httpPost.setEntity(reqEntity);
			HttpResponse httpResponse = httpClient.execute(httpPost);
			int statusCode = httpResponse.getStatusLine().getStatusCode();
			if(statusCode != 200) {
				throw new Exception("Https Post Error:" + statusCode);
			}

			HttpEntity resEntity = httpResponse.getEntity();
			result = EntityUtils.toString(resEntity);
		} catch (ConnectTimeoutException ex) {
			throw new Exception("Https Post Error:Connect Timeout");
		} catch (Exception ex) {
			throw new Exception("Https Post Error:" + ex.getMessage());
		} catch (Throwable var14) {
			throw new Exception("Https Post Error:" + var14.toString());
		} finally {
			if(httpClient != null) {
				httpClient.close();
			}
		}
		return result;
	}

}
