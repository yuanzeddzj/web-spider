package com.spider.demo.bean;

import lombok.Data;
import lombok.ToString;

/**
 * <pre>
 * classname PageBean
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/25  23:39
 **/
@Data
@ToString
public class PageBean {

    protected Integer pageSize;

    protected Integer curPage;
}
