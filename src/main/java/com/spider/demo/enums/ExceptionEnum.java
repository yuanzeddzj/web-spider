package com.spider.demo.enums;

/**
 * 异常信息
 *
 * code 为 -1 时，为通用错误码,错误信息来自异常
 * @author zengsx
 */
public enum ExceptionEnum {

    /**
     * 通用失败code
     */
    COMMON_FAIL("", -1),

    /**
     * 资源不存在
     */
    RESOURCE_NOT_FOUND("当前查找资源不存在", 1001),
    REQUEST_CONTEXT_NOT_FOUND("对应的RequestConfig不存在", 1002),
    APP_CONTEXT_NOT_FOUND("对应的AppContext不存在", 1003),
    RESOLVE_CONTEXT_NOT_FOUND("对应的ResolveRule不存在", 1003),
    /**
     *
     */
    GET_ADD_PARAMS_FAIL("HttpClient Get拼接参数失败", 2001),
    URL_PARSE_FAIL("url解析异常,url格式有误", 2002),

    /**
     *
     */
    NOT_USE_HTTP_METHOD("不支持的Http method", 2012);

    private final String msg;
    private final Integer code;

    ExceptionEnum(String msg, Integer code) {
        this.msg = msg;
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }


    public Integer getCode() {
        return code;
    }

}
