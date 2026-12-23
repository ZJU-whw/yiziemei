package com.tl.bjts.swgl.dzba.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * @author : likun
 * @description : 通用常量类
 * @date : 2024/6/14 20:34
 */
public class TlConsUtilV3 {
    // 电子税务局特色应用-获取用户信息
    public static final String USER_GET = "user.get";
    // 电子税务局特色应用-提交单证申请
    public static final String DZBA_APPLY_COMMIT = "tsgl.dzba.apply.commit";
    // 电子税务局特色应用-查询单证备案任务列表
    public static final String DZBA_RECORD_LIST = "dzba.record.list";
    // 电子税务局特色应用-下载备案任务
    public static final String DZBA_RECORD_DOWNLOAD = "dzba.record.download";
    // 更新备案任务状态
    public static final String DZBA_RECORD_BAZT_UPDATE = "dzba.record.bazt.update";
    // 电子税务局特色应用-查询日常审单核查任务列表
    public static final String DZBA_DAILR_LIST = "dzba.daily.list";
    // 电子税务局特色应用-查询年度专项核查项目列表
    public static final String DZBA_YEAR_PROJECT_LIST = "dzba.year.project.list";
    // 电子税务局特色应用-查询年度专项核查业务列表
    public static final String DZBA_YEAR_BUSINESS_LIST = "dzba.year.business.list";
    // 电子税务局特色应用-查看税务事项通知书
    public static final String DZBA_PROJECT_FILE = "dzba.project.file";
    // 电子税务局特色应用-查看备案目录信息
    public static final String DZBA_CATALOG_VIEW = "dzba.catalog.view";
    // 电子税务局特色应用-核查任务报送
    public static final String DZBA_INSPECT_COMMIT = "dzba.inspect.commit";
    // 上传文件-生成备案目录信息
    public static final String FILE_UPLOAD_CATALOG = "file.upload.catalog";
    // 删除文件-删除备案目录信息
    public static final String FILE_DELETE_CATALOG = "file.delete.catalog";

    /**
     * method与bizId的映射关系（不可变）
     */
    private static final Map<String, String> METHOD_BIZID_MAP;
    static {
        Map<String, String> map = new HashMap<>();
        map.put("dzba.nsrxx.get", USER_GET);
        map.put("dzba.apply.commit", DZBA_APPLY_COMMIT);
        map.put("dzba.record.list", DZBA_RECORD_LIST);
        map.put("dzba.record.bazt.update", DZBA_RECORD_BAZT_UPDATE);
        map.put("dzba.record.download", DZBA_RECORD_DOWNLOAD);
        map.put("dzba.daily.list", DZBA_DAILR_LIST);
        map.put("dzba.catalog.view", DZBA_CATALOG_VIEW);
        map.put("dzba.file.upload", BizConst.FILE_UPLOAD);
        map.put("dzba.file.delete", FILE_DELETE_CATALOG);
        map.put("dzba.inspect.commit", DZBA_INSPECT_COMMIT);
        map.put("dzba.year.project.list", DZBA_YEAR_PROJECT_LIST);
        map.put("dzba.year.business.list", DZBA_YEAR_BUSINESS_LIST);
        map.put("dzba.project.file", DZBA_PROJECT_FILE);
        METHOD_BIZID_MAP = Collections.unmodifiableMap(map);
    }

    /**
     * 根据method获取对应的bizId
     * @param method 接口方法名
     * @return 对应的bizId，未找到返回null
     */
    public static String getBizIdByMethod(String method) {
        return METHOD_BIZID_MAP.get(method);
    }

    // 单证齐全标志
    public static final String DZQQBZ_WQQ = "0"; // 未齐全
    public static final String DZQQBZ_YQQ = "1"; // 已齐全
    /**
     *  流程税务事项
     */
    public static final String  LCSWSX_WMMTS = "LCSXA081039001"; // 外贸免退税
    public static final String  LCSWSX_SCMDT = "LCSXA081038001"; // 生产免抵退

    /**
     *  申报撤回任务产生方式
     */
    public static final String DECLARE_WITHDRAW_SJLY_TRIGGER = "1"; // 便捷退税触发器触发
    public static final String DECLARE_WITHDRAW_SJLY_SCHEDULE = "2"; // 定时轮询

    // 处理时间表处理类型
    public static final String AUTO_TIME_TYPE_BARW_SBCHRW = "1"; // 轮询金三业务办理信息表生成备案任务和申报撤回任务
}
