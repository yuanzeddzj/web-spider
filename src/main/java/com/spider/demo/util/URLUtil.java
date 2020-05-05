package com.spider.demo.util;

import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * URL 处理工具
 * @author zengsx
 */
public class URLUtil {

    public static String getHost(String requestUrl) throws CustomException {
        URL url = null;
        try {
            url = new URL(requestUrl);
        } catch (MalformedURLException e) {
            throw CustomException.getInstance(ExceptionEnum.URL_PARSE_FAIL);
        }
        // 获取主机名
        return url.getHost();
    }
}
