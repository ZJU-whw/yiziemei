package com.tl.bjts.swgl.dzba.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * @描述: 任务信息枚举类
 * @作者: likun
 * @时间: 2021/3/8 18:27
 */
public enum TaskEnumUtils {

    /**
     * 业务id
     */
    APPLY_COMMIT(TlConstUtil.APPLY_COMMIT,TlConstUtil.TASKTYPE_APPLY_COMMIT,"资格申请提交"),
    TASK_RECORD(TlConstUtil.TASK_RECORD,TlConstUtil.TASKTYPE_TASK_RECORD,"获取单证备案任务"),
    TASK_RECORD_SYNC(TlConstUtil.TASK_RECORD_SYNC,TlConstUtil.TASKTYPE_TASK_RECORD_SYNC,"同步历史单证备案任务"),
    RECORD_SUBMIT(TlConstUtil.RECORD_SUBMIT,TlConstUtil.TASKTYPE_RECORD_SUBMIT,"单证备案目录报送"),
    RECORD_WITHDRAW(TlConstUtil.RECORD_WITHDRAW,TlConstUtil.TASKTYPE_RECORD_WITHDRAW,"备案任务的撤销"),
    TASK_INSPECT(TlConstUtil.TASK_INSPECT,TlConstUtil.TASKTYPE_TASK_INSPECT,"获取单证核查任务"),
    INSPECT_SUBMIT(TlConstUtil.INSPECT_SUBMIT,TlConstUtil.TASKTYPE_INSPECT_SUBMIT,"核查资料报送"),
    INSPECT_BACK(TlConstUtil.INSPECT_BACK,TlConstUtil.TASKTYPE_INSPECT_BACK,"获取单证核查退回的任务"),
    INSPECT_WITHDRAW(TlConstUtil.INSPECT_WITHDRAW,TlConstUtil.TASKTYPE_INSPECT_WITHDRAW,"获取单证核查撤回的任务"),
    DECLARATION_WITHDRAW(TlConstUtil.DECLARATION_WITHDRAW,TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW,"申报撤回"),
    TASK_RESULT(TlConstUtil.TASK_RESULT,"","根据任务id获取响应结果"),

    // 以下几种为局端主动生成，使用的类型与企业端获取相关的业务类型一致
    TASK_RECORD_GENERATE(TlConstUtil.TASK_RECORD_GENERATE,TlConstUtil.TASKTYPE_TASK_RECORD,"生成单证备案任务"),
    TASK_INSPECT_GENERATE(TlConstUtil.TASK_INSPECT_GENERATE,TlConstUtil.TASKTYPE_TASK_INSPECT,"生成单证核查任务"),
    TASK_INSPECT_BACK_GENERATE(TlConstUtil.TASK_INSPECT_BACK_GENERATE,TlConstUtil.TASKTYPE_INSPECT_BACK,"生成单证核查退回任务"),
    TASK_INSPECT_WITHDRAW_GENERATE(TlConstUtil.TASK_INSPECT_WITHDRAW_GENERATE,TlConstUtil.TASKTYPE_INSPECT_WITHDRAW,"生成单证核查撤回任务"),
    TASK_DECLARATION_WITHDRAW_GENERATE(TlConstUtil.TASK_DECLARATION_WITHDRAW_GENERATE,TlConstUtil.TASKTYPE_DECLARATION_WITHDRAW,"生成申报撤回任务"),

    // 以下为单证备案2.0
    TASK_INSPECT_DAILY(TlConstUtil.TASK_INSPECT_DAILY,TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY,"获取日常审单核查任务"),
    INSPECT_DAILY_WITHDRAW(TlConstUtil.INSPECT_DAILY_WITHDRAW,TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW,"获取日常审单核查作废任务"),
    INSPECT_DAILY_BACK(TlConstUtil.INSPECT_DAILY_BACK,TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK,"获取日常审单核查退回任务"),
    TASK_INSPECT_DAILY_GENERATE(TlConstUtil.TASK_INSPECT_DAILY_GENERATE,TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY,"生成日常审单核查任务"),
    TASK_INSPECT_DAILY_WITHDRAW_GENERATE(TlConstUtil.TASK_INSPECT_DAILY_WITHDRAW_GENERATE,TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW,"生成日常审单核查作废任务"),
    TASK_INSPECT_DAILY_BACK_GENERATE(TlConstUtil.TASK_INSPECT_DAILY_BACK_GENERATE,TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK,"生成日常审单核查退回任务"),

    TASK_INSPECT_YEAR(TlConstUtil.TASK_INSPECT_YEAR,TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR,"获取年度单证核查任务"),
    INSPECT_YEAR_WITHDRAW(TlConstUtil.INSPECT_YEAR_WITHDRAW,TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW,"获取年度单证核查作废任务"),
    INSPECT_YEAR_BACK(TlConstUtil.INSPECT_YEAR_BACK,TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK,"获取年度单证核查退回任务"),
    INSPECT_YEAR_ISSUE(TlConstUtil.INSPECT_YEAR_ISSUE,TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE,"获取年度单证核查任务发放结果"),
    INSPECT_YEAR_RECEIPT(TlConstUtil.INSPECT_YEAR_RECEIPT,TlConstUtil.TASKTYPE_INSPECT_YEAR_RECEIPT,"年度单证核查上传单证"),
    TASK_INSPECT_YEAR_GENERATE(TlConstUtil.TASK_INSPECT_YEAR_GENERATE,TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR,"生成年度单证核查任务"),
    TASK_INSPECT_YEAR_WITHDRAW_GENERATE(TlConstUtil.TASK_INSPECT_YEAR_WITHDRAW_GENERATE,TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW,"生成年度单证核查作废任务"),
    TASK_INSPECT_YEAR_BACK_GENERATE(TlConstUtil.TASK_INSPECT_YEAR_BACK_GENERATE,TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK,"生成年度单证核查退回任务"),
    TASK_INSPECT_YEAR_ISSUE_GENERATE(TlConstUtil.TASK_INSPECT_YEAR_ISSUE_GENERATE,TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE,"生成年度单证核查任务发放结果任务"),
    ;

    private String bizid;
    private String type;
    private String name;

    TaskEnumUtils(String bizid, String type,String name){
        this.bizid = bizid;
        this.type = type;
        this.name = name;
    }

    public String getBizid() {
        return bizid;
    }

    public void setBizid(String bizid) {
        this.bizid = bizid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * 根据bizid获取对应的枚举对象
     * @param bizid  业务id
     * @return bizid对应的枚举对象
     */
    public static TaskEnumUtils getTaskEnumByBizid(String bizid){
        for(TaskEnumUtils taskEnumUtils : TaskEnumUtils.values()){
            if(StringUtils.equals(bizid, taskEnumUtils.getBizid())){
                return taskEnumUtils;
            }
        }
        return null;
    }

}
