package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.bjts.swgl.cxfw.model.BjtsRpcBaseRequest;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：企业端 RPC 请求外层信封（数据交换服务组装）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyRpcRequest extends BjtsRpcBaseRequest {

    /**
     * 企业经办人姓名
     */
    @NotEmpty(msg = "【企业经办人】不能为空")
    private String operator;

    /**
     * 业务报文，JSON 字符串
     */
    @NotEmpty(msg = "【业务报文】不能为空")
    private String content;


    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
