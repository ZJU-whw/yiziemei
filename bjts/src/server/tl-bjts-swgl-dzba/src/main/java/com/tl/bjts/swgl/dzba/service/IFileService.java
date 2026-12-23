package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.file.FileDownloadDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileRemarKSaveDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import org.springframework.stereotype.Service;

/**
 * @描述: 文件服务接口
 * @作者: likun
 * @时间: 2021/3/25 18:49
 */
@Service
public interface IFileService {

    /**
     *  查看pdf
     * @param dto FileViewPdfDTO
     * @return FileViewPdfVO
     */
    FileViewPdfVO viewPdf(FileViewPdfDTO dto);

    /**
     *  保存从单证助手获取的核查意见备注
     * @param dto
     */
    void fileRemarkSave(FileRemarKSaveDTO dto);

    /**
     *  清除上传服务器的文件
     */
    void fileClear();

    /**
     * 下载文件
     * @param dto
     * @return
     */
    String fileDownload(FileDownloadDTO dto);

    /**
     *  获取存储的文件url
     * @param storeType 存储类型
     * @param mainid 存储对象对应的业务主键id
     */
    FileViewPdfVO getStoreFileUrl(String storeType, Long mainid);

    void deleteFileAndOss(String nsrsbh, Long fileId);
}
