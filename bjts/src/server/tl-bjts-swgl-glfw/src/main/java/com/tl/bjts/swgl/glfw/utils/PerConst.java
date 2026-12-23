package com.tl.bjts.swgl.glfw.utils;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-07
 * 描述：    权限常量表 用于配置shiro的权限控制
 */
public class PerConst {


    public final static  String F_JSGL_CX= "F_JSGL:CX";      //角色管理:查询
    public final static  String F_JSGL_XZ= "F_JSGL:XZ";      //角色管理:新增
    public final static  String F_YHGLSUB_CX= "F_YHGLSUB:CX";      //用户和权限:查询
    public final static  String F_YHGLSUB_XZ= "F_YHGLSUB:XZ";      //用户和权限:新增
    public final static  String F_YHZGL_CX= "F_YHZGL:CX";      //用户组管理:查询
    public final static  String F_YHZGL_XZ= "F_YHZGL:XZ";      //用户组管理:新增


    //系统日志
    public final static  String F_XTCZRZ_CX= "F_XTCZRZ:CX"; //系统操作日志查询--查询
    public final static  String F_XTCZRZ_DC= "F_XTCZRZ:DC"; //系统操作日志查询--导出
    public final static  String F_XTTBRZ_CX= "F_XTTBRZ:CX"; //系统同步日志查询--查询
    public final static  String F_XTTBRZ_DC= "F_XTTBRZ:DC"; //系统同步日志查询--导出

    //分类管理评定指标
    public final static  String F_FLGLPD_JCXXTJ_CX= "F_FLGLPD_JCXXTJ:CX"; //分类管理评定指标基础信息统计-查询
    public final static  String F_FLGLPD_JCXXTJ_DC= "F_FLGLPD_JCXXTJ:DC"; //分类管理评定指标基础信息统计-导出
    public final static  String F_FLGLPD_DTTXCX_CX= "F_FLGLPD_DTTXCX:CX"; //分类管理评定指标动态提醒查询-查询
    public final static  String F_FLGLPD_DTTXCX_DC= "F_FLGLPD_DTTXCX:DC"; //分类管理评定指标动态提醒查询-导出

    //通知管理
    public final static  String F_QYTZFBGL_CX = "F_QYTZFBGL:CX"; //企业通知发布管理-查询
    public final static  String F_QYTZFBGL_XZBJ = "F_QYTZFBGL:XZBJ";//企业通知发布管理-新增/编辑
    public final static  String F_QYTZFBGL_SC =  "F_QYTZFBGL:SC";//企业通知发布管理-删除
    public final static  String F_QYTZFBGL_PLDR = "F_QYTZFBGL:PLDR";//企业通知发布管理-批量导入
    public final static  String F_QYTZFBGL_FB = "F_QYTZFBGL:FB";//企业通知发布管理-发布

    public final static  String F_SWTZFBGL_CX = "F_SWTZFBGL:CX"; //税务通知发布管理-查询
    public final static  String F_SWTZFBGL_XZBJ = "F_SWTZFBGL:XZBJ";//税务通知发布管理-新增/编辑
    public final static  String F_SWTZFBGL_SC =  "F_SWTZFBGL:SC";//税务通知发布管理-删除
    public final static  String F_SWTZFBGL_PLDR = "F_SWTZFBGL:PLDR";//税务通知发布管理-批量导入
    public final static  String F_SWTZFBGL_FB = "F_SWTZFBGL:FB";//税务通知发布管理-发布

    public final static  String F_QYLSTZCX_CX = "F_QYLSTZCX:CX";//企业历史通知查询-查询
    public final static  String F_QYLSTZCX_DC = "F_QYLSTZCX:DC ";//企业历史通知查询-导出

    public final static  String F_SWLSTZCX_CX = "F_SWLSTZCX:CX";//税务历史通知查询-查询
    public final static  String F_SWLSTZCX_DC = "F_SWLSTZCX:DC ";//税务历史通知查询-导出

    public final static  String F_PXFBWH_CX = "F_PXFBWH:CX";//培训发布维护-查询
    public final static  String F_PXFBWH_XZ = "F_PXFBWH:XZ";//培训发布维护-新增

    public final static  String F_TZTX_CX = "F_TZTX:CX";//通知提醒-查询

    //撤单管理
    public final static  String F_CDSQZHCX_CX = "F_CDSQZHCX:CX"; //撤单申请综合查询-查询
    public final static  String F_CDSQZHCX_DC = "F_CDSQZHCX:DC"; //撤单申请综合查询-导出
    public final static  String F_CDDZFXGL_CX = "F_CDDZFXGL:CX"; //撤单单证放行管理-查询
    public final static  String F_CDDZFXGL_SZFX = "F_CDDZFXGL:SZFX"; //撤单单证放行管理-设置放行

    //证明管理
    public final static  String F_DZZMRZCX_CX = "F_DZZMRZCX:CX"; //电子证明日志查询-查询
    public final static  String F_DZZMRZCX_DC = "F_DZZMRZCX:DC"; //电子证明日志查询-导出

    //业务员备案
    public final static  String F_YWYBACX_CX = "F_YWYBACX:CX"; //业务员备案查询-查询
    public final static  String F_YWYBACX_DC = "F_YWYBACX:DC"; //业务员备案查询-导出

    //收入退还书
    public final static  String F_SRTHSQD_CX = "F_SRTHSQD:CX"; //收入退还书清单查询-查询
    public final static  String F_SRTHSQD_DC = "F_SRTHSQD:DC"; //收入退还书清单查询-导出
    public final static  String F_SRTHSQD_CH = "F_SRTHSQD:CH"; //收入退还书清单查询-清单撤回

    public final static  String F_SRTHSQD_SC_CX = "F_SRTHSQD_SC:CX"; //收入退还书清单生成-查询
    public final static  String F_SRTHSQD_SC_DC = "F_SRTHSQD_SC:DC"; //收入退还书清单生成-导出
    public final static  String F_SRTHSQD_SC_SC = "F_SRTHSQD_SC:SC"; //收入退还书清单生成-生成

    //调库通知书
    public final static  String F_TKTZSQD_CX = "F_TKTZSQD:CX"; //调库通知书清单查询-查询
    public final static  String F_TKTZSQD_DC = "F_TKTZSQD:DC"; //调库通知书清单查询-导出
    public final static  String F_TKTZSQD_CH = "F_TKTZSQD:CH"; //调库通知书清单查询-清单撤回

    public final static  String F_TKTZSQD_SC_CX = "F_TKTZSQD_SC:CX"; //调库通知书清单生成-查询
    public final static  String F_TKTZSQD_SC_DC = "F_TKTZSQD_SC:DC"; //调库通知书清单生成-导出
    public final static  String F_TKTZSQD_SC_SC = "F_TKTZSQD_SC:SC"; //调库通知书清单生成-生成

    //不良企业管理
    public final static  String F_BLQYXXWH_XZBJ = "F_BLQYXXWH:XZBJ"; //不良企业信息维护-新增/编辑
    public final static  String F_BLQYXXWH_CX = "F_BLQYXXWH:CX"; //不良企业信息维护-查询
    public final static  String F_BLQYXXWH_SC = "F_BLQYXXWH:SC"; //不良企业信息维护-删除
    public final static  String F_BLQYXXWH_DR = "F_BLQYXXWH:DR"; //不良企业信息维护-导入excel
    public final static  String F_BLQYXXCX_CX = "F_BLQYXXCX:CX"; //不不良企业信息查询-查询
    public final static  String F_BLQYXXCX_DC = "F_BLQYXXCX:DC"; //不不良企业信息查询-导出

    //出口退税返纳
    public final static  String F_TSFNCXZG_CX = "F_TSFNCXZG:CX"; //退税返纳查询(征管)-查询
    public final static  String F_TSFNCXZG_TB = "F_TSFNCXZG:TB"; //退税返纳查询(征管)-同步
    public final static  String F_TSFNCXZG_DC = "F_TSFNCXZG:DC"; //退税返纳查询(征管)-导出
    public final static  String F_TSFNCXCK_CX = "F_TSFNCXCK:CX"; //退税返纳查询(出口)-查询
    public final static  String FF_TSFNCXCK_TB = "F_TSFNCXCK:TB"; //退税返纳查询(出口)-同步
    public final static  String F_TSFNCXCK_DC = "F_TSFNCXCK:DC"; //退税返纳查询(出口)-导出
    public final static  String F_CKTSFNDZ_CX = "F_CKTSFNDZ:CX"; //出口退税返纳对账--查询
    public final static  String F_CKTSFNDZ_DZ = "F_CKTSFNDZ:DZ"; //出口退税返纳对账--对账
    public final static  String F_CKTSFNDZ_DC = "F_CKTSFNDZ:DC"; //出口退税返纳对账--导出

    //审核分户分组
    public final static  String F_YDFLTSSZ_GWSZ = "F_YDFLTSSZ:GWSZ"; //疑点分类推送规则设置-岗位设置
    public final static  String F_SJTSGWRY_CX = "F_SJTSGWRY:CX"; //随机推送岗位人员设置-获取人员列表
    public final static  String F_SJTSGWRY_XZ = "F_SJTSGWRY:XZ"; //随机推送岗位人员设置-新增(右箭头)
    public final static  String F_SJTSGWRY_SC = "F_SJTSGWRY:SC"; //随机推送岗位人员设置-删除(右箭头)
    public final static  String F_FZTSQYQD_CX = "F_FZTSQYQD:CX"; //分组推送企业清册维护-查询
    public final static  String F_FZTSQYQD_PLDR = "F_FZTSQYQD:PLDR"; //分组推送企业清册维护-批量导入
    public final static  String F_FZTSQYQD_XG = "F_FZTSQYQD:XG"; //分组推送企业清册维护-修改
    public final static  String F_FZTSQYQD_SC = "F_FZTSQYQD:SC"; //分组推送企业清册维护-删除
    public final static  String F_FZTSQYQD_SJJY = "F_FZTSQYQD:SJJY"; //分组推送企业清册维护-数据校验
    public final static  String F_FZTSQYQD_BC = "F_FZTSQYQD:BC"; //分组推送企业清册维护-保存
    public final static  String F_FZTSQYQD_DC = "F_FZTSQYQD:DC"; //分组推送企业清册维护-导出
    public final static  String F_FZTSGWPL_TZRY = "F_FZTSGWPL:TZRY"; //分组推送岗位批量调整-获取调整人员
    public final static  String F_FZTSGWPL_FGQY = "F_FZTSGWPL:FGQY"; //分组推送岗位批量调整-获取分管企业
    public final static  String F_FZTSGWPL_PLTZ = "F_FZTSGWPL:PLTZ"; //分组推送岗位批量调整-批量调整
    public final static  String F_FZTSGWDH_CX = "F_FZTSGWDH:CX"; //分组推送岗位查询和修改-查询
    public final static  String F_FZTSGWDH_XG = "F_FZTSGWDH:XG"; //分组推送岗位查询和修改-新增/修改
    public final static  String F_FZTSGWDH_SC = "F_FZTSGWDH:SC"; //分组推送岗位查询和修改-删除
    public final static  String F_FZTSGWDH_DC = "F_FZTSGWDH:DC"; //分组推送岗位查询和修改-导出

    //退税指标测算
    public final static  String F_TSZBCS_CX_DC = "F_TSZBCS_CX:DC"; //退税指标测算调查表查询-导出
    public final static  String F_TSZBCS_CX_CX = "F_TSZBCS_CX:CX"; //退税指标测算调查表查询-查询
    public final static  String F_TSZBCS_SBZT_DC= "F_TSZBCS_SBZT:DC"; //退税指标测算上报状态-导出
    public final static  String F_TSZBCS_SBZT_CX = "F_TSZBCS_SBZT:CX"; //退税指标测算上报状态-查询
    public final static  String F_TSZBCS_TJ4DDBD_CX = "F_TSZBCS_TJ4DDBD:CX"; //退税指标测算订单变动情况统计-查询
    public final static  String F_TSZBCS_TJ4DDBD_DC= "F_TSZBCS_TJ4DDBD:DC"; //退税指标测算订单变动情况统计-导出
    public final static  String F_TSZBCS_TJ4TSXQ_CX = "F_TSZBCS_TJ4TSXQ:CX"; //退税指标测算退税需求情况统计-查询
    public final static  String F_TSZBCS_TJ4TSXQ_DC= "F_TSZBCS_TJ4TSXQ:DC"; //退税指标测算退税需求情况统计-导出
    public final static  String F_TSZBCS_SYQK_CX = "F_TSZBCS_SYQK:CX"; //退税指标测算退税使用情况统计-查询
    public final static  String F_TSZBCS_SYQK_DC= "F_TSZBCS_SYQK:DC"; //退税指标测算退税使用情况统计-导出

    //退税计划下达维护
    public final static  String F_TSJHXDWH_CX = "F_TSJHXDWH:CX"; //退税计划下达维护-查询
    public final static  String F_TSJHXDWH_CJPC = "F_TSJHXDWH:CJPC"; //退税计划下达维护-创建批次
    public final static  String F_TSJHXDWH_XDSX = "F_TSJHXDWH:XDSX"; //退税计划下达维护-下达生效
    public final static  String F_TSJHXDWH_ZBDR = "F_TSJHXDWH:ZBDR"; //退税计划下达维护-指标导入
    public final static  String F_TSJHXDWH_BC = "F_TSJHXDWH:BC"; //退税计划下达维护-保存

    /**
     * 角色：退税指标测算调查
     */
    public final static String ROLE_TSZBCE = "TSZBCS";

}
