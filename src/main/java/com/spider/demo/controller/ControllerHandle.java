package com.spider.demo.controller;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.util.ResponseUtil;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 全局异常处理
 *
 * @author zengsx
 */
@ControllerAdvice
public class ControllerHandle {
    /**
     * 异常处理中心
     *
     * @return 异常提示信息
     */
    @ExceptionHandler(CustomException.class)
    @ResponseBody
    SpiderResponse exception(CustomException e) {
        return ResponseUtil.failRes(e.toString());
    }
}
