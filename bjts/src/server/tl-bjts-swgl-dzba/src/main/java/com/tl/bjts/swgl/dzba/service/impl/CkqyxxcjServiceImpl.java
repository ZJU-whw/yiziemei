package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.dao.profile.JkglZlcjJgbProfileMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.Enum.XxcjlxEnum;
import com.tl.bjts.swgl.dzba.model.domain.JkglZlcjJgbProfile;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.dto.ckqyxxcj.CkqyxxcjSubmitDTO;
import com.tl.bjts.swgl.dzba.service.ICkqyxxcjService;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author : likun
 * @description : 出口企业信息采集服务实现类
 * @date : 2024/12/2 10:17
 */
@Service
public class CkqyxxcjServiceImpl implements ICkqyxxcjService {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private CommonService commonService;
    @Autowired
    private JkglZlcjJgbProfileMapper jkglZlcjJgbProfileMapper;
    @Override
    public void submitCkqyxxcj(String nsrsbh, String contentRequest, String transno) {
        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]报送出口企业信息采集信息,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        CkqyxxcjSubmitDTO submitDto = GsonUtils.getDefaultGson().fromJson(contentRequest,new TypeToken<CkqyxxcjSubmitDTO>(){}.getType());
        if (submitDto == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]报送出口企业信息采集信息,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-报送出口企业信息采集信息-请求参数:{}", transno, nsrsbh, contentRequest);
        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null){
            throw new BusinessException(nsrsbh + "对应的纳税人信息在电子税务局不存在");
        }
        // 登记序号
        String djxh = nsrxx.getDjxh();
        if (StringUtils.isBlank(djxh)) {
            throw new BusinessException(nsrsbh + "对应的纳税人信息未获取到登记序号");
        }

        JkglZlcjJgbProfile query = new JkglZlcjJgbProfile();
        query.setDjxh(new BigDecimal(djxh));
        JkglZlcjJgbProfile result = jkglZlcjJgbProfileMapper.selectByPrimaryKey(query);

        JkglZlcjJgbProfile insertOrUpdateJkglZlcjJgb = new JkglZlcjJgbProfile();
        // 新增资料采集表数据标志  true:新增  false:更新
        Boolean insertFlag = true;
        if (result != null) {
            insertFlag = false;
            TlBeanUtils.copyPropertiesIgnoreNull(result, insertOrUpdateJkglZlcjJgb);
        } else {
            insertOrUpdateJkglZlcjJgb.setDjxh(new BigDecimal(djxh));
        }
        TlBeanUtils.copyPropertiesIgnoreNull(submitDto, insertOrUpdateJkglZlcjJgb);
        // 设置采集类型
        insertOrUpdateJkglZlcjJgb.setCjlx(XxcjlxEnum.CKQYXXCJ.getCode());
        // 赋值数据更新时间，可用于报送时间
        insertOrUpdateJkglZlcjJgb.setSjgxSj(new Date());
        if (insertFlag) {
            jkglZlcjJgbProfileMapper.insertSelective(insertOrUpdateJkglZlcjJgb);
        } else {
            jkglZlcjJgbProfileMapper.updateByPrimaryKeySelective(insertOrUpdateJkglZlcjJgb);
        }
        LOGGER.info("流水号:{},nsrsbh:{}-报送出口企业信息采集信息结束", transno, nsrsbh);
    }
}
