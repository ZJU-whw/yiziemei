package com.tl.bjts.swgl.glfw.model.vo.ywyba;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.MaxLength;


/**
 * @author: Mamf
 * @date: 2022/6/8
 * @description
 */
public class FxywyExcelVo {

    @MaxLength(length = 30,msg = "【证件号码】最大长度限制为30位")
    @ExcelSetting(colTitleName = "证件号码（证件类型支持居民身份证、护照、港澳通行证、台湾通行证）")
    private String zjhm;

    @MaxLength(length = 40,msg = "【姓名】最大长度为40位字符")
    @ExcelSetting(colTitleName = "姓名")
    private String xm;

    @MaxLength(length = 1,msg = "【风险类型请输入1位代码（1：骗税、2：违规退税、3：出口风险商品、4：其他）】")
    @ExcelSetting(colTitleName = "风险类型（1 骗税、2 违规退税、3 出口风险商品、4 其他）")
    private String fxlx;

    @MaxLength(length = 4000,msg = "【风险情况描述】最大长度支持4000位字符")
    @ExcelSetting(colTitleName = "风险情况描述")
    private String fxqkms;

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getXm() {
        return this.xm;

    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getFxlx() {
        return this.fxlx;

    }

    public void setFxlx(String fxlx) {
        this.fxlx = fxlx;
    }

    public String getFxqkms() {
        return this.fxqkms;

    }

    public void setFxqkms(String fxqkms) {
        this.fxqkms = fxqkms;
    }
}
