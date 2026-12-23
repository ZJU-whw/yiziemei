package com.tl.bjts.swgl.dzba.utils;

import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.*;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;

/**
 * Http请求服务公用类
 * @author likun  2017-05-11
 */
public class HttpClientUtilsV2 {
	private static final Logger logger = LoggerFactory.getLogger(HttpClientUtils.class);

	/**
	 * post请求服务
	 * 注意根据响应头标识X-Cipher及值，判断是否对响应数据进行解密
	 * @param url  请求url
	 * @param json  请求json
	 * @param headers  请求headers
	 * @return  json结果
	 */
	public static String doPost(String url, String json, Map<String, Object> headers) throws Exception {
		CloseableHttpClient client = HttpClients.createDefault();
		HttpPost post = new HttpPost(url);
		// 响应结果
		String result = null;
		try {
			/**
			 *  设置超时时间（毫秒）
			 *  setConnectTimeout：连接超时时间
			 *  setConnectionRequestTimeout：连接池获取连接的timeout
			 *  setSocketTimeout:请求获取数据的超时时间
			 */
			RequestConfig requestConfig = RequestConfig.custom()
					.setConnectTimeout(10*1000)
					.setConnectionRequestTimeout(10*1000)
					.setSocketTimeout(10*1000).build();
			post.setConfig(requestConfig);

			Map<String,Object> currentHeader = new HashMap<>();
			if(headers != null && headers.size() > 0){
				currentHeader.putAll(headers);
			}
			//new StringEntity(String  str) 使用默认的编码iso-8859-1
			StringEntity s = new StringEntity(json,"UTF-8");//转成UTF-8
			s.setContentEncoding("UTF-8");
			s.setContentType("application/json");// 发送json数据需要设置contentType
			post.setEntity(s);
			currentHeader.put(TlConstUtil.HTTP_HRADER_USERAGENT_NAME,TlConstUtil.HTTP_HRADER_USERAGENT_VALUE);
			if (currentHeader != null) {
				for (Iterator localIterator = currentHeader.entrySet().iterator(); localIterator.hasNext(); ) { Map.Entry entry = (Map.Entry)localIterator.next();
					post.setHeader((String)entry.getKey(), (String)entry.getValue());
				}
			}
			logger.info("url:{}-request-headers:{}",url, GsonUtils.getDefaultGson().toJson(currentHeader));
			logger.info("url:{}-request-json:{}",url, json);
			HttpResponse res = client.execute(post);

			int statusCode = res.getStatusLine().getStatusCode();
		    if (statusCode == HttpStatus.SC_OK) {
				HttpEntity entity = res.getEntity();
				String charset = "UTF-8";
				if (entity != null) {
					charset = getContentCharSet(entity);
				}
				result = EntityUtils.toString(res.getEntity(), charset);
				logger.info("url:{}-response-statusCode:{}-entity:{}",url,res.getStatusLine().getStatusCode(),result);
			 } else {
				logger.info("url:{}-response-statusCode:{}",url,statusCode);
			}
		}  catch (Exception e) {
			throw e;
		}
		return result;
	}

	public static String getContentCharSet(final HttpEntity entity)
			throws Exception {
		if (entity == null) {
			throw new IllegalArgumentException("HTTP entity may not be null");
		}
		String charset = null;
		if (entity.getContentType() != null) {
			HeaderElement[] values = entity.getContentType().getElements();
			if (values.length > 0) {
				NameValuePair param = values[0].getParameterByName("charset" );
				if (param != null) {
					charset = param.getValue();
				}
			}
		}
		if(StringUtils.isEmpty(charset)){
			charset = "UTF-8";
		}
		return charset;
	}

	/**
	 * 向指定URL发送GET方法的请求
	 *
	 * @param url
	 *            发送请求的URL
	 * @param param
	 *            请求参数，请求参数应该是 name1=value1&name2=value2 的形式。
	 * @return URL 所代表远程资源的响应结果
	 */
	public static String doGet(String url, String param) {
		String result = "";
		BufferedReader in = null;
		try {
			String urlNameString = url + "?" + param;
			URL realUrl = new URL(urlNameString);
			// 打开和URL之间的连接
			URLConnection connection = realUrl.openConnection();
			// 设置通用的请求属性
			connection.setRequestProperty("accept", "*/*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("user-agent",
					"Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
			// 建立实际的连接
			connection.connect();
			// 获取所有响应头字段
			Map<String, List<String>> map = connection.getHeaderFields();
			// 遍历所有的响应头字段
           /*for (String key : map.keySet()) {
                System.out.println(key + "--->" + map.get(key));
            }*/
			// 定义 BufferedReader输入流来读取URL的响应
			in = new BufferedReader(new InputStreamReader( connection.getInputStream()));
			String line;
			while ((line = in.readLine()) != null) {
				result += line;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// 使用finally块来关闭输入流
		finally {
			try {
				if (in != null) {
					in.close();
				}
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return result;
	}

}
