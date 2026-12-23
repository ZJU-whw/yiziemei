package com.tl.bjts.swgl.dzba.model.dto.msba;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 获取备案结果dto
 * @作者: likun
 * @时间: 2022/1/16 13:40
 */
public class MsbaResultDTO {
    @NotEmpty(msg = "【统一社会信用代码】不能为空")
    private String socialCreditCode;

    public String getSocialCreditCode() {
        return socialCreditCode;
    }

    public void setSocialCreditCode(String socialCreditCode) {
        this.socialCreditCode = socialCreditCode;
    }
}
