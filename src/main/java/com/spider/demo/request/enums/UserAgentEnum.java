package com.spider.demo.request.enums;

/**
 * Program Name: web-spider
 * <p>
 * Description:
 * <p>
 * Created by zengshangxing on 2019/12/7
 *
 * @author zengshangxing
 * @version 1.0
 */
public enum UserAgentEnum {
    /**
     * 电脑
     */
    WINDOWS(1, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/68.0.3440.106 Safari/537.36"),
    /**
     * 安卓标识
     */
    ANDROID(2, "Mozilla/5.0 (Android5.1.1) AppleWebKit/537. 36 (KHTML, like Gecko) Chrome/41. 0.2225.0 Safari/537. 36"),
    /**
     * 平板标识
     */
    PAD(3, "Mozilla/5.0 (iPad; U; CPU OS 4_2_1 like Mac OS X; zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8C148 Safari/6533.18.5");

    /**
     * 标识值
     */
    private final String value;

    /**
     * 标识识别码
     */
    private final Integer userAgent;

    public String getValue() {
        return value;
    }

    public Integer getUserAgent() {
        return userAgent;
    }

    UserAgentEnum(Integer userAgent, String value) {
        this.value = value;
        this.userAgent = userAgent;
    }
}
