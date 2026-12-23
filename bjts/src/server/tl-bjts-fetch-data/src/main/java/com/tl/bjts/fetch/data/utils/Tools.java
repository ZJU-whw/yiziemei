package com.tl.bjts.fetch.data.utils;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;


import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tl.bjts.fetch.data.exception.ResultException;
import javautil.ThrowableUtils;
import oracle.sql.BLOB;
import oracle.sql.CLOB;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Tools {

	private static Logger logger = LoggerFactory.getLogger(Tools.class);

	/**
	 * 取HttpServletRequest的contextPath。如果contextPath以“/”结尾，则去掉最后的“/”。
	 *
	 * @param req
	 *            HttpServletRequest
	 * @return HttpServletRequest的contextPath。
	 */
	public static String getContextPath(HttpServletRequest req) {
		String contextPath = req.getContextPath();
		// 如果contextPath以"/"结尾，则去除结尾的"/"
		if (contextPath.endsWith("/")) {
			contextPath = contextPath.substring(0, contextPath.length() - 1);
		}

		return contextPath;
	}

	/**
	 * 取字符串形式的当前日期
	 *
	 * @param patterm
	 *            日期模板
	 * @return 字符串形式的当前日期
	 */
	public static String getTodayStr(String patterm) {
		return org.apache.commons.lang3.time.DateFormatUtils.format(
				new java.util.Date(), patterm);
	}

	/**
	 * 将字节数组写到response中
	 *
	 * @param res
	 *            HttpServletResponse
	 * @param data
	 *            需要写的数据
	 * @throws IOException
	 */
	public static void writeByteDataToResponse(HttpServletResponse res,
											   byte[] data) throws IOException {
		// 输出
		ServletOutputStream out = null;
		try {
			res.setHeader("Content-Length", String.valueOf(data.length));
			out = res.getOutputStream();
			out.write(data);
			out.flush();
		} finally {
			if (out != null)
				out.close();
		}
	}

	/**
	 * 将json格式的String数据写到response中
	 *
	 * @param res
	 *            HttpServletResponse
	 * @param data
	 *            需要写的数据
	 * @throws IOException
	 */
	public static void writeStringJsonToResponse(HttpServletResponse res,
												 String data) throws IOException {
		// 输出
		PrintWriter pw = null;
		try {
			res.setContentType("application/json; charset=utf-8");

			pw = res.getWriter();

			pw.write(data);
			pw.flush();
		} finally {
			if (pw != null)
				pw.close();
		}
	}



	/**
	 * 生成异常的JSONObject返回数据
	 *
	 * @param t
	 *            异常对象
	 * @return 生成的JSONObject对象。包含retcode、retmsg。
	 *         当异常类型是ResultException或异常是由ResultException引发时
	 *         ，根据ResultException的内容生成retcode、retmsg。
	 *         其他异常retcode=900，retmsg="服务端出现异常错误！\r\n[" +
	 *         ThrowableUtils.formatMsg(t) + "]"
	 */
	public static JSONObject genExceptionRet(Throwable t) {
		Throwable causeT = t.getCause();
		while (causeT != null) {
			t = causeT;
			causeT = t.getCause();
		}

		JSONObject ret = new JSONObject();
		try {
			if (t instanceof ResultException) {
				ResultException e = (ResultException) t;
				ret.put("retCode", e.getCode());
				ret.put("retMessage", e.getMessage());
			} else {
				logger.error("服务端异常", t);
				ret.put("retCode", "900");
				ret.put("retMessage", "服务端出现异常错误！\r\n["
						+ ThrowableUtils.formatTheMsg(t) + "]");
			}
		} catch (JSONException je) {
			logger.error("处理JSON失败", je);
		}

		return ret;
	}

	/**
	 * 将jsonobject对象转化为String值的Map对象。空串转换为null
	 *
	 * @return 转化后的Map对象。注意返回值类型设置为Map<String,
	 *         Object>，主要是为了后续使用方便，实际上value只可能是String。
	 * @throws JSONException
	 */
	public static Map<String, Object> jsonToStringMap(JSONObject jo)
			throws JSONException {
		Iterator keys = jo.keys();
		Map<String, Object> result = new HashMap();
		while (keys.hasNext()) {
			String key = (String) keys.next();
			String value = jo.getString(key);
			if (StringUtils.isBlank(value)) {
				value = null;
			}

			result.put(key, value);
		}

		return result;
	}


	/**
	 * 数组转换成十六进制字符串
	 *
	 * @param
	 * @return HexString
	 */
	public static final String bytesToHexString(byte[] bArray) {
		StringBuffer sb = new StringBuffer(bArray.length);
		String sTemp;
		for (int i = 0; i < bArray.length; i++) {
			sTemp = Integer.toHexString(0xFF & bArray[i]);
			if (sTemp.length() < 2)
				sb.append(0);
			sb.append(sTemp.toUpperCase());
		}
		return sb.toString();
	}

	/**
	 * http://blog.csdn.net/yulei_qq/article/details/45078167
	 *
	 * @param text
	 *            目标字符串
	 * @param length
	 *            截取长度
	 * @param encode
	 *            采用的编码方式
	 *            中文转换为byte字节，随着编码的不同，转换的字节长度也会不通，如编码为UTF-8，一个中文字符串转换为byte占三个字节.
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public static String substringBcode(String text, int length, String encode)
			throws UnsupportedEncodingException {
		if (text == null) {
			return null;
		}
		StringBuilder sb = new StringBuilder();
		int currentLength = 0;
		for (char c : text.toCharArray()) {
			currentLength += String.valueOf(c).getBytes(encode).length;
			if (currentLength <= length) {
				sb.append(c);
			} else {
				break;
			}
		}
		return sb.toString();
	}

	public static String substringByte(String text, int length)  {
		if (text == null) {
			return null;
		}
		try {
			text = new String(text.getBytes(), "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			logger.error("substringByte:"+text+"----"+e.getMessage());
			e.printStackTrace();
		}
		StringBuilder sb = new StringBuilder();
		int currentLength = 0;
		for (char c : text.toCharArray()) {
			currentLength += String.valueOf(c).getBytes().length;
			if (currentLength <= length) {
				sb.append(c);
			} else {
				break;
			}
		}
		return sb.toString();
	}

	/**
	 * 获取中文或英文字节长度
	 * @param text
	 * @return
	 */
	public static int getLength(String text)  {
		if (text == null) {
			return 0;
		}
		try {
			text = new String(text.getBytes(), "GBK");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			logger.error("getLength:"+text+"----"+e.getMessage());
			e.printStackTrace();
		}
		int currentLength = 0;
		for (char c : text.toCharArray()) {
			currentLength += String.valueOf(c).getBytes().length;
		}
		return currentLength;
	}

	/**
	 * 读取客户端传入的JSON数据
	 * @param req HttpServletRequest
	 * @return 通过客户端数据生成的JSONObject
	 * @throws java.io.IOException
	 * @throws org.json.JSONException
	 */
	public static org.json.JSONObject readJsonData(HttpServletRequest req) throws IOException, JSONException {
		ServletInputStream sis = req.getInputStream();
		try {
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			int readLen;
			byte[] buf = new byte[10000]; //每次读取10K不到点字节
			while((readLen = sis.read(buf)) > 0) {
				bos.write(buf, 0, readLen);
			}
			String jsonStr = new String(bos.toByteArray(), "utf-8");
			org.json.JSONObject reqData;
			if(jsonStr != null && jsonStr.length() > 0) {
				reqData = new org.json.JSONObject(jsonStr);
			}
			else {
				reqData = new org.json.JSONObject();
			}
			return reqData;
		}
		finally {
			sis.close();
		}
	}

	/**
	 * 将blob转化为byte[],可以转化二进制流的
	 *
	 * @param blob
	 * @return
	 */
	public static byte[] blobToBytes(BLOB blob) {
		InputStream is = null;
		byte[] b = null;
		try {
			is = blob.getBinaryStream();
			b = new byte[(int) blob.length()];
			is.read(b);
			return b;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				is.close();
				is = null;
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return b;
	}

	// 将字CLOB转成STRING类型
	public static String ClobToString(CLOB clob) {
		StringBuffer sb = new StringBuffer();
		Reader is = null ;
		try {
			is = clob.getCharacterStream();
			BufferedReader br = new BufferedReader(is);
			String s;
			try {
				s = br.readLine();
				while (s != null) {// 执行循环将字符串全部取出付值给StringBuffer由StringBuffer转成STRING
					sb.append(s);
					s = br.readLine();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				is.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return sb.toString();
	}

	/**
	 * 获取32位uuid
	 * @return
	 */
	public static String get32UUID(){
		String uuid = UUID.randomUUID().toString().trim().replaceAll("-", "");
		return uuid;
	}

	/**
	 * 对字符串进行SHA-1加密算法
	 *
	 * @param data
	 *            需要加密的字符串
	 * @return 加密后的哈希散列字符串
	 * @throws NoSuchAlgorithmException
	 */
	public static String sha1(String data) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("SHA1");
		md.update(data.getBytes());
		StringBuffer buf = new StringBuffer();
		byte[] bits = md.digest();
		for (int i = 0; i < bits.length; i++) {
			int a = bits[i];
			if (a < 0)
				a += 256;
			if (a < 16)
				buf.append("0");
			buf.append(Integer.toHexString(a));
		}
		return buf.toString();
	}

	/**
	 * 判断数组中是包含某个元素
	 * @param arr 数组
	 * @param targetValue  元素
	 * @return
	 */
	public static boolean judgeArrContainElement(String[] arr,String targetValue){
		for(String s:arr){
			if(s.equals(targetValue))
				return true;
		}
		return false;
	}
}
