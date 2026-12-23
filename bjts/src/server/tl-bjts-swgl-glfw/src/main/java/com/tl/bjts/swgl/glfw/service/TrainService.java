package com.tl.bjts.swgl.glfw.service;



import com.tl.bjts.swgl.glfw.model.domain.GsTrainingApplyProfile;
import com.tl.bjts.swgl.glfw.model.dto.BaseIdDTO;
import com.tl.bjts.swgl.glfw.model.dto.GsTrainDTO;
import com.tl.bjts.swgl.glfw.model.dto.TrainListDTO;
import com.tl.bjts.swgl.glfw.model.dto.train.WinxinTicketDTO;
import com.tl.bjts.swgl.glfw.model.vo.GsTrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainApplyVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupDTO;
import com.tl.bjts.swgl.glfw.model.vo.train.SignupVo;

import java.util.List;

/*
 * zhouxi
 *
 * 国税发布培训服务
 */
public interface TrainService {

    //查询国税发布培训消息
    List<GsTrainingVo> trainList(TrainListDTO dto);

    //查询明细
    TrainingVo trainMx(BaseIdDTO dto);
    //删除单个消息
    void trainDel(TrainListDTO dto);
    //查询单个消息下面的报名用户
    List<TrainApplyVo> trainJoin(TrainListDTO dto);
    //新增消息
    void trainUpdate(GsTrainDTO dto);


    //更新培训通知表中微信的ticket
    void updateTicket(WinxinTicketDTO dto);

    //培训报名回执
    void trainApply(GsTrainingApplyProfile insert);

    //培训签到回执
    void trainSignup(SignupVo signupVo);

    void trainSignupWithNoCode(SignupDTO dto);
}
