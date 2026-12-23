package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 案头分析-经营情况-出口信息-占比
 * @author sxf
 */
public enum AtfxJyqkCkxxZbEnum {
    //类型集合(myg,mdg,ckka,jgfs,cjfs,ysfs,cksp,ckkh)
    MYG("myg", "贸易国", "atfx_ck_jg_amygtj", "m.MYGDQSZ_DM", "m.MYGDQMC"),
    MDG("mdg", "目的国", "atfx_ck_jg_amdgtj", "m.ZZMDGDQSZ_DM", "m.ZZMDGDQMC"),
    CKKA("ckka", "出口口岸", "atfx_ck_jg_ackkatj", "m.HGGQKA_DM", "m.HGGQKAMC"),
    JGFS("jgfs", "监管方式", "atfx_ck_jg_ajgfstj", "m.JGFS_DM", "m.JGFSMC"),
    CJFS("cjfs", "成交方式", "atfx_ck_jg_acjfstj", "m.HGCJFS_DM", "m.HGCJFSMC"),
    YSFS("ysfs", "运输方式", "atfx_ck_jg_aysfstj", "m.YSFS_DM", "m.YSFSMC"),
    HYD("hyd", "货源地", "atfx_ck_jg_ahydtj", "m.HZDWDQ_DM", "m.HZDWDQMC"),
    CKSP("cksp", "出口商品", "", "", ""),
    CKKH("ckkh", "出口客户", "", "", ""),
    ;

    /** 通用分类 */
    public static final List<String> MUL_LIST = Arrays.asList(MYG.code, MDG.code, CKKA.code, JGFS.code, CJFS.code, YSFS.code, HYD.code);



    AtfxJyqkCkxxZbEnum(String code, String msg, String mulTable, String bmCol, String mcCol) {
        this.code = code;
        this.msg = msg;
        this.mulTable = mulTable;
        this.bmCol = bmCol;
        this.mcCol = mcCol;
    }

    private String code;

    private String msg;

    /**
     * 数据库字段名-表名
     */
    private String mulTable;

    /**
     * 数据库字段名-编码列
     */
    private String bmCol;

    /**
     * 数据库字段名-名称列
     */
    private String mcCol;


    public static AtfxJyqkCkxxZbEnum getByCode(String code) {
        for (AtfxJyqkCkxxZbEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public static Set<AtfxJyqkCkxxZbEnum> getSetByCodeList(List<String> list) {
        Set<AtfxJyqkCkxxZbEnum> enuSet = new HashSet<>();
        if (null == list || list.isEmpty()) {
            return enuSet;
        }

        list.forEach(item -> {
            AtfxJyqkCkxxZbEnum enu = AtfxJyqkCkxxZbEnum.getByCode(item);
            if (null != enu) {
                enuSet.add(enu);
            }
        });
        return enuSet;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public String getMulTable() {
        return mulTable;
    }

    public String getBmCol() {
        return bmCol;
    }

    public String getMcCol() {
        return mcCol;
    }

    public static Map<String, String> strMap() {
        Map<String, String> map = new LinkedHashMap<>();
        for (AtfxJyqkCkxxZbEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
