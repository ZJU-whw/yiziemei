package com.tl.bjts.swgl.dzba.model.domain.task;

/**
 * @描述: 任务响应
 * @作者: likun
 * @时间: 2021/3/17 20:23
 */
public class TaskRes {
    // 000代表成功 ，其他失败
    private String code;
    //处理的回执消息
    private String msg;
    //写入任务表的响应参数
    private String taskRes;

    public TaskRes(){
        this.code = TaskResEnum.SUCCESS.getCode();
        this.msg = TaskResEnum.SUCCESS.getMsg();
    }

    public TaskRes(String code,String msg,String taskRes){
        this.code = code;
        this.msg = msg;
        this.taskRes = taskRes;
    }


    public void setTaskRes(TaskResEnum taskResEnum,String taskRes ){
        this.setCode(taskResEnum.getCode());
        this.setMsg(taskResEnum.getMsg());
        this.setTaskRes(taskRes);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getTaskRes() {
        return taskRes;
    }

    public void setTaskRes(String taskRes) {
        this.taskRes = taskRes;
    }
}
