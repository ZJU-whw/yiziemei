package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.domain.*;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDmYwflProfile;
import com.tl.bjts.swgl.glfw.model.dto.JkglZbglDTO;
import com.tl.bjts.swgl.glfw.model.dto.TblListDTO;
import com.tl.bjts.swgl.glfw.service.impl.JkmZbglServiceImpl;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.model.PageInfo;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: Mamf
 * @date: 2022/6/7
 * @description
 */
@RestController
public class JkmZbglController extends TLBaseController{


    @Autowired
    JkmZbglServiceImpl jkmZbglService;

    /**
     * 指标源查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/ds/list")
    public SimpleResult zbyList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        BaseListDTO dto =getParam(request.getInputStream(), BaseListDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryZbyList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    @PostMapping("zbgl/ds/update")
    public SimpleResult zbyUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzDsModel jkglPzDsModel =getParam(request.getInputStream(), JkglPzDsModel.class);
        jkmZbglService.updateZbyData(jkglPzDsModel);
        return rtn;
    }



    @PostMapping("zbgl/ds/del")
    public SimpleResult zbyDelete(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzDsModel jkglPzDsModel =getParam(request.getInputStream(), JkglPzDsModel.class);
        jkmZbglService.delZbyData(jkglPzDsModel);
        return rtn;
    }



    /**
     * 指标表查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/tbl/list")
    public SimpleResult tblList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        TblListDTO dto =getParam(request.getInputStream(), TblListDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryTblList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    @PostMapping("zbgl/tbl/update")
    public SimpleResult tblUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzTblModel jkglPzTblModel =getParam(request.getInputStream(), JkglPzTblModel.class);
        jkmZbglService.updateTblData(jkglPzTblModel);
        return rtn;
    }



    @PostMapping("zbgl/tbl/del")
    public SimpleResult tblDelete(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzTblModel jkglPzTblModel =getParam(request.getInputStream(), JkglPzTblModel.class);
        jkmZbglService.delTblData(jkglPzTblModel);
        return rtn;
    }



    /**
     * 指标项查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/field/list")
    public SimpleResult fieldList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryFieldList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    @PostMapping("zbgl/field/update")
    public SimpleResult fieldUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzMetaModel jkglPzFieldModel =getParam(request.getInputStream(), JkglPzMetaModel.class);
        jkmZbglService.updateFieldData(jkglPzFieldModel);
        return rtn;
    }



    @PostMapping("zbgl/field/del")
    public SimpleResult fieldDelete(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzMetaModel jkglPzFieldModel =getParam(request.getInputStream(), JkglPzMetaModel.class);
        jkmZbglService.delFieldData(jkglPzFieldModel);
        return rtn;
    }




    /**
     * 指标元查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zbu/list")
    public SimpleResult zbuList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryZbuList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    @PostMapping("zbgl/zbu/update")
    public SimpleResult zbuUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbuModel jkglPzZbuModel =getParam(request.getInputStream(), JkglPzZbuModel.class);
        jkmZbglService.updateZbuData(jkglPzZbuModel);
        return rtn;
    }



    @PostMapping("zbgl/zbu/del")
    public SimpleResult zbuDelete(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbuModel jkglPzZbuModel =getParam(request.getInputStream(), JkglPzZbuModel.class);
        jkmZbglService.delZbuData(jkglPzZbuModel);
        return rtn;
    }


    /**
     * 指标查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/list")
    public SimpleResult zbList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryZbList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @PostMapping("zbgl/zb/update")
    public SimpleResult zbUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbModel jkglPzZbModel =getParam(request.getInputStream(), JkglPzZbModel.class);
        jkmZbglService.updateZbData(jkglPzZbModel);
        return rtn;
    }



    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @PostMapping("zbgl/zb/del")
    public SimpleResult zbDelete(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbModel jkglPzZbModel =getParam(request.getInputStream(), JkglPzZbModel.class);
        jkmZbglService.delZbData(jkglPzZbModel);
        return rtn;
    }


    /**
     * 指标异常赋分配置查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/ycff/swjg/list")
    public SimpleResult zbYcffList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryZbYcffList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 指标异常赋分配置
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/ycff/update")
    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public SimpleResult zbYcffUpdateList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbYcffModel jkglPzZbYcffModel =getParam(request.getInputStream(), JkglPzZbYcffModel.class);
        jkmZbglService.updateZbYcffData(jkglPzZbYcffModel);
        return rtn;
    }

    /**
     * 指标异常赋分配置删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/ycff/del")
    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public SimpleResult zbYcffDelList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbYcffModel jkglPzZbYcffModel =getParam(request.getInputStream(), JkglPzZbYcffModel.class);
        jkmZbglService.delZbYcffData(jkglPzZbYcffModel);
        return rtn;
    }


    /**
     * 指标异常赋分税局自定义赋分更新
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/ycff/swjg/update")
    public SimpleResult zbYcffSwjgUpdateList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbYcffSwjgModel ycffSwjgModel =getParam(request.getInputStream(), JkglPzZbYcffSwjgModel.class);
        jkmZbglService.updateYcffSwjgData(ycffSwjgModel);
        return rtn;
    }




    /**
     * 指标参数配置查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/cs/swjg/list")
    public SimpleResult zbCsList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryZbCsList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 指标参数配置
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/cs/update")
    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public SimpleResult zbCsUpdateList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbCsModel jkglPzZbCsModel =getParam(request.getInputStream(), JkglPzZbCsModel.class);
        jkmZbglService.updateZbCsData(jkglPzZbCsModel);
        return rtn;
    }

    /**
     * 指标参数删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/cs/del")
    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    public SimpleResult zbCsDelList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbCsModel jkglPzZbCsModel =getParam(request.getInputStream(), JkglPzZbCsModel.class);
        jkmZbglService.delZbCsData(jkglPzZbCsModel);
        return rtn;
    }


    /**
     * 指标参数自定义更新
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/zb/cs/swjg/update")
    public SimpleResult zbCsSwjgUpdateList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglPzZbCsSwjgModel csSwjgModel =getParam(request.getInputStream(), JkglPzZbCsSwjgModel.class);
        jkmZbglService.updateCsSwjgData(csSwjgModel);
        return rtn;
    }



    /**
     * 企业健康码查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/qyjkm/list")
    public SimpleResult qyjkmList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryQyjkmList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 企业健康码历史查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/qyjkm/list/history")
    public SimpleResult qyjkmHistoryList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryQyjkmHistoryList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 企业健康码明细查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/qyjkm/mx/list")
    public SimpleResult qyjkmMxList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(jkmZbglService.queryQyjkmMxList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 企业健康码配置表查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/qyjkm/pz/list")
    public SimpleResult qyjkmPzList(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        List<JkglPzJkmModel> retScList = jkmZbglService.queryQyjkmpzList(TlConst.TSJSFS_SC);
        List<JkglPzJkmModel> retWmList = jkmZbglService.queryQyjkmpzList(TlConst.TSJSFS_WM);

        Map map = new HashMap();
        map.put("sc",retScList);
        map.put("wm",retWmList);

        rtn.setData(map);
        return rtn;
    }

    /**
     * 企业健康码配置表保存
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("zbgl/qyjkm/pz/save")
    public SimpleResult qyjkmPzSave(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        JkglZbglDTO dto =getParam(request.getInputStream(), JkglZbglDTO.class);

        dto.getSc().addAll(dto.getWm());
        jkmZbglService.updateJkmPzData(dto.getSc());
        return rtn;
    }


    /**
     * 获取业务分类信息
     * @param request
     * @return
     */
    @PostMapping("zbgl/zb/getYwfl")
    public SimpleResult getYwfl(HttpServletRequest request){
        List<JkglDmYwflProfile> list = jkmZbglService.getYwfl();
        SimpleResult<List<JkglDmYwflProfile>> result = new SimpleResult<>();
        result.setData(list);
        return result;
    }


    /**
     * 查询所有数据源的标识和名称
     * @param request
     * @return
     */
    @PostMapping("zbgl/ds/name")
    public SimpleResult getDsName(HttpServletRequest request){
        List<JkglPzDsModel> list = jkmZbglService.queryDsIdAndName();
        SimpleResult<List<JkglPzDsModel>> result = new SimpleResult<>();
        result.setData(list);
        return result;
    }


    /**
     * 查询指定数据源内所有数据表的表名和中文名
     * @param request
     * @return
     */
    @PostMapping("zbgl/tbl/name")
    public SimpleResult getTblName(HttpServletRequest request) throws IOException {
        JkglPzTblModel dto =getParam(request.getInputStream(), JkglPzTblModel.class);
        List<JkglPzTblModel> list = jkmZbglService.queryTblName(dto);
        SimpleResult<List<JkglPzTblModel>> result = new SimpleResult<>();
        result.setData(list);
        return result;
    }

    /**
     * 查询指定数据表内所有数据项的数据项名和中文名
     * @param request
     * @return
     */
    @PostMapping("zbgl/field/name")
    public SimpleResult getFieldName(HttpServletRequest request) throws IOException {
        JkglPzMetaModel dto =getParam(request.getInputStream(), JkglPzMetaModel.class);
        List<JkglPzMetaModel> list = jkmZbglService.queryFieldName(dto);
        SimpleResult<List<JkglPzMetaModel>> result = new SimpleResult<>();
        result.setData(list);
        return result;
    }
}
