package com.spider.demo.exception;

import com.spider.demo.enums.ExceptionEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 通用 Exception
 *
 * @author zengsx
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class CustomException extends RuntimeException {
    private static final long serialVersionUID = -7471319749040332698L;

    private String msg;
    private Integer code;

    public CustomException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public CustomException(String msg, Integer code) {
        super(msg);
        this.msg = msg;
        this.code = code;
    }

    /**
     * 通过预置的枚举异常 构造异常类
     *
     * @param exception 枚举异常，系统内置异常
     * @return 公共异常类
     */
    public static CustomException getInstance(ExceptionEnum exception) {
        return new CustomException(exception.getMsg(), exception.getCode());
    }
}
