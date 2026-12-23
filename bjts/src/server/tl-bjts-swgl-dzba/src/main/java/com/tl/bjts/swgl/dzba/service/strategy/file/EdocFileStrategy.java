package com.tl.bjts.swgl.dzba.service.strategy.file;

import com.tl.bjts.swgl.dzba.biz.thread.TaskInterchangeExecutor;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.profile.CatalogFileProfileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.CatalogFileProfile;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.service.impl.FileServiceImpl;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

/**
 * @描述: 单证备案策略类
 * @作者: likun
 * @时间: 2021/3/25 22:33
 */
public class EdocFileStrategy implements IFileStrategy{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private static EdocFileStrategy edocFileStrategy;

    private AppProperties appProperties;
    private FileServiceImpl fileService;
    private CatalogFileProfileMapper fileProfileMapper;

    public static synchronized IFileStrategy instance(){
        if (edocFileStrategy == null){
            edocFileStrategy = new EdocFileStrategy();
        }
        return edocFileStrategy;
    }

    public  void init(){
        this.appProperties = SpringContextUtil.getBean(AppProperties.class);
        this.fileService = SpringContextUtil.getBean(FileServiceImpl.class);
        this.fileProfileMapper = SpringContextUtil.getBean(CatalogFileProfileMapper.class);
    }

    //根据bizKey 查找tl_admin.edoc_file_info表是否存在数据
    //存在，获取edoc_path,edoc_local_path,从本地磁盘查找文件，
    //      如果有，判断文件是否为最新
    //           如果是，直接返回fileUrl
    //           如果不是，从0ss获取数据，写入本地磁盘，更新edoc_file_info表
    //      如果没有，从0ss获取数据，写入本地磁盘，更新edoc_file_info表
    // 不存在 直接报不存在文件
    public FileViewPdfVO viewPdf(DocFileInfo fileInfo) {
        FileViewPdfVO fileViewPdfVO = new FileViewPdfVO();
        //根据edocId查询单证文件表数据
        CatalogFileProfile fileProfileReq = new CatalogFileProfile();
         fileProfileReq.setEdocId(BigDecimal.valueOf(fileInfo.getBusiKey()));
        CatalogFileProfile fileProfile = fileProfileMapper.selectByPrimaryKey(fileProfileReq);
        //是否从oss获取文件标志，默认是
        boolean getOssFlag = true;

        //判断单证文件表是否存在
        if (fileProfile != null) {
            String filePath = fileProfile.getEdocLocalPath();
            String realFilePath = appProperties.getAttach() + filePath;
            //校验文件是否存在
            boolean fileExist = CommonService.checkFile(realFilePath);
            //存在时，判断文件是否最新（根据doc_fileinfo表的uptime和edoc_file_info表的uptime做比较）
            if (fileExist) {
                // 最近一次上传文件时间
                Date uploadLatestTime = fileInfo.getUptime();
                // 最近一次接受文件时间
                Date receiveLatestTime = fileProfile.getUptime();
//                logger.info("查看文档-{}文件已经存在,判断是否最新,uploadLatestTime={},receiveLatestTime={}",fileInfo.getFileId(),uploadLatestTime,receiveLatestTime);
                if (uploadLatestTime != null && receiveLatestTime != null){
                    if(uploadLatestTime.before(receiveLatestTime) ){
//                        logger.info("查看文档-{}文件已经存在而且是最新,不需要从oss获取。",fileInfo.getFileId());
                        getOssFlag = false;
                    }
                }
            }
        }else {
            throw new BusinessException(ResultCode.FILE_NOT_EXIST);
        }

        //文件从oss下载并写入本地磁盘
        if(getOssFlag){
            Map fileMap = fileService.saveFileLocalDisk(fileInfo.getRootPath(), fileInfo.getFilePath(), appProperties.getAttach(), StringUtils.isNotBlank(fileProfile.getEdocLocalPath()) ? fileProfile.getEdocLocalPath() : null);
            if (fileMap == null) {
                throw new BusinessException(ResultCode.FILE_WRITE2DISK_ERROR);
            }
            fileProfile.setEdocLocalPath((String) fileMap.get("filePath"));
            fileProfile.setMd5((String) fileMap.get("fileHash"));
            //以客户端传递过来的文件大小为准
//            fileProfile.setEdocSize(String.valueOf(fileInfo.getFileSize()));
            fileProfile.setEdocPath(TlConstUtil.ROOTPATH_ALIAS);
            fileProfile.setUptime(CommonService.getCurrentTime());
        }
        //引用次数
        fileProfile.setUseNumber(BigDecimal.valueOf(fileProfile.getUseNumber() != null ? (fileProfile.getUseNumber()).longValue() + 1L : 1L));

        //更新行数
        int rows = fileProfileMapper.updateByPrimaryKeySelective(fileProfile);
        if(rows == 0 ){
            throw new BusinessException(ResultCode.FILE_WRITE2TABLE_ERROR);
        }
        BeanUtils.copyProperties(fileInfo, fileViewPdfVO);
        fileViewPdfVO.setFileName(fileInfo.getTitle());
        fileViewPdfVO.setFileUrl(appProperties.getRootUrlPath() + fileProfile.getEdocLocalPath());
        return fileViewPdfVO;
    }
}
