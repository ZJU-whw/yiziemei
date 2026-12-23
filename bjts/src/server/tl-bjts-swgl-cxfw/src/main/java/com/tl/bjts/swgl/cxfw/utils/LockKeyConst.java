package com.tl.bjts.swgl.cxfw.utils;

/**
 * @author : sxf
 * @description : 锁key
 * @date : 2025/10/29 15:22
 */
public class LockKeyConst {

    private LockKeyConst() {
    }

    public static final String PRE = "swgl:cxfw:";

    /** redis锁 pre 案头分析台账：新建 */
    public static final String REDIS_ATFX_ATFXTZ_XJ = PRE + "atfx_atfxtz:cx:";

    /** redis锁 pre 案头分析台账：审批 */
    public static final String REDIS_ATFX_ATFXTZ_SP = PRE + "atfx_atfxtz:sp:";

}
