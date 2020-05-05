package com.spider.demo.bean;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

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
@Data
@NoArgsConstructor
@ToString
public class SpiderResponse {
    /**
     * 成功状态码
     */
    public final static int OK = 1;
    /**
     * 失败状态码
     */
    public final static int FAIL = 0;

    public final static String OK_MSG = "操作成功";
    public final static String FAIL_MSG = "操作失败";


    /**
     * 状态码
     */
    private int status;
    /**
     * 提示信息
     */
    private String msg;

    /**
     * 数据
     */
    private Object data;
}
