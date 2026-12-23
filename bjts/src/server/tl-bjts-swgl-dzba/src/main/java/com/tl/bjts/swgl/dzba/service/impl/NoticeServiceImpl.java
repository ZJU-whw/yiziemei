package com.tl.bjts.swgl.dzba.service.impl;

import com.tl.bjts.swgl.dzba.dao.profile.Attach2YunProfileMapper;
import com.tl.bjts.swgl.dzba.dao.profile.Notice2YunProfileMapper;
import com.tl.bjts.swgl.dzba.model.domain.Attach2YunProfile;
import com.tl.bjts.swgl.dzba.model.domain.Notice2YunProfile;
import com.tl.bjts.swgl.dzba.model.dto.notice.AttachDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.NoticeDTO;
import com.tl.bjts.swgl.dzba.service.INoticeService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.general.service.TPCommonService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * @描述: 消息提醒服务实现类
 * @作者: likun
 * @时间: 2021/4/1 11:26
 */
@Service
public class NoticeServiceImpl implements INoticeService{
    @Autowired
    Notice2YunProfileMapper notice2YunMapper;
    @Autowired
    Attach2YunProfileMapper attach2YunMapper;
    @Autowired
    TPCommonService tpCommonService;

    @Override
    @Transactional(
            propagation = Propagation.NOT_SUPPORTED
    )
    public void publishNotice2Yun(NoticeDTO dto) {
        /**
         *  老电局停止服务，不再向便捷退税推送消息（2024-11-22）
         */
        if (true) {
            return;
        }
        Notice2YunProfile notice2YunProfile = new Notice2YunProfile();
        BeanUtils.copyProperties(dto,notice2YunProfile);
        notice2YunProfile.setId(dto.getNoticeId());
        notice2YunMapper.insertSelective(notice2YunProfile);
        // 老电局停止服务，不再向便捷退税推送消息（2024-11-22）
//        tpCommonService.insertDtbsj(dto.getNoticeId(), TlConstUtil.TBLX_NOTICEMAIN_TO_YUN);
    }

    @Override
    public void publishAttach2Yun(AttachDTO dto) {
        /**
         *  老电局停止服务，不再向便捷退税推送消息（2024-11-22）
         */
        if (true) {
            return;
        }
        Attach2YunProfile attach2YunProfile = new Attach2YunProfile();
        BeanUtils.copyProperties(dto,attach2YunProfile);
        //使用BeanUtils.copyProperties的方式，如果字段有字节流，一定要重新赋值，否则会出现问题
        attach2YunProfile.setContent(dto.getContent());
        attach2YunProfile.setId(dto.getAttachId());
        attach2YunProfile.setNoticeid(dto.getNoticeId());
        attach2YunProfile.setCrtime(CommonService.getCurrentTime());
        attach2YunMapper.insertSelective(attach2YunProfile);
        // 老电局停止服务，不再向便捷退税推送消息（2024-11-22）
//        tpCommonService.insertDtbsj(dto.getAttachId(), TlConstUtil.TBLX_NOTICEATTACH_TO_YUN);
    }

}
