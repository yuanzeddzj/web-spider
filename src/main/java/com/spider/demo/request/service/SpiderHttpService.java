package com.spider.demo.request.service;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.request.dto.RequestConfigDTO;
import org.springframework.http.HttpMethod;

import java.util.Map;

/**
 * Program Name: web-spider
 * <p>
 * Description:
 * <p>
 * Created by zengshangxing on 2019/12/5
 *
 * @author zengshangxing
 * @version 1.0
 */
public interface SpiderHttpService {

    /**
     * 请求url 获取内容
     *
     * @param method http 方法
     * @param url    http地址
     * @param data   参数
     * @param refer  是否加入refer
     * @return 返回内容
     * @throws CustomException 可能出现的异常
     */
    SpiderResponse request(HttpMethod method, String url, Map<String, String> data, String refer) throws CustomException;

    /**
     * 通过配置类请求
     * @param requestConfigDTO 配置类
     * @param url 链接
     * @return 请求结果
     * @throws CustomException 异常
     */
    String request(RequestConfigDTO requestConfigDTO,String url) throws CustomException;
}
