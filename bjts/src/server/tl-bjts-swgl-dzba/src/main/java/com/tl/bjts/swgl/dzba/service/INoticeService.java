package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.notice.AttachDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.NoticeDTO;
import org.springframework.stereotype.Service;

/**
 * @描述: 消息提醒服务接口
 * @作者: likun
 * @时间: 2021/4/1 11:26
 */
@Service
public interface INoticeService {

    /**
     * 发布通知到电子税务局企业端
     * @param dto NoticeDTO
     */
    void publishNotice2Yun(NoticeDTO dto);

    /**
     * 发布通知附件到电子税务局企业端
     * @param dto
     */
    void publishAttach2Yun(AttachDTO dto);
}
