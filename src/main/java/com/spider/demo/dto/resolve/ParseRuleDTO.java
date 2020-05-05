package com.spider.demo.dto.resolve;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author 编程是一种艺术,code by zengshangxing
 * @since 2020-05-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("parse_rule")
public class ParseRuleDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 文本类型 1html 2json
     */
    private Integer contentType;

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
     * 1是 2否
     */
    private Boolean urlDirectRequest;

    /**
     * 当再次请求值url时，是否将当前url加入refer
     */
    private Boolean bindRequest;

    /**
     * 1是 2否
     */
    private Boolean fileDirectDownload;

    private LocalDateTime createTime;

    private LocalDateTime modifyTime;

    /**
     * 逻辑删除标志 1删除 
     */
    private Integer del;


}
