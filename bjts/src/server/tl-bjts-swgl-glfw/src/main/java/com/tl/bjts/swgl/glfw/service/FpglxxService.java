package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.TreeNode;
import com.tl.bjts.swgl.glfw.model.domain.jdgl.TlUserFpglProfile;
import com.tl.bjts.swgl.glfw.model.vo.UserInfoVo;
import com.tl.bjts.swgl.glfw.model.vo.jdgl.JdModeVo;

import java.util.List;
import java.util.Map;


/**
 * @Author：Mamf
 * @Date: 2017/7/17.
 * @Description:
 */
public interface FpglxxService {

    List<UserInfoVo> queryFpglxx(String czryDm, String swjgDm, String zsjgDm, String flgl, String jsMode);//获取分片管理信息

    int addFpglxx(TlUserFpglProfile fpglxx); //新增或修改分片管理信息

    int delteFpglxx(Long id); //删除分片管理信息

    Integer getJdfs(String swjgDm);//获取接单方式

    void addJdMode(JdModeVo jdModeVo); //新增接单方式

    void updateJdMode(JdModeVo jdModeVo);

    JdModeVo getJdModeVo(String swjgDm);

    List<TreeNode> getQxswjgdmList(SysUser u);

    int queryUsersByFpglCount(Map parmMap);//分片管理获取用户总数

    List<UserInfoVo> queryUsersByFpgl(Map<String,String> parmMap);//分片管理获取用户

}
