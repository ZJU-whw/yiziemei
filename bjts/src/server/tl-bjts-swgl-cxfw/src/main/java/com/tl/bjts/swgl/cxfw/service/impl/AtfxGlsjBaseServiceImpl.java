package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.dao.AtfxGlsjBaseMapper;
import com.tl.bjts.swgl.cxfw.dao.AtfxGlsjDataTzModelMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxBaseQycxListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxQyjbxxMetaQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzAddDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzShDTO;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzSpjgEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzTzztEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxQyjbxxLsjlTypeEnum;
import com.tl.bjts.swgl.cxfw.model.enu.YesOrNoStrEnum;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseCzryListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseQycxListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxBgjlBaseVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxBgjlUnitVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxGdxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxJclaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxLsjlFlgldjVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxLsjlQyrdVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxMetaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxSyglVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxXzcfVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxTzListVO;
import com.tl.bjts.swgl.cxfw.redis.CommonRedistHelper;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjAuthService;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjBaseService;
import com.tl.bjts.swgl.cxfw.utils.LockKeyConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.model.SimpleResult;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.rpc.RpcAuthHelper;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import tk.mybatis.mapper.entity.Example;

import java.util.*;

/**
 * @author : sxf
 * @description : 案头分析 接口实现类
 * @date : 2025/10/28 13:39
 */
@Service
public class AtfxGlsjBaseServiceImpl extends TPSysDictTransferDoor implements IAtfxGlsjBaseService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AtfxGlsjBaseServiceImpl.class);

    @Autowired
    private AtfxGlsjBaseMapper atfxGlsjBaseMapper;
    @Autowired
    private AtfxGlsjDataTzModelMapper atfxGlsjDataTzModelMapper;
    @Autowired
    private CommonRedistHelper commonRedistHelper;
    @Autowired
    private IAtfxGlsjAuthService atfxGlsjAuthService;
    @Autowired
    private FetchJobRpcService fetchJobRpcService;
    @Autowired
    private RestTemplate restTemplate;

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxTzListVO> atfxTzList(AtfxTzListDTO dto) {
        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        dto.setCzrySwjgDmLike(TlUtils.getPreSwjgdm(dto.getCzrySwjgDm()));
        List<AtfxTzListVO> list = atfxGlsjBaseMapper.tzListByCzrySwjgDm(dto);
        //字典转换
        this.convertListDefault(list);

        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void atfxTzAdd(AtfxTzAddDTO dto, SysUser user) {
        //日志数据
        String doId = UUID.randomUUID().toString().replace("-", "");
        String logTop = "案头分析-申请";
        String logTip = String.format("czrySwjgdm:%s, czryDm:%s, doId:%s", user.getSwjgDm(), user.getCzryDm(), doId);
        LOGGER.info("{}-start-开始程序，{}，dto:{}", logTop, logTip, GsonUtils.getGsonWithMultiDate().toJson(dto));

        AtfxGlsjDataTzModel model = null;
        try {
            //基础数据校验
            this.checkBaseOfTzAdd(dto);
            String track = LockKeyConst.REDIS_ATFX_ATFXTZ_XJ;
            String sector = dto.getNsrsbh();
            boolean lock = commonRedistHelper.setNx(track, sector, 60, System.currentTimeMillis());
            if (!lock) {
                throw new BusinessException("有其他人正在操作此企业，请稍后重试");
            }
            try {
                //企业
                AtfxBaseQycxListVO qyVo = this.queryQyxx(dto.getNsrsbh());
                //共同分析人员
                AtfxBaseCzryListVO czryVo = this.queryCzry(dto.getFxr2Dm(),user.getCzryDm());
                //越权校验
                this.checkAuthOfTzAdd(dto, qyVo, czryVo, user);

                //构建保存对象
                model = this.buildSaveModelOfTzAdd(dto, qyVo, czryVo, user);

                LOGGER.info("{}-do-执行保存，{}，saveModel:{}", logTop, logTip, GsonUtils.getGsonWithMultiDate().toJson(model));

                //db
                atfxGlsjDataTzModelMapper.insertSelective(model);
            } finally {
                commonRedistHelper.delete(track, sector);
            }
        } catch (Exception e) {
            String errMsg = TlUtils.getErrorMsgV2(e);
            LOGGER.error("{}-error-执行异常，{}，dto:{}, errMsg:{}", logTop, logTip,
                    GsonUtils.getGsonWithMultiDate().toJson(dto), errMsg, e);
            throw e;
        }

        LOGGER.info("{}-end-执行结束，{}，dto:{}, saveModel:{}", logTop, logTip,
                GsonUtils.getGsonWithMultiDate().toJson(dto), GsonUtils.getGsonWithMultiDate().toJson(model));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void tzSh(AtfxTzShDTO dto, SysUser user) {
        //申请数据主键
        String uuid = dto.getUuid();
        //日志数据
        String doId = UUID.randomUUID().toString().replace("-", "");
        String logTop = "案头分析-审批";
        String logTip = String.format("sqUuid:%s, czrySwjgdm:%s, czryDm:%s, doId:%s", uuid, user.getSwjgDm(), user.getCzryDm(), doId);
        LOGGER.info("{}-start-开始程序，{}，dto:{}", logTop, logTip, GsonUtils.getGsonWithMultiDate().toJson(dto));

        AtfxGlsjDataTzModel save = null;
        try {
            AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(uuid);
            //数据校验
            this.checkOfTzSh(dto, user, model);
            String track = LockKeyConst.REDIS_ATFX_ATFXTZ_SP;
            String sector = uuid;
            boolean lock = commonRedistHelper.setNx(track, sector, 60, System.currentTimeMillis());
            if (!lock) {
                throw new BusinessException("有其他人正在操作此企业，请稍后重试");
            }
            try {
                //获取到锁再次基础校验
                this.checkOfTzSh(dto, user, model);
                //构建保存数据
                save = new AtfxGlsjDataTzModel();
                save.setUuid(uuid);
                save.setSprDm(user.getCzryDm());
                save.setSprMc(user.getCzryMc());
                if (Objects.equals(AtfxGlsjDataTzSpjgEnum.同意.getCode(), dto.getSpjg())) {
                    save.setTzzt(AtfxGlsjDataTzTzztEnum.数据准备.getCode());
                    save.setSpyj(AtfxGlsjDataTzSpjgEnum.同意.getMsg());
                } else {
                    save.setTzzt(AtfxGlsjDataTzTzztEnum.已取消.getCode());
                    save.setSpyj(AtfxGlsjDataTzSpjgEnum.不同意.getMsg());
                }
                Date date = new Date();
                save.setSprq(date);
                save.setUptime(date);
                save.setSpjg(dto.getSpjg());

                LOGGER.info("{}-do-执行保存，{}，saveModel:{}", logTop, logTip, GsonUtils.getGsonWithMultiDate().toJson(save));

                atfxGlsjDataTzModelMapper.updateByPrimaryKeySelective(save);
                if (Objects.equals(YesOrNoStrEnum.是.getCode(), dto.getSpjg())){
                    AtfxGlsjBaseServiceImpl proxy = (AtfxGlsjBaseServiceImpl)AopContext.currentProxy();
                    proxy.startAtfxJob(save);
                }
            } finally {
                commonRedistHelper.delete(track, sector);
            }
        } catch (Exception e) {
            String errMsg = TlUtils.getErrorMsgV2(e);
            LOGGER.error("{}-error-执行异常，{}，dto:{}, errMsg:{}", logTop, logTip,
                    GsonUtils.getGsonWithMultiDate().toJson(dto), errMsg, e);
            throw e;
        }

        LOGGER.info("{}-end-执行结束，{}，dto:{}, saveModel:{}", logTop, logTip,
                GsonUtils.getGsonWithMultiDate().toJson(dto), GsonUtils.getGsonWithMultiDate().toJson(save));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void tzJs(UuidDTO dto, SysUser user) {

        String uuid = dto.getUuid();
        //日志数据
        String doId = UUID.randomUUID().toString().replace("-", "");
        String logTop = "案头分析-结束";
        String logTip = String.format("sqUuid:%s, czrySwjgdm:%s, czryDm:%s, doId:%s", uuid, user.getSwjgDm(), user.getCzryDm(), doId);
        LOGGER.info("{}-start-开始程序，{}，dto:{}", logTop, logTip, GsonUtils.getGsonWithMultiDate().toJson(dto));

        try {
            AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(uuid);
            //数据校验
            this.checkOfTzJs(user, model);
            String track = LockKeyConst.REDIS_ATFX_ATFXTZ_SP;
            String sector = uuid;
            boolean lock = commonRedistHelper.setNx(track, sector, 60, System.currentTimeMillis());
            if (!lock) {
                throw new BusinessException("有其他人正在操作此企业，请稍后重试");
            }
            try {

                AtfxGlsjBaseServiceImpl currentProxy = (AtfxGlsjBaseServiceImpl)AopContext.currentProxy();
                currentProxy.processAtfxJs(user, model, uuid);

                LOGGER.info("{}-do-执行结束，{}", logTop, logTip);
            } finally {
                commonRedistHelper.delete(track, sector);
            }
        } catch (Exception e) {
            String errMsg = TlUtils.getErrorMsgV2(e);
            LOGGER.error("{}-error-执行异常，{}，dto:{}, errMsg:{}", logTop, logTip,
                    GsonUtils.getGsonWithMultiDate().toJson(dto), errMsg, e);
            throw e;
        }
    }

    @Transactional
    public void processAtfxJs(SysUser user,AtfxGlsjDataTzModel model,String uuid){
        //获取到锁再次基础校验
        this.checkOfTzJs(user, model);

        deleteClearReportResult(uuid);
        //构建保存数据
        AtfxGlsjDataTzModel save = new AtfxGlsjDataTzModel();
        save.setUuid(uuid);
        save.setTzzt(AtfxGlsjDataTzTzztEnum.已发放.getCode());
        save.setUptime(new Date());

        atfxGlsjDataTzModelMapper.updateByPrimaryKeySelective(save);
    }

    private void deleteClearReportResult(String uuid) {
        Map<String,String> map = new HashMap();
        map.put("uuid",uuid);
        String url = "http://bjts.swgl.sszj/sszj/rpc/clearAtfxReport";
        url = RpcAuthHelper.attachUrl(url);
        String resopnseStr = restTemplate.postForEntity(url,new Gson().toJson(map),String.class).getBody();
        Gson gson = new Gson();
        SimpleResult rtn = gson.fromJson(resopnseStr,SimpleResult.class);
        if(rtn != null && rtn.getCode() != 0){
            throw new BusinessException(rtn.getMsg());
        }

    }

    @Async
    public void startAtfxJob(AtfxGlsjDataTzModel save){
        fetchJobRpcService.executeAtfxJobByUuid(save.getUuid());
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxBaseQycxListVO> queryBaseQycxList(AtfxBaseQycxListDTO dto) {
        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxBaseQycxListVO> list = atfxGlsjBaseMapper.baseQycxList(dto);
        this.convertListDefault(list);
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<AtfxBaseCzryListVO> queryBaseCzryList(String czrySwjgDm, String czryDm) {
        if (StringUtils.isBlank(czrySwjgDm)) {
            return new ArrayList<>();
        }
        return atfxGlsjBaseMapper.queryCzryList(czrySwjgDm, null, czryDm);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public AtfxQyjbxxMetaVO qyjbxxMeta(AtfxQyjbxxMetaQueryDTO dto) {

        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        //基础校验
        this.checkForQyjbxxMeta(model, dto);
        //查询基础数据
        AtfxQyjbxxMetaVO rtn = this.queryBaseForQyjbxxMeta(model);
        String selAttrCount = dto.getSelAttrCount();
        if (null == rtn || !YesOrNoStrEnum.是.getCode().equals(selAttrCount)) {
            return rtn;
        }

        //查询历史记录
        rtn.setLsjlMeta(queryLsjlMeta(model));

        String djxh = model.getDjxh();
        //查询股东信息数量
        rtn.setGdxxAllSize(atfxGlsjBaseMapper.queryJcxxGdxxCount(djxh));
        PageHelper.startPage(1, 1);
        List<AtfxQyjbxxGdxxVO> gdxxList = atfxGlsjBaseMapper.queryJcxxGdxxList(djxh);
        if (!CollectionUtils.isEmpty(gdxxList)) {
            rtn.setZdgdXm(gdxxList.get(0).getTzfhhhrmc());
        }
        //查询变更信息数量
        rtn.setBgjlAllSize(atfxGlsjBaseMapper.queryJcxxBgjlCount(djxh, null));
        //查询三员关联数量
        rtn.setSyglAllSize(atfxGlsjBaseMapper.queryJcxxSyglCount(djxh));
        //查询稽查立案数量
        rtn.setJclaAllSize(atfxGlsjBaseMapper.queryJcxxJclaCount(djxh));
        //查询行政处罚数量
        rtn.setXzcfAllSize(atfxGlsjBaseMapper.queryJcxxXzcfCount(djxh));
        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxQyjbxxGdxxVO> queryQyjbxxGdxxList(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("不能查看当前数据");
        }

        String djxh = model.getDjxh();
        List<AtfxQyjbxxGdxxVO> list = atfxGlsjBaseMapper.queryJcxxGdxxList(djxh);
        //字典转换
        this.convertOfAtfxQyjbxxGdxxVoList(list);
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxQyjbxxBgjlBaseVO> queryQyjbxxBgjlList(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("不能查看当前数据");
        }

        String djxh = model.getDjxh();
        List<AtfxQyjbxxBgjlBaseVO> list = atfxGlsjBaseMapper.queryJcxxBgjlList(djxh, null);
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxQyjbxxSyglVO> queryQyjbxxSyglList(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("不能查看当前数据");
        }

        String djxh = model.getDjxh();
        List<AtfxQyjbxxSyglVO> list = atfxGlsjBaseMapper.queryJcxxSyglList(djxh);
        this.convertListDefault(list);
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxQyjbxxJclaVO> queryQyjbxxJclaList(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("不能查看当前数据");
        }

        String djxh = model.getDjxh();
        List<AtfxQyjbxxJclaVO> list = atfxGlsjBaseMapper.queryJcxxJclaList(djxh);
        this.convertListDefault(list);
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxQyjbxxXzcfVO> queryQyjbxxXzcfList(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("不能查看当前数据");
        }

        String djxh = model.getDjxh();
        List<AtfxQyjbxxXzcfVO> list = atfxGlsjBaseMapper.queryJcxxXzcfList(djxh);
        return list;
    }


    /**------------------------------ Transactional ------------------------------*/


    /**-------------------------------- private methods ----------------------------------*/

    /**
     * 新增申请基础校验
     * @param dto
     */
    private void checkBaseOfTzAdd(AtfxTzAddDTO dto) {
        //校验起止时间关系
        if (dto.getFxqz().before(dto.getFxqq())) {
            throw new BusinessException("【分析期止】不能在【分析期起】之前");
        }
    }



    /**
     * 根据纳税人识别号查询企业数据
     * @param nsrsbh
     * @return
     */
    private AtfxBaseQycxListVO queryQyxx(String nsrsbh) {
        if (StringUtils.isBlank(nsrsbh)) {
            return null;
        }
        AtfxBaseQycxListDTO baseQycxListDto = new AtfxBaseQycxListDTO();
        baseQycxListDto.setNsrsbh(nsrsbh);
        List<AtfxBaseQycxListVO> listVo = atfxGlsjBaseMapper.baseQycxList(baseQycxListDto);
        AtfxBaseQycxListVO vo = CollectionUtils.isEmpty(listVo) ? null : listVo.get(0);
        return vo;
    }

    /**
     * 根据操作人员代码，查询具体人员信息
     * @param czryDm 共同分析人员代码
     * @param czryDm 操作人员代码
     * @return
     */
    private AtfxBaseCzryListVO queryCzry(String gtfxryDm, String czryDm) {
        if (StringUtils.isBlank(gtfxryDm)) {
            return null;
        }
        List<AtfxBaseCzryListVO> list = atfxGlsjBaseMapper.queryCzryList(null, gtfxryDm,czryDm);
        return CollectionUtils.isEmpty(list) ? null : list.get(0);
    }

    /**
     * 新增时权限等校验
     * @param dto
     * @param qyVo
     * @param czryVo
     * @param user
     */
    private void checkAuthOfTzAdd(AtfxTzAddDTO dto, AtfxBaseQycxListVO qyVo,
                                  AtfxBaseCzryListVO czryVo, SysUser user) {

        String czrySwjgDm = user.getSwjgDm();
        //校验企业
        //是否存在
        if (null == qyVo) {
            throw new BusinessException("企业不存在");
        }
        //税务机关关系校验
        String czryQxSwjgDm = TlUtils.getPreSwjgdm(user.getSwjgDm());
        if (!qyVo.getSwjgdm().startsWith(czryQxSwjgDm)) {
            throw new BusinessException("该企业的税务机关代码与当前用户所属权限税务机关代码不相符");
        }

        //校验共同分析人员
        //是否存在
        String gtfxryDm = dto.getFxr2Dm();
        if (StringUtils.isNotBlank(gtfxryDm)) {
            if (null == czryVo) {
                throw new BusinessException("共同分析人员不存在");
            }
            //税务机关关系校验
            if (!Objects.equals(czrySwjgDm, czryVo.getSwjgDm())) {
                throw new BusinessException("共同分析人员与当前登陆人非同一个税务机关");
            }
        }
        //校验是否存在未完结的申请数据
        Example example = new Example(AtfxGlsjDataTzModel.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("djxh", qyVo.getDjxhJs())
                .andNotEqualTo("tzzt", AtfxGlsjDataTzTzztEnum.已取消.getCode())
                .andNotEqualTo("tzzt", AtfxGlsjDataTzTzztEnum.已发放.getCode());
        int count = atfxGlsjDataTzModelMapper.selectCountByExample(example);
        if (count > 0) {
            throw new BusinessException("该企业已存在未完结的申请数据");
        }
    }

    /**
     * 构建新增申请数据保存对象
     * @param dto
     * @param qyVo
     * @param czryVo
     * @param user
     * @return
     */
    private AtfxGlsjDataTzModel buildSaveModelOfTzAdd(AtfxTzAddDTO dto, AtfxBaseQycxListVO qyVo,
                                  AtfxBaseCzryListVO czryVo, SysUser user) {
        AtfxGlsjDataTzModel model = new AtfxGlsjDataTzModel();
        model.setUuid(UUID.randomUUID().toString().replace("-", ""));
        model.setTzzt(AtfxGlsjDataTzTzztEnum.待审批.getCode());
        Date date = new Date();
        //当前登录人员相关
        model.setCzrySwjgDm(user.getSwjgDm());
        model.setCjrDm(user.getCzryDm());
        model.setCjrMc(user.getCzryMc());
        model.setSqrDm(user.getCzryDm());
        model.setSqrMc(user.getCzryMc());
        //企业相关
        model.setQySwjgDm(qyVo.getSwjgdm());
        model.setNsrsbh(qyVo.getNsrsbh());
        model.setNsrmc(qyVo.getNsrmc());
        model.setDjxh(qyVo.getDjxhJs());
        model.setCkhwtmsjsffDm(qyVo.getJsmode());
        //共同分析人员
        if (null != czryVo) {
            model.setFxr2Dm(czryVo.getCzryDm());
            model.setFxr2Mc(czryVo.getCzryMc());
        }
        //日期相关
        model.setFxqq(dto.getFxqq());
        model.setFxqz(dto.getFxqz());
        model.setSqrq(date);
        model.setCrtime(date);
        model.setUptime(date);

        return model;
    }

    /**
     * 台账审核校验
     * @param dto
     * @param user
     * @param model
     */
    private void checkOfTzSh(AtfxTzShDTO dto, SysUser user, AtfxGlsjDataTzModel model) {
        //校验数据是否存在
        if (null == model) {
            throw new BusinessException("该分析数据已不存在");
        }

        //校验状态
        if (!Objects.equals(AtfxGlsjDataTzTzztEnum.待审批.getCode(), model.getTzzt())) {
            throw new BusinessException("非待审批的数据，不能进行审批");

        }

        //校验是否税务机关越权
        if (!Objects.equals(model.getCzrySwjgDm(), user.getSwjgDm())) {
            throw new BusinessException("非当前人员所在税务机关的数据，不能审批");
        }
    }

    /**
     * 台账结束校验
     * @param user
     * @param model
     */
    private void checkOfTzJs(SysUser user, AtfxGlsjDataTzModel model) {
        //校验数据是否存在
        if (null == model) {
            throw new BusinessException("该分析数据已不存在");
        }

        //校验状态
        if (!Objects.equals(AtfxGlsjDataTzTzztEnum.案头分析.getCode(), model.getTzzt())
            && !Objects.equals(AtfxGlsjDataTzTzztEnum.出具报告.getCode(), model.getTzzt())) {
            throw new BusinessException("非案头分析或出具报告状态的流程，不能进行结束操作");

        }

        String ckFlag = atfxGlsjAuthService.atfxtzAuthCk(model, user);
        if (!Objects.equals(YesOrNoStrEnum.是.getCode(),ckFlag)) {
            throw new BusinessException("操作权限不足");
        }
    }

    /**
     * 企业基本信息元数据查询基本校验
     * @param model
     * @param dto
     */
    private void checkForQyjbxxMeta(AtfxGlsjDataTzModel model, AtfxQyjbxxMetaQueryDTO dto) {
        //存在性校验
        if (null ==  model) {
            throw new BusinessException("数据不存在");
        }

        //状态校验
        if (!AtfxGlsjDataTzTzztEnum.CK_LIST.contains(model.getTzzt())) {
            throw new BusinessException("当前数据状态不允许查看");
        }

        //通用校验
        SysUser user = new SysUser();
        user.setCzryDm(dto.getCzryDm());
        String ckFlag = atfxGlsjAuthService.atfxtzAuthCk(model, user);
        if (!Objects.equals(YesOrNoStrEnum.是.getCode(),ckFlag)) {
            throw new BusinessException("当前数据不允许查看");
        }

    }

    /**
     * 查询基本信息
     * @param model
     * @return
     */
    private AtfxQyjbxxMetaVO queryBaseForQyjbxxMeta(AtfxGlsjDataTzModel model) {
        String djxh = model.getDjxh();
        AtfxQyjbxxMetaVO rtn = atfxGlsjBaseMapper.queryQyjbxxMeta(djxh);
        if (null == rtn) {
            return rtn;
        }
        //赋值分类管理等级
        rtn.setFlgldj(atfxGlsjBaseMapper.queryQyjbxxFlgldj(djxh));
        //赋值一般纳税人认定时间
        rtn.setYbnsrrdsj(atfxGlsjBaseMapper.queryQyjbxxYbnsrrdsj(djxh));
        return rtn;
    }

    /**
     * 查询企业基础信息-历史记录数据
     * @param model
     * @return
     */
    private AtfxQyjbxxMetaVO.LsjlMeta queryLsjlMeta(AtfxGlsjDataTzModel model) {
        String djxh = model.getDjxh();
        AtfxQyjbxxMetaVO.LsjlMeta rtn = new AtfxQyjbxxMetaVO.LsjlMeta(true);
        //处理变更记录类
        //查询全量变更记录数据
        List<AtfxQyjbxxBgjlBaseVO> bgjlBaseVOList = atfxGlsjBaseMapper.queryJcxxBgjlList(djxh, null);
        AtfxQyjbxxBgjlUnitVO bgjlUnitVo = null;
        for (AtfxQyjbxxBgjlBaseVO bgjl : bgjlBaseVOList) {
            String dm = bgjl.getBgxmDm();
            AtfxQyjbxxLsjlTypeEnum enu = AtfxQyjbxxLsjlTypeEnum.getByDm(dm);
            if (null == enu) {
                continue;
            }
            bgjlUnitVo = rtn.getBgjlUnitMap().get(enu.getCode());
            bgjlUnitVo.getList().add(bgjl);
            bgjlUnitVo.setAllSize(bgjlUnitVo.getAllSize() + 1);
        }

        //处理分类管理等级
        List<AtfxQyjbxxLsjlFlgldjVO> flgldjList = atfxGlsjBaseMapper.queryJcxxFlgldjList(djxh);
        rtn.getFlgldj().setList(flgldjList);
        rtn.getFlgldj().setAllSize(flgldjList.size());

        //处理企业认定
        List<AtfxQyjbxxLsjlQyrdVO> qyrdList = atfxGlsjBaseMapper.queryJcxxQyrdList(djxh);
        rtn.getYbnsrrdsj().setList(qyrdList);
        rtn.getYbnsrrdsj().setAllSize(qyrdList.size());

        return rtn;
    }

    /**
     * 校验当前数据是否支持查看
     * @param model
     * @param czyrDm
     * @return
     */
    private boolean checkAuthCk(AtfxGlsjDataTzModel model, String czyrDm) {
        SysUser user = new SysUser();
        user.setCzryDm(czyrDm);
        String ckFlag = atfxGlsjAuthService.atfxtzAuthCk(model, user);
        return YesOrNoStrEnum.是.getCode().equals(ckFlag);
    }

    /**
     * 股东信息列表查询字典转换
     * @param list
     */
    private void convertOfAtfxQyjbxxGdxxVoList(List<AtfxQyjbxxGdxxVO> list) {
        //默认字典转换
        this.convertListDefault(list);
    }

    /**
     * 默认的字典转换
     * @param list
     */
    private void convertListDefault(List<?> list) {
        AtfxGlsjBaseServiceImpl proxy = (AtfxGlsjBaseServiceImpl) AopContext.currentProxy();
        proxy.transferDictCode2Name(list);
    }

}
