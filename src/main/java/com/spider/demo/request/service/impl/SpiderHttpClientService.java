package com.spider.demo.request.service.impl;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.request.dto.AppContextDTO;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.enums.UserAgentEnum;
import com.spider.demo.util.JsonUtil;
import com.spider.demo.util.ResponseUtil;
import com.spider.demo.request.service.SpiderHttpService;
import com.spider.demo.request.service.SpiderAppContextService;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.util.HtmlUrlUtil;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Program Name: web-spider
 * <p>
 * Description: httpclient 请求封装类
 * <p>
 * Created by zengshangxing on 2019/12/5
 *
 * @author zengshangxing
 * @version 1.0
 */
@Service("httpClientService")
public class SpiderHttpClientService implements SpiderHttpService {

    final
    SpiderRequestConfigService requestContextService;

    final
    SpiderAppContextService appContextService;

    private static final CloseableHttpClient HTTP_CLIENT = HttpClients.createDefault();

    public SpiderHttpClientService(SpiderRequestConfigService requestContextService, SpiderAppContextService appContextService) {
        this.requestContextService = requestContextService;
        this.appContextService = appContextService;
    }

    /**
     * 通过配置类请求
     *
     * @param requestConfigDTO 配置类
     * @param url              链接
     * @return 请求结果
     * @throws CustomException 异常
     */
    @Override
    public String request(RequestConfigDTO requestConfigDTO, String url) throws CustomException {

        return null;
    }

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
    @Override
    public SpiderResponse request(HttpMethod method, String url, Map<String, String> data, String refer) throws CustomException {
        if (HttpMethod.GET.equals(method)) {
            return getHtml(url, data, refer);
        } else if (HttpMethod.POST.equals(method)) {
            return postHtml(url, data, refer);
        }
        throw CustomException.getInstance(ExceptionEnum.NOT_USE_HTTP_METHOD);
    }


    /**
     * get请求
     *
     * @param url   http地址
     * @param data  参数
     * @param refer 是否加入refer
     * @return 返回内容
     * @throws CustomException 可能出现的异常
     */
    public SpiderResponse getHtml(String url, Map<String, String> data, String refer) throws CustomException {
        String params = "";
        if (data != null && data.size() > 0) {
            List<NameValuePair> parameters = new ArrayList<>(data.size());
            for (Map.Entry<String, String> entry : data.entrySet()) {
                parameters.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
            }
            url = HtmlUrlUtil.cutGetUrlEndSplitChar(url);
            try {
                params = "?" + EntityUtils.toString(new UrlEncodedFormEntity(parameters, StandardCharsets.UTF_8));

            } catch (IOException ex) {
                throw CustomException.getInstance(ExceptionEnum.GET_ADD_PARAMS_FAIL);
            }
        }
        HttpGet httpGet = new HttpGet(url + params);
        return execute(httpGet, url, refer);
    }


    public SpiderResponse postHtml(String url, Map<String, String> data, String refer) throws CustomException {
        HttpPost httpPost = new HttpPost(url);
        if (data != null && data.size() > 0) {
            List<NameValuePair> parameters = new ArrayList<>(data.size());
            for (Map.Entry<String, String> entry : data.entrySet()) {
                parameters.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
            }
            UrlEncodedFormEntity formEntity = new UrlEncodedFormEntity(parameters, StandardCharsets.UTF_8);
            httpPost.setEntity(formEntity);
        }
        return execute(httpPost, url, refer);
    }

    /**
     * 执行请求
     *
     * @param request httpclient请求类
     * @param url     http地址
     * @param refer   是否加入refer
     * @return 返回内容
     * @throws CustomException 可能出现的异常
     */
    private SpiderResponse execute(HttpUriRequest request, String url, String refer) throws CustomException {
        RequestConfigDTO requestContextDTO = requestContextService.getContextByUrl(url);
        AppContextDTO appContextDTO = appContextService.getContextByUrl(url);

        // 从哪个位置跳转过来
        if (!StringUtils.isEmpty(refer) && HtmlUrlUtil.isUrl(refer)) {
            request.addHeader(HttpHeaders.REFERER, refer);
        }


        // 使用浏览器标识还是安卓,平板
        if (requestContextDTO.getUserAgent() == UserAgentEnum.ANDROID.getUserAgent().intValue()) {
            request.addHeader(HttpHeaders.USER_AGENT, UserAgentEnum.ANDROID.getValue());
        } else if (requestContextDTO.getUserAgent() == UserAgentEnum.PAD.getUserAgent().intValue()) {
            request.addHeader(HttpHeaders.USER_AGENT, UserAgentEnum.PAD.getValue());
        } else {
            request.addHeader(HttpHeaders.USER_AGENT, UserAgentEnum.WINDOWS.getValue());
        }

        if (requestContextDTO.getExtendHeader() == 1) {
            HashMap<String, String> defaultHeaders = JsonUtil.getHashMapByJson(appContextDTO.getCommonHeader());
            // 默认头部
            for (Map.Entry<String, String> entry : defaultHeaders.entrySet()) {
                request.addHeader(entry.getKey(), entry.getValue());
            }
        }

        HashMap<String, String> requestHeaders = JsonUtil.getHashMapByJson(requestContextDTO.getCurrentHeader());
        // 自定义头部
        for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
            request.addHeader(entry.getKey(), entry.getValue());
        }
        // 自定义延时
        try {
            Thread.sleep(appContextDTO.getDelayTime());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        CloseableHttpResponse response = null;
        String content = null;
        try {
            response = HTTP_CLIENT.execute(request);
            HttpEntity entity = response.getEntity();
            content = EntityUtils.toString(entity, appContextDTO.getHtmlEncoding());

        } catch (IOException e) {
            throw new CustomException(e.getMessage(), ExceptionEnum.COMMON_FAIL.getCode());
        } finally {
            try {
                assert response != null;
                response.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return ResponseUtil.okRes(content);
    }
}
