package com.tl.bjts.swgl.cxfw.model.dto.dzka;

/**
 * @description 接口响应对象
 * @author: Mamf
 * @date: 2025/10/11 14:16
 */
public class ReponseData {

    private String code; //调用对方接口时，对方返回code

    private String status; //对方调用我们时，我们返回status存放code

    private String message;

    public String getCode() {
        return this.code;

    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return this.status;

    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return this.message;

    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setResultCode(DzkaResultCode resultCode) {
        this.status = resultCode.getCode();
        this.message= resultCode.getMsg();
    }

    public void setResultMessage(DzkaResultCode resultCode) {
        this.status = resultCode.getCode();
        this.message= resultCode.getMsg();
    }

    public void setUndefineResultMessage(String  msg) {
        this.status ="1";
        this.message= msg;
    }

    public static class DataBody {

        private String status;

        private String message;

        public String getStatus() {
            return this.status;

        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getMessage() {
            return this.message;

        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
