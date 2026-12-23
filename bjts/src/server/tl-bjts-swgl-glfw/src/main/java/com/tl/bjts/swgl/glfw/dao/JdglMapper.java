package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfile;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.model.vo.QxSwjgVo;
import com.tl.bjts.swgl.glfw.model.vo.UserInfoVo;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 接单管理
 * 2020-03-09
 */
@Repository
public interface JdglMapper {

    List<UserInfoVo> queryfpglView(Map parmMap);//2.4分片信息查询

    Integer checkJdMode(String swjgDm); //返回退税税务机关的接单方式

    QxSwjgVo getQxswjgVo(String czryDm);

    List<UserInfoVo> queryUsersWithFpgl(Map parmMap);//分片管理获取用户

    List<TlSWJGProfile> querySwjgState(Map<String,String> parmMap); //查询税务机关状态信息

    String selectMaxQdno(@Param("qdno") String qdno);

    int updateTktzsQd(@Param("swjgdm") String swjgdm,@Param("no") String no);

    int updateTktzsQdbh(@Param("swjgdm") String swjgdm,@Param("qdno") String qdno);

    int updateSrthsQd(@Param("swjgdm") String swjgdm,@Param("no") String no);

    int updateSrthsQdbh(@Param("swjgdm") String swjgdm,@Param("qdno") String qdno);

}
