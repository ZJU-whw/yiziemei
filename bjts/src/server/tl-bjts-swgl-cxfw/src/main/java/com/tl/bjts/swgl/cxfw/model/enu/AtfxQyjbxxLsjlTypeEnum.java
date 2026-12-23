package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 案头分析-企业基本信息-历史记录
 * @author sxf
 */
public enum AtfxQyjbxxLsjlTypeEnum {
    //枚举
    nsrmc("nsrmc", "纳税人名称", Arrays.asList("002")),
    djzclxDm("djzclxDm", "登记注册类型代码", Arrays.asList("003", "107")),
    cktsqylxDm("cktsqylxDm", "出口退税企业类型代码", Arrays.asList("CKTSQYLX_DM")),
    ckhwtmsjsffDm("ckhwtmsjsffDm", "出口货物退(免)税计算方法代码", Arrays.asList("CKHWTMSJSFF_DM")),
    scjydz("scjydz", "生产经营地址", Arrays.asList("016")),
    zcdz("zcdz", "注册地址", Arrays.asList("013")),
    jyfw("jyfw", "经营范围", Arrays.asList("029")),
    fddbrsfzjhm("fddbrsfzjhm", "法定代表人身份证号码", Arrays.asList("032", "092", "114")),
    fddbrsfzjlxDm("fddbrsfzjlxDm", "法定代表人身份证件类型代码", Arrays.asList("031", "091", "113")),
    fddbrxm("fddbrxm", "法定代表人姓名", Arrays.asList("030", "086", "112")),
    cwfzrsfzjhm("cwfzrsfzjhm", "财务负责人身份证件号码", Arrays.asList("038", "119")),
    cwfzrsfzjzlDm("cwfzrsfzjzlDm", "财务负责人身份证件种类代码", Arrays.asList("037", "118")),
    cwfzrxm("cwfzrxm", "财务负责人姓名", Arrays.asList("036", "117")),
    cyrs("cyrs", "从业人数", Arrays.asList("020", "084", "122")), //后两种待确定
    flgldj("flgldj", "企业分类管理等级", Arrays.asList("")),
    ybnsrrdsj("ybnsrrdsj", "一般纳税人认定时间", Arrays.asList("")),
    ;

    /**
     * 变更信息类型
     */
    public static final List<String> BGJL_TYPE_LIST =
            Arrays.asList(nsrmc.code, djzclxDm.code, cktsqylxDm.code, ckhwtmsjsffDm.code, scjydz.code,
                    zcdz.code, jyfw.code, fddbrsfzjhm.code, fddbrsfzjlxDm.code, fddbrxm.code, cwfzrsfzjhm.code,
                    cwfzrsfzjzlDm.code, cwfzrxm.code, cyrs.code);


    AtfxQyjbxxLsjlTypeEnum(String code, String msg, List<String> dmList) {
        this.code = code;
        this.msg = msg;
        this.dmList = dmList;
    }

    private String code;

    private String msg;

    private List<String> dmList;

    public static AtfxQyjbxxLsjlTypeEnum getByCode(String code) {
        for (AtfxQyjbxxLsjlTypeEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public static AtfxQyjbxxLsjlTypeEnum getByDm(String dm) {
        for (AtfxQyjbxxLsjlTypeEnum e : values()) {
            if (e.getDmList().contains(dm)) {
                return e;
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public List<String> getDmList() {
        return dmList;
    }

    public static Map<String, String> strMap() {
        Map<String, String> map = new LinkedHashMap<>();
        for (AtfxQyjbxxLsjlTypeEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
