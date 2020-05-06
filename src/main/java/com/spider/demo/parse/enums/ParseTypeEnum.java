package com.spider.demo.parse.enums;

/**
 * 解析类型 css选择器 xpath json json+html
 * @author zengshangxing
 */
public enum  ParseTypeEnum {

    /**
     * CSS选择器
     */
    CSS("CSS"),
    /**
     * RE
     */
    RE("RE"),
    /**
     * XPATH选择器
     */
    XPATH("XPATH"),
    /**
     * JSON选择器
     */
    JSON("JSON"),
    /**
     * JSON_HTML选择器
     */
    JSON_HTML("JSON_HTML");

    private final String value;

    ParseTypeEnum(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
