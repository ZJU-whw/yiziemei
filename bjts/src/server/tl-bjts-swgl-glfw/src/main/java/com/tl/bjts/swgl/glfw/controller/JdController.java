package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.exception.BusinessMsgCons;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.TreeNode;
import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfile;
import com.tl.bjts.swgl.glfw.model.domain.jdgl.TlUserFpglProfile;
import com.tl.bjts.swgl.glfw.model.vo.UserInfoVo;
import com.tl.bjts.swgl.glfw.model.vo.common.SysDictVO;
import com.tl.bjts.swgl.glfw.model.vo.jdgl.JdModeVo;
import com.tl.bjts.swgl.glfw.service.FpglxxService;
import com.tl.bjts.swgl.glfw.service.SysBaseService;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Type;
import java.util.*;

/**
 * 作者:     李坤
 * 创建时间： 2020-03-09
 * 描述：     接单管理控制器
 */
@RestController
public class JdController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(NoticeController.class);

    public static final Type TYPE = new TypeToken<Map<String, String>>() {
    }.getType();

    @Autowired
    CommonService commonService;

    @Autowired
    SysBaseService sysBaseService;

    @Autowired
    FpglxxService fpglxxService;

    @RequestMapping("sys/swjg/view")
    public SimpleResult querySWJG(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,Map.class);
        String swjgDm= TlUtils.readNullToEmpty(pramMap.get("swjgDm"));
        String swjgBz= TlUtils.readNullToEmpty(pramMap.get("swjgBz"));
        SysUser user = commonService.getCurrentUser();
        if(StringUtils.isBlank(swjgDm)){
            swjgDm=user.getSwjgDm();
        }
        List<TlSWJGProfile> list = sysBaseService.getSwjgxxByParDm(swjgDm, swjgBz);
        Map<String,Object> map=new HashMap<>();
        map.put("total",list.size());
        map.put("swjgs",list);
        rtn.setMsg("OK");
        rtn.setData(map);
        return rtn;
    }

    @RequestMapping("/fpgl/view")
    public SimpleResult queryFpgl(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,Map.class);
        String czryDm=StringUtils.trimToEmpty(pramMap.get("czryDm"));
        String zsjgDm=StringUtils.trimToEmpty(pramMap.get("zsjgDm"));
        String flgl=StringUtils.trimToEmpty(pramMap.get("flgl"));
        String jsMode=StringUtils.trimToEmpty(pramMap.get("jsMode"));

        SysUser user = commonService.getCurrentUser();
        String  swjgDm=user.getSwjgDm();
        String  qxSwjg=StringUtils.isBlank(user.getQxSwjg())?swjgDm:user.getQxSwjg();
//        if(user.getYhlx().equals("90")) {//如果是超级管理员登录，可查看所有信息
//            swjgDm = "";
//        }
        List<UserInfoVo> list = fpglxxService.queryFpglxx(czryDm,qxSwjg,zsjgDm,flgl,jsMode);
        Integer jdfs = fpglxxService.getJdfs(swjgDm);
        Map<String,Object> map=new HashMap<>();
        map.put("total",list.size());
        map.put("fpgls",list);
        map.put("jdfs",jdfs);
        rtn.setMsg("OK");
        rtn.setData(map);

        return rtn;
    }

     /*
     * 接单人维护权限税务机关代码树
     * @param request
     * @return
     * @throws Exception
     */

    @RequestMapping("/fpgl/view/swjgdm")
    public SimpleResult queryfpglSwjgTree(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        SysUser user = commonService.getCurrentUser();
        List<TreeNode> vo=fpglxxService.getQxswjgdmList(user);
        rtn.setData(vo);
        return rtn;
    }

   // @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @RequestMapping("/user/view")
    public SimpleResult queryUsers(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());
        String czryDm=StringUtils.trimToEmpty(pramMap.get("czryDm"));
        String czryMc=StringUtils.trimToEmpty(pramMap.get("czryMc"));
        String fpbz=StringUtils.trimToEmpty(pramMap.get("fpbz"));

        SysUser user = commonService.getCurrentUser();
        String  swjgDm=user.getSwjgDm();
//        if(user.getYhlx().equals("90")){//如果是超级管理员登录，可查看所有信息
//            swjgDm="";
//        }

        pramMap.put("czryDm",czryDm);
        pramMap.put("czryMc",czryMc);
        String qxSwjg= StringUtils.isNotBlank(user.getQxSwjg())?user.getQxSwjg():swjgDm; //根据权限税务机关控制
        pramMap.put("swjgDm",TlUtils.getPreSwjgdm(qxSwjg));
        pramMap.put("fpbz",fpbz);

//        int total=fpglxxService.queryUsersByFpglCount(pramMap);
        logger.info("【queryUsers】："+pramMap);
        PageHelper.startPage(Integer.parseInt(pramMap.get("pageNo")), Integer.parseInt(pramMap.get("pageSize")));
        List<UserInfoVo> list=fpglxxService.queryUsersByFpgl(pramMap);
        if(list==null){
            list=new ArrayList<>();
        }
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

   // @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @RequestMapping("/fpgl/update")
    public SimpleResult addFpglxx(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,TYPE);

        String czryDm=StringUtils.trimToEmpty(pramMap.get("czryDms"));
        String zsjgDm=StringUtils.trimToEmpty(pramMap.get("zsjgDm"));
        String flgl=StringUtils.trimToEmpty(pramMap.get("flgl"));
        String jsMode=StringUtils.trimToEmpty(pramMap.get("jsMode"));
        String qybz=StringUtils.trimToEmpty(pramMap.get("qybz"));

        String limitSc=StringUtils.trimToEmpty(pramMap.get("limitSc"));
        String limitWm=StringUtils.trimToEmpty(pramMap.get("limitWm"));
        String limitQt=StringUtils.trimToEmpty(pramMap.get("limitQt"));
        String cntSc=StringUtils.trimToEmpty(pramMap.get("cntSc"));
        String cntWm=StringUtils.trimToEmpty(pramMap.get("cntWm"));
        String cntQt=StringUtils.trimToEmpty(pramMap.get("cntQt"));

        SysUser user = commonService.getCurrentUser();
        String  swjgDm=StringUtils.trimToEmpty(pramMap.get("swjgDm"));

        Long id=0L;
        String strID=pramMap.get("id");
        if(StringUtils.isNotBlank(strID)){
            id=Long.valueOf(strID);
        }else if(StringUtils.isNotBlank(czryDm)&&StringUtils.isNotBlank(swjgDm)
                &&StringUtils.isNotBlank(zsjgDm)){//8.22增加判断是否存在
            List<UserInfoVo> vos = fpglxxService.queryFpglxx(czryDm, null, null, null, null);
            if(vos!=null&&vos.size()>0){
                logger.info(BusinessMsgCons
                        .getLoggerInfo(this.getClass(),"addFpglxx","相同czryDm, swjgDm存在多条"));
                throw new BusinessException(BusinessMsgCons.CONTROLLER_ADDFPGLXX_REDUP);
            }
        }

        TlUserFpglProfile obj=new TlUserFpglProfile();
        obj.setId(id);
        obj.setCzryDm(czryDm);
        obj.setZsjgDmSet(zsjgDm);
        obj.setFlglSet(flgl);
        obj.setJsmodeSet(jsMode);
        obj.setQybz(qybz);
        obj.setCrtime(new Date());
        obj.setCrname(user.getCzryDm());

        obj.setUptime(new Date());
        obj.setUpname(user.getCzryDm());

        if(!"".equals(limitSc)){
            obj.setLimitSc(Long.valueOf(limitSc));
        }
        if(!"".equals(limitWm)){
            obj.setLimitWm(Long.valueOf(limitWm));
        }
        if(!"".equals(limitQt)){
            obj.setLimitQt(Long.valueOf(limitQt));
        }
        if(!"".equals(cntSc)){
            obj.setCntSc(Long.valueOf(cntSc));
        }
        if(!"".equals(cntWm)){
            obj.setCntWm(Long.valueOf(cntWm));
        }
        if(!"".equals(cntQt)){
            obj.setCntQt(Long.valueOf(cntQt));
        }
        if(!"".equals(swjgDm)){
            obj.setSwjgDm(swjgDm);
        }else{ // 若没有值时候，默认为上级税务机关代码 2019-02-12
            obj.setSwjgDm(user.getSwjgDm());
        }

        logger.info("【addFpglxx】："+obj);
        fpglxxService.addFpglxx(obj);

        rtn.setMsg("OK");
        return rtn;
    }

 //   @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @PostMapping("fpgl/mode/view")
    public SimpleResult<JdModeVo> modeView(HttpServletRequest request) throws Exception{
        SimpleResult<JdModeVo> rtn = new SimpleResult<>();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        logger.info("【fpgl/mode/view】，请求参数："+reqStr);
        Map<String,String> paramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());
        String swjgDm=StringUtils.trimToEmpty(paramMap.get("swjgDm"));
        if(StringUtils.isBlank(swjgDm)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        JdModeVo vo = fpglxxService.getJdModeVo(swjgDm);
        rtn.setData(vo);
        return rtn;
    }

    @RequestMapping("/swjg/state/view")
    public SimpleResult querySwjgState(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());
        if(pramMap==null){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String swjgDm=TlUtils.readNullToEmpty(pramMap.get("swjgDm"));
        if("".equals(swjgDm)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        pramMap.put("swjgDm",swjgDm);

        logger.info("【querySwjgState】："+pramMap);
        List<TlSWJGProfile> list = sysBaseService.querySwjgState(pramMap);


        Map<String,Object> map=new HashMap<>();
        map.put("total",list.size());
        map.put("swjgs",list);

        rtn.setMsg("OK");
        rtn.setData(map);

        return rtn;
    }

  //  @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @PostMapping("fpgl/mode/update")
    public SimpleResult modeUpdate(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        logger.info("【fpgl/mode/update】，请求参数："+reqStr);
        JdModeVo vo = new Gson().fromJson(reqStr,JdModeVo.class);
        Long id = vo.getId();
        if(id==null){
            fpglxxService.addJdMode(vo);
        }else{
            fpglxxService.updateJdMode(vo);
        }
        return rtn;
    }

    @RequiresRoles(logical= Logical.OR,value={"super","admin"})
    @RequestMapping("/fpgl/del")
    public SimpleResult delFpglxx(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();

        String reqStr = CommonUtils.readStreamString(request.getInputStream());

        Map<String,String> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());

        Long id;
        String strID=pramMap.get("id");
        if(StringUtils.isBlank(strID)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        id=Long.valueOf(strID);
        fpglxxService.delteFpglxx(id);

        rtn.setMsg("OK");
        return rtn;
    }

    /**
     * 根据字典类型获取字典信息
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("sys/getDictInfo")
    public SimpleResult getDictInfo(HttpServletRequest request) throws Exception{
        SimpleResult rtn = new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,Map.class);
        List<SysDictVO> list = sysBaseService.getDictInfoByDtype(pramMap);
        rtn.setData(list);
        return rtn;
    }

}
