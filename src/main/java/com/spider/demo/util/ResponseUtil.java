package com.spider.demo.util;

import com.spider.demo.bean.SpiderResponse;

/**
 * 接口返回对象封装类
 *
 * @author zengsx
 */
public class ResponseUtil {

    public static SpiderResponse res(String msg, Object data) {
        SpiderResponse response = new SpiderResponse();
        response.setData(data);
        response.setMsg(msg);
        response.setStatus(SpiderResponse.OK);
        return response;
    }

    public static SpiderResponse failRes(String msg) {
        SpiderResponse response = new SpiderResponse();
        response.setMsg(SpiderResponse.FAIL_MSG);
        response.setStatus(SpiderResponse.FAIL);
        return response;
    }

    public static SpiderResponse okRes(Object data) {
        SpiderResponse response = new SpiderResponse();
        response.setData(data);
        response.setMsg(SpiderResponse.OK_MSG);
        response.setStatus(SpiderResponse.OK);
        return response;
    }

    public static SpiderResponse okRes(String msg) {
        SpiderResponse response = new SpiderResponse();
        response.setData(null);
        response.setMsg(msg);
        response.setStatus(SpiderResponse.OK);
        return response;
    }
}
