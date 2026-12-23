package com.tl.bjts.swgl.dzba.service.ddoc;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.OSSObject;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * 阿里云处理器
 */
@Service
public class ALYunOssHandle {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    private  String endpointInner = null;
    private  String accessKeyId = null;
    private  String accessKeySecret = null;
    private  String bucketName = null;
    private  long signedUrlExp = 3600000; //生成的签名URL过期时间。毫秒数

    @Autowired
    AppProperties appProperties;


    /**
     * 初始化阿里云参数。
     * 相关参数存储在系统参数表中。
     */
    @PostConstruct
    public  void init() {
        endpointInner = appProperties.getAlossEndpoint();
        accessKeyId = appProperties.getAlossAccessKeyId();
        accessKeySecret = appProperties.getAlossAccessKeySecret();
        bucketName = appProperties.getAlossBucketName();
    }

    /**
     * 上传文件流到阿里云
     * @param key 文件Key
     * @param data 需上传的数据
     * @return 当前使用的bucketName
     */
    public  String putObject(String key, byte[] data, int offset, int len) {
        OSSClient client = null;
        String rtn = null;
        try {
            client = new OSSClient(endpointInner, accessKeyId, accessKeySecret);
            client.putObject(bucketName, key, new ByteArrayInputStream(data, offset, len));
            rtn = bucketName;
        } catch (OSSException oe) {
            LOGGER.error("OssClient PutObject OSSException:{}",oe);
        } catch (Exception e){
            LOGGER.error("OssClient Put Error:{}",e);
        }finally {
            if(client != null){
                client.shutdown();
            }
        }

        return rtn;
    }
    public  void putObject(String key, byte[] data) {
        putObject(key, data, 0, data.length);
    }

    /**
     * 上传文件流到阿里云
     * @param bucketName 阿里云的bucketName
     * @param key 文件Key
     */
    public  void deleteObject(String bucketName, String key) {
        OSSClient client = null;
        try {
            client = new OSSClient(endpointInner, accessKeyId, accessKeySecret);
            client.deleteObject(bucketName, key);
        } catch (OSSException oe) {
                LOGGER.error("OssClient DeleteObject OSSException:{}",oe.getMessage());
        } catch (Exception e){
            LOGGER.error("OssClient Delete Error:{}",e.toString());
        }finally {
            if(client != null){
                client.shutdown();
            }
        }
    }


    /**
     * 从阿里云oss获取文件字节流
     * @param bucketName  阿里云的bucketName
     * @param key  文件Key
     * @return
     */
    public  byte[] getYunData(String bucketName, String key){

        byte[] data = null;
        OSSClient client = null;
        OSSObject ossObject =null;
        try {
//            client = new OSSClientBuilder().build(endpointInner, accessKeyId, accessKeySecret);
            client = new OSSClient(endpointInner, accessKeyId, accessKeySecret);
            boolean found = client.doesObjectExist(bucketName, key);
            if(found){
                ossObject = client.getObject(bucketName, key);
                InputStream content = ossObject.getObjectContent();
                data = toByteArray(content);
                ossObject.close();
            }else{
                LOGGER.error("OssClient Getdata file no exists in oss:{}-{}",bucketName, key);
            }
        }catch (OSSException oe) {
            LOGGER.error("OssClient Getdata OSSException:{}",oe.getMessage());
        }catch (Exception e){
            data = null;
            LOGGER.error("OssClient Getdata Error:{}",e.toString());
        }finally {
            if(client != null){
                client.shutdown();
            }
        }
        return data;
    }

    // 根据完整的文件路径获取文件字节流


    /**
     * InputStream 转 byte数组
     * @param input
     * @return
     * @throws IOException
     */
    public  byte[] toByteArray(InputStream input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int n = 0;
        while (-1 != (n = input.read(buffer))) {
            output.write(buffer, 0, n);
        }
        return output.toByteArray();
    }

    /**
     * 根据完整的OSS文件URL直接获取文件字节流
     * <p>
     * 该方法通过HTTP请求直接从OSS URL下载文件，适用于公开读权限的文件。
     * 支持格式：https://{bucket}.oss-{region}.aliyuncs.com/{key}
     * 示例：https://ztfsexport.oss-cn-hangzhou.aliyuncs.com/Yun/202605/19/95314b31-dd64-4e95-8eae-48c2a6d6b0a2
     * </p>
     *
     * @param ossUrl OSS文件的完整访问URL
     * @return 文件字节流，如果文件不存在或发生错误则返回null
     */
    public byte[] getYunDataByFullUrl(String ossUrl) {
        if (ossUrl == null || ossUrl.trim().isEmpty()) {
            LOGGER.error("OssClient GetdataByUrl Error: ossUrl is null or empty");
            return null;
        }

        HttpURLConnection connection = null;
        try {
            URL url = new URL(ossUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(30000);
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                InputStream inputStream = connection.getInputStream();
                byte[] data = toByteArray(inputStream);
                inputStream.close();
                LOGGER.debug("OssClient GetdataByUrl Success: url={}, size={}", ossUrl, data.length);
                return data;
            } else {
                LOGGER.error("OssClient GetdataByUrl Error: HTTP response code={}, url={}", responseCode, ossUrl);
                return null;
            }
        } catch (IOException e) {
            LOGGER.error("OssClient GetdataByUrl IOException: {}", e.toString(), e);
            return null;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }


    /**
     * 根据完整的OSS文件URL获取文件字节流（使用OSS SDK）
     * <p>
     * 该方法从URL中解析出bucket和key，然后使用OSS SDK获取文件。
     * 适用于需要身份验证的私有文件访问。
     * 支持格式：https://{bucket}.oss-{region}.aliyuncs.com/{key}
     * 示例：https://ztfsexport.oss-cn-hangzhou.aliyuncs.com/Yun/202605/19/95314b31-dd64-4e95-8eae-48c2a6d6b0a2
     * </p>
     *
     * @param ossUrl OSS文件的完整访问URL
     * @return 文件字节流，如果文件不存在或发生错误则返回null
     */
    public byte[] getYunDataByFullUrlWithSDK(String ossUrl) {
        if (ossUrl == null || ossUrl.trim().isEmpty()) {
            LOGGER.error("OssClient GetdataByUrl Error: ossUrl is null or empty");
            return null;
        }

        OSSClient client = null;
        try {
            String urlWithoutProtocol = ossUrl;

            if (urlWithoutProtocol.startsWith("https://")) {
                urlWithoutProtocol = urlWithoutProtocol.substring(8);
            } else if (urlWithoutProtocol.startsWith("http://")) {
                urlWithoutProtocol = urlWithoutProtocol.substring(7);
            }

            int firstSlashIndex = urlWithoutProtocol.indexOf('/');
            if (firstSlashIndex == -1) {
                LOGGER.error("OssClient GetdataByUrl Error: invalid url format, no path found: {}", ossUrl);
                return null;
            }

            String domain = urlWithoutProtocol.substring(0, firstSlashIndex);
            String key = urlWithoutProtocol.substring(firstSlashIndex + 1);

            String targetBucketName;
            if (domain.contains(".oss-")) {
                targetBucketName = domain.substring(0, domain.indexOf(".oss-"));
            } else if (domain.contains(".")) {
                targetBucketName = domain.substring(0, domain.indexOf("."));
            } else {
                targetBucketName = domain;
            }

            if (key == null || key.trim().isEmpty()) {
                LOGGER.error("OssClient GetdataByUrl Error: key is empty in url: {}", ossUrl);
                return null;
            }

            LOGGER.debug("OssClient GetdataByUrl: bucket={}, key={}", targetBucketName, key);

            client = new OSSClient(endpointInner, accessKeyId, accessKeySecret);

            boolean found = client.doesObjectExist(targetBucketName, key);
            if (!found) {
                LOGGER.error("OssClient GetdataByUrl: file not exists in oss:{}-{}", targetBucketName, key);
                return null;
            }

            OSSObject ossObject = client.getObject(targetBucketName, key);
            InputStream content = ossObject.getObjectContent();
            byte[] data = toByteArray(content);
            ossObject.close();

            LOGGER.debug("OssClient GetdataByUrl Success: bucket={}, key={}, size={}", targetBucketName, key, data.length);
            return data;

        } catch (OSSException oe) {
            LOGGER.error("OssClient GetdataByUrl OSSException: {}", oe.getMessage());
            return null;
        } catch (Exception e) {
            LOGGER.error("OssClient GetdataByUrl Error: {}", e.toString(), e);
            return null;
        } finally {
            if (client != null) {
                client.shutdown();
            }
        }
    }

}
