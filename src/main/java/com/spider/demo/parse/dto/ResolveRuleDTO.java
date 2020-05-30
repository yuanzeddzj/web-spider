package com.spider.demo.parse.dto;

import com.spider.demo.bean.PageBean;
import java.io.Serializable;
import lombok.Data;
import lombok.ToString;

/**
 * <p>
 *
 * </p>
 *
 * @author 编程是一种艺术, code by zeng shang xing
 * @since 2020-05-07
 */
@Data
@ToString
public class ResolveRuleDTO extends PageBean implements Serializable {


    private static final long serialVersionUID = 4027031447897605478L;
    private Integer id;

    /**
     * 域名
     */
    private String domainName;

    /**
     * url 匹配模式
     */
    private String urlPattern;

    /**
     * 1-css、2-re、3-xpath
     */
    private Integer parseType;

    /**
     * 1-属性 2-值
     */
    private Integer valueType;

    /**
     * 解析规则
     */
    private String rule;
    /**
     * 属性key
     */
    private String attrKey;

    /**
     * 当值为url时，是否直接请求 1是 2否
     */
    private Integer urlDirectRequest;

    /**
     * 当再次请求值url时，是否将当前url加入refer
     */
    private Integer bindRequest;

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;

}
