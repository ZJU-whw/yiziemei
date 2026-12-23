package com.tl.bjts.swgl.dzba.service;


import com.tl.bjts.swgl.dzba.model.vo.file.inner.FileInfoVO;

/**
 * @author : likun
 * @description : 文件服务
 * @date : 2024/6/18 17:37
 */
public interface IInnerFileService {
    /**
     *  上传文件
     * @param nsrsbh 纳税人识别号
     * @param content 文件内容
     * @param transno 流水号
     * @return
     */
    FileInfoVO uploadFile(String nsrsbh, String content, String transno);

    /**
     *  删除文件
     * @param nsrsbh 纳税人识别号
     * @param content 文件内容
     * @param transno 流水号
     * @return
     */
    void deleteFile(String nsrsbh, String content, String transno);

    /**
     * 下载文件
     * @param nsrsbh 纳税人识别号
     * @param content 文件内容
     * @param transno 流水号
     * @return base64编码的字符串
     */
    String downloadFile(String nsrsbh, String content, String transno);

    /**
     *  变更文件
     * @param nsrsbh 纳税人识别号
     * @param content 文件内容
     * @param transno 流水号
     */
    void updateFile(String nsrsbh, String content, String transno);

    /**
     * 文件删除
     * @param nsrsbh 纳税人识别号
     * @param content 文件内容
     * @param transno 流水号
     */
    void deleteFileById(String nsrsbh, String content, String transno);
}
