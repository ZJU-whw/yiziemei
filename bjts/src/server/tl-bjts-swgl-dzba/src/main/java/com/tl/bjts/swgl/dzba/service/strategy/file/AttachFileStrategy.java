package com.tl.bjts.swgl.dzba.service.strategy.file;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.FileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfoKz;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.service.impl.FileServiceImpl;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.common.utils.SpringContextUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * @描述: 附件类型策略类(包含资格申请)
 * @作者: likun
 * @时间: 2021/3/25 22:34
 */
public class AttachFileStrategy implements IFileStrategy {
    private static AttachFileStrategy attachFileStrategy;

    private FileMapper fileMapper;
    private AppProperties appProperties;
    private FileServiceImpl fileService;

    public static synchronized IFileStrategy instance() {
        if (attachFileStrategy == null) {
            attachFileStrategy = new AttachFileStrategy();
        }
        return attachFileStrategy;
    }

    public  void init(){
        this.fileMapper = SpringContextUtil.getBean(FileMapper.class);
        this.appProperties = SpringContextUtil.getBean(AppProperties.class);
        this.fileService = SpringContextUtil.getBean(FileServiceImpl.class);
    }

    /**
     * 根据bizKey查找 doc_fileinfo_kz表是否存在数据，
     * //存在，获取rootpath,filepath,从本地磁盘查找文件，
     * //      如果有，然后判断文件是否最新，
     *                 是最新，直接返回
     *                不是最新，则从0ss获取数据，写入本地磁盘，更新doc_fileinfo_kz表
     * //      如果没有，从0ss获取数据，写入本地磁盘，更新doc_fileinfo_kz表
     * // 不存在，从oss获取文件，写入本地磁盘，插入doc_fileinfo_kz表
     *
     * @param fileInfo DocFileInfo
     * @return
     */
    @Transactional
    public FileViewPdfVO viewPdf(DocFileInfo fileInfo) {
        FileViewPdfVO fileViewPdfVO = new FileViewPdfVO();
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        //根据id查询文件扩展表
        DocFileInfoKz docFileInfoKz = fileMapper.getDocFileInfoKzById(fileInfo.getFileId(), dbUserBjts);
        //新增文件扩展表标志，默认新增
        boolean insertKzbFlag = true;
        //是否从oss获取文件标志，默认是
        boolean getOssFlag = true;

        //扩展表存在时判断本地文件是否存在
        if (docFileInfoKz != null) {
            String filePath = docFileInfoKz.getFilePath();
            String realFilePath = appProperties.getAttach() + filePath;
            //校验文件是否存在
            boolean fileExist = CommonService.checkFile(realFilePath);
            //存在时，判断文件是否最新（根据doc_fileinfo表的uptime和doc_fileinfo_kz表的uptime做比较）
            if (fileExist) {
                if(fileInfo.getUptime().before(docFileInfoKz.getUptime()) ){
                    getOssFlag = false;
                }
            }
            insertKzbFlag = false;
        }

        //新增
        if (insertKzbFlag) {
            docFileInfoKz = new DocFileInfoKz();
            docFileInfoKz.setId(fileInfo.getFileId());
            docFileInfoKz.setDownloadNum(1);
        } else {
            docFileInfoKz.setDownloadNum(docFileInfoKz.getDownloadNum() != null ? docFileInfoKz.getDownloadNum() + 1 : 1);
        }
        docFileInfoKz.setRootPath(TlConstUtil.ROOTPATH_ALIAS);
        docFileInfoKz.setClbz(TlConstUtil.FILE_CLBZ_DOWNLOAD_COMPLETE);

        //文件从oss下载并写入本地磁盘
        if(getOssFlag){
            Map fileMap = fileService.saveFileLocalDisk(fileInfo.getRootPath(), fileInfo.getFilePath(), appProperties.getAttach(),docFileInfoKz.getFilePath());
            if (fileMap == null) {
                throw new BusinessException(ResultCode.FILE_WRITE2DISK_ERROR);
            }
            docFileInfoKz.setFilePath((String) fileMap.get("filePath"));
            docFileInfoKz.setFileHash((String) fileMap.get("fileHash"));
        }

        //新增或更新行数
        int rows = 0;
        docFileInfoKz.setDbUserBjts(dbUserBjts);
        //新增
        if (insertKzbFlag) {
            rows = fileMapper.insertDocFileInfoKz(docFileInfoKz);
        }else{ //更新
            rows = fileMapper.updateDocFileInfoKz(docFileInfoKz);
        }
        if(rows == 0 ){
            throw new BusinessException(ResultCode.FILE_WRITE2TABLE_ERROR);
        }
        BeanUtils.copyProperties(fileInfo, fileViewPdfVO);
        fileViewPdfVO.setFileName(fileInfo.getTitle());
        fileViewPdfVO.setFileUrl(appProperties.getRootUrlPath() + docFileInfoKz.getFilePath());

        /**
         * 从本地读取文件流，然后进行base64编码
         *
         * 前端如果使用fileUrl的方式，对于有多台服务器，获取url接口负载到A服务器处理，在A生成本地文件，使用fileUrl获取文件信息，负载到服务器B处理，由于服务器B没有本地文件，所以会报错
         * 这里采用直接返回文件流的方式
         */

        //本地文件名
        String localFilePath = appProperties.getAttach() + docFileInfoKz.getFilePath();
        boolean fileExist = CommonService.checkFile(localFilePath);
        if(!fileExist){
            throw new BusinessException(ResultCode.FILE_NOT_EXIST);
        }
        //获取文件流
        byte[] bytes = CommonService.getFile(localFilePath);
        if(bytes == null || bytes.length == 0){
            throw new BusinessException(ResultCode.FILE_READFROMDISK_ERROR);
        }
        //base64编码
        fileViewPdfVO.setFileStream(TlUtils.base64Encode(bytes));
        return fileViewPdfVO;
    }
}