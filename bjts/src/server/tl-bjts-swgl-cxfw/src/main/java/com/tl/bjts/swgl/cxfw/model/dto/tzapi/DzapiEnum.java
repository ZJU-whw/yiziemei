package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import java.util.Arrays;
import java.util.Optional;

/**
 * @author: Mamf
 * @date: 2026-01-08
 * @description: 台州单证备案接口
 */
public enum DzapiEnum {

    JK_0001_NDZXHC("NDZXHC", "年度专项核查查询"),
    JK_0002_ZXHCCKYW("ZXHCCKYW", "专项核查出口业务清单"),
    JK_0003_DZXZ("DZXZ", "单证下载清单"),
    JK_0004_SDHCTH("SDHCTH", "审单核查退回"),
    JK_0005_RCSDHCCKYW("RCSDHCCKYW", "日常审单核查出口业务清单"),
    JK_0006_RCSDHCTH("RCSDHCTH", "日常审单核查退回"),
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

    public static DzapiEnum getByCode(String code) {
        // 使用Java 8 Stream API，代码更简洁
        Optional<DzapiEnum> match = Arrays.stream(values())
                .filter(e -> e.getCode().equals(code))
                .findFirst();
        // 如果找不到，返回UNKNOWN，而不是null，增强代码健壮性
        return match.orElse(UNKNOWN);
    }


    DzapiEnum(String code, String name) {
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
