package com.tl.bjts.swgl.glfw.biz;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.domain.GsTrainingApplyProfile;
import com.tl.bjts.swgl.glfw.model.dto.train.WinxinTicketDTO;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupDTO;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupVo;
import com.tl.bjts.swgl.glfw.service.impl.TrainServiceImpl;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
//import com.tl.mq.biz.AbstractConsumeMessageHandle;
//import com.tl.mq.model.TLMessage;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;


/**
 * 说明：私有云内部服务，消费端代码示例
 * 作者：王兆阳
 * 日期：2019-04-12
 **/
//@Component
//public class PrivateConsumerMsgHandle extends AbstractConsumeMessageHandle {
    public class PrivateConsumerMsgHandle {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

//    @Autowired
//    TrainServiceImpl trainService;
//    @Override
//    public String doHandle(TLMessage tlMessage) {
//        SimpleResult result=new SimpleResult();
//        try {
//            LOGGER.info("INNER MGT Receive:" + ToStringBuilder.reflectionToString(tlMessage));
//            Map msgOuterMap = new Gson().fromJson(tlMessage.getBody(),Map.class);
//            String contentRequest = (String)msgOuterMap.get("content");
//            String transno = tlMessage.getTransno();
//            String[] split = transno.split(":");
//            String bizid=split[1];
//            if(bizid.equals(TlConstUtil.RRAIN_WEIXIN_TICKET)){ //培训通知（获取微信ticket）
//                WinxinTicketDTO winxinTicketDTO = new Gson().fromJson(contentRequest, WinxinTicketDTO.class);
//                trainService.updateTicket(winxinTicketDTO);
//            }else if(bizid.equals(TlConstUtil.RRAIN_APPLY)){ //培训通知（报名回执）
//                GsTrainingApplyProfile insert = new Gson().fromJson(contentRequest, GsTrainingApplyProfile.class);
//                trainService.trainApply(insert);
//            }else if(bizid.equals(TlConstUtil.RRAIN_SIGNUP)){ //培训通知（签到回执）
//                SignupVo signupVo = new Gson().fromJson(contentRequest, SignupVo.class);
//                trainService.trainSignup(signupVo);
//            }else if(bizid.equals(TlConstUtil.RRAIN_SIGNUP_NOCODE)){ //培训通知（签到回执）(无签到码)
//                SignupDTO dto = new Gson().fromJson(contentRequest, SignupDTO.class);
//                trainService.trainSignupWithNoCode(dto);
//            }
//        } catch (Exception e) {
//            LOGGER.error("异常：",e);
//            result.setResultCode(ResultCode.SERVICE_ERROR);
//        }
//        return new Gson().toJson(result);
//    }
//
//    @Override
//    public String getError(int i) {
//        System.out.println("resp error:" + i);
//        return null;
//    }
}
