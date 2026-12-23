package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.FileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.CatalogFileProfileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.InspectStoreProfileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.CatalogFileProfile;
import com.tl.bjts.swgl.dzba.model.domain.InspectStoreProfile;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfoKz;
import com.tl.bjts.swgl.dzba.model.dto.file.FileDownloadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileRemarKSaveDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.service.IFileService;
import com.tl.bjts.swgl.dzba.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.dzba.service.strategy.file.FileStrategyContext;
import com.tl.bjts.swgl.dzba.utils.FileUtils;
import com.tl.bjts.swgl.dzba.utils.SnippetUtils;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * @描述: 文件服务实现类
 * @作者: likun
 * @时间: 2021/3/25 18:50
 */
@Service
public class FileServiceImpl implements IFileService{
    private  final Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);
    @Autowired
    FileMapper fileMapper;
    @Autowired
    ALYunOssHandle aLYunOssHandle;
    @Autowired
    CatalogFileProfileMapper fileProfileMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    InspectStoreProfileMapper storeProfileMapper;

    /**
     * 查看PDF文件
     *
     * 根据业务类型和业务主键获取文件信息，并支持两种文件查看模式：
     * 1. OSS模式：直接返回OSS下载路径，适合多负载均衡场景，但会增加OSS访问压力
     * 2. 本地模式：通过策略模式从本地服务器获取文件，减少OSS访问，但可能存在负载分发问题
     *
     * @param dto 文件查看请求参数对象，包含：
     *            - bizType: 业务类型，用于区分不同业务场景的文件
     *            - bizKey: 业务主键，用于定位具体业务的文件记录
     *            - setFileStreamFlag: 是否设置文件流标识，为true时返回Base64编码的文件流
     * @return FileViewPdfVO 文件查看响应对象，包含文件URL、文件名及可选的文件流(Base64编码)
     * @throws BusinessException 当文件不存在时抛出文件不存在异常
     */
    @Override
    public FileViewPdfVO viewPdf(FileViewPdfDTO dto) {
        //业务类型
        String bizType = dto.getBizType();
        //业务主键
        Long bizKey = dto.getBizKey();
        if (StringUtils.isBlank(bizType) || bizKey == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        //根据bizType和bizKey获取文件信息
        DocFileInfo docFileInfo = fileMapper.getDocFileInfoByBiz(bizType, bizKey, dbUserBjts);
        if (docFileInfo == null) {
            logger.warn("[bizType: {}, bizKey: {}] 文件不存在", bizType, bizKey);
            throw new BusinessException(ResultCode.FILE_NOT_EXIST);
        }

        String filePath = docFileInfo.getFilePath();
        if (StringUtils.isBlank(filePath)) {
            logger.error("[bizType: {}, bizKey: {}] 文件路径为空", bizType, bizKey);
            throw new BusinessException(ResultCode.FILE_PATH_INVALID);
        }

        /**
         * 查看文件的模式
         *  当采用从oss获取的时候，返回的url为oss的下载路径,
         *      优点:解决多台负载访问fileUrl，缺点：每次访问都要从oss获取，增加访问oss的压力
         *  当采用从local获取的时候。首先从oss下载到本地，然后从本地获取文件，
         *     优点：减少oss的访问，缺点：多台负载时，访问fileUrl，可能负载到本地没有文件的服务器，造成获取不到服务
         */
        if (TlConsUtilV2.FILE_VIEW_OSS.equals(appProperties.getFileViewMode())){ // 从oss直接获取
            FileViewPdfVO vo = new  FileViewPdfVO();
            BeanUtils.copyProperties(docFileInfo,vo);
            vo.setFileName(docFileInfo.getTitle());
            vo.setFileUrl(appProperties.getFileViewOssUrl() + docFileInfo.getFilePath());

            /**
             * 设置文件流（base64编码）
             */
            if (dto.getSetFileStreamFlag()) {
                try {
                    byte[] bytes = aLYunOssHandle.getYunData(docFileInfo.getRootPath(), docFileInfo.getFilePath());
                    if (bytes == null || bytes.length == 0) {
                        throw new BusinessException(ResultCode.FILE_NOT_EXIST);
                    }
                    vo.setFileStream(SnippetUtils.base64Encode(bytes));
                }  catch (BusinessException e) {
                    throw e;
                } catch (Exception e) {
                    logger.error("[bizType: {}, bizKey: {}] 获取文件流异常", bizType, bizKey, e);
                    throw new BusinessException(ResultCode.FILE_STREAM_GET_FAILED, "获取文件流失败: " + e.getMessage());
                }
            }
            return vo;
        } else { // 从oss获取文件后，存入本地服务器，然后从本地获取
            //采用策略模式,获取返回对象
            FileViewPdfVO vo  = FileStrategyContext.getStrategy(bizType).viewPdf(docFileInfo);
            return vo;
        }
    }

    @Override
    public void fileRemarkSave(FileRemarKSaveDTO dto) {
        List<FileRemarKSaveDTO.DocInfo> docInfos =  dto.getDocInfo();
        docInfos.stream().forEach(item ->{
            // 备注意见是否更改标志
            String changeFlag = item.getChangeFlag();
            if (StringUtils.isBlank(changeFlag)){
                changeFlag = TlConstUtil.WHETHER_YES;
            }
            // 如果没有更改，则退出当前循环
            if (TlConstUtil.WHETHER_NO.equals(changeFlag)){
                return;
            }
            CatalogFileProfile profileReq = new CatalogFileProfile();
            profileReq.setEdocId(BigDecimal.valueOf(item.getDocid()));
            CatalogFileProfile profileRes = fileProfileMapper.selectByPrimaryKey(profileReq);
            if(profileRes == null){
                return;
            }
            //录入的核查备注意见(来源于单证助手)
            String remarkDzzs = item.getRemark();

            profileReq.setRemark(SnippetUtils.cutStringByU8(remarkDzzs,TlConstUtil.MAX_LENGTH_255));
            fileMapper.updateCatalogFileRemark(profileReq);
        });
    }

    @Override
    public void fileClear() {
        logger.info("定时清除上传的文件(存储在本地)服务开始");
        try {
            //获取待清理日期
            Date clearDirectDay = DateUtils.addDays(CommonService.getCurrentTime(),appProperties.getClearFileDaysBefore());
            //获取指定的日期路径(相对)
            String directDayPath = DateFormatUtils.format(clearDirectDay, "yyyyMM/dd/");
            //本地指定的文件路径
            String directFilePath = appProperties.getAttach() + directDayPath;
            boolean fileExist = CommonService.checkFile(directFilePath);
            if(!fileExist){
                logger.info("定时清除上传的文件(存储在本地)服务-路径={}-没有需要清理的文件",directFilePath);
                return;
            }
            File file = new File(directFilePath);
            File[] subFileList = file.listFiles();
            if(subFileList.length == 0){
                logger.info("定时清除上传的文件(存储在本地)服务-路径={}-没有需要清理的文件列表",directFilePath);
                return;
            }
            logger.info("定时清除上传的文件(存储在本地)服务-路径={}-共需要清理{}笔的文件",directFilePath,subFileList.length);
            for (int i = 0; i < subFileList.length; i++) {
                File singleFile = subFileList[i];
                if (singleFile.isFile()) {
                    if(singleFile.delete()){
                        logger.info("{}、清理掉文件路径={}下的文件={}-成功",i + 1,directFilePath,singleFile.getName());
                    }else{
                        logger.info("{}、清理掉文件路径={}下的文件={}--失败",i + 1,directFilePath,singleFile.getName());
                    }
                }
                if (singleFile.isDirectory()) {
                   continue;
                }
            }
        }catch (BusinessException e){
            logger.error("BusinessException-定时清除上传的文件(存储在本地)服务出错{}:",e);
        }catch (Exception e){
            logger.error("Exception--定时清除上传的文件(存储在本地)服务出错{}:",e);
        }finally {
            logger.info("定时清除上传的文件(存储在本地)服务结束");
        }
    }

    @Override
    public String fileDownload(FileDownloadDTO dto) {
        String downloadType = dto.getDownloadType();
        String url = "";
        if (TlConstUtil.DOWNLOAD_TYPE_DZZS.equals(downloadType)){
            url = appProperties.getDocViewDownload();
        }else if (TlConstUtil.DOWNLOAD_TYPE_SHZS.equals(downloadType)){
            url = appProperties.getShzsDownloadPath();
        }
        if(StringUtils.isBlank(url)){
            throw new BusinessException("服务器不存在需要下载的文件");
        }
        return url;
    }

    /**
     * 文件从oss下载并写入本地磁盘
     * @param bucketName  阿里云对象存储参数bucketName
     * @param key 文件在oss的唯一标识
     * @param fileDir 写入本地的文件主路径
     * @param filepath 写入本地的文件相对路径
     * @return Map{{文件相对路径、文件hash}}
     */
    public Map saveFileLocalDisk(String bucketName,String key,String fileDir,String filepath){
        Map fileMap = new HashMap();
        //从oss获取文件流
        byte[] bytes = aLYunOssHandle.getYunData(bucketName,key);
        if(bytes != null){
            InputStream in = null;
            File file = null;
            StringBuilder keyBuilder = new StringBuilder(); //keyBuilder的组成方式：年月/日/uuid
            try {
                in = new ByteArrayInputStream(bytes);
                if(StringUtils.isBlank(filepath)){
                    keyBuilder.append(DateFormatUtils.format(CommonService.getCurrentTime(), "yyyyMM/dd/"));
                    file = new File(fileDir + keyBuilder.toString());
                }else{
                    file = new File(fileDir + filepath.substring(0,filepath.lastIndexOf("/")+1));
                }
                //目录如果不存在，则创建
                if(!file.exists()){
                    file.mkdirs();
                }

                //如果写入本地的文件相对路径为空，则设置新的路径，否则使用原来的路径
                if(StringUtils.isBlank(filepath)){
                    keyBuilder.append(UUID.randomUUID().toString());
                    filepath = keyBuilder.toString() + TlConstUtil.FILE_SUFFIX_PDF;
                    file = new File(fileDir + filepath);
                }else{
                    file = new File(file,filepath.substring(filepath.lastIndexOf("/")+1));
                }
                FileOutputStream fout = new FileOutputStream(file);

                int l = -1;
                byte[] data = new byte[1024];
                while ((l = in.read(data)) != -1) {
                    fout.write(data, 0, l);
                }
                fileMap.put("filePath",filepath);
                fileMap.put("fileHash", FileUtils.getFileMD5(file));
                fout.flush();
                fout.close();
                return fileMap;
            }catch (Exception e){
                logger.error("写入本地文件出现错误-{}" ,e);
            }finally {
                // 关闭低层流。
                if(in != null){
                    try {
                        in.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return null;
    }

    /**
     *  获取存储的文件url
     *  没有采用oss存储，存储在edoc_store表中
     *     由于服务器多台负载的影响，这里返回了base64编码的文件流
     * @param storeType 存储类型
     * @param mainid 存储对象对应的业务主键id
     * @return
     */
    public FileViewPdfVO getStoreFileUrl (String storeType, Long mainid){
        FileViewPdfVO vo = new FileViewPdfVO();

        InspectStoreProfile storeProfileReq = new InspectStoreProfile();
        storeProfileReq.setMainid(BigDecimal.valueOf(mainid));
        storeProfileReq.setType(storeType);
        InspectStoreProfile storeProfileRes = storeProfileMapper.selectOne(storeProfileReq);
        if (storeProfileRes == null){
            throw new BusinessException("不存在文件");
        }

        String filePath = storeProfileRes.getFilePath();
        if (StringUtils.isNotBlank(filePath)){
            String realFilePath = appProperties.getAttach() + filePath;
            //校验文件是否存在
            boolean fileExist = CommonService.checkFile(realFilePath);
            //存在时，直接返回
            if (fileExist) {
                vo.setFileUrl(appProperties.getRootUrlPath() + filePath);
                vo.setFileStream(storeProfileRes.getRecord());
                return vo;
            }
        }

        // 设置文件路径
        Date currentDate = CommonService.getCurrentTime();
        StringBuilder keyBuilder = new StringBuilder(); //keyBuilder的组成方式：年月/日/uuid
        keyBuilder.append(DateFormatUtils.format(currentDate, "yyyyMM/dd/"));
        keyBuilder.append(UUID.randomUUID().toString());
        filePath = keyBuilder.toString() + TlConstUtil.FILE_SUFFIX_PDF;

        // 存入本地磁盘
        FileUtils.saveFileData( appProperties.getAttach() + filePath,storeProfileRes.getRecord());
        String fileUrl = appProperties.getRootUrlPath() + filePath;

        // 保存文件相对路径
        InspectStoreProfile update = new InspectStoreProfile();
        update.setId(storeProfileRes.getId());
        update.setFilePath(filePath);
        update.setXgsj(currentDate);
        storeProfileMapper.updateByPrimaryKeySelective(update);
        vo.setFileUrl(fileUrl);
        vo.setFileStream(storeProfileRes.getRecord());
        return vo;
    }

    /**
     *  删除文件并从oss删除
     * @param nsrsbh 税号
     * @param fileId 文件id
     */
    @Override
    public void deleteFileAndOss(String nsrsbh, Long fileId) {
        String dbUserBjts = appProperties.getDbUserBjts();
        DocFileInfo fileInfo = fileMapper.getDocFileinfoByPrimary(dbUserBjts, fileId);
        if (fileInfo != null) {
            fileMapper.deleteByPrimaryKey(dbUserBjts, fileId);
            if (StringUtils.isNotBlank(fileInfo.getRootPath()) && StringUtils.isNotBlank(fileInfo.getFilePath())) {
                try {
                    aLYunOssHandle.deleteObject(fileInfo.getRootPath(), fileInfo.getFilePath());
                    logger.info("[nsrsbh:{}]删除文件id:{}并从oss删除文件:{}-{}", nsrsbh, fileId, fileInfo.getRootPath(), fileInfo.getFilePath());
                } catch (Exception e) {
                    logger.error("[nsrsbh:{}]删除文件id:{}并从oss删除文件失败:{}-{}, 错误信息:", nsrsbh, fileId, fileInfo.getRootPath(), fileInfo.getFilePath(), e);
                }
            }
        }
    }

}
