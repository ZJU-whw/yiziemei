package com.tl.bjts.swgl.glfw.dao;



import com.tl.bjts.swgl.glfw.model.dto.TrainListDTO;
import com.tl.bjts.swgl.glfw.model.vo.GsTrainingVo;
import com.tl.bjts.swgl.glfw.model.vo.TrainApplyVo;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TlTrainSelfMapper {
    // 查询培训信息列表
    List<GsTrainingVo> findList(TrainListDTO dto);
    // 查询培训信息总数
    Integer findListCount(TrainListDTO dto);

    // 查询报名/签到人数数量
    Integer findPeopleCount(TrainListDTO dto);

    List<TrainApplyVo> findPeople(TrainListDTO dto);
}
