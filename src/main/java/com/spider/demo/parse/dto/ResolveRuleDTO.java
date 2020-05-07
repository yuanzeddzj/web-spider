package com.spider.demo.parse.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author 编程是一种艺术,code by zeng shang xing
 * @since 2020-05-07
 */
@Data
@ToString
public class ResolveRuleDTO implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 解析规则
     */
    private String rule;

    /**
     * 1-css、2-re、3-xpath、4-json key
     */
    private Integer parseType;

    /**
     * 1-属性 2-值
     */
    private Integer valueType;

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
     * 当值为file url时，是否直接下载  1是 2否
     */
    private Integer fileDirectDownload;

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;

}
