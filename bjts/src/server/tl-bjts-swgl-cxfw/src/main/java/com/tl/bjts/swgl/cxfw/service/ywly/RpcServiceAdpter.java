package com.tl.bjts.swgl.cxfw.service.ywly;

import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.BjtsRpcBaseRequest;
import com.tl.bjts.swgl.cxfw.model.BjtsBizCodeEnum;
import com.tl.bjts.swgl.cxfw.model.BjtsRpcResultCode;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.BaseRpcResponse;
import com.tl.bjts.swgl.cxfw.redis.IdempotentHelper;
import com.tl.common.ext.exception.TlBusinessException;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 说明：企业端 RPC 业务分发服务
 * 作者：Mamf
 * 日期：2026-11-10
 */
@Service
public abstract class RpcServiceAdpter {

    private static final Logger LOGGER = LoggerFactory.getLogger(RpcServiceAdpter.class);

    @Resource
    protected IdempotentHelper idempotentHelper;

    public abstract String getBizPrefix();

    /**
     * 按功能号分发执行
     *
     * @param bizCode 功能号枚举
     * @param request 请求外层信封
     * @return 业务数据（JSON 字符串）
     */
    public abstract String dispatch(BjtsBizCodeEnum bizCode, BjtsRpcBaseRequest request,String content);

    /**
     * 是否由本实现类处理该功能号
     */
    public boolean supports(String bizCode) {
        return StringUtils.isNotBlank(bizCode)
                && bizCode.startsWith(getBizPrefix());
    }


    public BaseRpcResponse doBjtsRequestInvoke(BjtsRpcBaseRequest baseRequest, String content) {
        String bizCode=baseRequest.getBizCode();
        try {
            // 2. 功能号识别
            BjtsBizCodeEnum bizCodeEnum = BjtsBizCodeEnum.getByCode(bizCode);
            if (bizCodeEnum == null) {
                throw new BusinessException(BjtsRpcResultCode.PARAM_ERROR.getCode(), "不支持的功能号：" + bizCode);
            }

            // 3. 幂等：写操作在窗口内重复请求直接返回首次执行结果
            if (bizCodeEnum.isWrite()) {
                String cached = idempotentHelper.get(bizCodeEnum.getCode(), baseRequest.getBizId());
                if (cached != null) {
                    LOGGER.info("【企业端RPC】命中幂等缓存，直接返回首次结果，bizCode={}, bizId={}",
                            bizCodeEnum.getCode(), baseRequest.getBizId());
                    return BaseRpcResponse.success(bizCodeEnum.getCode(), cached);
                }
            }

            // 4. 按功能号分发执行
            String result = this.dispatch(bizCodeEnum, baseRequest, content);

            // 5. 写操作缓存首次执行结果
            if (bizCodeEnum.isWrite()) {
                idempotentHelper.set(bizCodeEnum.getCode(), baseRequest.getBizId(), result);
            }

            LOGGER.info("【企业端RPC】处理成功，bizCode={}, bizId={}", bizCodeEnum.getCode(), baseRequest.getBizId());
            return BaseRpcResponse.success(bizCodeEnum.getCode(), result);

        } catch (TlBusinessException e) {
            // 注解校验等框架级异常统一归为参数校验失败
            LOGGER.warn("【企业端RPC】参数校验失败，bizCode={}, msg={}", bizCode, e.getMessage());
            String msg = StringUtils.isBlank(e.getSubMsg()) ? e.getMsg() : e.getSubMsg();
            return BaseRpcResponse.fail(bizCode, BjtsRpcResultCode.PARAM_ERROR.getCode(), msg);
        } catch (BusinessException e) {
            // 项目内业务异常：沿用异常自带的结果码，保证细分码（版本冲突、状态不允许、证件重复等）透传给企业端
            LOGGER.warn("【企业端RPC】业务处理失败，bizCode={}, code={}, msg={}", bizCode, e.getCode(), e.getMsg());
            int code = e.getCode() == ResultCode.APP_BIZ_ERROR.getCode()
                    ? BjtsRpcResultCode.PARAM_ERROR.getCode() : e.getCode();
            return BaseRpcResponse.fail(bizCode, code, e.getMsg());
        } catch (Exception e) {
            LOGGER.error("【企业端RPC】系统异常，bizCode={}", bizCode, e);
            return BaseRpcResponse.fail(bizCode, BjtsRpcResultCode.SYSTEM_ERROR.getCode(),
                    BjtsRpcResultCode.SYSTEM_ERROR.getMsg());
        }

    }
}
