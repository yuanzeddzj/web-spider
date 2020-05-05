package com.spider.demo.mybatis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 编程是一种艺术,code by zeng shang xing
 * @since 2020-05-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("parse_rule")
public class ParseRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    @TableField("domain_name")
    private String domainName;

    /**
     * 文本类型 1html 2json
     */
    @TableField("content_type")
    private Integer contentType;

    /**
     * 1-css、2-re、3-xpath、4-json key
     */
    @TableField("parse_type")
    private Integer parseType;

    /**
     * 1-属性 2-值
     */
    @TableField("value_type")
    private Integer valueType;

    /**
     * 属性key
     */
    @TableField("attr_key")
    private String attrKey;

    /**
     * 1是 2否
     */
    @TableField("url_direct_request")
    private Boolean urlDirectRequest;

    /**
     * 当再次请求值url时，是否将当前url加入refer
     */
    @TableField("bind_request")
    private Boolean bindRequest;

    /**
     * 1是 2否
     */
    @TableField("file_direct_download")
    private Boolean fileDirectDownload;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("modify_time")
    private LocalDateTime modifyTime;

    /**
     * 逻辑删除标志 1删除 
     */
    @TableField("del")
    @TableLogic
    private Integer del;


}
