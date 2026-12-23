package com.tl.bjts.swgl.cxfw.model;

import java.util.Arrays;
import java.util.Optional;

/**
 * @author : mamf
 * @description : 电子口岸服务接口
 * @date : 2025/10/10 11:10
 */
public enum DzkaEnum {

    JKF_0_0001("HRBOUT01", "新增企业名单推送给电子口岸"),
    JKF_5_0001("TAXZJ001", "海关备案接口"),
    JKF_5_0002("TAXZJ002", "新发生出口业务接口"),
    UNKNOWN("UNKNOWN", "不存在的业务代码"),
    ;

    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    public static DzkaEnum getByCode(String code) {
        // 使用Java 8 Stream API，代码更简洁
        Optional<DzkaEnum> match = Arrays.stream(values())
                .filter(e -> e.getCode().equals(code))
                .findFirst();
        // 如果找不到，返回UNKNOWN，而不是null，增强代码健壮性
        return match.orElse(UNKNOWN);
    }


    DzkaEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }



    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

}
