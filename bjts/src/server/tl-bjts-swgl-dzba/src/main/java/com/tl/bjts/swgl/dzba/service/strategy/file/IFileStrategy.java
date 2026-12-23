package com.tl.bjts.swgl.dzba.service.strategy.file;

import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;

/**
 * @描述: 文件策略接口
 * @作者: likun
 * @时间: 2021/3/25 22:27
 */
public interface IFileStrategy {

    /**
     * 初始化策略类中的实例
     */
    void init();

    /**
     * 查看pdf
     * @param fileInfo DocFileInfo
     * @return FileViewPdfVO
     */
    FileViewPdfVO viewPdf(DocFileInfo fileInfo);
}
