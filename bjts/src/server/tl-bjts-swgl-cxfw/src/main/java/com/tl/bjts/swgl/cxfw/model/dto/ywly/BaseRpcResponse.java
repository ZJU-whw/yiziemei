package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.bjts.swgl.cxfw.model.BjtsRpcResultCode;

/**
 * 说明：企业端 RPC 响应外层信封
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class BaseRpcResponse {

    /**
     * 功能号，原样回显请求
     */
    private String bizCode;

    /**
     * 结果码：0成功 101参数校验失败 102状态冲突 103业务规则拒绝 9999系统异常
     */
    private int resultCode;

    /**
     * 结果提示，可直接展示给用户
     */
    private String resultMsg;

    /**
     * 业务数据，JSON 字符串
     */
    private String content;

    public BaseRpcResponse() {
    }

    public BaseRpcResponse(String bizCode, int resultCode, String resultMsg, String content) {
        this.bizCode = bizCode;
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
        this.content = content;
    }

    /**
     * 构造成功响应
     */
    public static BaseRpcResponse success(String bizCode, String content) {
        return new BaseRpcResponse(bizCode, BjtsRpcResultCode.SUCCESS.getCode(),
                BjtsRpcResultCode.SUCCESS.getMsg(), content);
    }

    /**
     * 构造失败响应
     */
    public static BaseRpcResponse fail(String bizCode, int resultCode, String resultMsg) {
        return new BaseRpcResponse(bizCode, resultCode, resultMsg, null);
    }

    /**
     * 构造失败响应（细分码取枚举默认文案）
     */
    public static BaseRpcResponse fail(String bizCode, BjtsRpcResultCode resultCode) {
        return fail(bizCode, resultCode.getCode(), resultCode.getMsg());
    }

    public String getBizCode() {
        return bizCode;
    }

    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    public int getResultCode() {
        return resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultMsg() {
        return resultMsg;
    }

    public void setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
