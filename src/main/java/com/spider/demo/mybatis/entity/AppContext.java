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
@TableName("app_context")
public class AppContext implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    @TableField("domain_name")
    private String domainName;

    /**
     * 是否开启代理  0不开启  1从多个中选择一个  2启用代理池
     */
    @TableField("open_proxy")
    private Integer openProxy;

    /**
     * 是否开启cookie  0不开启  1从多个中选择一个  2启用cookie池
     */
    @TableField("open_cookie")
    private Integer openCookie;

    /**
     * 是否开启token  0不开启  1从多个中选择一个  2启用token池
     */
    @TableField("open_token")
    private Integer openToken;

    /**
     * 字符编码方式
     */
    @TableField("html_encoding")
    private String htmlEncoding;

    /**
     * 请求时延
     */
    @TableField("delay_time")
    private Long delayTime;

    /**
     * 重试次数
     */
    @TableField("retry_times")
    private Integer retryTimes;

    /**
     * 用户表示  1电脑 2手机 3平板
     */
    @TableField("user_agent")
    private Integer userAgent;

    /**
     * 公共头部  json
     */
    @TableField("common_header")
    private String commonHeader;

    /**
     * 解码类型 0不启用 1gzip解码
     */
    @TableField("decode_type")
    private Integer decodeType;

    /**
     * 是否启用 1启用
     */
    @TableField("enable")
    private Boolean enable;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("modify_time")
    private LocalDateTime modifyTime;

    @TableField("del")
    @TableLogic
    private Integer del;


}
