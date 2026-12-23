package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.dto.interchange.RecordEliminateDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.RecordQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.SdhcQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.RecordEliminateVO;
import com.tl.bjts.swgl.dzba.model.vo.record.RecordQueryVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 备案任务管理接口
 */
public interface IRecordService {
    /**
     * 备案管理列表
     * @param dto RecordQueryDTO
     * @return   List<RecordQueryVO>
     */
    List<RecordQueryVO> queryRecordList(RecordQueryDTO dto);

    /**
     * 备案管理记录数
     * @param dto RecordQueryDTO
     * @return 记录数
     */
    Long queryRecordCount(RecordQueryDTO dto);

    /**
     * 单证备案目录剔除
     * @param content 请求内容
     * @return
     */
    String recordEliminate(String content);

    /**
     * 电子税务局特色管理-获取备案任务列表
     * @param nsrsbh 税号
     * @param content 内让
     * @return   List<RecordQueryVO>
     */
    String queryRecordTaskListForTsgl(String nsrsbh, String content);

    /**
     *  电子税务局特色管理-下载备案任务
     * @param nsrsbh 税号
     * @param content 内容
     * @return xml文件
     */
    String downloadRecordTaskForTsgl(String nsrsbh, String content);

    /**
     *  电子税务局特色管理-更新备案任务状态
     * @param nsrsbh 税号
     * @param content 内容
     * @return
     */
    String updateRecordTaskBaztForTsgl(String nsrsbh, String content);

    /**
     * 电子税务局特色管理-查看备案单证目录
     * @param nsrsbh 税号
     * @param content 报文内容
     * @return
     */
    String viewCatalogForTsgl(String nsrsbh, String content);

    /**
     * 电子税务局特色应用-上传文件（成备案目录信息）
     * @param nsrsbh 税号
     * @param content 报文内容
     * @return
     */
    String uploadFileOfCatalogForTsgl(String nsrsbh, String content);

    /**
     *  电子税务局特色应用-删除文件（成备案目录信息）
     * @param nsrsbh 税号
     * @param content 报文内容
     */
    void deleteFileOfCatalogForTsgl(String nsrsbh, String content);

    /**
     *  电子税务局特色应用-核查任务报送
     * @param nsrsbh 税号
     * @param content 报文内容
     */
    void commitInspectForTsgl(String nsrsbh, String content);

    /**
     *  根据税号+申报业务种类+申报年月批次获取备案任务数量
     * @param nsrsbh 纳税人识别号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @return 备案任务数量
     */
    int countRecordTaskByNsrsbhSbywzlSbnypc(String nsrsbh, String sbywzl, String sbnypc);

    /**
     *  查询审单核查列表（用于态势感知）
     * @param dto SdhcQueryDTO
     */
    List<ExamineBusinessProfile> querySdhcList(SdhcQueryDTO dto);
}
