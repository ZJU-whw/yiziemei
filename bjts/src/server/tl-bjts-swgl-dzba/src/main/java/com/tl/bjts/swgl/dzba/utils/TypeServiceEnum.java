package com.tl.bjts.swgl.dzba.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * @描述: 任务类型，服务枚举
 * @作者: likun
 * @时间: 2021/3/17 19:27
 */
public enum TypeServiceEnum {

    /**
     * 业务id
     */
    APPLY_COMMIT(TlConstUtil.TASKTYPE_APPLY_COMMIT,"applyServiceImpl","资格申请提交"),
    TASK_RECORD(TlConstUtil.TASKTYPE_TASK_RECORD,"recordServiceImpl","获取单证备案任务"),
    TASK_RECORD_SYNC(TlConstUtil.TASKTYPE_TASK_RECORD_SYNC,"recordServiceImpl","同步历史单证备案任务"),
    RECORD_SUBMIT(TlConstUtil.TASKTYPE_RECORD_SUBMIT,"recordServiceImpl","单证备案目录报送"),
    RECORD_WITHDRAW(TlConstUtil.TASKTYPE_RECORD_WITHDRAW,"recordServiceImpl","备案任务的撤销"),
    TASK_INSPECT(TlConstUtil.TASKTYPE_TASK_INSPECT,"inspectServiceImpl","获取单证核查任务"),
    INSPECT_SUBMIT(TlConstUtil.TASKTYPE_INSPECT_SUBMIT,"inspectServiceImpl","核查资料报送"),
    TASKTYPE_INSPECT_BACK(TlConstUtil.TASKTYPE_INSPECT_BACK,"inspectServiceImpl","获取退回的单证核查任务"),
    TASKTYPE_INSPECT_WITHDRAW(TlConstUtil.TASKTYPE_INSPECT_WITHDRAW,"inspectServiceImpl","获取删除的单证核查任务"),
    TASKTYPE_DECLARATION_WITHDRAW(TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW,"recordServiceImpl","申报撤回"),

    // 以下为单证备案2.0
    TASK_INSPECT_DAILY(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY,"inspectServiceImpl","获取日常审单核查任务"),
    TASKTYPE_INSPECT_DAILY_WITHDRAW(TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW,"inspectServiceImpl","获取日常审单核查作废任务"),
    TASKTYPE_INSPECT_DAILY_BACK(TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK,"inspectServiceImpl","获取日常审单核查退回任务"),
    TASKTYPE_TASK_INSPECT_YEAR(TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR,"inspectServiceImpl","获取年度单证核查任务"),
    TASKTYPE_INSPECT_YEAR_WITHDRAW(TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW,"inspectServiceImpl","获取年度单证核查作废任务"),
    TASKTYPE_INSPECT_YEAR_BACK(TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK,"inspectServiceImpl","获取年度单证核查退回任务"),
    TASKTYPE_INSPECT_YEAR_ISSUE(TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE,"inspectServiceImpl","获取年度单证核查任务发放结果"),
    TASKTYPE_INSPECT_YEAR_RECEIPT(TlConstUtil.TASKTYPE_INSPECT_YEAR_RECEIPT,"inspectServiceImpl","年度单证核查上传单证"),
    ;

    private String type;
    private String serviceName;
    private String name;

    TypeServiceEnum(String type, String serviceName, String name){
        this.type = type;
        this.serviceName = serviceName;
        this.name = name;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * 根据type获取对应的枚举对象
     * @param type   任务类型
     * @return type对应的枚举对象
     */
    public static TypeServiceEnum getServiceEnumByType(String type){
        for(TypeServiceEnum typeServiceEnum : TypeServiceEnum.values()){
            if(StringUtils.equals(type, typeServiceEnum.getType())){
                return typeServiceEnum;
            }
        }
        return null;
    }

}
