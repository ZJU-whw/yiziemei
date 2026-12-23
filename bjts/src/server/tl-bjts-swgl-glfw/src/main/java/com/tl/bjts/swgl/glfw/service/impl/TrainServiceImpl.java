package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.zxing.WriterException;
import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.dao.GsTrainingApplyProfileMapper;
import com.tl.bjts.swgl.glfw.dao.GsTrainingProfileMapper;
import com.tl.bjts.swgl.glfw.dao.TlGsTrainMapper;
import com.tl.bjts.swgl.glfw.dao.TlTrainSelfMapper;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.GsTrainingApplyProfile;
import com.tl.bjts.swgl.glfw.model.domain.GsTrainingApplyProfileExample;
import com.tl.bjts.swgl.glfw.model.domain.GsTrainingProfile;
import com.tl.bjts.swgl.glfw.model.domain.TlGsTrain;
import com.tl.bjts.swgl.glfw.model.dto.BaseIdDTO;
import com.tl.bjts.swgl.glfw.model.dto.GsTrainDTO;
import com.tl.bjts.swgl.glfw.model.dto.MqBaseDTO;
import com.tl.bjts.swgl.glfw.model.dto.TrainListDTO;
import com.tl.bjts.swgl.glfw.model.dto.train.WinxinTicketDTO;
import com.tl.bjts.swgl.glfw.model.vo.GsTrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainApplyVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupDTO;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupVo;
import com.tl.bjts.swgl.glfw.service.TrainService;
import com.tl.bjts.swgl.glfw.utils.QrcodeUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-01-15
 * 描述：
 */
@Service
public class TrainServiceImpl implements TrainService {
    private org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonService commonService;

    @Autowired
    TlGsTrainMapper tlGsTrainMapper;

    @Autowired
    TlTrainSelfMapper tlTrainSelfMapper;


    @Autowired
    GsTrainingProfileMapper gsTrainingProfileMapper;

    @Autowired
    private GsTrainingApplyProfileMapper trainingApplyProfileMapper;


    @Autowired
    AppProperties appProperties;

    @Override
    public List<GsTrainingVo> trainList(TrainListDTO dto) {

        dto.setQxswjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        return tlTrainSelfMapper.findList(dto);
    }

    @Override
    public TrainingVo trainMx(BaseIdDTO dto) {
        TrainingVo vo = new TrainingVo();
        TlGsTrain gsTrainingProfile = tlGsTrainMapper.selectByPrimaryKey(dto.getId());
        TlBeanUtils.copyPropertiesIgnoreNull(gsTrainingProfile, vo);
        Long id = vo.getId();
        //拼接签到的网址二维码
        String url = String.format(appProperties.getSingUrl(), id.toString());
        String trainingUrl = gsTrainingProfile.getTicket();
        if (trainingUrl==null){ //此种情况表示由微信生成的ticket还未返回
            return vo;
        }
        byte[] data = new byte[0];
        byte[] data1 = new byte[0];
        try {
            data = QrcodeUtils.createQRCodeWithIconToBytes(url, appProperties.getSingPngUrl());
            data1 = QrcodeUtils.createQRCodeWithIconToBytes(trainingUrl, appProperties.getTrainPngUrl());
        } catch (WriterException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String base64code = TlUtils.base64Encode(data);
        String base64code1 = TlUtils.base64Encode(data1);
        vo.setSignQrCode(base64code);
        vo.setTicket(base64code1);
        return vo;
    }

    @Override
    public void trainDel(TrainListDTO dto) {
        int count=tlGsTrainMapper.deleteByPrimaryKey(dto.getId());
        BaseIdDTO baseIdDTO=new BaseIdDTO();
        baseIdDTO.setId(dto.getId());
        if (count==1){
            // 新增时 向云端推送获取微信Ticket
            // 修改编辑时 将最新的消息同步到云端
            mqDelTrain2Yun(baseIdDTO);
        }
    }

    private void mqDelTrain2Yun(BaseIdDTO dto) {
        MqBaseDTO mqt=new MqBaseDTO();
        mqt.setBizid(TlConstUtil.RRAIN_MAIN_DEL);
        mqt.setContent(new Gson().toJson(dto));
        mqt.setExchangeName(TlConstUtil.SUPPORT_EXCHANGE);
        mqt.setQueueName(TlConstUtil.NEW_RESPONSEKEY);
        mqt.setNsrdzdah("-1");
        mqt.setRetCode("0000");

        logger.info("税务端新增培训通知推送mq:" + new Gson().toJson(mqt));
        //rabbitPublisher.sendProxy(new Gson().toJson(mqt));

        String rout=TlConstUtil.SUPPORT_EXCHANGE+","+TlConstUtil.NEW_RESPONSEKEY;
//        commonService.pushGatewayByMqMsg("",rout,new Gson().toJson(mqt),"MQ");
    }

    @Override
    public List<TrainApplyVo> trainJoin(TrainListDTO dto) {
        logger.info("query 【findPeople】param {}",dto);
        List<TrainApplyVo> list=tlTrainSelfMapper.findPeople(dto);
        for (TrainApplyVo gst:list) {
            if("1".equals(gst.getSignFlag())){
                gst.setSignFlagCN("已签到");
            }else {
                gst.setSignFlagCN("未签到");
            }
            if ("0".equals(gst.getCompanyType())){
                gst.setQylxCN("生产企业");
            }else if ("1".equals(gst.getCompanyType())){
                gst.setQylxCN("外贸企业");
            } else if ("2".equals(gst.getCompanyType())){
                gst.setQylxCN("其他");
            }
        }
        return list;
    }

    @Override
    public void trainUpdate(GsTrainDTO dto) {
        SysUser u=commonService.getCurrentUser();
        TlGsTrain tlGsTrain=new TlGsTrain();
        String swjgdm=u.getSwjgDm().replaceAll("(00){1,}$", "");
        dto.setSwjgdm(swjgdm);
        BeanUtils.copyProperties(dto,tlGsTrain);
        tlGsTrain.setSwjgdm(u.getSwjgDm());
        int count=0;
        tlGsTrain.setOperator(u.getCzryMc());
        dto.setOperator(u.getCzryMc());
        if (dto.getId()==null){

            Long id=commonService.nextVal("GS_TRAINING");
            tlGsTrain.setId(id);
            tlGsTrain.setCrtime(new Date());
            tlGsTrain.setRemain(dto.getPersonLimit()); // 剩余报名人数
            count=tlGsTrainMapper.insert(tlGsTrain);
            dto.setId(id);

        }else { //走更新的逻辑
            tlGsTrain.setUptime(new Date());
            count=tlGsTrainMapper.updateByPrimaryKeySelective(tlGsTrain);
        }
        if (count==1){
            // 新增时 向云端推送获取微信Ticket
            // 修改编辑时 将最新的消息同步到云端
            mqTrain2Yun(dto);
        }

    }

    @Override
    public void updateTicket(WinxinTicketDTO dto) {
        GsTrainingProfile gsTrainingProfile=new GsTrainingProfile();
        BeanUtils.copyProperties(dto,gsTrainingProfile);
        gsTrainingProfile.setUptime(new Date());
        gsTrainingProfileMapper.updateByPrimaryKeySelective(gsTrainingProfile);
    }


    private void mqTrain2Yun(GsTrainDTO dto) {
        MqBaseDTO mqt=new MqBaseDTO();
        mqt.setBizid(TlConstUtil.RRAIN_MAIN);
        mqt.setContent(new Gson().toJson(dto));
        mqt.setExchangeName(TlConstUtil.SUPPORT_EXCHANGE);
        mqt.setQueueName(TlConstUtil.NEW_RESPONSEKEY);
        mqt.setNsrdzdah("-1");
        mqt.setRetCode("0000");

        logger.info("税务端新增培训通知推送mq:" + new Gson().toJson(mqt));
        //rabbitPublisher.sendProxy(new Gson().toJson(mqt));

        String rout=TlConstUtil.SUPPORT_EXCHANGE+","+TlConstUtil.NEW_RESPONSEKEY;
//        commonService.pushGatewayByMqMsg("",rout,new Gson().toJson(mqt),"MQ");
    }

    @Override
    public void trainApply(GsTrainingApplyProfile insert) {
        trainingApplyProfileMapper.insertSelective(insert);
    }
    @Override
    public void trainSignup(SignupVo signupVo) {
        //若未签到，签到
        GsTrainingApplyProfile update = new GsTrainingApplyProfile();
        update.setSignFlag(TlConstUtil.RRAIN_SIGN_FLAG_YES);
        update.setJoinper(signupVo.getJoinper());
        update.setJoinperTel(signupVo.getJoinperTel());

        GsTrainingApplyProfileExample example = new GsTrainingApplyProfileExample();
        GsTrainingApplyProfileExample.Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(new BigDecimal(signupVo.getId()));
        criteria.andAuthCodeEqualTo(signupVo.getAuthCode());

        int row = trainingApplyProfileMapper.updateByExampleSelective(update, example);
    }

    @Override
    public void trainSignupWithNoCode(SignupDTO dto) {

        GsTrainingApplyProfile update = new GsTrainingApplyProfile();
        //如果公司名字不为空，则未报名，报名与签到同步进行
        if ("".equals(dto.getCompanyName()) || dto.getCompanyName() == null) {
            GsTrainingApplyProfileExample example = new GsTrainingApplyProfileExample();
            GsTrainingApplyProfileExample.Criteria criteria = example.createCriteria();
            criteria.andParticipantTelEqualTo(dto.getJoinperTel());
            criteria.andTrainidEqualTo(new BigDecimal(dto.getTrainid()));
            List<GsTrainingApplyProfile> list = trainingApplyProfileMapper.selectByExample(example);
            update.setSignFlag(TlConstUtil.RRAIN_SIGN_FLAG_YES);
            update.setJoinper(dto.getJoinper());
            update.setJoinperTel(dto.getJoinperTel());
            trainingApplyProfileMapper.updateByExampleSelective(update, example);
        } else {
            //若未签到，签到
            update.setSignFlag(TlConstUtil.RRAIN_SIGN_FLAG_YES);
            update.setJoinper(dto.getJoinper());
            //这里报名电话与与会人员电话填一样
            update.setJoinperTel(dto.getJoinperTel());
            update.setParticipantTel(dto.getJoinperTel());
            update.setCompanyName(dto.getCompanyName());
            update.setTrainid(new BigDecimal(dto.getTrainid()));
            update.setId(new BigDecimal(dto.getId()));
            update.setShxydm(dto.getShxydm());

            int row = trainingApplyProfileMapper.insertSelective(update);
        }
    }
}
