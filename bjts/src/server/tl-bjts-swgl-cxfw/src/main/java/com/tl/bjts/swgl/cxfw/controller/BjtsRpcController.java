package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.dao.CommonMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.*;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.BaseRpcResponse;
import com.tl.bjts.swgl.cxfw.service.ywly.RpcServiceAdpter;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.rpc.TLRpcAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

/**
 * 说明：企业端 RPC 统一入口
 * 说明：路径必须包含 /rpc/ 段，以命中框架 RpcAuthInterceptor 的鉴权规则
 * 说明：写操作走幂等控制（Redis），查询类不落幂等记录
 * 作者：Mamf
 * 日期：2026-11-10
 */
@RestController
@RequestMapping("/bjts/rpc")
public class BjtsRpcController extends TLBaseController {

    private static final Logger logger = LoggerFactory.getLogger(BjtsRpcController.class);

    @Resource
    private CommonMapper commonMapper;

    @Autowired
    private List<RpcServiceAdpter> rpcAdapters;

    /**
     * 企业端 RPC 统一调用入口
     *
     * @param request HTTP 请求
     * @return RPC 响应外层信封
     */
    @RequestMapping(value = "/invoke", method = RequestMethod.POST)
    @TLRpcAuth(value = 0)
    public Object invoke(HttpServletRequest request) throws IOException {

        String bizcode=null;
        BaseRpcResponse rpcBaseResponse;
        try {

            BjtsBaseDTO rpcRequest = getParam(request.getInputStream(), BjtsBaseDTO.class);
            bizcode = rpcRequest.getBizid();

            BjtsRpcBaseRequest rpcBaseRequest = GsonUtils.getDefaultGson().fromJson(rpcRequest.getContent(), BjtsRpcBaseRequest.class);

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            UserInfo nsrxx = commonMapper.getNsrxxByNsrsbh(rpcBaseRequest.getNsrsbh());
            if (nsrxx == null){
                throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "未查询到纳税人信息，请确认税号是否正确？");
            }

            //填充企业信息
            rpcBaseRequest.setDjxh(nsrxx.getDjxh());
            rpcBaseRequest.setQyMc(nsrxx.getNsrmc());
            rpcBaseRequest.setSwjgdm(nsrxx.getSwjgdm());

            /**
             * 以下根据前缀适配更多业务模块，易税云企业端可以根据不同业务功能分配不同的业务前缀，通过前缀区分
             */
            String bizCode = rpcBaseRequest.getBizCode();
            RpcServiceAdpter adapter = rpcAdapters.stream()
                    .filter(it -> it.supports(bizCode))
                    .max(Comparator.comparingInt(it -> it.getBizPrefix().length()))
                    .orElseThrow(() -> new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "不支持的业务功能号：" + bizCode));

            rpcBaseResponse = adapter.doBjtsRequestInvoke(rpcBaseRequest, rpcRequest.getContent());
        }catch (BusinessException e) {
            rpcBaseResponse = BaseRpcResponse.fail(bizcode, e.getCode(), e.getMessage());
        } catch (Exception e) {
            logger.error("系统错误", e);
            rpcBaseResponse = BaseRpcResponse.fail(bizcode, BjtsRpcResultCode.SYSTEM_ERROR.getCode(), e.getMessage());
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        SimpleResult<String> simpleResult = new SimpleResult<>();
        simpleResult.setData(GsonUtils.getDateFormatGson("yyyy-MM-dd HH:mm:ss").toJson(rpcBaseResponse));
        return simpleResult;
    }

}
