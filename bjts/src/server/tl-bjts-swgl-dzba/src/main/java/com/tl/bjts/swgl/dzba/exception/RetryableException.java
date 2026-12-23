package com.tl.bjts.swgl.dzba.exception;

/**
 * @author : likun
 * @description : 重试异常
 * @date : 2026/4/29 18:21
 */
public class RetryableException extends RuntimeException {
    public RetryableException(String message) {
        super(message);
    }
    public RetryableException(String message, Throwable cause) {
        super(message, cause);
    }
}