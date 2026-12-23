package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ：wanglintao
 * @date ：2024/5/17 11:09
 */
public class TseYcZdqyImportResultVO {

    public TseYcZdqyImportResultVO() {
        this.errorDetails = new ArrayList<>();
    }

    private Integer successNum;

    private Integer totalNum;

    private Integer errorNum;

    private List<TseYcZdqyImportErrorVO> errorDetails;

    public Integer getSuccessNum() {
        return successNum;
    }

    public void setSuccessNum(Integer successNum) {
        this.successNum = successNum;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public Integer getErrorNum() {
        return errorNum;
    }

    public void setErrorNum(Integer errorNum) {
        this.errorNum = errorNum;
    }

    public List<TseYcZdqyImportErrorVO> getErrorDetails() {
        return errorDetails;
    }

    public void setErrorDetails(List<TseYcZdqyImportErrorVO> errorDetails) {
        this.errorDetails = errorDetails;
    }

    public void addError(String nsrmc,String msg){
        errorDetails.add(new TseYcZdqyImportErrorVO(nsrmc, msg));
        if (null == errorNum){
            errorNum = 1;
        }else {
            errorNum += 1;
        }
    }

    public void dealSuccessNum() {
        if (null == totalNum) {
            this.totalNum = 0;
        }
        if (null == errorNum) {
            this.errorNum = 0;
        }

        this.successNum = totalNum - errorNum;
    }


    @Override
    public String toString() {
        return "TseYcZdqyImportResultVO{" +
                "successNum=" + successNum +
                ", totalNum=" + totalNum +
                ", errorNum=" + errorNum +
                ", errorDetails=" + errorDetails +
                '}';
    }



    public static class TseYcZdqyImportErrorVO{
        private String nsrmc;

        private String msg;

        public TseYcZdqyImportErrorVO(String nsrmc,String msg){
            this.nsrmc = nsrmc;
            this.msg = msg;
        }

        public String getNsrmc() {
            return nsrmc;
        }

        public void setNsrmc(String nsrmc) {
            this.nsrmc = nsrmc;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        @Override
        public String toString() {
            return "TseYcZdqyImportErrorVO{" +
                    "nsrmc='" + nsrmc + '\'' +
                    ", msg='" + msg + '\'' +
                    '}';
        }
    }
}
