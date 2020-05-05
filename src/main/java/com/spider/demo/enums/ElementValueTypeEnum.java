package com.spider.demo.enums;

/**
 * css xpath 选择元素后 取属性还是值
 * @author zengshangxing
 */

public enum ElementValueTypeEnum {

    TEXT("TEXT"),
    ATTR("ATTR");
    private String value;

    ElementValueTypeEnum(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
