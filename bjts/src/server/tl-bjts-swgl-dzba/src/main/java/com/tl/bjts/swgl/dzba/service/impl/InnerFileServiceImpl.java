package com.tl.bjts.swgl.dzba.service.impl;

import cn.hutool.core.util.StrUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.profile.DocFileinfoProfileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.SbSbxxHzProfileMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.DocFileinfoProfile;
import com.tl.bjts.swgl.dzba.model.domain.SbSbxxHzProfile;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.BaseContentDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.BaseContentSubDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileDeleteByIdDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileDeleteDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileDownloadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileUpdateDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.FileUploadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.inner.SbfjDTO;
import com.tl.bjts.swgl.dzba.model.vo.file.inner.FileInfoVO;
import com.tl.bjts.swgl.dzba.service.IInnerFileService;
import com.tl.bjts.swgl.dzba.service.IRecordService;
import com.tl.bjts.swgl.dzba.service.impl.innerfile.InnerFileCommonService;
import com.tl.bjts.swgl.dzba.service.strategy.innerfile.strategy.IStoreStrategy;
import com.tl.bjts.swgl.dzba.service.strategy.innerfile.strategy.StoreStrategyContext;
import com.tl.bjts.swgl.dzba.utils.FileTypeUtils;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;
import java.util.UUID;

/**
 * @author : likun
 * @description : 文件上传服务实现类
 * @date : 2024/6/18 17:38
 */
@Service
public class InnerFileServiceImpl implements IInnerFileService {
     private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
     @Autowired
     Environment environment;
     @Autowired
     private InnerFileCommonService innerFileCommonService;
     @Autowired
     private DocFileinfoProfileMapper fileinfoProfileMapper;
     @Autowired
     private SbSbxxHzProfileMapper sbxxHzProfileMapper;
     @Autowired
     private IRecordService recordService;
     @Autowired
     private AppProperties appProperties;

     @Override
     public FileInfoVO uploadFile(String nsrsbh, String content, String transno) {
          LOGGER.info("[transno:{}-nsrsbh:{}]开始上传文件", transno, nsrsbh);
          if (LOGGER.isDebugEnabled()) {
               LOGGER.debug("[transno:{},上传文件报文:{}]", transno, content);
          }
          FileUploadDTO fileDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<FileUploadDTO>(){}.getType());
          if (fileDto == null){
               throw new BusinessException(ResultCode.REQ_DATA_ERROR);
          }
          AnnoUtil.checkParam(fileDto);
          // base64编码的文件流
          String message = fileDto.getMessage();
          if (StringUtils.isBlank(message)) {
               throw new BusinessException(ResultCode.FILE_CONTENT_EMPTY);
          }
          byte[] bytes = TlUtils.base64Decode(message);
          if (bytes == null || bytes.length == 0) {
               throw new BusinessException(ResultCode.FILE_BYTES_EMPTY);
          }

          /**
           *  校验文件是否是pdf
           */
          boolean supportFileType = true;
          try {
               supportFileType = FileTypeUtils.checkFileType(bytes, SysConst.FMCODE_PDF);
          } catch (Exception e) {
               supportFileType = false;
          }
          if (!supportFileType) {
               throw new BusinessException(ResultCode.FILE_NOT_PDF);
          }

          /**
           *  1-易税云发起，其他为空
           */
          String flag = fileDto.getFlag();
          Long bizKey = fileDto.getBizkey();

          // 纳税人电子档案号
          Long nsrdzdah = innerFileCommonService.getNsrdzdahByNsrsbh(nsrsbh);
          /**
           * 电子税务局特色管理-上传文件，需要维护备案目录索引数据及文件数据（edoc_catalog_second、edoc_file_info）
           */
          if (StringUtils.isBlank(flag) && Objects.equals(SysConst.TYPE_INSPECT, fileDto.getType())) {
               //更改实现:rpc调用改为直接service调用
               String bizKeyStr = recordService.uploadFileOfCatalogForTsgl(nsrsbh, content);
               if (StringUtils.isBlank(bizKeyStr)) {
                    LOGGER.warn("[transno:{}]上传单证，从局端单证备案服务获取bizKey为空", transno);
               }
               bizKey = Long.parseLong(bizKeyStr);
               // 电子税务局特色管理-新增上传文件时fileId传递为0，这里做优化，便于后续重新设置新值
               if (fileDto.getFileId() != null && fileDto.getFileId().longValue() == 0) {
                    fileDto.setFileId(null);
               }
          } else if (Objects.equals(SysConst.TYPE_SBXX, fileDto.getType()) || Objects.equals(SysConst.TYPE_SBXX_TEMP, fileDto.getType())) {
               //通过单证备案系统或智能退税中申报附件上传文件
               bizKey = generateKeyFromSbxxhz(fileDto, nsrdzdah);
          } else if (Objects.equals(SysConst.CQWFB_FILE_TYPE, fileDto.getType())) {
               processFillZmbhFjlx4Cqwsb(fileDto);
               checkFileNum(nsrsbh,fileDto.getZmbh());
          }

          //生成云存储key
          String filePath = //key的组成方式：文件类型/年月/日/uuid
                  "Yun/" +
                          DateFormatUtils.format(new Date(), "yyyyMM/dd/") +
                          UUID.randomUUID();

          // 上传云存储并获取桶名称
          String bucketName = uploadFileToYun(filePath, bytes);

          Long fileId = fileDto.getFileId();
          if (fileId == null) {
               fileId = innerFileCommonService.nextVal4Oracle(SysConst.TABLE_DOC_FILEINFO);
          }

          DocFileinfoProfile fileInfo = new DocFileinfoProfile();
          // 保存文件信息数据
          fileInfo.setId(fileId);
          fileInfo.setNsrsbh(nsrsbh);
          fileInfo.setNsrdzdah(nsrdzdah != null ? new BigDecimal(nsrdzdah) : null);
          fileInfo.setFilename(fileDto.getFileName());
          fileInfo.setFilesize(fileDto.getFilesize());
          fileInfo.setFmcode(SysConst.FMCODE_PDF);
          fileInfo.setTitle(fileDto.getEdocName());
          fileInfo.setRootpath(bucketName);
          fileInfo.setFilepath(filePath);
          fileInfo.setBusitype(fileDto.getType());
          fileInfo.setBusikey(bizKey);
          fileInfo.setFiletype(SysConst.FILETYPE_FORMAL);
          fileInfo.setNote(fileDto.getNote());
          fileInfo.setCrid(1L);
          fileInfo.setUpid(1L);
          fileInfo.setUptime(new Date());
          fileInfo.setIssign(SysConst.NO);
          //长期未申报增加两个字段用于关联业务和记录附件类型
          fileInfo.setZmbh(fileDto.getZmbh());
          fileInfo.setFjlx(fileDto.getFjlx());

          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               DocFileinfoProfile fileResult = fileinfoProfileMapper.selectByPrimaryKey(fileInfo);
               if (fileResult == null) {
                    fileInfo.setCrtime(new Date());
                    fileinfoProfileMapper.insertSelective(fileInfo);
               } else {
                    fileinfoProfileMapper.updateByPrimaryKeySelective(fileInfo);
               }
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }

          FileInfoVO vo = new FileInfoVO();
          vo.setFileId(fileId);
          vo.setBizKey(bizKey);
          return vo;
     }

     private void checkFileNum(String nsrsbh, String zmbh) {
          // 获取局端bjts同户名前缀
          String dbUserBjts = appProperties.getDbUserBjts();
          int fileNum = fileinfoProfileMapper.selectFileNum(nsrsbh,zmbh,SysConst.CQWFB_FILE_TYPE, dbUserBjts);
          if(fileNum>=appProperties.getFileUploadMaxNum()){
               throw new BusinessException(ResultCode.FILE_NUM_LIMIT);
          }
     }

     /**
      * 根据内部编码标题进行解析填充证明编号和附件类型字段
      * @param fileDto
      */
     private void processFillZmbhFjlx4Cqwsb(FileUploadDTO fileDto) {
          String edocName = fileDto.getEdocName();
          String[] split = edocName.split(SysConst.ENCODE_TRANS_SPLIT);
          if(split.length==2){
               fileDto.setEdocName(split[0]);
               FileUploadDTO dto = new Gson().fromJson(split[1],FileUploadDTO.class);
               fileDto.setZmbh(dto.getZmbh());
               fileDto.setFjlx(dto.getFjlx());
          }
     }

     /**
      * 实现申报附件上传特殊逻辑
      * @param fileDto
      * @param nsrdzdah
      * @return
      */
     private Long generateKeyFromSbxxhz(FileUploadDTO fileDto, Long nsrdzdah) {
          String edocName = fileDto.getEdocName();
          String[] split = edocName.split(SysConst.ENCODE_TRANS_SPLIT);

          //split[0] 标题，原edocName含义
          //split[1] JSON数据对象字符串
          fileDto.setEdocName(split[0]);
          SbfjDTO dto = new Gson().fromJson(split[1],SbfjDTO.class);

          SbSbxxHzProfile sbSbxxHzProfile = new SbSbxxHzProfile();
          sbSbxxHzProfile.setNsrdzdah(new BigDecimal(nsrdzdah));
          sbSbxxHzProfile.setSbywbDm(dto.getSbywDm());
          sbSbxxHzProfile.setSssq(dto.getSssq());
          if(StringUtils.isNotBlank(dto.getSbpc())){
               sbSbxxHzProfile.setSbpc(Integer.parseInt(dto.getSbpc()));
          }

          sbSbxxHzProfile.setQybj(SysConst.YES);

          String sbztDm = dto.getSbztDm();
          if (StringUtils.isBlank(sbztDm)) {
               sbztDm = SysConst.SBZTDM_DEFAULT;
          }
          SbSbxxHzProfile sbxxHz;
          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               sbxxHz = sbxxHzProfileMapper.selectOne(sbSbxxHzProfile);
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }

          if (sbxxHz == null) {
               sbSbxxHzProfile.setUuid("docfile");
               sbSbxxHzProfile.setLcslid(dto.getLcslid());
               sbSbxxHzProfile.setId(innerFileCommonService.nextVal4Oracle(SysConst.TABLE_SB_SBXX_HZ));
               //UUID置为docfile，以表示是申报附件功能所产生的申报信息汇总表记录）
               sbSbxxHzProfile.setSbrq(TlDateUtils.parseString2Date(dto.getSbrq(),"yyyy-MM-dd"));
               //没有固定含义，数据库必填字段
               sbSbxxHzProfile.setSbztDm(sbztDm);
               sbSbxxHzProfile.setCjrq(new Date());
               sbSbxxHzProfile.setXgrq(new Date());
               try {
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
                    sbxxHzProfileMapper.insertSelective(sbSbxxHzProfile);
               } finally {
                    MultipleDataSourceHolder.clearDBType();
               }
               return  sbSbxxHzProfile.getId();
          } else {
               // 状态发生变化时
               if (!Objects.equals(sbztDm, sbxxHz.getSbztDm())
                       || (StringUtils.isNotBlank(dto.getLcslid()) && !Objects.equals(dto.getLcslid(), sbxxHz.getLcslid()))
                       || !Objects.equals("docfile", sbxxHz.getUuid())) {
                    sbxxHz.setUuid("docfile");
                    sbxxHz.setLcslid(dto.getLcslid());
                    sbxxHz.setSbztDm(sbztDm);
                    sbxxHz.setSbrq(TlDateUtils.parseString2Date(dto.getSbrq(),"yyyy-MM-dd"));
                    sbxxHz.setXgrq(new Date());
                    try {
                         MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
                         sbxxHzProfileMapper.updateByPrimaryKeySelective(sbxxHz);
                    } finally {
                         MultipleDataSourceHolder.clearDBType();
                    }
               }
               return sbxxHz.getId();
          }
     }

     @Override
     public void deleteFile(String nsrsbh, String content, String transno) {
          LOGGER.info("[transno:{}-nsrsbh:{}]开始删除文件", transno, nsrsbh);
          LOGGER.info("[transno:{},删除文件报文:{}]", transno, content);

          FileDeleteDTO fileDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<FileDeleteDTO>(){}.getType());
          if (fileDto == null){
               throw new BusinessException("请求内容不能为空");
          }
          AnnoUtil.checkParam(fileDto);
          //更改实现:rpc调用改为直接service调用
          recordService.deleteFileOfCatalogForTsgl(nsrsbh, content);
     }

     @Override
     public String downloadFile(String nsrsbh, String content, String transno) {
          LOGGER.info("[transno:{}-nsrsbh:{}]开始下载文件", transno, nsrsbh);
          LOGGER.info("[transno:{},下载文件报文:{}]", transno, content);
//          BaseContentSubDTO contentSubDTO = getContentSubDTO(content);
          FileDownloadDTO fileDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<FileDownloadDTO>(){}.getType());
          AnnoUtil.checkParam(fileDto);
          //查询文件
          DocFileinfoProfile fileInfo;
          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               fileInfo = fileinfoProfileMapper.selectByPrimaryKey(fileDto.getFileId());
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }
          if (null == fileInfo){
               throw new BusinessException("文件不存在，请刷新重试");
          }

          //从云下载
          byte[] bytes = downloadFileFromYun(fileInfo.getRootpath(), fileInfo.getFilepath());
          if (null == bytes){
               throw new BusinessException("文件下载失败，请稍后重试");
          }
          //base64编码
          return TlUtils.base64Encode(bytes);
     }

     @Override
     public void updateFile(String nsrsbh, String content, String transno) {
          LOGGER.info("[transno:{}-nsrsbh:{}]开始更新文件", transno, nsrsbh);
          LOGGER.info("[transno:{},更新文件报文:{}]", transno, content);
//          BaseContentSubDTO contentSubDTO = getContentSubDTO(content);
          FileUpdateDTO fileDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<FileUpdateDTO>(){}.getType());
          if (fileDto == null){
               throw new BusinessException(ResultCode.REQ_DATA_ERROR);
          }
          AnnoUtil.checkParam(fileDto);

          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               //查询文件
               Example example = new Example(DocFileinfoProfile.class);
               example.createCriteria().andEqualTo("id",fileDto.getFileId())
                       .andEqualTo("nsrsbh",nsrsbh);
               DocFileinfoProfile fileInfo = fileinfoProfileMapper.selectOneByExample(example);
               if (null == fileInfo){
                    throw new BusinessException("文件不存在，请刷新重试");
               }

               //文件如果被锁定，不允许更新
               if (SysConst.YES.equals(fileInfo.getIslock())){
                    throw new BusinessException("文件已锁定，无法编辑");
               }

               fileInfo.setTitle(fileDto.getTitle());
               fileInfo.setNote(fileDto.getNote());
               fileInfo.setUptime(new Date());

               fileinfoProfileMapper.updateByPrimaryKeySelective(fileInfo);
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }
     }

     @Override
     public void deleteFileById(String nsrsbh, String content, String transno) {
          LOGGER.info("[transno:{}-nsrsbh:{}]开始删除文件", transno, nsrsbh);
          LOGGER.info("[transno:{},删除文件报文:{}]", transno, content);
//          BaseContentSubDTO contentSubDTO = getContentSubDTO(content);
          FileDeleteByIdDTO fileDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<FileDeleteByIdDTO>(){}.getType());
          if (fileDto == null){
               throw new BusinessException(ResultCode.REQ_DATA_ERROR);
          }
          AnnoUtil.checkParam(fileDto);

          //查询文件
          Example example = new Example(DocFileinfoProfile.class);
          example.createCriteria().andEqualTo("id",fileDto.getId())
                  .andEqualTo("nsrsbh",nsrsbh)
                  .andEqualTo("busitype",fileDto.getBusitype());
          DocFileinfoProfile fileInfo;
          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               fileInfo = fileinfoProfileMapper.selectOneByExample(example);
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }
          if (null == fileInfo){
               throw new BusinessException("文件不存在，请刷新重试");
          }


          //文件如果被锁定，不允许更新
          if (SysConst.YES.equals(fileInfo.getIslock())){
               throw new BusinessException("文件已锁定，无法删除");
          }

          //从云存储删除
          IStoreStrategy storeStrategy = StoreStrategyContext.getStrategy(environment.getProperty("app.storeType", SysConst.STORETYPE_ALIYUN_OSS));
          storeStrategy.deleteObject(fileInfo.getRootpath(),fileInfo.getFilepath());
          //删除记录
          try {
               MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
               fileinfoProfileMapper.deleteByPrimaryKey(fileDto.getId());
          } finally {
               MultipleDataSourceHolder.clearDBType();
          }
     }

     /**
      * 上传到云存储
      * @param filePath 文件路径
      * @param bytes 文件字节流
      * @return 云存储key
      */
     public String uploadFileToYun(String filePath, byte[] bytes) {
          return StoreStrategyContext.getStrategy(environment.getProperty("app.storeType", SysConst.STORETYPE_ALIYUN_OSS))
                  .putObject(filePath, bytes, 0, bytes.length);
     }

     /**
      * 从云存储下载
      * @param filePath 文件路径
      */
     public byte[] downloadFileFromYun(String bucketName,String filePath) {
          IStoreStrategy storeStrategy = StoreStrategyContext.getStrategy(environment.getProperty("app.storeType", SysConst.STORETYPE_ALIYUN_OSS));
          return storeStrategy.getYunData(bucketName, filePath);
     }

     public BaseContentSubDTO getContentSubDTO(String content){
          BaseContentDTO contentDTO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<BaseContentDTO>(){}.getType());
          if (contentDTO == null || StrUtil.isEmpty(contentDTO.getBody())){
               throw new BusinessException("请求内容不能为空");
          }
          BaseContentSubDTO contentSubDTO = GsonUtils.getDefaultGson().fromJson(contentDTO.getBody(),new TypeToken<BaseContentSubDTO>(){}.getType());
          if (contentSubDTO == null || StrUtil.isEmpty(contentSubDTO.getContent())){
               throw new BusinessException("请求内容不能为空");
          }
          return contentSubDTO;
     }
}
