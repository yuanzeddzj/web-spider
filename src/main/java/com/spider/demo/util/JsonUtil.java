package com.spider.demo.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;

import java.util.HashMap;

/**
 * json工具类
 *
 * @author zengsx
 */
public class JsonUtil {

    public static HashMap<String, String> getHashMapByJson(String json) {
        return JSON.parseObject(json,
                new TypeReference<HashMap<String, String>>() {
                });
    }

    public static String objectToString(Object object){
        return JSON.toJSONString(object);
    }
}
